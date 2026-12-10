#!/bin/sh
# Download the opponent jars the bench set files name into opponents/ (issue #102).
#
#   ./fetch-opponents.sh                      all set files (*.txt) in this directory
#   ./fetch-opponents.sh --set top19.txt      one set file
#   ./fetch-opponents.sh --dir /tmp/opp       download somewhere else than opponents/
#
# A set line is `name | role | jar`; the jar is the third column, `-` for a sample bot the
# engine ships. Suite files (`label | options`) and session files have no third column
# ending in .jar, so they contribute nothing. Jars already present are left alone.
# Exit status is 1 if any download failed.
set -u

BASE_URL="${HADUR_OPPONENT_URL:-https://robocode-archive.strangeautomata.com/robots}"
HERE=$(cd "$(dirname "$0")" && pwd)
DIR="$HERE/opponents"
SET=""

while [ $# -gt 0 ]; do
    case "$1" in
        --set) SET="${2:?--set needs a file}"; shift 2 ;;
        --dir) DIR="${2:?--dir needs a directory}"; shift 2 ;;
        -h|--help) sed -n '2,10p' "$0" | sed 's/^# \{0,1\}//'; exit 0 ;;
        *) echo "unknown option: $1" >&2; exit 2 ;;
    esac
done

if [ -n "$SET" ]; then
    [ -f "$SET" ] || [ ! -f "$HERE/$SET" ] || SET="$HERE/$SET"
    [ -f "$SET" ] || { echo "no such set file: $SET" >&2; exit 2; }
    set -- "$SET"
else
    set -- "$HERE"/*.txt
fi

mkdir -p "$DIR" || exit 1
# Read every set file, quoted so a path with spaces stays whole; a file that cannot be
# read stops the script rather than yielding an empty list.
for f in "$@"; do
    [ -r "$f" ] || { echo "cannot read set file: $f" >&2; exit 1; }
done
JARS=$(for f in "$@"; do cat "$f"; echo; done | tr -d '\r' | awk -F'|' '
    /^[ \t]*#/ { next }
    NF >= 3 { j = $3; gsub(/^[ \t]+|[ \t]+$/, "", j); if (j ~ /\.jar$/) print j }' | sort -u)

# BENCH-367: a jar is a zip, whose first two bytes are PK; a page a mirror served in its place (a "reload in
# 5 seconds" check page, a 404 body) is not kept, and one left in the directory by an earlier run is fetched again.
is_zip() { [ "$(head -c 2 "$1" 2>/dev/null)" = "PK" ]; }

downloaded=0; present=0; failed=0
for jar in $JARS; do
    if [ -s "$DIR/$jar" ]; then
        if is_zip "$DIR/$jar"; then
            present=$((present + 1))
            continue
        fi
        echo "replacing  $jar (not a jar)" >&2
        rm -f "$DIR/$jar"
    fi
    # BENCH-267: a jar the archive lacks takes its URL from opponent-urls.txt (the participants list's).
    URL=$(awk -v j="$jar" '$1 == j { print $2; exit }' "$HERE/opponent-urls.txt" 2>/dev/null)
    [ -n "$URL" ] || URL="$BASE_URL/$jar"
    if curl -fsSL --retry 2 -o "$DIR/$jar.part" "$URL" && is_zip "$DIR/$jar.part"; then
        if mv "$DIR/$jar.part" "$DIR/$jar"; then
            downloaded=$((downloaded + 1))
            echo "downloaded $jar"
        else
            rm -f "$DIR/$jar.part"
            failed=$((failed + 1))
            echo "FAILED     $jar (could not rename the download)" >&2
        fi
    else
        rm -f "$DIR/$jar.part"
        failed=$((failed + 1))
        echo "FAILED     $jar (no jar from the mirror)" >&2
    fi
done

echo "opponents: $downloaded downloaded, $present present, $failed failed (dir: $DIR)"
[ "$failed" -eq 0 ]
