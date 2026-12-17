# Queue pc-transplant-2: progress

Updated 2026-12-17 23:35:52 PC time (23:35 UTC), runner pid 173856.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` done, exit 0 in 16 min
- `scan` halted, exit 75 in 8.7 h, HALTED by stall 30m: last battle 31 min ago
- `read` pending
- `pr` pending

### Queue log (last lines)

```
18:29:22 progress scan: 10057/14016 (72%) battles, 1818/h, ETA 2.2 h, 3 failed, skips 20.9/battle (last 100), aa -0.12, bm +0.33, bb +2.83
18:59:41 progress scan: 10869/14016 (78%) battles, 1610/h, ETA 2.0 h, 3 failed, skips 27.5/battle (last 100), aa -0.15, bm +0.35, bb +2.83
19:30:05 progress scan: 11780/14016 (84%) battles, 1804/h, ETA 1.2 h, 5 failed, skips 14.8/battle (last 100), aa -0.08, bm +0.37, bb +2.83
20:00:23 progress scan: 12749/14016 (91%) battles, 1916/h, ETA 40 min, 6 failed, skips 0.8/battle (last 100), aa -0.06, bm +0.35, bb +2.81
20:30:34 progress scan: 13416/14016 (96%) battles, 1324/h, ETA 27 min, 6 failed, skips 22.0/battle (last 100), aa -0.09, bm +0.36, bb +2.83
21:00:45 progress scan: 14012/14016 (100%) battles, 1184/h, ETA 0 min, 8 failed, skips 15.2/battle (last 100), aa -0.11, bm +0.35, bb +2.81
21:30:55 progress scan: 14013/14016 (100%) battles, 2/h, ETA 1.5 h, 9 failed, skips 15.2/battle (last 100), aa -0.11, bm +0.35, bb +2.81
21:34:57 STOP scan by rule stall 30m: last battle 31 min ago; 14013 battles fought and kept, 3 battles left unrun (about 0 min)
21:34:59 scan exit=75 in 31160 s (halted, stall 30m)
21:35:01 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2048
21:35:01 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
23:35:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:35:52 skip prep (already exit=0)
23:35:52 skip livematch (already exit=0)
23:35:52 skip pilot (already exit=0)
```
