#!/usr/bin/env bash
# The javac lane: for hosts that cannot reach Maven Central. Compiles at the shipping level, proves the
# shipped modules touch nothing but java.base, runs the fingerprint gate and the dependency-free self-check.
# strictfp is kept on kernel classes for Java 11 clients; a JDK 17+ compiler warns that it is redundant, hence -strictfp.
set -euo pipefail
cd "$(dirname "$0")/.."
OUT=target/hadak-javac
rm -rf "$OUT" && mkdir -p "$OUT/core" "$OUT/bench"

javac --release 11 -XDstringConcat=inline -Xlint:all,-strictfp -Werror -d "$OUT/core" $(find hadak-core/src/main/java -name '*.java')
javac --release 17 -Xlint:all,-strictfp -Werror -cp "$OUT/core" -d "$OUT/bench" \
    $(find hadak-bench/src/main/java -name '*.java' -not -path '*/jmh/*' -not -path '*/baseline/*')

# PURE-1: no import but java.util.Arrays in what ships
if grep -rnE '^import ' hadak-core/src/main/java \
    | grep -vE 'import (static )?(hadak\.[A-Za-z0-9_.]+|java\.util\.Arrays);'; then
    echo "PURE-1 broken: import outside hadak and java.util.Arrays" >&2; exit 1
fi
# PURE-2: no clock, randomness, threads, reflection or I/O in what ships
if grep -rnE 'System\.(nanoTime|currentTimeMillis)|Math\.random|java\.util\.Random|java\.lang\.reflect|java\.io\.|java\.nio\.|Thread' \
    hadak-core/src/main/java; then
    echo "PURE-2 broken: clock, randomness, thread, reflection or I/O in a shipped module" >&2; exit 1
fi
# and the compiler's own view, when anything was compiled
for m in core; do
    if find "$OUT/$m" -name '*.class' | grep -q .; then
        deps=$(jdeps --ignore-missing-deps --print-module-deps "$OUT/$m")
        [ "$deps" = "java.base" ] || { echo "PURE-1 broken: hadak-$m depends on $deps" >&2; exit 1; }
    fi
done

# OWN-3: the measure must still catch a planted copy, and nothing that ships may repeat the sealed corpus
python3 tools/hadak-fingerprint.py --self-test > /dev/null
if [ -d target/hadak-sealed ]; then
    python3 tools/hadak-fingerprint.py --ours hadak-core/src/main/java \
        --corpus target/hadak-sealed --allow tools/hadak-fingerprint-allow.txt
fi

java -cp "$OUT/core:$OUT/bench" hadak.bench.SelfCheck "$@"
