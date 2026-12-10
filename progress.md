# Queue pc-locks65: progress

Updated 2026-12-10 11:37:31 PC time (11:37 UTC), runner pid 59888.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-sg0` done, exit 0 in 1 min
- `lock-sy2k` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 976 battles/h, about 0 min left (ends ~11:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 5.9, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.86 | - | - | - | 11.5 |
| bb | 62 | 0 | 84.15 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.47 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 593 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 580 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 29 min, 2614 battles/h, about 0 min left (ends ~11:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.8, last 100 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 80.66 | - | - | - | 10.8 |
| aa | 624 | 0 | 80.39 | -0.00 (13 robots) | ±0.00 | -0.01 .. +0.00 | 10.8 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.27 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.7 a battle over the last 24 (first 24: 14.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-sg0

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 5037 battles/h, about 0 min left (ends ~11:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 48 16.9, last 48 16.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 95.70 | - | - | - | 11.8 |
| sg0 | 48 | 0 | 96.74 | +0.00 (1 robots) | - | - | 16.9 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.7 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-sy2k

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3095 battles/h, about 0 min left (ends ~11:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.4 overall, first 48 18.4, last 48 18.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.53 | - | - | - | 11.0 |
| sy2k | 48 | 0 | 94.85 | +0.00 (1 robots) | - | - | 18.4 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.4 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:30:31 progress lock: 1068/1248 (86%) battles, 2745/h, ETA 4 min, 0 failed, skips 11.1/battle (last 100), aa -0.00
11:35:49 lock exit=0 in 1718 s
11:35:49 start stage
11:35:51 stage exit=0 in 2 s
11:35:51 start lock-sg0
11:35:51 watching lock-sg0: 4 stop rule(s)
11:36:25 lock-sg0 exit=0 in 34 s
11:36:25 start lock-sy2k
11:36:25 watching lock-sy2k: 4 stop rule(s)
11:37:21 lock-sy2k exit=0 in 55 s
11:37:21 start gate
11:37:23 gate exit=0 in 2 s
11:37:23 start pr
11:37:31 pr exit=0 in 7 s
11:37:31 ALLDONE
```
