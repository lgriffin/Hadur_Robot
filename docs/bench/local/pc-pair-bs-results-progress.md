# Queue pc-pair-bs: progress

Updated 2026-12-25 10:57:10 PC time (10:57 UTC), runner pid 172376.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `half` done, exit 0 in 2 min
- `quarter` done, exit 0 in 2 min
- `live` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1051 battles/h, about 0 min left (ends ~10:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.4 overall, first 100 8.2, last 100 8.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.98 | - | - | - | 13.4 |
| bb | 124 | 0 | 84.02 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 3.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 953 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 940 h before this step started: check it is not stale

### half

**72 of 72 battles** (100%), 0 failed. Running 2 min, 1859 battles/h, about 0 min left (ends ~10:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 54.8 overall, first 72 54.8, last 72 54.8; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 71.03 | - | - | - | 46.6 |
| aa | 24 | 0 | 71.92 | +0.89 (1 robots) | - | - | 44.2 |
| pa | 24 | 0 | 77.28 | +5.80 (1 robots) | - | - | 73.4 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.89 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### quarter

**72 of 72 battles** (100%), 0 failed. Running 2 min, 2633 battles/h, about 0 min left (ends ~10:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 2738.2 overall, first 72 2738.2, last 72 2738.2; engine disables 48.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 73.97 | - | - | - | 2215.5 |
| aa | 24 | 0 | 74.22 | +0.25 (1 robots) | - | - | 2260.5 |
| pa | 24 | 0 | 66.80 | -7.30 (1 robots) | - | - | 3738.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.25 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### live

**63 of 72 battles** (88%), 0 failed. Running 4 min, 937 battles/h, about 1 min left (ends ~10:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.1 overall, first 63 14.1, last 63 14.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 22 | 0 | 98.57 | - | - | - | 12.7 |
| aa | 19 | 0 | 97.90 | -0.67 (1 robots) | - | - | 15.2 |
| pa | 22 | 0 | 97.74 | -0.52 (1 robots) | - | - | 14.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.67 pts over 1 robots; 1% band ±2.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 63 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:32:56 start prep
10:32:59 progress pushed to origin claude/pc-pair-bs-progress (every 15 min)
10:35:01 prep exit=0 in 124 s
10:35:01 start livematch
10:35:01 watching livematch: 3 stop rule(s)
10:35:57 progress livematch: 32/248 (13%) battles, 2041/h, ETA 6 min, 0 failed, skips 9.9/battle (last 100), bb +0.33
10:49:10 livematch exit=0 in 849 s
10:49:10 start half
10:49:10 watching half: 3 stop rule(s)
10:51:30 half exit=0 in 139 s
10:51:30 start quarter
10:51:30 watching quarter: 3 stop rule(s)
10:53:08 quarter exit=0 in 98 s
10:53:08 start live
10:53:08 watching live: 3 stop rule(s)
```
