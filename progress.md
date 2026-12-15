# Queue pc-locks82: progress

Updated 2026-12-15 18:06:21 PC time (18:06 UTC), runner pid 164036.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 31 min
- `stage` done, exit 0 in 0 min
- `lock-cp` done, exit 0 in 2 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~17:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.92 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.20 | +0.34 (31 robots) | ±0.08 | +0.22 .. +0.46 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 720 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 707 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 31 min, 2256 battles/h, about 0 min left (ends ~18:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.6 overall, first 100 11.5, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.34 | - | - | - | 10.6 |
| aa | 576 | 0 | 79.25 | -0.00 (12 robots) | ±0.00 | -0.00 .. +0.00 | 10.6 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.09 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.7 a battle over the last 24 (first 24: 13.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cp

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 2 min, 1376 battles/h, about 0 min left (ends ~18:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.4 overall, first 48 14.4, last 48 14.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 89.96 | - | - | - | 12.0 |
| cp | 48 | 0 | 89.18 | -0.00 (1 robots) | - | - | 14.4 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.6 a battle over the last 24 (first 24: 15.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:33:25 livematch exit=0 in 509 s
17:33:25 start lock
17:33:25 watching lock: 4 stop rule(s)
17:55:34 progress lock: 850/1152 (74%) battles, 2304/h, ETA 8 min, 0 failed, skips 10.6/battle (last 100), aa -0.00
18:04:04 lock exit=0 in 1838 s
18:04:04 start stage
18:04:06 stage exit=0 in 1 s
18:04:06 start lock-cp
18:04:06 watching lock-cp: 4 stop rule(s)
18:06:11 lock-cp exit=0 in 125 s
18:06:11 start gate
18:06:13 gate exit=0 in 1 s
18:06:13 start pr
18:06:21 pr exit=0 in 8 s
18:06:21 ALLDONE
```
