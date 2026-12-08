# Queue pc-leader-trace: progress

Updated 2026-12-08 12:43:56 PC time (12:43 UTC), runner pid 47716.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 927 battles/h, about 0 min left (ends ~09:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.0, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.69 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.21 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 543 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 530 h before this step started: check it is not stale

### scan

**5760 of 6468 battles** (89%), 4 failed. Running 3.6 h, 1396 battles/h, about 30 min left (ends ~13:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.2 overall, first 100 7.9, last 100 10.4; engine disables 424.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1922 | 0 | 93.11 | - | - | - | 29.4 |
| bb | 1916 | 4 | 93.56 | +0.45 (539 robots) | ±0.36 | -0.10 .. +1.00 | 1.0 |
| dg | 1922 | 0 | 91.79 | -1.32 (539 robots) | ±0.38 | -1.90 .. -0.74 | 0.1 |

APS = mean difference over the robots read x 539 panel robots / 539 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 4 failed of 5760 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 31.3 a battle over the last 200 (first 200: 25.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 708 battles unrun (about 30 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 530 h before this step started: check it is not stale

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 350 h before this step started: check it is not stale

### Queue log (last lines)

```
08:56:44 progress pushed to origin claude/pc-leader-trace-progress (every 15 min)
08:57:04 prep exit=0 in 22 s
08:57:04 start livematch
08:57:04 watching livematch: 3 stop rule(s)
08:57:43 progress livematch: 16/124 (13%) battles, 1505/h, ETA 4 min, 0 failed, skips 5.6/battle (last 100), bb +0.23
09:05:06 livematch exit=0 in 481 s
09:05:06 start scan
09:05:06 watching scan: 4 stop rule(s)
09:28:03 progress scan: 864/6468 (13%) battles, 2261/h, ETA 2.5 h, 0 failed, skips 11.4/battle (last 100), bb +0.02, dg -1.36
09:58:23 progress scan: 1749/6468 (27%) battles, 1748/h, ETA 2.7 h, 0 failed, skips 8.6/battle (last 100), bb +0.13, dg -1.59
10:28:43 progress scan: 2535/6468 (39%) battles, 1560/h, ETA 2.5 h, 0 failed, skips 8.4/battle (last 100), bb +0.33, dg -1.52
10:59:05 progress scan: 3265/6468 (50%) battles, 1448/h, ETA 2.2 h, 1 failed, skips 9.3/battle (last 100), bb +0.55, dg -1.42
11:29:26 progress scan: 4017/6468 (62%) battles, 1480/h, ETA 1.7 h, 2 failed, skips 9.9/battle (last 100), bb +0.45, dg -1.38
11:59:40 progress scan: 4742/6468 (73%) battles, 1442/h, ETA 1.2 h, 3 failed, skips 9.3/battle (last 100), bb +0.44, dg -1.33
12:29:52 progress scan: 5429/6468 (84%) battles, 1372/h, ETA 45 min, 4 failed, skips 11.1/battle (last 100), bb +0.43, dg -1.34
```
