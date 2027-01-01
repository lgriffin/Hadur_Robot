#!/usr/bin/env bash
# BENCH-675: the three arms of pc-aps-check10 (same as check 9, own folder), from hadur-bench after master is built (mvn package).
#   c  = the live release asset v3.27.3, downloaded from the GitHub release and checked by its sha256
#        (the 3.27.3 jars in the bench and removal folders are the removal build, not the release);
#   aa = that same jar with its version renamed 3.27.3aa (tools/plain_name.py): the A/A copy;
#   m  = master as built now, renamed 3.27.3m so it does not share c's name. The commit it came from is
#        written to bisect/aps10/m-commit.txt and printed.
# Stops if the hash does not match, if c or aa lacks the reference package the release carries, or if m holds it.
set -euo pipefail
REL_V=3.27.3
REL_SHA=1a36c08e53d2943345821534d620dfd3c8823e255b0f1f7ad7a921bb5da15219
REL_URL="https://github.com/lgriffin/Hadur_Robot/releases/download/v${REL_V}/hadur117.Hadur_${REL_V}.jar"
D=bisect/aps10
[ $# -eq 0 ] || D=$1   # pc-losses-jan2 (BENCH-679) builds the same three arms in its own folder
V=$(sed -n 's:.*<robot.release>\(.*\)</robot.release>.*:\1:p' ../hadur-robot/pom.xml)
M_JAR=../hadur-robot/target/hadur117.Hadur_${V}.jar
mkdir -p "$D"
sha() { python3 -c "import hashlib,sys; print(hashlib.sha256(open(sys.argv[1],'rb').read()).hexdigest())" "$1"; }
C="$D/hadur117.Hadur_${REL_V}.jar"
if [ ! -f "$C" ] || [ "$(sha "$C")" != "$REL_SHA" ]; then
    rm -f "$C"
    curl -fsSL --retry 3 -o "$C.part" "$REL_URL"
    mv "$C.part" "$C"
fi
got=$(sha "$C")
[ "$got" = "$REL_SHA" ] || { echo "c: release jar sha256 $got, expected $REL_SHA" >&2; exit 1; }
echo "c  = $C (sha256 $got, the v${REL_V} release asset)"
python3 tools/plain_name.py "$C" "$D/hadur117.Hadur_${REL_V}aa.jar" "${REL_V}aa"
echo "aa = $D/hadur117.Hadur_${REL_V}aa.jar (the release jar renamed ${REL_V}aa)"
[ -f "$M_JAR" ] || { echo "m: $M_JAR missing, build master first" >&2; exit 1; }
python3 tools/plain_name.py "$M_JAR" "$D/hadur117.Hadur_${REL_V}m.jar" "${REL_V}m"
git rev-parse HEAD > "$D/m-commit.txt"
echo "m  = $D/hadur117.Hadur_${REL_V}m.jar (master at $(cat "$D/m-commit.txt"), renamed ${REL_V}m)"
python3 tools/jar_package_check.py "$C" hadur117/ref/ --has
python3 tools/jar_package_check.py "$D/hadur117.Hadur_${REL_V}aa.jar" hadur117/ref/ --has
python3 tools/jar_package_check.py "$D/hadur117.Hadur_${REL_V}m.jar" hadur117/ref/ --lacks
