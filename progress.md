# Queue pc-wall-group: progress

Updated 2027-01-01 19:18:11 PC time (19:18 UTC), runner pid 20104.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` halted, exit 75 in 37 min, HALTED by skips 60 over 16 arms wg: 66.7 a battle over the last 16 (first 16: 16.9)
- `read` pending
- `pr` pending

### Queue log (last lines)

```
07:23:24 prep exit=0 in 116 s
07:23:24 start livematch
07:23:24 watching livematch: 3 stop rule(s)
07:23:28 progress livematch: 0/248 (0%) battles, 0 failed
07:36:40 livematch exit=0 in 795 s
07:36:40 start scan
07:36:40 watching scan: 4 stop rule(s)
07:53:49 progress scan: 1337/3072 (44%) battles, 4680/h, ETA 22 min, 0 failed, skips 18.3/battle (last 100), aa +0.02, wg +0.77
08:14:04 STOP scan by rule skips 60 over 16 arms wg: 66.7 a battle over the last 16 (first 16: 16.9); 2871 battles fought and kept, 201 battles left unrun (about 3 min)
08:14:04 scan exit=75 in 2244 s (halted, skips 60 over 16 arms wg)
08:14:06 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/3521
08:14:06 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
19:18:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:18:11 skip prep (already exit=0)
19:18:11 skip livematch (already exit=0)
```
