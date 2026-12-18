# Queue pc-transplant-2: progress

Updated 2026-12-18 02:07:25 PC time (02:07 UTC), runner pid 173856.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### scan

**11604 of 14016 battles** (83%), 0 failed, 6997 read back from an earlier run. Running 2.5 h, 1790 battles/h, about 1.3 h left (ends ~03:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.7 overall, first 100 21.1, last 100 18.7; engine disables 898.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2302 | 0 | 86.77 | - | - | - | 29.8 |
| aa | 2304 | 0 | 86.65 | -0.12 (292 robots) | ±0.21 | -0.44 .. +0.21 | 27.7 |
| bm | 3503 | 0 | 86.92 | +0.21 (292 robots) | ±0.50 | -0.56 .. +0.98 | 24.4 |
| bb | 3495 | 0 | 89.38 | +2.67 (292 robots) | ±0.51 | +1.89 .. +3.45 | 1.4 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c -0.12 pts over 292 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 11604 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 20.9 a battle over the last 200 (first 200: 20.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2412 battles unrun (about 1.3 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 761 h before this step started: check it is not stale

### Queue log (last lines)

```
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
01:38:05 progress scan: 10733/14016 (77%) battles, 1960/h, ETA 1.7 h, 0 failed, skips 16.0/battle (last 100), aa -0.09, bm +0.21, bb +2.67
```
