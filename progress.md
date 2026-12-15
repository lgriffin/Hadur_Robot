# Queue pc-locks79: progress

Updated 2026-12-15 14:14:04 PC time (14:14 UTC), runner pid 167112.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 34 min
- `stage` done, exit 0 in 0 min
- `lock-ld` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 859 battles/h, about 0 min left (ends ~13:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 5.9, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.20 | - | - | - | 11.2 |
| bb | 62 | 0 | 83.76 | +0.32 (31 robots) | ±0.07 | +0.22 .. +0.42 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 716 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 703 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 34 min, 2046 battles/h, about 0 min left (ends ~14:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.6 overall, first 100 11.3, last 100 10.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.05 | - | - | - | 10.6 |
| aa | 576 | 0 | 78.64 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.00 | 10.5 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.41 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.7 a battle over the last 24 (first 24: 12.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ld

**121 of 192 battles** (63%), 0 failed, 96 read back from an earlier run. Running 1 min, 1224 battles/h, about 3 min left (ends ~14:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.0 overall, first 25 15.0, last 25 15.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 88.44 | - | - | - | 11.0 |
| ld | 25 | 0 | 93.61 | +0.01 (2 robots) | ±0.01 | -0.01 .. +0.03 | 15.0 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 121 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.9 a battle over the last 24 (first 24: 15.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 71 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:28:35 start prep
13:28:37 progress pushed to origin claude/pc-locks79-progress (every 15 min)
13:30:26 prep exit=0 in 111 s
13:30:26 start livematch
13:30:26 watching livematch: 3 stop rule(s)
13:30:36 progress livematch: 0/124 (0%) battles, 0 failed
13:39:06 livematch exit=0 in 519 s
13:39:06 start lock
13:39:06 watching lock: 4 stop rule(s)
14:00:55 progress lock: 780/1152 (68%) battles, 2144/h, ETA 10 min, 0 failed, skips 10.1/battle (last 100), aa -0.00
14:12:49 lock exit=0 in 2022 s
14:12:49 start stage
14:12:51 stage exit=0 in 2 s
14:12:51 start lock-ld
14:12:51 watching lock-ld: 4 stop rule(s)
```
