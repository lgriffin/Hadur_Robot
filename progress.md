# Queue pc-lines-zj: progress

Updated 2026-12-26 14:11:09 PC time (14:11 UTC), runner pid 860.

- `prep` pending
- `livematch` pending
- `scan` pending
- `read` pending
- `pr` pending

### Queue log (last lines)

```
10:59:23 prep exit=0 in 212 s
10:59:23 start livematch
10:59:23 watching livematch: 3 stop rule(s)
10:59:27 livematch exit=2 in 4 s
10:59:27   livematch: mvn -q  compile exec:java -Dexec.args="--set panel-r31.txt --seeds 4 --rounds 35 --parallel 16 --out work/pc-lines-zj-livematch --report ../docs/bench/local/2026-12-26_pc-lines-zj-livematch.md --per-opponent ../docs/bench/local/2026-12-26_pc-lines-zj-livematch --cpu-constant live --seed-base 22900 -
10:59:27   livematch: memory: 16 battle JVMs with heap 2G need about 37568 MB but only 35298 MB is free and a run may plan to use 70% of it. Try --parallel 10, a smaller --child-heap, or --force-memory true to go anyway
10:59:27   livematch: refusing to start: 16 battle JVMs with heap 2G need about 37568 MB but only 35298 MB is free and a run may plan to use 70% of it. Try --parallel 10, a smaller --child-heap, or --force-memory true to go anyway
10:59:27   livematch: report: ../docs/bench/local/2026-12-26_pc-lines-zj-livematch.md
10:59:27   livematch: per-opponent reports: ../docs/bench/local/2026-12-26_pc-lines-zj-livematch
10:59:29 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2758
10:59:29 skip scan (after livematch, which has not finished exit=0)
10:59:29 skip read (after scan, which has not finished exit=0)
10:59:29 skip pr (after read, which has not finished exit=0)
10:59:29 ALLDONE
14:11:09 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
```
