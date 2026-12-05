# Queue pc-locks50: progress

Updated 2026-12-05 14:12:58 PC time (14:12 UTC), runner pid 102916.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 28 min
- `stage` done, exit 0 in 0 min
- `lock-kst` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 945 battles/h, about 0 min left (ends ~13:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.1 overall, first 100 5.0, last 100 5.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.28 | - | - | - | 9.7 |
| bb | 62 | 0 | 84.51 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.46 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 476 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 463 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 28 min, 2703 battles/h, about 0 min left (ends ~14:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 12.1, last 100 10.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 79.90 | - | - | - | 10.8 |
| aa | 624 | 0 | 79.78 | -0.00 (13 robots) | ±0.00 | -0.01 .. +0.00 | 10.6 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.11 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.6 a battle over the last 24 (first 24: 16.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kst

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4982 battles/h, about 0 min left (ends ~14:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.1 overall, first 48 19.1, last 48 19.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 92.21 | - | - | - | 11.5 |
| kst | 48 | 0 | 95.46 | +0.00 (1 robots) | - | - | 19.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 18.8 a battle over the last 24 (first 24: 19.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:44:31 livematch exit=0 in 472 s
13:44:31 start lock
13:44:31 watching lock: 4 stop rule(s)
14:07:23 progress lock: 1010/1248 (81%) battles, 2650/h, ETA 5 min, 0 failed, skips 10.7/battle (last 100), aa -0.00
14:12:13 lock exit=0 in 1662 s
14:12:13 start stage
14:12:15 stage exit=0 in 1 s
14:12:15 start lock-kst
14:12:15 watching lock-kst: 4 stop rule(s)
14:12:49 lock-kst exit=0 in 34 s
14:12:49 start gate
14:12:51 gate exit=0 in 1 s
14:12:51 start pr
14:12:58 pr exit=0 in 6 s
14:12:58 ALLDONE
```
