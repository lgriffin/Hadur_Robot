# Queue pc-transplant-2: progress

Updated 2026-12-17 16:11:12 PC time (16:11 UTC), runner pid 189084.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1085 battles/h, about 0 min left (ends ~12:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.50 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.97 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 763 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 750 h before this step started: check it is not stale

### pilot

**400 of 400 battles** (100%), 0 failed. Running 16 min, 1468 battles/h, about 0 min left (ends ~12:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 100 14.0, last 100 13.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 80 | 0 | 84.39 | - | - | - | 14.9 |
| aa | 80 | 0 | 84.42 | +0.03 (40 robots) | ±0.97 | -1.45 .. +1.51 | 15.3 |
| hp | 80 | 0 | 84.68 | +0.27 (40 robots) | ±0.96 | -1.19 .. +1.74 | 17.6 |
| bm | 80 | 0 | 86.45 | +2.04 (40 robots) | ±2.25 | -1.41 .. +5.49 | 19.1 |
| bb | 80 | 0 | 88.03 | +3.63 (40 robots) | ±1.79 | +0.88 .. +6.37 | 1.0 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.03 pts over 40 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 400 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 750 h before this step started: check it is not stale

### scan

**5988 of 14016 battles** (43%), 1 failed. Running 3.3 h, 1666 battles/h, about 4.8 h left (ends ~21:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.5 overall, first 100 17.5, last 100 13.7; engine disables 249.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1499 | 0 | 86.64 | - | - | - | 20.3 |
| aa | 1497 | 0 | 86.44 | -0.20 (292 robots) | ±0.26 | -0.60 .. +0.19 | 19.6 |
| bm | 1495 | 0 | 86.92 | +0.38 (292 robots) | ±0.52 | -0.43 .. +1.18 | 24.6 |
| bb | 1497 | 1 | 89.33 | +2.78 (292 robots) | ±0.53 | +1.98 .. +3.59 | 1.5 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c -0.20 pts over 292 robots; 1% band ±0.30 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 1 failed of 5988 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 23.8 a battle over the last 200 (first 200: 20.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8028 battles unrun (about 4.8 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 750 h before this step started: check it is not stale

### Queue log (last lines)

```
12:25:34 watching livematch: 3 stop rule(s)
12:25:58 progress livematch: 9/248 (4%) battles, 1337/h, ETA 11 min, 0 failed, skips 8.3/battle (last 100)
12:39:17 livematch exit=0 in 823 s
12:39:17 start pilot
12:39:17 watching pilot: 3 stop rule(s)
12:55:39 pilot exit=0 in 981 s
12:55:39 start scan
12:55:39 watching scan: 4 stop rule(s)
12:56:17 progress scan: 14/14016 (0%) battles, 1315/h, ETA 10.6 h, 0 failed, skips 14.6/battle (last 100)
13:26:40 progress scan: 1109/14016 (8%) battles, 2148/h, ETA 6.0 h, 0 failed, skips 16.6/battle (last 100), aa +0.28, bm +0.49, bb +2.78
13:57:03 progress scan: 2063/14016 (15%) battles, 1888/h, ETA 6.3 h, 0 failed, skips 13.3/battle (last 100), aa +0.16, bm +0.15, bb +2.58
14:27:27 progress scan: 3073/14016 (22%) battles, 1984/h, ETA 5.5 h, 1 failed, skips 14.9/battle (last 100), aa +0.03, bm +0.40, bb +2.68
14:57:40 progress scan: 4140/14016 (30%) battles, 2116/h, ETA 4.7 h, 1 failed, skips 15.2/battle (last 100), aa -0.00, bm +0.34, bb +2.71
15:27:53 progress scan: 4789/14016 (34%) battles, 1286/h, ETA 7.2 h, 1 failed, skips 17.7/battle (last 100), aa -0.03, bm +0.38, bb +2.72
15:58:03 progress scan: 5654/14016 (40%) battles, 1722/h, ETA 4.9 h, 1 failed, skips 21.3/battle (last 100), aa -0.22, bm +0.42, bb +2.80
```
