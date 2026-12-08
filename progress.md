# Queue pc-locks57: progress

Updated 2026-12-08 22:17:50 PC time (22:17 UTC), runner pid 144760.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 33 min
- `stage` done, exit 0 in 0 min
- `lock-cx` done, exit 0 in 3 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 920 battles/h, about 0 min left (ends ~21:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 100 5.1, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.59 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.56 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 556 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 543 h before this step started: check it is not stale

### lock

**1536 of 1536 battles** (100%), 0 failed. Running 33 min, 2800 battles/h, about 0 min left (ends ~22:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.3 overall, first 100 12.1, last 100 11.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 768 | 0 | 81.73 | - | - | - | 11.3 |
| aa | 768 | 0 | 81.64 | -0.00 (16 robots) | ±0.00 | -0.01 .. +0.01 | 11.3 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.
A/A: aa - c -0.09 pts over 16 robots; 1% band ±0.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1536 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.4 a battle over the last 24 (first 24: 13.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cx

**480 of 480 battles** (100%), 0 failed, 240 read back from an earlier run. Running 3 min, 4280 battles/h, about 0 min left (ends ~22:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.2 overall, first 100 14.4, last 100 12.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 240 | 0 | 89.37 | - | - | - | 11.6 |
| cx | 240 | 0 | 94.20 | +0.02 (5 robots) | ±0.00 | +0.01 .. +0.03 | 13.2 |

APS = mean difference over the robots read x 5 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 480 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.1 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:41:29 livematch exit=0 in 485 s
21:41:29 start lock
21:41:29 watching lock: 4 stop rule(s)
22:03:58 progress lock: 1107/1536 (72%) battles, 2957/h, ETA 9 min, 0 failed, skips 11.1/battle (last 100), aa -0.00
22:14:14 lock exit=0 in 1964 s
22:14:14 start stage
22:14:18 stage exit=0 in 3 s
22:14:18 start lock-cx
22:14:18 watching lock-cx: 4 stop rule(s)
22:17:40 lock-cx exit=0 in 202 s
22:17:40 start gate
22:17:42 gate exit=0 in 1 s
22:17:42 start pr
22:17:50 pr exit=0 in 7 s
22:17:50 ALLDONE
```
