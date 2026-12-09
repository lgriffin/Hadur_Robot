# Queue pc-locks63: progress

Updated 2026-12-09 15:34:55 PC time (15:34 UTC), runner pid 131456.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-fa8` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 822 battles/h, about 0 min left (ends ~15:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.7 overall, first 100 3.0, last 100 2.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.16 | - | - | - | 5.3 |
| bb | 62 | 0 | 84.23 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.46 | 0.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 573 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 560 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 29 min, 2407 battles/h, about 0 min left (ends ~15:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.2 overall, first 100 4.1, last 100 5.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.37 | - | - | - | 5.2 |
| aa | 576 | 0 | 79.37 | +0.00 (12 robots) | ±0.00 | -0.01 .. +0.01 | 5.2 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.01 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 4.5 a battle over the last 24 (first 24: 2.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-fa8

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 2783 battles/h, about 0 min left (ends ~15:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.9 overall, first 48 8.9, last 48 8.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.73 | - | - | - | 5.5 |
| fa8 | 48 | 0 | 95.58 | +0.00 (1 robots) | - | - | 8.9 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 6.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:04:55 livematch exit=0 in 542 s
15:04:55 start lock
15:04:55 watching lock: 4 stop rule(s)
15:27:12 progress lock: 940/1152 (82%) battles, 2530/h, ETA 5 min, 0 failed, skips 5.5/battle (last 100), aa +0.00
15:33:38 lock exit=0 in 1722 s
15:33:38 start stage
15:33:39 stage exit=0 in 1 s
15:33:39 start lock-fa8
15:33:40 watching lock-fa8: 4 stop rule(s)
15:34:42 lock-fa8 exit=0 in 62 s
15:34:42 start gate
15:34:44 gate exit=0 in 2 s
15:34:44 start pr
15:34:55 pr exit=0 in 10 s
15:34:55 ALLDONE
```
