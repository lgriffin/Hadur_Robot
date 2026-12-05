#!/usr/bin/env bash
# Drive hadur117.Manual by hand against one opponent and record the battle (docs/manual-play.md).
#   manual/play.sh --opponent abc.Shadow_3.83c [--rounds 10] [--tps 20] [--jars DIR] [--out DIR]
# Build first, from the repo root:  mvn -pl manual -am package -DskipTests
set -euo pipefail
cd "$(dirname "$0")/.."
exec java \
  --add-opens=java.base/sun.net.www.protocol.jar=ALL-UNNAMED \
  --add-opens=java.base/java.lang=ALL-UNNAMED \
  --add-opens=java.base/java.util=ALL-UNNAMED \
  --add-opens=java.base/java.net=ALL-UNNAMED \
  --add-opens=java.desktop/sun.awt=ALL-UNNAMED \
  -Djava.security.manager=allow \
  -cp "$(cat manual/target/classpath.txt):manual/target/classes" \
  hadur117.manual.ManualPlay "$@"
