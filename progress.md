# Queue pc-late-exit-cg: progress

Updated 2026-12-28 23:48:47 PC time (23:48 UTC), runner pid 25036.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `half` done, exit 0 in 2 min
- `live` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1076 battles/h, about 0 min left (ends ~23:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.5, last 100 7.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.56 | - | - | - | 12.8 |
| bb | 124 | 0 | 83.95 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1038 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1025 h before this step started: check it is not stale

### half

**72 of 72 battles** (100%), 0 failed. Running 2 min, 1837 battles/h, about 0 min left (ends ~23:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 37.8 overall, first 72 37.8, last 72 37.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 64.71 | - | - | - | 37.2 |
| aa | 24 | 0 | 65.60 | +0.89 (1 robots) | - | - | 36.8 |
| le | 24 | 0 | 75.70 | +10.54 (1 robots) | - | - | 39.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.89 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### live

**72 of 72 battles** (100%), 0 failed. Running 3 min, 1461 battles/h, about 0 min left (ends ~23:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.4 overall, first 72 13.4, last 72 13.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 95.61 | - | - | - | 12.8 |
| aa | 24 | 0 | 95.37 | -0.24 (1 robots) | - | - | 14.6 |
| le | 24 | 0 | 94.97 | -0.52 (1 robots) | - | - | 12.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.24 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:29:31 start livematch
23:29:31 watching livematch: 3 stop rule(s)
23:29:42 progress livematch: 0/248 (0%) battles, 0 failed
23:43:20 livematch exit=0 in 829 s
23:43:20 start half
23:43:20 watching half: 3 stop rule(s)
23:45:41 half exit=0 in 141 s
23:45:41 start live
23:45:41 watching live: 3 stop rule(s)
23:48:39 live exit=0 in 177 s
23:48:39 start read
23:48:40 read exit=0 in 1 s
23:48:40 start pr
23:48:47 pr exit=0 in 6 s
23:48:47 ALLDONE
```
