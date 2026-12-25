# Queue pc-nv-pair: progress

Updated 2026-12-25 20:19:59 PC time (20:19 UTC), runner pid 164276.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 2 in 0 min
- `scan` skipped
- `read` skipped
- `pr` skipped

### Queue log (last lines)

```
14:48:02 start livematch
14:48:02 watching livematch: 3 stop rule(s)
14:48:06 livematch exit=2 in 4 s
14:48:06   livematch: mvn -q  compile exec:java -Dexec.args="--set panel-r31.txt --seeds 4 --rounds 35 --parallel 16 --out work/pc-nv-pair-livematch --report ../docs/bench/local/2026-12-25_pc-nv-pair-livematch.md --per-opponent ../docs/bench/local/2026-12-25_pc-nv-pair-livematch --cpu-constant live --seed-base 23950 --ch
14:48:06   livematch: memory: 16 battle JVMs with heap 2G need about 37568 MB but only 53399 MB is free and a run may plan to use 70% of it. Try --parallel 15, a smaller --child-heap, or --force-memory true to go anyway
14:48:06   livematch: refusing to start: 16 battle JVMs with heap 2G need about 37568 MB but only 53399 MB is free and a run may plan to use 70% of it. Try --parallel 15, a smaller --child-heap, or --force-memory true to go anyway
14:48:06   livematch: report: ../docs/bench/local/2026-12-25_pc-nv-pair-livematch.md
14:48:06   livematch: per-opponent reports: ../docs/bench/local/2026-12-25_pc-nv-pair-livematch
14:48:08 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2686
14:48:08 skip scan (after livematch, which has not finished exit=0)
14:48:08 skip read (after scan, which has not finished exit=0)
14:48:08 skip pr (after read, which has not finished exit=0)
14:48:08 ALLDONE
20:19:59 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:19:59 skip prep (already exit=0)
```
