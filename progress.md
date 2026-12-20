# Queue pc-locks91: progress

Updated 2026-12-20 08:32:33 PC time (08:32 UTC), runner pid 174180.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 47 min
- `stage` done, exit 0 in 0 min
- `lock-pw` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 881 battles/h, about 0 min left (ends ~07:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.7, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.47 | - | - | - | 10.7 |
| bb | 62 | 0 | 83.72 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 830 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 817 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 47 min, 1562 battles/h, about 0 min left (ends ~08:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.3 overall, first 100 22.2, last 100 21.0; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 82.79 | - | - | - | 21.4 |
| aa | 624 | 0 | 83.07 | +0.00 (13 robots) | ±0.00 | -0.00 .. +0.01 | 21.2 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.28 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 24.6 a battle over the last 24 (first 24: 22.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pw

**80 of 96 battles** (83%), 0 failed, 48 read back from an earlier run. Running 4 min, 508 battles/h, about 2 min left (ends ~08:34 PC time). Last battle 1 min ago.
Skipped turns a battle: 37.1 overall, first 32 37.1, last 32 37.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 72.79 | - | - | - | 33.0 |
| pw | 32 | 0 | 77.31 | +0.00 (1 robots) | - | - | 37.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 80 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 36.7 a battle over the last 24 (first 24: 37.3) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 16 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:31:57 start prep
07:32:00 progress pushed to origin claude/pc-locks91-progress (every 15 min)
07:33:45 prep exit=0 in 107 s
07:33:45 start livematch
07:33:45 watching livematch: 3 stop rule(s)
07:33:58 progress livematch: 1/124 (1%) battles, 275/h, ETA 27 min, 0 failed, skips 0.0/battle (last 100)
07:42:12 livematch exit=0 in 506 s
07:42:12 start lock
07:42:12 watching lock: 4 stop rule(s)
08:04:16 progress lock: 612/1248 (49%) battles, 1664/h, ETA 23 min, 0 failed, skips 20.8/battle (last 100), aa +0.00
08:28:45 lock exit=0 in 2792 s
08:28:45 start stage
08:28:46 stage exit=0 in 1 s
08:28:46 start lock-pw
08:28:46 watching lock-pw: 4 stop rule(s)
```
