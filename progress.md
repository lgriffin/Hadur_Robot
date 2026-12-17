# Queue pc-transplant-2: progress

Updated 2026-12-17 21:13:50 PC time (21:13 UTC), runner pid 189084.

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

**14013 of 14016 battles** (100%), 9 failed. Running 8.3 h, 552 battles/h, about 0 min left (ends ~21:14 PC time). Last battle 10 min ago.
Skipped turns a battle: 16.5 overall, first 100 17.5, last 100 15.2; engine disables 754.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 3503 | 0 | 86.63 | - | - | - | 20.0 |
| aa | 3504 | 0 | 86.51 | -0.11 (292 robots) | ±0.14 | -0.33 .. +0.11 | 20.2 |
| bm | 3503 | 0 | 86.92 | +0.35 (292 robots) | ±0.50 | -0.41 .. +1.12 | 24.4 |
| bb | 3503 | 9 | 89.38 | +2.81 (292 robots) | ±0.50 | +2.05 .. +3.58 | 1.4 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c -0.11 pts over 292 robots; 1% band ±0.20 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 9 failed of 14013 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 19.0 a battle over the last 200 (first 200: 20.7) |
| `stall 30m` | halt | ok | last battle 10 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 750 h before this step started: check it is not stale

### Queue log (last lines)

```
13:57:03 progress scan: 2063/14016 (15%) battles, 1888/h, ETA 6.3 h, 0 failed, skips 13.3/battle (last 100), aa +0.16, bm +0.15, bb +2.58
14:27:27 progress scan: 3073/14016 (22%) battles, 1984/h, ETA 5.5 h, 1 failed, skips 14.9/battle (last 100), aa +0.03, bm +0.40, bb +2.68
14:57:40 progress scan: 4140/14016 (30%) battles, 2116/h, ETA 4.7 h, 1 failed, skips 15.2/battle (last 100), aa -0.00, bm +0.34, bb +2.71
15:27:53 progress scan: 4789/14016 (34%) battles, 1286/h, ETA 7.2 h, 1 failed, skips 17.7/battle (last 100), aa -0.03, bm +0.38, bb +2.72
15:58:03 progress scan: 5654/14016 (40%) battles, 1722/h, ETA 4.9 h, 1 failed, skips 21.3/battle (last 100), aa -0.22, bm +0.42, bb +2.80
16:28:16 progress scan: 6329/14016 (45%) battles, 1338/h, ETA 5.7 h, 1 failed, skips 13.5/battle (last 100), aa -0.20, bm +0.39, bb +2.81
16:58:30 progress scan: 7307/14016 (52%) battles, 1936/h, ETA 3.5 h, 1 failed, skips 13.8/battle (last 100), aa -0.17, bm +0.34, bb +2.85
17:28:46 progress scan: 8149/14016 (58%) battles, 1672/h, ETA 3.5 h, 2 failed, skips 12.1/battle (last 100), aa -0.20, bm +0.33, bb +2.83
17:59:06 progress scan: 9142/14016 (65%) battles, 1972/h, ETA 2.5 h, 3 failed, skips 17.6/battle (last 100), aa -0.16, bm +0.30, bb +2.80
18:29:22 progress scan: 10057/14016 (72%) battles, 1818/h, ETA 2.2 h, 3 failed, skips 20.9/battle (last 100), aa -0.12, bm +0.33, bb +2.83
18:59:41 progress scan: 10869/14016 (78%) battles, 1610/h, ETA 2.0 h, 3 failed, skips 27.5/battle (last 100), aa -0.15, bm +0.35, bb +2.83
19:30:05 progress scan: 11780/14016 (84%) battles, 1804/h, ETA 1.2 h, 5 failed, skips 14.8/battle (last 100), aa -0.08, bm +0.37, bb +2.83
20:00:23 progress scan: 12749/14016 (91%) battles, 1916/h, ETA 40 min, 6 failed, skips 0.8/battle (last 100), aa -0.06, bm +0.35, bb +2.81
20:30:34 progress scan: 13416/14016 (96%) battles, 1324/h, ETA 27 min, 6 failed, skips 22.0/battle (last 100), aa -0.09, bm +0.36, bb +2.83
21:00:45 progress scan: 14012/14016 (100%) battles, 1184/h, ETA 0 min, 8 failed, skips 15.2/battle (last 100), aa -0.11, bm +0.35, bb +2.81
```
