# Queue pc-late-aim: progress

Updated 2026-12-25 18:25:37 PC time (18:25 UTC), runner pid 135680.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `half` done, exit 0 in 2 min
- `quarter` done, exit 0 in 2 min
- `live` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1053 battles/h, about 0 min left (ends ~18:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.5, last 100 7.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.08 | - | - | - | 12.5 |
| bb | 124 | 0 | 83.80 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 960 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 947 h before this step started: check it is not stale

### half

**72 of 72 battles** (100%), 0 failed. Running 2 min, 1842 battles/h, about 0 min left (ends ~18:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 54.0 overall, first 72 54.0, last 72 54.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 79.54 | - | - | - | 61.3 |
| aa | 24 | 0 | 78.36 | -1.18 (1 robots) | - | - | 65.3 |
| la | 24 | 0 | 97.87 | +18.92 (1 robots) | - | - | 35.4 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.18 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### quarter

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2127 battles/h, about 0 min left (ends ~18:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 3476.3 overall, first 72 3476.3, last 72 3476.3; engine disables 78.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 71.06 | - | - | - | 3501.7 |
| aa | 24 | 0 | 72.56 | +1.50 (1 robots) | - | - | 3485.4 |
| la | 24 | 0 | 72.71 | +0.90 (1 robots) | - | - | 3441.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.50 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### live

**72 of 72 battles** (100%), 0 failed. Running 2 min, 1783 battles/h, about 0 min left (ends ~18:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 72 16.9, last 72 16.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 83.36 | - | - | - | 15.5 |
| aa | 24 | 0 | 86.99 | +3.63 (1 robots) | - | - | 17.9 |
| la | 24 | 0 | 99.26 | +14.09 (1 robots) | - | - | 17.3 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +3.63 pts over 1 robots; 1% band ±2.38 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:18:35 livematch exit=0 in 847 s
18:18:35 start half
18:18:35 watching half: 3 stop rule(s)
18:20:56 half exit=0 in 140 s
18:20:56 start quarter
18:20:56 watching quarter: 3 stop rule(s)
18:22:57 quarter exit=0 in 121 s
18:22:57 start live
18:22:57 watching live: 3 stop rule(s)
18:25:23 live exit=0 in 145 s
18:25:23 start read
18:25:27 read exit=0 in 4 s
18:25:27 start pr
18:25:37 pr exit=0 in 9 s
18:25:37 ALLDONE
```
