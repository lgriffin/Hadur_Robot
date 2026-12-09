# Queue pc-locks60: progress

Updated 2026-12-09 03:51:15 PC time (03:51 UTC), runner pid 93412.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 28 min
- `stage` done, exit 0 in 0 min
- `lock-cv` done, exit 0 in 1 min
- `lock-kd54` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 904 battles/h, about 0 min left (ends ~03:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.06 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.63 | +0.40 (31 robots) | ±0.07 | +0.30 .. +0.50 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 562 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 549 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 28 min, 2680 battles/h, about 0 min left (ends ~03:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.0 overall, first 100 12.0, last 100 11.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 80.78 | - | - | - | 11.0 |
| aa | 624 | 0 | 80.39 | -0.00 (13 robots) | ±0.01 | -0.01 .. +0.00 | 11.0 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.39 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cv

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4108 battles/h, about 0 min left (ends ~03:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.5 overall, first 48 22.5, last 48 22.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 92.54 | - | - | - | 11.2 |
| cv | 48 | 0 | 99.96 | +0.01 (1 robots) | - | - | 22.5 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 19.2 a battle over the last 24 (first 24: 25.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kd54

**48 of 96 battles** (50%), 0 failed, 48 read back from an earlier run. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 95.40 | - | - | - | 11.5 |
| kd54 | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 48 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:14:10 start livematch
03:14:10 watching livematch: 3 stop rule(s)
03:14:50 progress livematch: 18/124 (15%) battles, 1611/h, ETA 4 min, 0 failed, skips 4.7/battle (last 100), bb +0.26
03:22:24 livematch exit=0 in 493 s
03:22:24 start lock
03:22:24 watching lock: 4 stop rule(s)
03:45:11 progress lock: 1032/1248 (83%) battles, 2719/h, ETA 5 min, 0 failed, skips 11.1/battle (last 100), aa -0.00
03:50:21 lock exit=0 in 1676 s
03:50:21 start stage
03:50:23 stage exit=0 in 1 s
03:50:23 start lock-cv
03:50:23 watching lock-cv: 4 stop rule(s)
03:51:05 lock-cv exit=0 in 42 s
03:51:05 start lock-kd54
03:51:05 watching lock-kd54: 4 stop rule(s)
```
