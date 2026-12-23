# Queue pc-lines-za: progress

Updated 2026-12-23 17:04:17 PC time (17:04 UTC), runner pid 200600.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 5 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1095 battles/h, about 0 min left (ends ~16:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.0, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.39 | - | - | - | 11.8 |
| bb | 124 | 0 | 83.81 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 911 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 898 h before this step started: check it is not stale

### scan

**504 of 504 battles** (100%), 0 failed. Running 5 min, 6120 battles/h, about 0 min left (ends ~17:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.3 overall, first 100 17.1, last 100 15.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 168 | 0 | 99.43 | - | - | - | 15.5 |
| aa | 168 | 0 | 99.41 | -0.02 (7 robots) | ±0.06 | -0.12 .. +0.08 | 15.8 |
| ln | 168 | 0 | 99.74 | +0.32 (7 robots) | ±0.14 | +0.11 .. +0.53 | 17.7 |

APS = mean difference over the robots read x 7 panel robots / 7 pairings.
A/A: aa - c -0.02 pts over 7 robots; 1% band ±0.90 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 504 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.0 a battle over the last 24 (first 24: 17.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:43:49 start prep
16:43:52 progress pushed to origin claude/pc-lines-za-progress (every 15 min)
16:45:35 prep exit=0 in 105 s
16:45:35 start livematch
16:45:35 watching livematch: 3 stop rule(s)
16:45:50 progress livematch: 3/248 (1%) battles, 714/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
16:59:10 livematch exit=0 in 815 s
16:59:10 start scan
16:59:10 watching scan: 4 stop rule(s)
17:04:06 scan exit=0 in 296 s
17:04:06 start read
17:04:08 read exit=0 in 2 s
17:04:08 start pr
17:04:17 pr exit=0 in 8 s
17:04:17 ALLDONE
```
