"""Find and pick CC0 photos on Wikimedia Commons (weakness #2).

  python commons.py search queries.tsv      # lines "group<TAB>query"; contact sheets in cand/
  python commons.py pick group index        # downloads the chosen photo, adds it to photos.json

Only files carrying the CC0 statement (P275=Q6938433) are searched, so every hit is free to use.
"""
from __future__ import annotations

import io
import json
import re
import sys
import time
import urllib.parse
import urllib.request
from pathlib import Path

from PIL import Image, ImageDraw

HERE = Path(__file__).resolve().parent
API = "https://commons.wikimedia.org/w/api.php"
UA = "toeic-photo-tool/1.0 (personal study app)"
CAND = HERE / "cand"


def get(url: str) -> bytes:
    for attempt in range(4):
        try:
            req = urllib.request.Request(url, headers={"User-Agent": UA})
            with urllib.request.urlopen(req, timeout=60) as r:
                return r.read()
        except Exception as e:  # noqa: BLE001 — retry transient errors / 429
            if attempt == 3:
                raise
            time.sleep(3 * (attempt + 1))
    raise RuntimeError(url)


def search(query: str, n: int) -> list[dict]:
    params = {
        "action": "query", "format": "json", "generator": "search", "gsrnamespace": "6",
        "gsrsearch": f"{query} filetype:bitmap haswbstatement:P275=Q6938433", "gsrlimit": str(n),
        "prop": "imageinfo", "iiprop": "url|size|extmetadata", "iiurlwidth": "1280",
        "iiextmetadatafilter": "Artist|LicenseShortName",
    }
    for attempt in range(5):
        d = json.loads(get(API + "?" + urllib.parse.urlencode(params)))
        if "error" not in d:
            break
        time.sleep(30 * (attempt + 1))  # rate-limited: the API answers with an error object
    pages = sorted(d.get("query", {}).get("pages", {}).values(), key=lambda p: p.get("index", 0))
    out = []
    for p in pages:
        ii = p["imageinfo"][0]
        if ii["width"] < 800 or ii["width"] < ii["height"]:
            continue  # Part 1 photos are landscape
        artist = re.sub(r"<[^>]+>", "", ii.get("extmetadata", {}).get("Artist", {}).get("value", "")).strip()
        out.append({"title": p["title"], "thumb": ii["thumburl"], "page": ii["descriptionurl"],
                    "author": artist or "unknown"})
    return out


def cmd_search(tsv: str) -> None:
    CAND.mkdir(exist_ok=True)
    for line in Path(tsv).read_text(encoding="utf-8").splitlines():
        if not line.strip() or line.startswith("#"):
            continue
        group, query = line.split("\t", 1)
        hits = search(query, 30)[:6]; time.sleep(6)
        (CAND / f"{group}.json").write_text(json.dumps(hits, indent=1), encoding="utf-8")
        tiles = []
        for h in hits:
            small = h["thumb"].replace("/1280px-", "/330px-")
            try:
                im = Image.open(io.BytesIO(get(small))).convert("RGB")
            except Exception:  # noqa: BLE001
                im = Image.new("RGB", (400, 300), "gray")
            im.thumbnail((400, 300)); time.sleep(1)
            tiles.append(im)
        sheet = Image.new("RGB", (1200, 600 if len(tiles) > 3 else 300), "white")
        for i, im in enumerate(tiles):
            x, y = (i % 3) * 400, (i // 3) * 300
            sheet.paste(im, (x, y))
            ImageDraw.Draw(sheet).rectangle((x, y, x + 28, y + 28), fill="yellow")
            ImageDraw.Draw(sheet).text((x + 9, y + 8), str(i), fill="black")
        sheet.save(CAND / f"{group}.png")
        print(group, len(hits), query)


def cmd_pick(group: str, index: int) -> None:
    hit = json.loads((CAND / f"{group}.json").read_text(encoding="utf-8"))[index]
    (HERE / "originals").mkdir(exist_ok=True)
    (HERE / "originals" / f"{group}.jpg").write_bytes(get(hit["thumb"]))
    cfg_path = HERE / "photos.json"
    cfg = json.loads(cfg_path.read_text(encoding="utf-8"))
    cfg["photos"] = [p for p in cfg["photos"] if p["group"] != group]
    cfg["photos"].append({"group": group, "file": f"{group}.jpg", "source": hit["page"],
                          "author": hit["author"], "license": "cc0"})
    cfg["photos"].sort(key=lambda p: p["group"])
    cfg_path.write_text(json.dumps(cfg, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(group, hit["title"]); time.sleep(2)


if __name__ == "__main__":
    if sys.argv[1] == "search":
        cmd_search(sys.argv[2])
    else:
        for i in range(2, len(sys.argv), 2):
            cmd_pick(sys.argv[i], int(sys.argv[i + 1]))
