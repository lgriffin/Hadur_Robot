# Queue pc-pair-pr: progress

Updated 2026-12-25 12:04:10 PC time (12:04 UTC), runner pid 158744.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `half` done, exit 0 in 2 min
- `quarter` done, exit 0 in 2 min
- `live` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1047 battles/h, about 0 min left (ends ~11:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 7.5, last 100 7.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.69 | - | - | - | 12.5 |
| bb | 124 | 0 | 84.20 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 954 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 941 h before this step started: check it is not stale

### half

**72 of 72 battles** (100%), 0 failed. Running 2 min, 1841 battles/h, about 0 min left (ends ~12:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 43.8 overall, first 72 43.8, last 72 43.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 78.51 | - | - | - | 36.6 |
| aa | 24 | 0 | 81.04 | +2.53 (1 robots) | - | - | 35.1 |
| pa | 24 | 0 | 78.89 | -0.89 (1 robots) | - | - | 59.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +2.53 pts over 1 robots; 1% band ±2.38 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### quarter

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2770 battles/h, about 0 min left (ends ~12:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 2536.1 overall, first 72 2536.1, last 72 2536.1; engine disables 74.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 66.10 | - | - | - | 2002.5 |
| aa | 24 | 0 | 67.62 | +1.51 (1 robots) | - | - | 2026.2 |
| pa | 24 | 0 | 49.67 | -17.19 (1 robots) | - | - | 3579.5 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.51 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### live

**72 of 72 battles** (100%), 0 failed. Running 2 min, 1948 battles/h, about 0 min left (ends ~12:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.0 overall, first 72 16.0, last 72 16.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 92.09 | - | - | - | 16.3 |
| aa | 24 | 0 | 90.82 | -1.26 (1 robots) | - | - | 14.8 |
| pa | 24 | 0 | 91.57 | +0.11 (1 robots) | - | - | 16.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.26 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:57:51 livematch exit=0 in 852 s
11:57:51 start half
11:57:51 watching half: 3 stop rule(s)
12:00:11 half exit=0 in 140 s
12:00:11 start quarter
12:00:11 watching quarter: 3 stop rule(s)
12:01:45 quarter exit=0 in 93 s
12:01:45 start live
12:01:45 watching live: 3 stop rule(s)
12:03:58 live exit=0 in 133 s
12:03:58 start read
12:04:02 read exit=0 in 3 s
12:04:02 start pr
12:04:10 pr exit=0 in 8 s
12:04:10 ALLDONE
```
