# Queue pc-lines-zv: progress

Updated 2026-12-29 09:52:09 PC time (09:52 UTC), runner pid 48512.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 19 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1129 battles/h, about 0 min left (ends ~09:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.1, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.63 | - | - | - | 12.7 |
| bb | 124 | 0 | 83.75 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.42 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1048 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1035 h before this step started: check it is not stale

### scan

**1728 of 1728 battles** (100%), 0 failed. Running 19 min, 5553 battles/h, about 0 min left (ends ~09:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 15.6, last 100 15.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 93.60 | - | - | - | 15.4 |
| aa | 576 | 0 | 93.69 | +0.09 (24 robots) | ±0.20 | -0.21 .. +0.39 | 15.5 |
| ln | 576 | 0 | 93.73 | +0.09 (24 robots) | ±0.51 | -0.69 .. +0.86 | 15.9 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.09 pts over 24 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1728 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.1 a battle over the last 24 (first 24: 16.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:18:22 progress pushed to origin claude/pc-lines-zv-progress (every 15 min)
09:20:09 prep exit=0 in 109 s
09:20:09 start livematch
09:20:09 watching livematch: 3 stop rule(s)
09:20:20 progress livematch: 0/248 (0%) battles, 0 failed
09:33:20 livematch exit=0 in 791 s
09:33:20 start scan
09:33:20 watching scan: 4 stop rule(s)
09:50:42 progress scan: 1632/1728 (94%) battles, 5640/h, ETA 1 min, 0 failed, skips 15.3/battle (last 100), aa +0.05, ln +0.10
09:52:00 scan exit=0 in 1120 s
09:52:00 start read
09:52:02 read exit=0 in 1 s
09:52:02 start pr
09:52:09 pr exit=0 in 7 s
09:52:09 ALLDONE
```
