# Queue pc-new-form: progress

Updated 2026-12-28 22:18:39 PC time (22:18 UTC), runner pid 41840.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 11 min
- `read` done, exit 0 in 0 min
- `scancs` done, exit 0 in 4 min
- `readcs` done, exit 0 in 0 min
- `scanx` running
- `readx` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1113 battles/h, about 0 min left (ends ~21:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.8, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.34 | - | - | - | 12.1 |
| bb | 124 | 0 | 83.96 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1036 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1023 h before this step started: check it is not stale

### scan

**576 of 576 battles** (100%), 0 failed. Running 11 min, 3095 battles/h, about 0 min left (ends ~22:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.2 overall, first 100 15.2, last 100 14.5; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 90.23 | - | - | - | 15.4 |
| aa | 192 | 0 | 90.32 | +0.08 (4 robots) | ±0.41 | -0.54 .. +0.71 | 15.1 |
| nf | 192 | 0 | 95.37 | +5.09 (4 robots) | ±3.43 | -0.15 .. +10.34 | 15.1 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c +0.08 pts over 4 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms nf` | halt | ok | 13.5 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scancs

**288 of 288 battles** (100%), 0 failed. Running 4 min, 3992 battles/h, about 0 min left (ends ~22:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.7 overall, first 100 15.3, last 100 13.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 92.77 | - | - | - | 14.7 |
| aa | 96 | 0 | 93.17 | +0.39 (2 robots) | ±0.91 | -1.01 .. +1.79 | 14.7 |
| cs | 96 | 0 | 96.84 | +3.87 (2 robots) | ±0.23 | +3.51 .. +4.22 | 14.8 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.39 pts over 2 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms cs` | halt | ok | 13.5 a battle over the last 24 (first 24: 15.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scanx

**685 of 864 battles** (79%), 0 failed. Running 13 min, 3172 battles/h, about 3 min left (ends ~22:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.7 overall, first 100 14.1, last 100 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 230 | 0 | 91.77 | - | - | - | 13.6 |
| aa | 227 | 0 | 91.39 | -0.38 (6 robots) | ±0.64 | -1.36 .. +0.60 | 13.7 |
| xf | 228 | 0 | 93.82 | +2.24 (6 robots) | ±1.58 | -0.17 .. +4.66 | 13.8 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c -0.38 pts over 6 robots; 1% band ±0.77 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 685 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms xf` | halt | ok | 14.2 a battle over the last 24 (first 24: 14.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 179 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:37:14 progress livematch: 7/248 (3%) battles, 1001/h, ETA 14 min, 0 failed, skips 2.7/battle (last 100), bb +0.22
21:50:11 livematch exit=0 in 801 s
21:50:11 start scan
21:50:11 watching scan: 4 stop rule(s)
22:01:21 scan exit=0 in 669 s
22:01:21 start read
22:01:22 read exit=0 in 0 s
22:01:22 start scancs
22:01:22 watching scancs: 4 stop rule(s)
22:05:41 scancs exit=0 in 259 s
22:05:41 start readcs
22:05:42 readcs exit=0 in 0 s
22:05:42 start scanx
22:05:42 watching scanx: 4 stop rule(s)
22:07:32 progress scanx: 93/864 (11%) battles, 3046/h, ETA 15 min, 0 failed, skips 14.2/battle (last 100), aa -1.65, xf +3.07
```
