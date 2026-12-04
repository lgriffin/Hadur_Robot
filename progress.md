# Queue pc-lgdodge: progress

Updated 2026-12-04 18:25:43 PC time (18:25 UTC), runner pid 20564.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `study` halted, exit 75 in 10 min, HALTED by skips 60 over 24: 155.7 a battle over the last 24 (first 24: 9.5)
- `read` pending
- `pr` pending

### Queue log (last lines)

```
16:47:17 progress pushed to origin claude/pc-lgdodge-progress (every 15 min)
16:47:29 prep exit=0 in 15 s
16:47:29 start livematch
16:47:29 watching livematch: 3 stop rule(s)
16:48:14 progress livematch: 21/124 (17%) battles, 1671/h, ETA 4 min, 0 failed, skips 5.4/battle (last 100), bb +0.23
16:55:31 livematch exit=0 in 481 s
16:55:31 start study
16:55:31 watching study: 4 stop rule(s)
17:05:25 STOP study by rule skips 60 over 24: 155.7 a battle over the last 24 (first 24: 9.5); 637 battles fought and kept, 11 battles left unrun (about 0 min)
17:05:26 study exit=75 in 594 s (halted, skips 60 over 24)
17:05:31 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1215
17:05:31 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
18:25:43 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:25:43 skip prep (already exit=0)
18:25:43 skip livematch (already exit=0)
```
