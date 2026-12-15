# Queue pc-locks81: progress

Updated 2026-12-15 17:21:53 PC time (17:21 UTC), runner pid 1428.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 34 min
- `stage` done, exit 0 in 0 min
- `lock-ce` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 878 battles/h, about 0 min left (ends ~16:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.1 overall, first 100 5.9, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.24 | - | - | - | 11.2 |
| bb | 62 | 0 | 84.04 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.43 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 719 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 706 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 34 min, 2060 battles/h, about 0 min left (ends ~17:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.6 overall, first 100 11.3, last 100 10.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.35 | - | - | - | 10.6 |
| aa | 576 | 0 | 79.16 | -0.00 (12 robots) | ±0.01 | -0.01 .. +0.01 | 10.6 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.19 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.2 a battle over the last 24 (first 24: 13.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ce

**64 of 96 battles** (67%), 0 failed, 48 read back from an earlier run. Running 1 min, 689 battles/h, about 3 min left (ends ~17:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.8 overall, first 16 18.8, last 16 18.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 94.41 | - | - | - | 11.6 |
| ce | 16 | 0 | 98.86 | +0.00 (1 robots) | - | - | 18.8 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 16 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 32 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:36:27 start prep
16:36:30 progress pushed to origin claude/pc-locks81-progress (every 15 min)
16:38:13 prep exit=0 in 106 s
16:38:13 start livematch
16:38:13 watching livematch: 3 stop rule(s)
16:38:28 progress livematch: 1/124 (1%) battles, 255/h, ETA 29 min, 0 failed, skips 0.0/battle (last 100)
16:46:42 livematch exit=0 in 508 s
16:46:42 start lock
16:46:42 watching lock: 4 stop rule(s)
17:08:44 progress lock: 778/1152 (68%) battles, 2118/h, ETA 11 min, 0 failed, skips 10.8/battle (last 100), aa -0.00
17:20:27 lock exit=0 in 2025 s
17:20:27 start stage
17:20:29 stage exit=0 in 1 s
17:20:29 start lock-ce
17:20:29 watching lock-ce: 4 stop rule(s)
```
