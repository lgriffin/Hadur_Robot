# Queue pc-dg-cap: progress

Updated 2026-12-19 21:13:26 PC time (21:13 UTC), runner pid 158984.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 20 min
- `read` failed, exit 1 in 0 min
- `pr` skipped

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1086 battles/h, about 0 min left (ends ~20:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.68 | - | - | - | 11.5 |
| bb | 124 | 0 | 84.15 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 819 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 806 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 20 min, 211 battles/h, about 0 min left (ends ~21:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 41.9 overall, first 72 41.9, last 72 41.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 53.70 | - | - | - | 15.5 |
| aa | 24 | 0 | 56.97 | +3.27 (1 robots) | - | - | 15.1 |
| dq | 24 | 0 | 74.09 | +18.75 (1 robots) | - | - | 95.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +3.27 pts over 1 robots; 1% band ±2.38 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 16 arms c aa` | halt | ok | 13.8 a battle over the last 16 (first 16: 17.0) |
| `skips 150 over 8 arms dq` | halt | ok | 77.8 a battle over the last 8 (first 8: 110.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:13:26 read exit=1 in 1 s
21:13:26   read: | Arm | Opponents | Level | vs ref | Field (census-weighted) | Skips a battle | Skips a round | Trusted | Disables /100 | Battles |
21:13:26   read: |---|---:|---:|---:|---:|---:|---:|---:|---:|---:|
21:13:26   read: | aa | 1 | 56.97 | +3.27 | - | 15.1 | 0.43 | 100% | 0.0 | 24 of 24 |
21:13:26   read: | c | 1 | 53.70 | ref | - | 15.5 | 0.44 | 100% | 0.0 | 24 of 24 |
21:13:26   read: | dq | 1 | 74.09 | +18.75 | - | 95.2 | 2.72 | 4% | 0.0 | 24 of 24 |
21:13:26   read: 
21:13:26   read: Difference against the reference by band (points, opponents):
21:13:26   read: 
21:13:26   read: | Arm | Band 1 | Band 2 | Band 3 | Band 4 | Band 5 | Band 6 |
21:13:26   read: |---|---:|---:|---:|---:|---:|---:|
21:13:26   read: | aa | - | - | - | - | - | - |
21:13:26   read: | dq | - | - | - | - | - | - |
21:13:26 skip pr (after read, which has not finished exit=0)
21:13:26 ALLDONE
```
