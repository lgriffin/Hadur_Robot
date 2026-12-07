# Queue pc-transplant: progress

Updated 2026-12-07 07:39:45 PC time (07:39 UTC), runner pid 47456.

- `prep` pending
- `livematch` pending
- `pilot` pending
- `scan` pending
- `read` pending
- `pr` pending

### Queue log (last lines)

```
23:04:01 progress pushed to origin claude/pc-transplant-progress (every 15 min)
23:05:01 prep exit=0 in 62 s
23:05:01 start livematch
23:05:01 watching livematch: 3 stop rule(s)
23:05:59 progress livematch: 31/124 (25%) battles, 1911/h, ETA 3 min, 0 failed, skips 5.3/battle (last 100), bb +0.16
23:12:55 livematch exit=0 in 474 s
23:12:55 start pilot
23:12:55 watching pilot: 3 stop rule(s)
23:36:15 progress pilot: 433/480 (90%) battles, 1114/h, ETA 3 min, 0 failed, skips 15.0/battle (last 100), aa +0.25, hp -0.50, bm -22.74, mb -9.06, bb +7.45
00:06:27 progress pilot: 474/480 (99%) battles, 76/h, ETA 5 min, 0 failed, skips 13.1/battle (last 100), aa +0.29, hp -0.56, bm -23.55, mb -9.75, bb +7.59
00:23:33 STOP pilot by rule stall 30m: last battle 30 min ago; 474 battles fought and kept, 6 battles left unrun (about 1 min)
00:23:34 pilot exit=75 in 4238 s (halted, stall 30m)
00:23:36 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1254
00:23:36 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
07:39:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
```
