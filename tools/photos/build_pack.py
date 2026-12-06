"""Build the Part 1 photo pack (weakness #2).

photos.json lists {"group", "file", "source", "author", "license"}; "file" is a path under
originals/. Each photo is resized to at most 1280 px, saved as images/<group>.jpg (the name the
group's img= header points to) and zipped with an empty manifest and CREDITS.txt.
Import build/toeic-photos.zip in the app: Cài đặt → Nhập gói nội dung.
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


def main() -> int:
    cfg = json.loads((HERE / "photos.json").read_text(encoding="utf-8"))
    out = HERE / "build"
    out.mkdir(exist_ok=True)
    credits = ["Part 1 photos — free licenses (Pexels License / Unsplash License / CC0)", ""]
    target = out / "toeic-photos.zip"
    errors = 0
    with zipfile.ZipFile(target, "w", zipfile.ZIP_STORED) as z:
        z.writestr("manifest.json", json.dumps(EMPTY_MANIFEST))
        for p in cfg["photos"]:
            if p["license"].lower() not in ALLOWED:
                print(f"skip {p['group']}: license {p['license']} not allowed"); errors += 1; continue
            src = HERE / "originals" / p["file"]
            if not src.exists():
                print(f"missing {src}"); errors += 1; continue
            img = ImageOps.exif_transpose(Image.open(src)).convert("RGB")
            img.thumbnail((1280, 1280))
            buf = io.BytesIO()
            img.save(buf, "JPEG", quality=80, optimize=True)
            z.writestr(f"images/{p['group']}.jpg", buf.getvalue())
            credits.append(f"{p['group']}: {p['author']} — {p['source']} ({p['license']})")
        z.writestr("CREDITS.txt", "\n".join(credits) + "\n")
    print(f"{target}: {len(cfg['photos']) - errors} photos, {target.stat().st_size / 1e6:.1f} MB")
    return 1 if errors else 0


if __name__ == "__main__":
    sys.exit(main())
