#!/usr/bin/env bash
# Gathers the sealed corpus for the fingerprint gate into target/hadak-sealed. Nobody reads these files:
# they are copied or fetched as bytes and only tools/hadak-fingerprint.py opens them.
set -euo pipefail
cd "$(dirname "$0")/.."
D=target/hadak-sealed
mkdir -p "$D"
# The altered public tree this engine replaced, from the last commit that carried it. A shallow clone may lack it.
git show e8c52a89eab:hadur-core/src/main/java/hadur117/core/knn/KdTree.java > "$D/HadurKdTree.java" 2>/dev/null \
    || { rm -f "$D/HadurKdTree.java"; echo "not in this clone: HadurKdTree.java"; }
# Published trees, fetched when the network allows. A failed fetch is reported and is not fatal.
fetch() { curl -fsS -m 30 -o "$D/$1" "$2" 2>/dev/null && echo "fetched $1" || echo "not fetched: $1"; }
fetch RoboWikiKdTree.html "https://robowiki.net/wiki/Rednaxela%27s_kD-Tree"
echo "sealed corpus in $D: $(ls "$D" | wc -l) files"
