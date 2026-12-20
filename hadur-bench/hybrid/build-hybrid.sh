#!/usr/bin/env bash
# Build the bench-only hybrid reference robots (README.md): Hadur's code from this checkout plus
# BeepBoop 2.0's source, taken from its rumble jar at build time (nothing of BeepBoop's is
# committed here).
#
#   hadur-bench/hybrid/build-hybrid.sh [--out DIR] [--beep-jar FILE]
#
# Writes DIR/hybrid.BeepMoveHadurGun_1.0.jar and DIR/hybrid.HadurMoveBeepGun_1.0.jar
# (default DIR: hadur-bench/bisect). These jars are measuring sticks: never release, upload
# or enter them in a rumble.
set -euo pipefail

HERE=$(cd "$(dirname "$0")" && pwd)
ROOT=$(cd "$HERE/../.." && pwd)
OUT="$ROOT/hadur-bench/bisect"
BEEP_JAR="$ROOT/hadur-bench/opponents/kc.mega.BeepBoop_2.0.jar"
VERSION=1.0

while [ $# -gt 0 ]; do
    case "$1" in
        --out) OUT="$2"; shift 2 ;;
        --beep-jar) BEEP_JAR="$2"; shift 2 ;;
        -h|--help) sed -n '2,10p' "$0" | sed 's/^# \{0,1\}//'; exit 0 ;;
        *) echo "unknown option: $1" >&2; exit 2 ;;
    esac
done

if [ ! -f "$BEEP_JAR" ]; then
    mkdir -p "$(dirname "$BEEP_JAR")"
    curl -fsSL -o "$BEEP_JAR" \
        https://robocode-archive.strangeautomata.com/robots/kc.mega.BeepBoop_2.0.jar
fi

API=$(find "$HOME/.m2/repository/net/sf/robocode/robocode.api" -name "robocode.api-${ROBOCODE_API_VERSION:-1.13.0}.jar" | head -1)
[ -n "$API" ] || { echo "robocode.api ${ROBOCODE_API_VERSION:-1.13.0} not in ~/.m2: run mvn package once" >&2; exit 1; }

# Native tools (javac, jar, python) on Windows want Windows paths and ';' in a classpath, while the
# shell's paths look like /tmp/... or /d/...; cygpath (Git Bash) converts, and is absent elsewhere.
wp() { cygpath -m "$1" 2>/dev/null || printf '%s' "$1"; }
case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) PS=";" ;; *) PS=":" ;; esac

WORK=$(mktemp -d)
trap 'rm -rf "$WORK"' EXIT
mkdir -p "$WORK/src" "$WORK/beep" "$WORK/classes"

# Hadur: core and robot shell, copied, with the bench-only seam patched in.
cp -r "$ROOT/hadur-core/src/main/java/." "$WORK/src/"
cp -r "$ROOT/hadur-robot/src/main/java/." "$WORK/src/"
rm -f "$WORK/src/hadur117/HadurRecorder.java"
cp "$HERE/patch/HybridHooks.java" "$WORK/src/hadur117/core/"
(cd "$WORK" && python3 "$(wp "$HERE")/patch/patch-core.py" src/hadur117/core/duel/DuelController.java)

# BeepBoop: its own source files, from its jar, unchanged; Rednaxela's KdTree (ags.utils), which
# BeepBoop ships compiled only, goes in as BeepBoop's class files.
# Python's zipfile does the unpacking: the unzip of the PC's shell rejected the '*.java' filter.
(cd "$WORK" && python3 - "$(wp "$BEEP_JAR")" <<'PY'
import sys, zipfile
z = zipfile.ZipFile(sys.argv[1])
for n in z.namelist():
    if n.endswith("/"):
        continue
    if n.endswith(".java"):
        z.extract(n, "beep")
    elif n.startswith("ags/"):
        z.extract(n, "classes")
PY
)
cp -r "$WORK/beep/." "$WORK/src/"
# One call in BeepBoop's Aimer goes through a bench hook, so Hadur's power policy can replace BeepBoop's
# selected power in the pairing arms. The hook returns BeepBoop's own value unless an arm turns it on.
(cd "$WORK" && python3 - <<'PY'
p = "src/kc/mega/aim/Aimer.java"
s = open(p, encoding="utf-8").read()
old = "BulletPowerSelector.bestBulletPower(gs, strategy));"
if s.count(old) != 1:
    raise SystemExit("Aimer patch: expected 1 match, found %d" % s.count(old))
open(p, "w", encoding="utf-8").write(s.replace(old, "hybrid.PowerHook.power(BulletPowerSelector.bestBulletPower(gs, strategy)));"))
PY
)

cp -r "$HERE/src/." "$WORK/src/"

# Relative paths from $WORK, so no path crosses between the shell and the native javac.
(cd "$WORK" && find src -name '*.java' > sources.txt)
JAVAC_OK=0
(cd "$WORK" && javac -nowarn --release 11 -encoding UTF-8 -cp "$(wp "$API")${PS}classes" -d classes @sources.txt > javac.log 2>&1) || JAVAC_OK=$?
grep -v '^Note:' "$WORK/javac.log" || true
[ "$JAVAC_OK" -eq 0 ] || { echo "javac failed" >&2; exit 1; }
[ -f "$WORK/classes/hybrid/BeepMoveHadurGun.class" ] || { echo "compile failed" >&2; exit 1; }

mkdir -p "$OUT"
for NAME in BeepMoveNoAimWavesHadurGun BeepMoveHadurGun HadurMoveBeepGun HadurMoveBeepGunW HadurMoveBeepGunV BeepMoveBeepPowerHadurAim HadurMoveBeepAimHadurPower BeepMoveAimHadurPower HadurMoveBeepPowerHadurAim HadurPlain; do
    case "$NAME" in
        BeepMoveNoAimWavesHadurGun) DESC="Bench-only cost probe: BeepMoveHadurGun without BeepBoop aim waves. Not for the rumble." ;;
        BeepMoveHadurGun) DESC="Bench-only reference: BeepBoop 2.0 movement with Hadur's gun. Not for the rumble." ;;
        HadurMoveBeepGun) DESC="Bench-only reference: Hadur's movement with BeepBoop 2.0's gun. Not for the rumble." ;;
        HadurMoveBeepGunW) DESC="Bench-only reference: Hadur's movement with BeepBoop 2.0's gun, BeepBoop's wave bookkeeping running. Not for the rumble." ;;
        HadurMoveBeepGunV) DESC="Bench-only reference: Hadur's movement with BeepBoop 2.0's gun and enemy-wave bookkeeping, no surf. Not for the rumble." ;;
        BeepMoveBeepPowerHadurAim) DESC="Bench-only pairing arm: BeepBoop 2.0 movement and bullet power with Hadur's aim. Not for the rumble." ;;
        HadurMoveBeepAimHadurPower) DESC="Bench-only pairing arm: Hadur's movement and bullet power with BeepBoop 2.0's aim. Not for the rumble." ;;
        BeepMoveAimHadurPower) DESC="Bench-only pairing arm: BeepBoop 2.0 movement and aim with Hadur's bullet power. Not for the rumble." ;;
        HadurMoveBeepPowerHadurAim) DESC="Bench-only pairing arm: Hadur's movement and aim with BeepBoop 2.0's bullet power. Not for the rumble." ;;
        HadurPlain) DESC="Bench-only control: Hadur built the hybrids' way, no BeepBoop code. Not for the rumble." ;;
    esac
    STAGE="$WORK/jar-$NAME"
    cp -r "$WORK/classes" "$STAGE"
    cat > "$STAGE/hybrid/$NAME.properties" <<EOF
#Robocode Robot Properties
robot.description=$DESC Movement and gun code credits: hadur-bench/hybrid/README.md (BeepBoop by Kevin Clark).
robot.author.name=lgriffin
robot.classname=hybrid.$NAME
robot.version=$VERSION
robot.webpage=https://github.com/lgriffin/Hadur_Robot
robocode.version=1.9.3.0
EOF
    cp "$HERE/README.md" "$STAGE/hybrid/README.md"
    JAR="$OUT/hybrid.${NAME}_${VERSION}.jar"
    rm -f "$JAR"
    (cd "$STAGE" && jar cf "$(wp "$JAR")" .)
    echo "built $JAR"
done
