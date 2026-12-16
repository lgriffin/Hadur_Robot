# Queue pc-locks87: progress

Updated 2026-12-16 11:20:33 PC time (11:20 UTC), runner pid 175980.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 10 min
- `lock` done, exit 0 in 32 min
- `stage` done, exit 0 in 0 min
- `lock-pw` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 10 min, 763 battles/h, about 0 min left (ends ~10:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.2 overall, first 100 7.0, last 100 10.1; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.86 | - | - | - | 16.5 |
| bb | 62 | 0 | 84.43 | +0.37 (31 robots) | ±0.08 | +0.26 .. +0.49 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 737 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 724 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 32 min, 2318 battles/h, about 0 min left (ends ~11:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.8 overall, first 100 23.3, last 100 15.7; engine disables 54.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 79.03 | - | - | - | 19.0 |
| aa | 624 | 0 | 78.80 | -0.00 (13 robots) | ±0.00 | -0.01 .. +0.00 | 18.5 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.22 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.5 a battle over the last 24 (first 24: 23.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pw

**96 of 192 battles** (50%), 0 failed, 96 read back from an earlier run. Running 1 min. Last battle 1 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 81.35 | - | - | - | 16.4 |
| pw | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 96 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:33:00 start prep
10:33:54 progress pushed to origin claude/pc-locks87-progress (every 15 min)
10:38:03 prep exit=0 in 302 s
10:38:04 start livematch
10:38:04 watching livematch: 3 stop rule(s)
10:39:05 progress livematch: 21/124 (17%) battles, 1250/h, ETA 5 min, 0 failed, skips 6.0/battle (last 100), bb +0.29
10:47:49 livematch exit=0 in 585 s
10:47:49 start lock
10:47:49 watching lock: 4 stop rule(s)
11:09:24 progress lock: 854/1248 (68%) battles, 2376/h, ETA 10 min, 0 failed, skips 12.7/battle (last 100), aa -0.00
11:19:52 lock exit=0 in 1922 s
11:19:52 start stage
11:19:55 stage exit=0 in 2 s
11:19:55 start lock-pw
11:19:55 watching lock-pw: 4 stop rule(s)
```
