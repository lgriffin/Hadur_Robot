# Queue pc-locks76: progress

Updated 2026-12-13 10:53:48 PC time (10:53 UTC), runner pid 131468.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-ho` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 883 battles/h, about 0 min left (ends ~10:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.1, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.04 | - | - | - | 11.1 |
| bb | 62 | 0 | 83.88 | +0.35 (31 robots) | ±0.08 | +0.24 .. +0.47 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 665 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 652 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 30 min, 2509 battles/h, about 0 min left (ends ~10:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 12.3, last 100 10.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 78.01 | - | - | - | 10.7 |
| aa | 624 | 0 | 78.04 | +0.00 (13 robots) | ±0.00 | -0.01 .. +0.01 | 10.9 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.04 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 14.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ho

**63 of 96 battles** (66%), 0 failed, 48 read back from an earlier run. Running 0 min, 2438 battles/h, about 1 min left (ends ~10:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.0 overall, first 15 19.0, last 15 19.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 95.33 | - | - | - | 11.7 |
| ho | 15 | 0 | 95.79 | +0.00 (1 robots) | - | - | 19.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 63 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 15 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 33 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:13:23 start prep
10:13:25 progress pushed to origin claude/pc-locks76-progress (every 15 min)
10:15:08 prep exit=0 in 105 s
10:15:08 start livematch
10:15:08 watching livematch: 3 stop rule(s)
10:15:23 progress livematch: 1/124 (1%) battles, 239/h, ETA 31 min, 0 failed, skips 0.0/battle (last 100)
10:23:34 livematch exit=0 in 505 s
10:23:34 start lock
10:23:34 watching lock: 4 stop rule(s)
10:45:42 progress lock: 964/1248 (77%) battles, 2613/h, ETA 7 min, 0 failed, skips 11.2/battle (last 100), aa +0.00
10:53:24 lock exit=0 in 1790 s
10:53:24 start stage
10:53:26 stage exit=0 in 1 s
10:53:26 start lock-ho
10:53:26 watching lock-ho: 4 stop rule(s)
```
