#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
SRC="$ROOT/boot-animation/boot-logo.svg"
OUT="$ROOT/out/bootanimation"
ZIP="$ROOT/out/LCH-bootanimation.zip"
BASE="$ROOT/out/boot-logo-base.png"
rm -rf "$ROOT/out"
mkdir -p "$OUT/part0"

# Render SVG with librsvg first; ImageMagick then only adjusts PNG transparency.
rsvg-convert --width 1280 --height 800 "$SRC" --output "$BASE"

for i in $(seq 0 29); do
  if [ "$i" -lt 8 ]; then
    opacity="$(awk -v n="$i" 'BEGIN { printf "%.3f", (n+1)/8 }')"
  elif [ "$i" -gt 23 ]; then
    opacity="$(awk -v n="$i" 'BEGIN { printf "%.3f", (30-n)/7 }')"
  else
    opacity="1.000"
  fi
  convert "$BASE" -channel A -evaluate multiply "$opacity" +channel "$OUT/part0/frame$(printf '%03d' "$i").png"
done

printf '1280 800 30\np 1 0 part0\n' > "$OUT/desc.txt"
(cd "$OUT" && zip -q -r "$ZIP" desc.txt part0)
unzip -t "$ZIP"
frames="$(find "$OUT/part0" -maxdepth 1 -type f -name 'frame*.png' | wc -l)"
[ "$frames" -eq 30 ]
identify "$OUT/part0/frame000.png"
echo "Validated: $frames frames, 1280x800, 30 FPS"
echo "Created $ZIP"
sha256sum "$ZIP"
