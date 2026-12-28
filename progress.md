# Queue pc-lines-zs: progress

Updated 2026-12-28 21:30:21 PC time (21:30 UTC), runner pid 17700.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 23 min
- `select` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1099 battles/h, about 0 min left (ends ~20:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 6.6, last 100 9.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.26 | - | - | - | 12.5 |
| bb | 124 | 0 | 83.85 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1035 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1022 h before this step started: check it is not stale

### screen

**1808 of 1808 battles** (100%), 0 failed. Running 23 min, 4671 battles/h, about 0 min left (ends ~21:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 100 16.4, last 100 15.2; engine disables 38.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 904 | 0 | 95.25 | - | - | - | 17.0 |
| ln | 904 | 0 | 94.30 | -0.95 (226 robots) | ±0.34 | -1.47 .. -0.43 | 16.8 |

APS = mean difference over the robots read x 226 panel robots / 226 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1808 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 14.7 a battle over the last 24 (first 24: 16.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**2090 of 2304 battles** (91%), 0 failed. Running 22 min, 5688 battles/h, about 2 min left (ends ~21:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.4 overall, first 100 17.1, last 100 16.5; engine disables 5.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 698 | 0 | 92.74 | - | - | - | 16.4 |
| aa | 695 | 0 | 92.81 | +0.06 (32 robots) | ±0.28 | -0.37 .. +0.49 | 16.4 |
| ln | 697 | 0 | 93.32 | +0.45 (32 robots) | ±0.31 | -0.03 .. +0.92 | 16.4 |

APS = mean difference over the robots read x 32 panel robots / 39 pairings.
A/A: aa - c +0.08 pts over 32 robots; 1% band ±0.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2090 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.6 a battle over the last 24 (first 24: 17.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 214 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:29:36 start prep
20:29:38 progress pushed to origin claude/pc-lines-zs-progress (every 15 min)
20:31:32 prep exit=0 in 116 s
20:31:32 start livematch
20:31:32 watching livematch: 3 stop rule(s)
20:31:37 progress livematch: 0/248 (0%) battles, 0 failed
20:45:04 livematch exit=0 in 812 s
20:45:04 start screen
20:45:04 watching screen: 4 stop rule(s)
21:01:58 progress screen: 1324/1808 (73%) battles, 4703/h, ETA 6 min, 0 failed, skips 16.6/battle (last 100), ln -0.89
21:08:17 screen exit=0 in 1393 s
21:08:17 start select
21:08:18 select exit=0 in 0 s
21:08:18 start scan
21:08:18 watching scan: 4 stop rule(s)
```
