# Growth run: reference tree against Hadak as the store grows

`Growth.java` fills the reference tree and two Hadak configurations with the same samples in the same order, and at each size
times a search and the adds and checks that the answers match. The results are recorded in `site/hadak/recorded.json` and
played back on the Hadak page.

The reference tree is not on master any more (removed in PR 3571), so run it from the commit before:

```sh
git worktree add /tmp/pre 34d1ba54^
cd /tmp/pre
javac -d /tmp/out -sourcepath hadur-core/src/main/java:hadak-core/src/main/java:hadak-bench/src/main/java \
  hadak-bench/src/main/java/hadak/bench/baseline/KdTreeBackend.java \
  hadak-bench/src/main/java/hadak/bench/HadakBackend.java \
  <path to>/docs/hadak/growth-run/Growth.java
java [-XX:MaxVectorSize=16] -cp /tmp/out hadak.bench.Growth 11 100 100000 fwd   # axes, k, largest size, fill order (fwd or rev)
```

Run it on an idle machine and state the CPU and the vector setting with the result: they change it.

The recorded results are five runs per setting, each in a fresh JVM on an idle box, alternating `fwd` and `rev`.
