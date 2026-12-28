# Queue pc-matrix-low: progress

Updated 2026-12-28 02:26:57 PC time (02:26 UTC), runner pid 52408.

- `prep` done, exit 0 in 7 min
- `livematch` done, exit 0 in 16 min
- `scan` done, exit 0 in 37 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 907 battles/h, about 0 min left (ends ~01:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.3, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.72 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.81 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1016 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1003 h before this step started: check it is not stale

### scan

**1512 of 1512 battles** (100%), 0 failed. Running 37 min, 2446 battles/h, about 0 min left (ends ~02:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.1 overall, first 100 14.3, last 100 13.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 168 | 0 | 83.35 | - | - | - | 14.2 |
| aa | 168 | 0 | 83.27 | -0.08 (21 robots) | ±1.06 | -1.71 .. +1.55 | 14.1 |
| q1 | 168 | 0 | 80.37 | -2.94 (21 robots) | ±1.64 | -5.45 .. -0.42 | 13.8 |
| q2 | 168 | 0 | 80.32 | -2.99 (21 robots) | ±1.72 | -5.63 .. -0.35 | 14.0 |
| q3 | 168 | 0 | 82.71 | -0.60 (21 robots) | ±0.94 | -2.03 .. +0.84 | 13.9 |
| q4 | 168 | 0 | 84.01 | +0.70 (21 robots) | ±0.71 | -0.39 .. +1.79 | 14.4 |
| q5 | 168 | 0 | 81.12 | -2.19 (21 robots) | ±1.26 | -4.11 .. -0.26 | 13.6 |
| q6 | 168 | 0 | 80.67 | -2.64 (21 robots) | ±1.76 | -5.33 .. +0.05 | 14.3 |
| q7 | 168 | 0 | 83.21 | -0.10 (21 robots) | ±0.78 | -1.29 .. +1.09 | 14.3 |

APS = mean difference over the robots read x 21 panel robots / 21 pairings.
A/A: aa - c -0.08 pts over 21 robots; 1% band ±0.90 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1512 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.3 a battle over the last 24 (first 24: 14.3) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:27:16 progress pushed to origin claude/pc-matrix-low-progress (every 15 min)
01:33:49 prep exit=0 in 395 s
01:33:49 start livematch
01:33:49 watching livematch: 3 stop rule(s)
01:34:17 progress livematch: 11/248 (4%) battles, 1405/h, ETA 10 min, 0 failed, skips 6.3/battle (last 100), bb +0.33
01:50:13 livematch exit=0 in 984 s
01:50:13 start scan
01:50:13 watching scan: 4 stop rule(s)
02:04:33 progress scan: 594/1512 (39%) battles, 2486/h, ETA 22 min, 0 failed, skips 13.4/battle (last 100), aa -0.80, q1 -3.40, q2 -3.26, q3 -0.10, q4 +2.06, q5 -2.34, q6 -1.83, q7 +0.47
02:26:50 scan exit=0 in 2197 s
02:26:50 start read
02:26:51 read exit=0 in 0 s
02:26:51 start pr
02:26:57 pr exit=0 in 6 s
02:26:57 ALLDONE
```
