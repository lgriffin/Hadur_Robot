# Queue pc-locks66: progress

Updated 2026-12-10 12:18:50 PC time (12:18 UTC), runner pid 137524.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-ah2` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 894 battles/h, about 0 min left (ends ~11:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.4, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.00 | - | - | - | 11.8 |
| bb | 62 | 0 | 83.13 | +0.31 (31 robots) | ±0.06 | +0.21 .. +0.40 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 594 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 581 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 30 min, 2337 battles/h, about 0 min left (ends ~12:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 11.6, last 100 4.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 77.84 | - | - | - | 7.5 |
| aa | 576 | 0 | 78.15 | +0.00 (12 robots) | ±0.01 | -0.01 .. +0.01 | 7.6 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.31 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 4.1 a battle over the last 24 (first 24: 12.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ah2

**76 of 96 battles** (79%), 0 failed, 48 read back from an earlier run. Running 1 min, 1925 battles/h, about 1 min left (ends ~12:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.5 overall, first 28 2.5, last 28 2.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 73.64 | - | - | - | 6.8 |
| ah2 | 28 | 0 | 86.88 | +0.01 (1 robots) | - | - | 2.5 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 76 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 2.5 a battle over the last 24 (first 24: 1.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 20 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:38:22 start prep
11:38:25 progress pushed to origin claude/pc-locks66-progress (every 15 min)
11:40:02 prep exit=0 in 100 s
11:40:02 start livematch
11:40:02 watching livematch: 3 stop rule(s)
11:40:23 progress livematch: 4/124 (3%) battles, 680/h, ETA 11 min, 0 failed, skips 3.5/battle (last 100), bb +0.24
11:48:21 livematch exit=0 in 499 s
11:48:21 start lock
11:48:21 watching lock: 4 stop rule(s)
12:10:45 progress lock: 929/1152 (81%) battles, 2489/h, ETA 5 min, 0 failed, skips 5.2/battle (last 100), aa +0.00
12:17:56 lock exit=0 in 1774 s
12:17:56 start stage
12:17:58 stage exit=0 in 1 s
12:17:58 start lock-ah2
12:17:58 watching lock-ah2: 4 stop rule(s)
```
