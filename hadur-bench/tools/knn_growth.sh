#!/usr/bin/env bash
# BENCH-692: times the reference kd-tree and Hadak as the store grows, on this machine, one process at a time.
# Run from hadur-bench:  bash tools/knn_growth.sh WORKDIR OUTDIR [RUNS]
# The tree is gone from master (PR 3571), so its source and Hadak's, as they were just before that PR, are taken out of
# history (git archive, nothing checked out) and compiled with the driver docs/hadak/growth-run/Growth.java from master.
# Each setting runs RUNS times in fresh JVMs, alternating the fill and timing order (fwd, rev), into OUTDIR/*.tsv.
# Windows (Git Bash, as the queue runner uses): the classpath separator is ";", the java output's CRLF is read by Python's text mode,
# the locale is pinned so printf writes decimal points, and any failure (compile, a run over 25 minutes, a missing commit) exits non-zero
# so the step fails cleanly and the runner goes on to the next card.
# KNN_GROWTH_QUICK=1 shortens the sizes for a dry run; its output is never a result.
set -euo pipefail
work="$1"; out="$2"; runs="${3:-7}"
pre=34d1ba54
git cat-file -e "$pre^{commit}" || { echo "knn_growth: commit $pre not in this clone (shallow?)" >&2; exit 2; }
command -v javac >/dev/null && command -v java >/dev/null || { echo "knn_growth: no JDK on the path" >&2; exit 2; }
rm -rf "$work/src" "$work/cls"; mkdir -p "$work/src" "$work/cls" "$out"
git -C "$(git rev-parse --show-toplevel)" archive "$pre^" hadur-core/src/main/java hadak-core/src/main/java hadak-bench/src/main/java | tar -x -C "$work/src"
sep=":"; case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) sep=";";; esac
sp="$work/src/hadur-core/src/main/java$sep$work/src/hadak-core/src/main/java$sep$work/src/hadak-bench/src/main/java"
javac -nowarn -d "$work/cls" -sourcepath "$sp" \
  "$work/src/hadak-bench/src/main/java/hadak/bench/baseline/KdTreeBackend.java" \
  "$work/src/hadak-bench/src/main/java/hadak/bench/HadakBackend.java" \
  ../docs/hadak/growth-run/Growth.java

defvec=$(java -XX:+PrintFlagsFinal -version 2>/dev/null | awk '$2=="MaxVectorSize"{print $4}')
cpu=""
if command -v powershell.exe >/dev/null 2>&1; then
  cpu=$(powershell.exe -NoProfile -Command "(Get-CimInstance Win32_Processor | Select-Object -First 1).Name" 2>/dev/null | tr -d '\r' || true)
fi
[ -n "$cpu" ] || cpu=$(awk -F': ' '/model name/{print $2; exit}' /proc/cpuinfo 2>/dev/null || true)
{
  echo "cpu=$cpu"
  echo "logical_processors=$( (nproc 2>/dev/null || echo "${NUMBER_OF_PROCESSORS:-?}") )"
  echo "os=$(uname -sr)"
  echo "java=$(java -version 2>&1 | tr -d '\r' | grep -i 'version' | head -1)"
  echo "default_max_vector_size_bytes=$defvec"
  echo "commit=$(git rev-parse --short HEAD)"
  echo "source_commit=$pre^"
  echo "runs=$runs"
  echo "started=$(date -u +%FT%TZ)"
} > "$out/host.txt"

vecs="$defvec"; [ "$defvec" = "16" ] || vecs="$defvec 16"
if [ "${KNN_GROWTH_QUICK:-}" = 1 ]; then gun="11 100 4000"; surf="9 35 2000"; else gun="11 100 100000"; surf="9 35 16000"; fi
for i in $(seq 1 "$runs"); do
  if [ $((i % 2)) = 1 ]; then order=fwd; else order=rev; fi
  for cfg in "$gun" "$surf"; do
    for vec in $vecs; do
      f="$out/${cfg// /_}-v$vec-r$i-$order.tsv"
      timeout 1500 java -Duser.language=en -Duser.country=US -XX:MaxVectorSize="$vec" -cp "$work/cls" hadak.bench.Growth $cfg "$order" > "$f"
      echo "knn_growth: run $i/$runs ${cfg// /_} vec $vec $order done"
    done
  done
done
