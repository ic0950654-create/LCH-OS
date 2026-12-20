#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
SRC="$ROOT/boot-animation/boot-logo.svg"
OUT="$ROOT/out/bootanimation"
ZIP="$ROOT/out/LCH-bootanimation.zip"
rm -rf "$ROOT/out"
mkdir -p "$OUT/part0"
for i in $(seq 0 29); do
  if [ "$i" -lt 8 ]; then
    opacity="$(awk -v n="$i" 'BEGIN { printf "%.3f", (n+1)/8 }')"
  elif [ "$i" -gt 23 ]; then
    opacity="$(awk -v n="$i" 'BEGIN { printf "%.3f", (30-n)/7 }')"
  else
    opacity="1.000"
  fi
  convert -background none "$SRC" -resize 1280x800! -channel A -evaluate multiply "$opacity" +channel "$OUT/part0/frame$(printf '%03d' "$i").png"
done
printf '1280 800 30\np 1 0 part0\n' > "$OUT/desc.txt"
(cd "$OUT" && zip -q -r "$ZIP" desc.txt part0)
echo "Created $ZIP"
sha256sum "$ZIP"
