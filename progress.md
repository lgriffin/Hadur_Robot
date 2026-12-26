# Queue pc-late-exit-bh: progress

Updated 2026-12-26 14:53:48 PC time (14:53 UTC), runner pid 24792.

- `prep` pending
- `livematch` pending
- `half` pending
- `quarter` pending
- `live` pending
- `read` pending
- `pr` pending

### Queue log (last lines)

```
11:01:34 watching livematch: 3 stop rule(s)
11:01:39 livematch exit=2 in 4 s
11:01:39   livematch: mvn -q  compile exec:java -Dexec.args="--set panel-r31.txt --seeds 4 --rounds 35 --parallel 16 --out work/pc-late-exit-bh-livematch --report ../docs/bench/local/2026-12-26_pc-late-exit-bh-livematch.md --per-opponent ../docs/bench/local/2026-12-26_pc-late-exit-bh-livematch --cpu-constant live --seed-
11:01:39   livematch: memory: 16 battle JVMs with heap 2G need about 37568 MB but only 35221 MB is free and a run may plan to use 70% of it. Try --parallel 10, a smaller --child-heap, or --force-memory true to go anyway
11:01:39   livematch: refusing to start: 16 battle JVMs with heap 2G need about 37568 MB but only 35221 MB is free and a run may plan to use 70% of it. Try --parallel 10, a smaller --child-heap, or --force-memory true to go anyway
11:01:39   livematch: report: ../docs/bench/local/2026-12-26_pc-late-exit-bh-livematch.md
11:01:39   livematch: per-opponent reports: ../docs/bench/local/2026-12-26_pc-late-exit-bh-livematch
11:01:40 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2760
11:01:40 skip half (after livematch, which has not finished exit=0)
11:01:40 skip quarter (after half, which has not finished exit=0)
11:01:40 skip live (after quarter, which has not finished exit=0)
11:01:40 skip read (after live, which has not finished exit=0)
11:01:40 skip pr (after read, which has not finished exit=0)
11:01:40 ALLDONE
14:53:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
```
