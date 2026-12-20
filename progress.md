# Queue pc-locks91: progress

Updated 2026-12-20 08:33:36 PC time (08:33 UTC), runner pid 174180.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 47 min
- `stage` done, exit 0 in 0 min
- `lock-pw` done, exit 0 in 5 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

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

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 5 min, 618 battles/h, about 0 min left (ends ~08:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 35.4 overall, first 48 35.4, last 48 35.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 72.79 | - | - | - | 33.0 |
| pw | 48 | 0 | 77.33 | +0.00 (1 robots) | - | - | 35.4 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 33.5 a battle over the last 24 (first 24: 37.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:42:12 livematch exit=0 in 506 s
07:42:12 start lock
07:42:12 watching lock: 4 stop rule(s)
08:04:16 progress lock: 612/1248 (49%) battles, 1664/h, ETA 23 min, 0 failed, skips 20.8/battle (last 100), aa +0.00
08:28:45 lock exit=0 in 2792 s
08:28:45 start stage
08:28:46 stage exit=0 in 1 s
08:28:46 start lock-pw
08:28:46 watching lock-pw: 4 stop rule(s)
08:33:26 lock-pw exit=0 in 279 s
08:33:26 start gate
08:33:28 gate exit=0 in 2 s
08:33:28 start pr
08:33:36 pr exit=0 in 7 s
08:33:36 ALLDONE
```
