# Queue pc-bail-tight: progress

Updated 2026-12-24 21:06:52 PC time (21:06 UTC), runner pid 149968.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `half` done, exit 0 in 3 min
- `quarter` done, exit 0 in 2 min
- `live` done, exit 0 in 4 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1079 battles/h, about 0 min left (ends ~20:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 7.5, last 100 6.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.47 | - | - | - | 12.1 |
| bb | 124 | 0 | 83.95 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 939 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 926 h before this step started: check it is not stale

### half

**144 of 144 battles** (100%), 0 failed. Running 3 min, 2567 battles/h, about 0 min left (ends ~21:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 43.2 overall, first 100 45.3, last 100 41.5; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 79.79 | - | - | - | 43.1 |
| aa | 48 | 0 | 78.45 | -1.35 (2 robots) | ±1.10 | -3.03 .. +0.34 | 41.3 |
| ab | 48 | 0 | 79.53 | +0.41 (2 robots) | ±2.11 | -2.82 .. +3.64 | 45.1 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c -1.35 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### quarter

**144 of 144 battles** (100%), 0 failed. Running 2 min, 3834 battles/h, about 0 min left (ends ~21:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 2173.0 overall, first 100 2192.9, last 100 2168.9; engine disables 152.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 70.91 | - | - | - | 2157.6 |
| aa | 48 | 0 | 71.12 | +0.22 (2 robots) | ±0.72 | -0.89 .. +1.32 | 2175.8 |
| ab | 48 | 0 | 71.38 | +0.37 (2 robots) | ±0.54 | -0.47 .. +1.20 | 2185.5 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.22 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### live

**144 of 144 battles** (100%), 0 failed. Running 4 min, 2434 battles/h, about 0 min left (ends ~21:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.6 overall, first 100 15.3, last 100 13.3; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 94.58 | - | - | - | 14.3 |
| aa | 48 | 0 | 94.54 | -0.04 (2 robots) | ±0.62 | -1.00 .. +0.91 | 15.0 |
| ab | 48 | 0 | 94.57 | +0.01 (2 robots) | ±1.81 | -2.75 .. +2.78 | 14.5 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c -0.04 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:57:28 livematch exit=0 in 827 s
20:57:28 start half
20:57:28 watching half: 3 stop rule(s)
21:00:50 half exit=0 in 202 s
21:00:50 start quarter
21:00:50 watching quarter: 3 stop rule(s)
21:03:05 quarter exit=0 in 135 s
21:03:05 start live
21:03:05 watching live: 3 stop rule(s)
21:06:38 live exit=0 in 213 s
21:06:38 start read
21:06:42 read exit=0 in 3 s
21:06:42 start pr
21:06:52 pr exit=0 in 10 s
21:06:52 ALLDONE
```
