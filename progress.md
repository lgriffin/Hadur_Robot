# Queue pc-locks72: progress

Updated 2026-12-11 13:21:51 PC time (13:21 UTC), runner pid 143452.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-cx` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~12:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.0, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.77 | - | - | - | 11.0 |
| bb | 62 | 0 | 84.69 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.49 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 619 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 606 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 30 min, 2503 battles/h, about 0 min left (ends ~13:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 11.8, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 77.96 | - | - | - | 10.7 |
| aa | 624 | 0 | 77.56 | -0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 10.7 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.40 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 13.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cx

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3257 battles/h, about 0 min left (ends ~13:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.9 overall, first 48 15.9, last 48 15.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 92.14 | - | - | - | 11.0 |
| cx | 48 | 0 | 96.66 | +0.00 (1 robots) | - | - | 15.9 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.8 a battle over the last 24 (first 24: 16.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:50:52 livematch exit=0 in 509 s
12:50:52 start lock
12:50:52 watching lock: 4 stop rule(s)
13:13:01 progress lock: 943/1248 (76%) battles, 2555/h, ETA 7 min, 0 failed, skips 10.7/battle (last 100), aa -0.00
13:20:47 lock exit=0 in 1795 s
13:20:47 start stage
13:20:49 stage exit=0 in 1 s
13:20:49 start lock-cx
13:20:49 watching lock-cx: 4 stop rule(s)
13:21:42 lock-cx exit=0 in 53 s
13:21:42 start gate
13:21:44 gate exit=0 in 1 s
13:21:44 start pr
13:21:51 pr exit=0 in 6 s
13:21:51 ALLDONE
```
