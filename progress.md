# Queue pc-lines97: progress

Updated 2026-12-20 09:21:58 PC time (09:21 UTC), runner pid 179404.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 10 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1090 battles/h, about 0 min left (ends ~09:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 7.4, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.05 | - | - | - | 12.1 |
| bb | 124 | 0 | 83.71 | +0.32 (31 robots) | ±0.06 | +0.24 .. +0.41 | 1.4 |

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

**504 of 504 battles** (100%), 0 failed. Running 10 min, 3027 battles/h, about 0 min left (ends ~09:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.9 overall, first 100 17.9, last 100 26.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 168 | 0 | 96.11 | - | - | - | 14.2 |
| aa | 168 | 0 | 96.02 | -0.09 (7 robots) | ±0.11 | -0.26 .. +0.08 | 15.5 |
| ln | 168 | 0 | 97.52 | +1.45 (7 robots) | ±0.38 | +0.87 .. +2.04 | 30.0 |

APS = mean difference over the robots read x 7 panel robots / 7 pairings.
A/A: aa - c -0.09 pts over 7 robots; 1% band ±0.90 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 504 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 21.7 a battle over the last 24 (first 24: 20.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:56:25 start prep
08:56:27 progress pushed to origin claude/pc-lines97-progress (every 15 min)
08:58:11 prep exit=0 in 105 s
08:58:11 start livematch
08:58:11 watching livematch: 3 stop rule(s)
08:58:26 progress livematch: 3/248 (1%) battles, 713/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
09:11:50 livematch exit=0 in 818 s
09:11:50 start scan
09:11:50 watching scan: 4 stop rule(s)
09:21:49 scan exit=0 in 599 s
09:21:49 start read
09:21:51 read exit=0 in 1 s
09:21:51 start pr
09:21:58 pr exit=0 in 6 s
09:21:58 ALLDONE
```
