"""Assemble the GitHub Pages site: docs/ (landing page) at the root, web/ (the PWA) at /app/
with the bundled content and Part 1 photos copied from the Android assets.

  python tools/web/build_site.py [out_dir]     # default: build/site
"""
import json
import shutil
import sys
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
out = Path(sys.argv[1]) if len(sys.argv) > 1 else ROOT / "build" / "site"
if out.exists():
    shutil.rmtree(out)
shutil.copytree(ROOT / "docs", out)
app = out / "app"
shutil.copytree(ROOT / "web", app)
shutil.copytree(ROOT / "app/src/main/assets/content", app / "content")
shutil.copytree(ROOT / "app/src/main/assets/images", app / "images")  # Part 1 photos (cached when first shown)
version = json.loads((app / "content/manifest.json").read_text(encoding="utf-8"))["version"]
sw = app / "sw.js"
sw.write_text(sw.read_text(encoding="utf-8").replace("__VERSION__", f"{version}-{int(time.time())}"), encoding="utf-8")
(out / ".nojekyll").write_text("")
print(f"site -> {out} (content v{version})")
