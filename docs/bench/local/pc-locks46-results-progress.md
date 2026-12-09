# Queue pc-locks46: progress

Updated 2026-12-01 23:06:48 PC time (23:06 UTC), runner pid 102916.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-pk` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 918 battles/h, about 0 min left (ends ~22:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 100 5.3, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.87 | - | - | - | 10.0 |
| bb | 62 | 0 | 84.74 | +0.38 (31 robots) | ±0.06 | +0.28 .. +0.47 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 389 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 376 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 29 min, 2552 battles/h, about 0 min left (ends ~23:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 12.3, last 100 10.0; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 80.84 | - | - | - | 10.8 |
| aa | 624 | 0 | 80.50 | -0.00 (13 robots) | ±0.01 | -0.01 .. +0.00 | 10.6 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.34 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.7 a battle over the last 24 (first 24: 13.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pk

**80 of 96 battles** (83%), 0 failed, 48 read back from an earlier run. Running 4 min, 436 battles/h, about 2 min left (ends ~23:09 PC time). Last battle 1 min ago.
Skipped turns a battle: 15.2 overall, first 32 15.2, last 32 15.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 98.50 | - | - | - | 11.8 |
| pk | 32 | 0 | 99.99 | +0.00 (1 robots) | - | - | 15.2 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 80 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.0 a battle over the last 24 (first 24: 15.5) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 16 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:23:20 start prep
22:23:22 progress pushed to origin claude/pc-locks46-progress (every 15 min)
22:24:55 prep exit=0 in 95 s
22:24:55 start livematch
22:24:55 watching livematch: 3 stop rule(s)
22:25:21 progress livematch: 10/124 (8%) battles, 1428/h, ETA 5 min, 0 failed, skips 5.8/battle (last 100), bb +0.08
22:33:02 livematch exit=0 in 486 s
22:33:02 start lock
22:33:02 watching lock: 4 stop rule(s)
22:55:41 progress lock: 998/1248 (80%) battles, 2643/h, ETA 6 min, 0 failed, skips 11.3/battle (last 100), aa -0.00
23:02:22 lock exit=0 in 1760 s
23:02:22 start stage
23:02:24 stage exit=0 in 1 s
23:02:24 start lock-pk
23:02:24 watching lock-pk: 4 stop rule(s)
```
