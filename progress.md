# Queue pc-lines2-a: progress

Updated 2026-12-23 17:25:28 PC time (17:25 UTC), runner pid 190852.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 5 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1087 battles/h, about 0 min left (ends ~17:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.4, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.41 | - | - | - | 12.0 |
| bb | 124 | 0 | 84.18 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.7 |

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

**504 of 504 battles** (100%), 0 failed. Running 5 min, 5665 battles/h, about 0 min left (ends ~17:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 17.1, last 100 14.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 168 | 0 | 99.53 | - | - | - | 15.2 |
| aa | 168 | 0 | 99.54 | +0.01 (7 robots) | ±0.06 | -0.07 .. +0.10 | 15.2 |
| ln | 168 | 0 | 99.88 | +0.35 (7 robots) | ±0.13 | +0.15 .. +0.54 | 16.6 |

APS = mean difference over the robots read x 7 panel robots / 7 pairings.
A/A: aa - c +0.01 pts over 7 robots; 1% band ±0.90 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 504 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.8 a battle over the last 24 (first 24: 17.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:04:23 start prep
17:04:25 progress pushed to origin claude/pc-lines2-a-progress (every 15 min)
17:06:16 prep exit=0 in 113 s
17:06:16 start livematch
17:06:16 watching livematch: 3 stop rule(s)
17:06:23 progress livematch: 0/248 (0%) battles, 0 failed
17:19:57 livematch exit=0 in 821 s
17:19:57 start scan
17:19:57 watching scan: 4 stop rule(s)
17:25:18 scan exit=0 in 320 s
17:25:18 start read
17:25:20 read exit=0 in 2 s
17:25:20 start pr
17:25:28 pr exit=0 in 8 s
17:25:28 ALLDONE
```
