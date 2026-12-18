# Queue pc-transplant-2: progress

Updated 2026-12-18 01:21:53 PC time (01:21 UTC), runner pid 173856.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**10208 of 14016 battles** (73%), 0 failed, 6997 read back from an earlier run. Running 1.8 h, 1806 battles/h, about 2.1 h left (ends ~03:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.1 overall, first 100 21.1, last 100 17.7; engine disables 837.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1605 | 0 | 86.76 | - | - | - | 34.2 |
| aa | 1605 | 0 | 86.68 | -0.08 (292 robots) | ±0.24 | -0.44 .. +0.28 | 31.9 |
| bm | 3503 | 0 | 86.92 | +0.21 (292 robots) | ±0.51 | -0.58 .. +0.99 | 24.4 |
| bb | 3495 | 0 | 89.38 | +2.66 (292 robots) | ±0.52 | +1.86 .. +3.47 | 1.4 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c -0.08 pts over 292 robots; 1% band ±0.29 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 10208 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 20.4 a battle over the last 200 (first 200: 20.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3808 battles unrun (about 2.1 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 761 h before this step started: check it is not stale

### Queue log (last lines)

```
21:34:57 STOP scan by rule stall 30m: last battle 31 min ago; 14013 battles fought and kept, 3 battles left unrun (about 0 min)
21:34:59 scan exit=75 in 31160 s (halted, stall 30m)
21:35:01 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2048
21:35:01 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
23:35:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:35:52 skip prep (already exit=0)
23:35:52 skip livematch (already exit=0)
23:35:52 skip pilot (already exit=0)
23:35:52 start scan
23:35:52 watching scan: 4 stop rule(s)
23:35:54 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
23:36:54 progress scan: 7016/14016 (50%) battles, 0 failed, aa -0.35, bm -0.47, bb -0.24
00:07:08 progress scan: 8069/14016 (58%) battles, 2144/h, ETA 2.8 h, 0 failed, skips 20.8/battle (last 100), aa -0.01, bm +0.30, bb +2.91
00:37:23 progress scan: 8869/14016 (63%) battles, 1584/h, ETA 3.2 h, 0 failed, skips 39.4/battle (last 100), aa -0.07, bm +0.24, bb +2.73
01:07:42 progress scan: 9743/14016 (70%) battles, 1738/h, ETA 2.5 h, 0 failed, skips 44.2/battle (last 100), aa -0.11, bm +0.16, bb +2.62
```
