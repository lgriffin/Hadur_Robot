# Queue pc-transplant-2: progress

Updated 2026-12-18 02:37:46 PC time (02:37 UTC), runner pid 173856.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**12397 of 14016 battles** (88%), 2 failed, 6997 read back from an earlier run. Running 3.0 h, 1568 battles/h, about 1.0 h left (ends ~03:39 PC time). Last battle -0 min ago.
Skipped turns a battle: 30.4 overall, first 100 21.1, last 100 45.0; engine disables 1189.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2697 | 0 | 86.82 | - | - | - | 31.1 |
| aa | 2699 | 0 | 86.65 | -0.18 (292 robots) | ±0.18 | -0.46 .. +0.11 | 29.6 |
| bm | 3503 | 0 | 86.92 | +0.19 (292 robots) | ±0.49 | -0.57 .. +0.95 | 24.4 |
| bb | 3498 | 2 | 89.38 | +2.65 (292 robots) | ±0.51 | +1.87 .. +3.43 | 1.4 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c -0.18 pts over 292 robots; 1% band ±0.22 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 2 failed of 12397 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 41.8 a battle over the last 200 (first 200: 20.0) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 1619 battles unrun (about 1.0 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 761 h before this step started: check it is not stale

### Queue log (last lines)

```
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
01:38:05 progress scan: 10733/14016 (77%) battles, 1960/h, ETA 1.7 h, 0 failed, skips 16.0/battle (last 100), aa -0.09, bm +0.21, bb +2.67
02:08:26 progress scan: 11628/14016 (83%) battles, 1772/h, ETA 1.3 h, 0 failed, skips 16.6/battle (last 100), aa -0.11, bm +0.21, bb +2.67
```
