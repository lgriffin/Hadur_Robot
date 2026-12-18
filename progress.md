# Queue pc-transplant-2: progress

Updated 2026-12-18 03:23:15 PC time (03:23 UTC), runner pid 173856.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**13624 of 14016 battles** (97%), 3 failed, 6997 read back from an earlier run. Running 3.8 h, 1602 battles/h, about 15 min left (ends ~03:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 31.0 overall, first 100 21.1, last 100 17.7; engine disables 1545.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 3309 | 0 | 86.83 | - | - | - | 31.6 |
| aa | 3313 | 0 | 86.61 | -0.22 (292 robots) | ±0.18 | -0.49 .. +0.05 | 30.4 |
| bm | 3503 | 0 | 86.92 | +0.20 (292 robots) | ±0.49 | -0.55 .. +0.95 | 24.4 |
| bb | 3499 | 3 | 89.38 | +2.66 (292 robots) | ±0.50 | +1.89 .. +3.43 | 1.4 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c -0.22 pts over 292 robots; 1% band ±0.20 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 3 failed of 13624 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 22.0 a battle over the last 200 (first 200: 20.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 392 battles unrun (about 15 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 761 h before this step started: check it is not stale

### Queue log (last lines)

```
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
02:38:47 progress scan: 12428/14016 (89%) battles, 1588/h, ETA 1.0 h, 2 failed, skips 42.4/battle (last 100), aa -0.18, bm +0.19, bb +2.65
03:09:06 progress scan: 13248/14016 (95%) battles, 1624/h, ETA 28 min, 2 failed, skips 42.5/battle (last 100), aa -0.23, bm +0.20, bb +2.66
```
