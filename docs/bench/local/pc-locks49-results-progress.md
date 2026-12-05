# Queue pc-locks49: progress

Updated 2026-12-05 13:33:55 PC time (13:33 UTC), runner pid 116544.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-kd30` running
- `lock-kro` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 952 battles/h, about 0 min left (ends ~13:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.2 overall, first 100 5.2, last 100 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.78 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.59 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 475 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 462 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 29 min, 2779 battles/h, about 0 min left (ends ~13:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.5, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 80.30 | - | - | - | 10.7 |
| aa | 672 | 0 | 80.49 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 10.8 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.19 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.0 a battle over the last 24 (first 24: 13.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kd30

**48 of 96 battles** (50%), 0 failed, 48 read back from an earlier run. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 88.26 | - | - | - | 11.1 |
| kd30 | 0 | 0 | - | - | - | - | - |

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
12:54:29 start prep
12:54:31 progress pushed to origin claude/pc-locks49-progress (every 15 min)
12:56:54 prep exit=0 in 145 s
12:56:54 start livematch
12:56:54 watching livematch: 3 stop rule(s)
12:57:31 progress livematch: 15/124 (12%) battles, 1490/h, ETA 4 min, 0 failed, skips 5.5/battle (last 100), bb +0.23
13:04:43 livematch exit=0 in 468 s
13:04:43 start lock
13:04:43 watching lock: 4 stop rule(s)
13:27:52 progress lock: 1122/1344 (83%) battles, 2910/h, ETA 5 min, 0 failed, skips 10.7/battle (last 100), aa +0.00
13:33:44 lock exit=0 in 1741 s
13:33:44 start stage
13:33:46 stage exit=0 in 1 s
13:33:46 start lock-kd30
13:33:46 watching lock-kd30: 4 stop rule(s)
```
