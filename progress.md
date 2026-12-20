# Queue pc-dg-cap2: progress

Updated 2026-12-20 19:49:24 PC time (19:49 UTC), runner pid 168420.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` halted, exit 75 in 16 min, HALTED by skips 60 over 16 arms c aa: 60.1 a battle over the last 16 (first 16: 36.8)
- `read` pending
- `pr` pending

### Queue log (last lines)

```
16:24:45 progress pushed to origin claude/pc-dg-cap2-progress (every 15 min)
16:26:36 prep exit=0 in 112 s
16:26:36 start livematch
16:26:36 watching livematch: 3 stop rule(s)
16:26:44 progress livematch: 0/248 (0%) battles, 0 failed
16:40:32 livematch exit=0 in 836 s
16:40:32 start scan
16:40:32 watching scan: 5 stop rule(s)
16:57:01 STOP scan by rule skips 60 over 16 arms c aa: 60.1 a battle over the last 16 (first 16: 36.8); 53 battles fought and kept, 19 battles left unrun (about 6 min)
16:57:02 scan exit=75 in 989 s (halted, skips 60 over 16 arms c aa)
16:57:06 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2276
16:57:06 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
19:49:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:49:24 skip prep (already exit=0)
19:49:24 skip livematch (already exit=0)
```
