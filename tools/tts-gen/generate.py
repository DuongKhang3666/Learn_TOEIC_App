"""Offline neural voices for the TOEIC app (weakness #1), bundled in the APK.

1. Export the lines the app speaks (from the repo root):
       TTS_LINES_OUT=$PWD/tools/tts-gen/build/lines.tsv ./gradlew testDebugUnitTest --tests '*SpeechLinesExportTest*'
2. Generate the mp3 files and copy them into the app:
       python tools/tts-gen/generate.py
   Recordings of every exported line are copied to app/packs/tts/<key>.mp3 (an extra assets
   folder, not committed); recordings of lines that no longer exist are removed there.
3. Build the APK as usual: the recordings ship inside it. --zip also writes importable
   build/toeic-voice-N.zip packs (Cài đặt → Nhập gói nội dung), which win over the bundled files.

Each line is synthesised with the Piper voice mapped to its label in voices.json and saved as
build/tts/<key>.mp3 (key = SpeechClipKey in the app). Existing files are kept, so the run can be
stopped and resumed. Voices are downloaded once into voices/ (not committed).
"""
from __future__ import annotations

import argparse
import array
import shutil
import io
import json
import sys
import time
import urllib.request
import wave
import zipfile
from pathlib import Path

HERE = Path(__file__).resolve().parent
EMPTY_MANIFEST = {
    "version": 1, "questionFiles": [], "vocabFiles": [], "grammarFiles": [],
    "swTaskFiles": [], "testFiles": [], "roadmapFiles": [],
}


def voice_path(name: str, base_url: str, voices_dir: Path) -> Path:
    """Downloads <name>.onnx (+ .json) on first use. Name: en_US-amy-medium."""
    lang, speaker, quality = name.split("-")
    model = voices_dir / f"{name}.onnx"
    for suffix in (".onnx", ".onnx.json"):
        target = voices_dir / f"{name}{suffix}"
        if not target.exists():
            url = f"{base_url}/{lang}/{speaker}/{quality}/{name}{suffix}"
            print(f"  downloading {url}")
            voices_dir.mkdir(parents=True, exist_ok=True)
            urllib.request.urlretrieve(url, target.with_suffix(target.suffix + ".part"))
            target.with_suffix(target.suffix + ".part").rename(target)
    return model


def synthesize_pcm(voice, text: str) -> tuple[bytes, int]:
    """Returns 16-bit mono PCM and its sample rate, for piper-tts 1.2 and 1.3+ APIs."""
    buf = io.BytesIO()
    with wave.open(buf, "wb") as wav:
        if hasattr(voice, "synthesize_wav"):
            voice.synthesize_wav(text, wav)
        else:
            voice.synthesize(text, wav)
    buf.seek(0)
    with wave.open(buf, "rb") as wav:
        return wav.readframes(wav.getnframes()), wav.getframerate()


def trim_silence(pcm: bytes, rate: int, threshold: int = 300, keep_ms: int = 60) -> bytes:
    samples = array.array("h", pcm)
    loud = [i for i, s in enumerate(samples) if abs(s) > threshold]
    if not loud:
        return pcm
    pad = rate * keep_ms // 1000
    return samples[max(0, loud[0] - pad): loud[-1] + pad].tobytes()


def to_mp3(pcm: bytes, rate: int, kbps: int) -> bytes:
    import lameenc
    enc = lameenc.Encoder()
    enc.set_bit_rate(kbps)
    enc.set_in_sample_rate(rate)
    enc.set_channels(1)
    enc.set_quality(2)
    return enc.encode(pcm) + enc.flush()


def generate(lines: list[list[str]], cfg: dict, out: Path, kbps: int, limit: int | None) -> None:
    from piper import PiperVoice  # imported late so --pack-only works without piper
    tts_dir = out / "tts"
    tts_dir.mkdir(parents=True, exist_ok=True)
    todo = [l for l in lines if not (tts_dir / f"{l[0]}.mp3").exists()]
    if limit:
        todo = todo[:limit]
    print(f"{len(lines)} lines, {len(todo)} to synthesise")
    loaded: dict[str, object] = {}
    started = time.time()
    # Group by voice so each model is loaded once.
    todo.sort(key=lambda l: "|".join(l[1:4]))
    for n, (key, accent, gender, variant, text) in enumerate(todo, 1):
        label = f"{accent}|{gender}|{variant}"
        name = cfg["voices"].get(label) or cfg["voices"][f"{accent}|{gender}|0"]
        if name not in loaded:
            loaded.clear()  # one model in memory at a time
            print(f"voice {label} -> {name}")
            loaded[name] = PiperVoice.load(str(voice_path(name, cfg["base_url"], HERE / "voices")))
        pcm, rate = synthesize_pcm(loaded[name], text)
        (tts_dir / f"{key}.mp3").write_bytes(to_mp3(trim_silence(pcm, rate), rate, kbps))
        if n % 200 == 0 or n == len(todo):
            rate_s = n / (time.time() - started)
            print(f"  {n}/{len(todo)}  ({rate_s:.1f} lines/s, ~{(len(todo) - n) / rate_s / 60:.0f} min left)")


def pack(lines: list[list[str]], out: Path, pack_mb: int) -> None:
    files = [out / "tts" / f"{l[0]}.mp3" for l in lines]
    files = [f for f in files if f.exists()]
    for old in out.glob("toeic-voice-*.zip"):
        old.unlink()
    chunks, current, size = [], [], 0
    for f in files:
        if current and size + f.stat().st_size > pack_mb * 1_000_000:
            chunks.append(current)
            current, size = [], 0
        current.append(f)
        size += f.stat().st_size
    if current:
        chunks.append(current)
    for i, chunk in enumerate(chunks, 1):
        target = out / f"toeic-voice-{i}.zip"
        with zipfile.ZipFile(target, "w", zipfile.ZIP_STORED) as z:  # mp3 does not compress
            z.writestr("manifest.json", json.dumps(EMPTY_MANIFEST))
            for f in chunk:
                z.write(f, f"tts/{f.name}")
        print(f"{target.name}: {len(chunk)} files, {target.stat().st_size / 1e6:.1f} MB")
    print(f"{len(files)}/{len(lines)} lines packed")


BUNDLE = HERE.parents[1] / "app" / "packs" / "tts"


def bundle(lines: list[list[str]], out: Path) -> None:
    """Mirrors the recordings of the current lines into app/packs/tts/."""
    BUNDLE.mkdir(parents=True, exist_ok=True)
    wanted = {f"{l[0]}.mp3" for l in lines}
    for old in BUNDLE.iterdir():
        if old.name not in wanted:
            old.unlink()
    copied = size = missing = 0
    for name in wanted:
        src, dst = out / "tts" / name, BUNDLE / name
        if not src.exists():
            missing += 1
            continue
        if not dst.exists() or dst.stat().st_size != src.stat().st_size:
            shutil.copyfile(src, dst)
            copied += 1
        size += src.stat().st_size
    print(f"{BUNDLE}: {len(wanted) - missing}/{len(wanted)} lines, {size / 1e6:.1f} MB ({copied} copied, {missing} missing)")


def main() -> int:
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--lines", type=Path, default=HERE / "build" / "lines.tsv")
    ap.add_argument("--voices", type=Path, default=HERE / "voices.json")
    ap.add_argument("--out", type=Path, default=HERE / "build")
    ap.add_argument("--kbps", type=int, default=32)
    ap.add_argument("--pack-mb", type=int, default=90, help="max size of one zip (the app reads a pack into memory)")
    ap.add_argument("--limit", type=int, help="synthesise at most N new lines (for a trial)")
    ap.add_argument("--pack-only", action="store_true", help="skip synthesis, only bundle (and --zip)")
    ap.add_argument("--zip", action="store_true", help="also write importable zip packs")
    args = ap.parse_args()

    if not args.lines.exists():
        print(f"missing {args.lines}: run the export step first (see --help)", file=sys.stderr)
        return 1
    lines = [l.rstrip("\n").split("\t") for l in args.lines.read_text(encoding="utf-8").splitlines() if l.strip()]
    cfg = json.loads(args.voices.read_text(encoding="utf-8"))
    if not args.pack_only:
        generate(lines, cfg, args.out, args.kbps, args.limit)
    bundle(lines, args.out)
    if args.zip:
        pack(lines, args.out, args.pack_mb)
    return 0


if __name__ == "__main__":
    sys.exit(main())
