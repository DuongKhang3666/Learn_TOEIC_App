"""Build the Part 1 photos bundled in the app (weakness #2).

photos.json lists {"group", "file", "source", "author", "license"}; "file" is a path under
originals/. Each photo is resized to at most 1024 px (JPEG q75) and written to
app/src/main/assets/images/<group>.jpg (the name the group's img= header points to), so the APK
and the web version ship with them; photos no longer listed are removed from that folder.
--zip also writes build/toeic-photos.zip (empty manifest + CREDITS.txt), an importable pack.
"""
from __future__ import annotations

import io
import json
import sys
import zipfile
from pathlib import Path

from PIL import Image, ImageOps

HERE = Path(__file__).resolve().parent
ALLOWED = {"pexels", "unsplash", "cc0"}
EMPTY_MANIFEST = {"version": 1, "questionFiles": [], "vocabFiles": [], "grammarFiles": [],
                  "swTaskFiles": [], "testFiles": [], "roadmapFiles": []}


ASSETS = HERE.parents[1] / "app" / "src" / "main" / "assets" / "images"


def main() -> int:
    make_zip = "--zip" in sys.argv[1:]
    cfg = json.loads((HERE / "photos.json").read_text(encoding="utf-8"))
    out = HERE / "build"
    out.mkdir(exist_ok=True)
    ASSETS.mkdir(parents=True, exist_ok=True)
    wanted = {f"{p['group']}.jpg" for p in cfg["photos"]}
    for stale in ASSETS.glob("*.jpg"):
        if stale.name not in wanted:
            stale.unlink()
    credits = ["Part 1 photos — free licenses (Pexels License / Unsplash License / CC0)", ""]
    target = out / "toeic-photos.zip"
    errors = 0
    with zipfile.ZipFile(target if make_zip else io.BytesIO(), "w", zipfile.ZIP_STORED) as z:
        z.writestr("manifest.json", json.dumps(EMPTY_MANIFEST))
        for p in cfg["photos"]:
            if p["license"].lower() not in ALLOWED:
                print(f"skip {p['group']}: license {p['license']} not allowed"); errors += 1; continue
            src = HERE / "originals" / p["file"]
            if not src.exists():
                print(f"missing {src}"); errors += 1; continue
            img = ImageOps.exif_transpose(Image.open(src)).convert("RGB")
            img.thumbnail((1024, 1024))
            buf = io.BytesIO()
            img.save(buf, "JPEG", quality=75, optimize=True)
            (ASSETS / f"{p['group']}.jpg").write_bytes(buf.getvalue())
            if make_zip:
                z.writestr(f"images/{p['group']}.jpg", buf.getvalue())
            credits.append(f"{p['group']}: {p['author']} — {p['source']} ({p['license']})")
        z.writestr("CREDITS.txt", "\n".join(credits) + "\n")
    size = sum(f.stat().st_size for f in ASSETS.glob("*.jpg"))
    print(f"{ASSETS}: {len(cfg['photos']) - errors} photos, {size / 1e6:.1f} MB")
    if make_zip:
        print(f"{target}: {target.stat().st_size / 1e6:.1f} MB")
    return 1 if errors else 0


if __name__ == "__main__":
    sys.exit(main())
