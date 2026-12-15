# Queue pc-locks83: progress

Updated 2026-12-15 18:46:56 PC time (18:46 UTC), runner pid 149864.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-ce` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 870 battles/h, about 0 min left (ends ~18:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 6.0, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.78 | - | - | - | 10.6 |
| bb | 62 | 0 | 84.32 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.5 |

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

**1152 of 1152 battles** (100%), 0 failed. Running 29 min, 2394 battles/h, about 0 min left (ends ~18:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.6 overall, first 100 11.7, last 100 9.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.43 | - | - | - | 10.4 |
| aa | 576 | 0 | 79.41 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.01 | 10.7 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.02 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.6 a battle over the last 24 (first 24: 15.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ce

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 2336 battles/h, about 0 min left (ends ~18:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.7 overall, first 48 15.7, last 48 15.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 89.31 | - | - | - | 10.6 |
| ce | 48 | 0 | 88.18 | -0.00 (1 robots) | - | - | 15.7 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.4 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:16:38 livematch exit=0 in 513 s
18:16:38 start lock
18:16:38 watching lock: 4 stop rule(s)
18:38:46 progress lock: 923/1152 (80%) battles, 2503/h, ETA 5 min, 0 failed, skips 10.1/battle (last 100), aa -0.00
18:45:31 lock exit=0 in 1732 s
18:45:31 start stage
18:45:33 stage exit=0 in 1 s
18:45:33 start lock-ce
18:45:33 watching lock-ce: 4 stop rule(s)
18:46:47 lock-ce exit=0 in 74 s
18:46:47 start gate
18:46:49 gate exit=0 in 1 s
18:46:49 start pr
18:46:56 pr exit=0 in 7 s
18:46:56 ALLDONE
```
