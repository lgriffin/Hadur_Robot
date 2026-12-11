# Queue pc-locks73: progress

Updated 2026-12-11 20:06:10 PC time (20:06 UTC), runner pid 120880.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-la` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 852 battles/h, about 0 min left (ends ~19:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.0, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.70 | - | - | - | 11.3 |
| bb | 62 | 0 | 83.94 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 626 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 613 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 30 min, 2536 battles/h, about 0 min left (ends ~20:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.0 overall, first 100 11.0, last 100 9.9; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 76.34 | - | - | - | 11.0 |
| aa | 624 | 0 | 76.64 | +0.00 (13 robots) | ±0.01 | -0.01 .. +0.02 | 11.0 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.30 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 12.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-la

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4511 battles/h, about 0 min left (ends ~20:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 48 17.3, last 48 17.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 75.31 | - | - | - | 11.9 |
| la | 48 | 0 | 80.61 | +0.00 (1 robots) | - | - | 17.3 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.6 a battle over the last 24 (first 24: 19.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:35:49 livematch exit=0 in 524 s
19:35:49 start lock
19:35:49 watching lock: 4 stop rule(s)
19:57:30 progress lock: 945/1248 (76%) battles, 2616/h, ETA 7 min, 0 failed, skips 11.5/battle (last 100), aa +0.00
20:05:20 lock exit=0 in 1771 s
20:05:20 start stage
20:05:22 stage exit=0 in 1 s
20:05:22 start lock-la
20:05:22 watching lock-la: 4 stop rule(s)
20:06:00 lock-la exit=0 in 38 s
20:06:00 start gate
20:06:02 gate exit=0 in 1 s
20:06:02 start pr
20:06:10 pr exit=0 in 7 s
20:06:10 ALLDONE
```
