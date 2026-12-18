# Queue pc-pair1: progress

Updated 2026-12-18 10:20:46 PC time (10:20 UTC), runner pid 181780.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 1.3 h
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 844 battles/h, about 0 min left (ends ~09:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.2 overall, first 100 6.3, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.95 | - | - | - | 11.4 |
| bb | 62 | 0 | 83.82 | +0.35 (31 robots) | ±0.08 | +0.23 .. +0.47 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 783 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 770 h before this step started: check it is not stale

### lock

**1224 of 1224 battles** (100%), 0 failed. Running 1.3 h, 896 battles/h, about 0 min left (ends ~10:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.7 overall, first 100 19.6, last 100 14.8; engine disables 14.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 408 | 0 | 70.70 | - | - | - | 11.9 |
| aa | 408 | 0 | 70.63 | -0.00 (17 robots) | ±0.01 | -0.01 .. +0.01 | 12.5 |
| pa | 408 | 0 | 78.96 | +0.12 (17 robots) | ±0.02 | +0.09 .. +0.15 | 22.7 |

APS = mean difference over the robots read x 17 panel robots / 1217 pairings.
A/A: aa - c -0.07 pts over 17 robots; 1% band ±0.58 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1224 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24` | halt | ok | 14.3 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:53:16 prep exit=0 in 138 s
08:53:16 start livematch
08:53:16 watching livematch: 3 stop rule(s)
08:53:58 progress livematch: 16/124 (13%) battles, 1359/h, ETA 5 min, 0 failed, skips 7.1/battle (last 100), bb +0.24
09:02:05 livematch exit=0 in 528 s
09:02:05 start lock
09:02:05 watching lock: 4 stop rule(s)
09:24:17 progress lock: 381/1224 (31%) battles, 1030/h, ETA 49 min, 0 failed, skips 19.6/battle (last 100), aa -0.00, pa +0.12
09:54:36 progress lock: 852/1224 (70%) battles, 932/h, ETA 24 min, 0 failed, skips 14.3/battle (last 100), aa -0.00, pa +0.12
10:20:35 lock exit=0 in 4710 s
10:20:35 start gate
10:20:37 gate exit=0 in 2 s
10:20:37 start pr
10:20:46 pr exit=0 in 8 s
10:20:46 ALLDONE
```
