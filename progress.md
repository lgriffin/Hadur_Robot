# Queue pc-transplant: progress

Updated 2026-12-07 19:11:10 PC time (19:11 UTC), runner pid 134896.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `pilot` done, exit 0 in 1.1 h
- `scan` halted, exit 75 in 10.1 h, HALTED by stall 30m: last battle 30 min ago
- `read` pending
- `pr` pending

### Queue log (last lines)

```
15:45:46 progress scan: 9124/12258 (74%) battles, 1096/h, ETA 2.9 h, 5 failed, skips 16.4/battle (last 100), aa +0.20, hp +0.03, bm -1.31, mb -1.65, bb +1.29
16:16:04 progress scan: 9692/12258 (79%) battles, 1130/h, ETA 2.3 h, 7 failed, skips 11.0/battle (last 100), aa +0.17, hp -0.02, bm -1.30, mb -1.67, bb +1.30
16:46:21 progress scan: 10255/12258 (84%) battles, 1120/h, ETA 1.8 h, 7 failed, skips 24.6/battle (last 100), aa +0.13, hp -0.01, bm -1.25, mb -1.70, bb +1.36
17:16:40 progress scan: 10815/12258 (88%) battles, 1110/h, ETA 1.3 h, 8 failed, skips 25.8/battle (last 100), aa +0.15, hp -0.04, bm -1.29, mb -1.70, bb +1.32
17:46:59 progress scan: 11434/12258 (93%) battles, 1226/h, ETA 40 min, 9 failed, skips 30.0/battle (last 100), aa +0.16, hp -0.04, bm -1.30, mb -1.73, bb +1.30
18:17:17 progress scan: 12030/12258 (98%) battles, 1176/h, ETA 12 min, 9 failed, skips 35.7/battle (last 100), aa +0.16, hp -0.02, bm -1.29, mb -1.75, bb +1.34
18:47:31 progress scan: 12253/12258 (100%) battles, 442/h, ETA 1 min, 9 failed, skips 18.1/battle (last 100), aa +0.14, hp -0.02, bm -1.30, mb -1.72, bb +1.34
19:01:35 STOP scan by rule stall 30m: last battle 30 min ago; 12253 battles fought and kept, 5 battles left unrun (about 0 min)
19:01:36 scan exit=75 in 36317 s (halted, stall 30m)
19:01:40 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1259
19:01:40 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
19:11:10 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:11:10 skip prep (already exit=0)
19:11:10 skip livematch (already exit=0)
19:11:10 skip pilot (already exit=0)
```
