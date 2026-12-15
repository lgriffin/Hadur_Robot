# Queue pc-locks77: progress

Updated 2026-12-15 01:36:43 PC time (01:36 UTC), runner pid 147760.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 33 min
- `stage` done, exit 0 in 0 min
- `lock-fq` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 883 battles/h, about 0 min left (ends ~01:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.1, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.09 | - | - | - | 11.1 |
| bb | 62 | 0 | 84.65 | +0.37 (31 robots) | ±0.08 | +0.26 .. +0.49 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 703 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 690 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 33 min, 2316 battles/h, about 0 min left (ends ~01:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.1, last 100 10.7; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 76.22 | - | - | - | 10.9 |
| aa | 624 | 0 | 76.15 | -0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 10.8 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.07 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 13.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-fq

**95 of 96 battles** (99%), 0 failed, 48 read back from an earlier run. Running 2 min, 1242 battles/h, about 0 min left (ends ~01:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.1 overall, first 47 12.1, last 47 12.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 69.57 | - | - | - | 11.1 |
| fq | 47 | 0 | 73.01 | +0.00 (1 robots) | - | - | 12.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 95 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.5 a battle over the last 24 (first 24: 12.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:51:14 start prep
00:51:16 progress pushed to origin claude/pc-locks77-progress (every 15 min)
00:53:05 prep exit=0 in 110 s
00:53:05 start livematch
00:53:05 watching livematch: 3 stop rule(s)
00:53:15 progress livematch: 0/124 (0%) battles, 0 failed
01:01:30 livematch exit=0 in 505 s
01:01:30 start lock
01:01:30 watching lock: 4 stop rule(s)
01:23:34 progress lock: 829/1248 (66%) battles, 2255/h, ETA 11 min, 0 failed, skips 10.7/battle (last 100), aa +0.00
01:34:26 lock exit=0 in 1975 s
01:34:26 start stage
01:34:27 stage exit=0 in 1 s
01:34:27 start lock-fq
01:34:27 watching lock-fq: 4 stop rule(s)
```
