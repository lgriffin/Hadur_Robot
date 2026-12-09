# Queue pc-locks64: progress

Updated 2026-12-09 18:48:05 PC time (18:48 UTC), runner pid 144300.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 27 min
- `stage` done, exit 0 in 0 min
- `lock-rv8` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 917 battles/h, about 0 min left (ends ~18:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 68.88 | - | - | - | 10.9 |
| bb | 62 | 0 | 84.48 | +0.40 (31 robots) | ±0.07 | +0.29 .. +0.50 | 0.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 576 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 564 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 27 min, 2566 battles/h, about 0 min left (ends ~18:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 12.7, last 100 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.85 | - | - | - | 11.3 |
| aa | 576 | 0 | 79.45 | -0.00 (12 robots) | ±0.00 | -0.01 .. -0.00 | 11.0 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.40 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.7 a battle over the last 24 (first 24: 16.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-rv8

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 5316 battles/h, about 0 min left (ends ~18:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.4 overall, first 48 18.4, last 48 18.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 94.78 | - | - | - | 11.5 |
| rv8 | 48 | 0 | 95.61 | +0.00 (1 robots) | - | - | 18.4 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.6 a battle over the last 24 (first 24: 21.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:12:26 start livematch
18:12:26 watching livematch: 3 stop rule(s)
18:12:38 progress livematch: 1/124 (1%) battles, 297/h, ETA 25 min, 0 failed, skips 2.0/battle (last 100)
18:20:33 livematch exit=0 in 487 s
18:20:33 start lock
18:20:33 watching lock: 4 stop rule(s)
18:43:01 progress lock: 986/1152 (86%) battles, 2632/h, ETA 4 min, 0 failed, skips 10.6/battle (last 100), aa -0.00
18:47:29 lock exit=0 in 1616 s
18:47:29 start stage
18:47:30 stage exit=0 in 1 s
18:47:30 start lock-rv8
18:47:30 watching lock-rv8: 4 stop rule(s)
18:48:03 lock-rv8 exit=0 in 32 s
18:48:03 start gate
18:48:05 gate exit=0 in 2 s
```
