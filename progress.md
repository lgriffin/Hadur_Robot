# Queue pc-lines85: progress

Updated 2026-12-20 08:56:19 PC time (08:56 UTC), runner pid 172884.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 7 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1092 battles/h, about 0 min left (ends ~08:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.4, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.68 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.97 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.46 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 831 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 818 h before this step started: check it is not stale

### scan

**432 of 432 battles** (100%), 0 failed. Running 7 min, 3800 battles/h, about 0 min left (ends ~08:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.3 overall, first 100 15.9, last 100 15.3; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 90.48 | - | - | - | 13.2 |
| aa | 144 | 0 | 90.40 | -0.08 (6 robots) | ±0.14 | -0.29 .. +0.13 | 13.3 |
| ln | 144 | 0 | 91.73 | +1.29 (6 robots) | ±0.23 | +0.93 .. +1.65 | 22.3 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c -0.08 pts over 6 robots; 1% band ±0.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 432 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.0 a battle over the last 24 (first 24: 16.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:33:55 start prep
08:33:58 progress pushed to origin claude/pc-lines85-progress (every 15 min)
08:35:43 prep exit=0 in 108 s
08:35:43 start livematch
08:35:43 watching livematch: 3 stop rule(s)
08:35:56 progress livematch: 2/248 (1%) battles, 595/h, ETA 25 min, 0 failed, skips 0.0/battle (last 100)
08:49:21 livematch exit=0 in 817 s
08:49:21 start scan
08:49:21 watching scan: 4 stop rule(s)
08:56:10 scan exit=0 in 409 s
08:56:10 start read
08:56:12 read exit=0 in 1 s
08:56:12 start pr
08:56:19 pr exit=0 in 6 s
08:56:19 ALLDONE
```
