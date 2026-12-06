# Queue pc-locks54: progress

Updated 2026-12-06 19:07:42 PC time (19:07 UTC), runner pid 122188.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 24 min
- `stage` done, exit 0 in 0 min
- `lock-ta` done, exit 0 in 12 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 918 battles/h, about 0 min left (ends ~18:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.0, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.95 | - | - | - | 10.0 |
| bb | 62 | 0 | 84.40 | +0.37 (31 robots) | ±0.07 | +0.26 .. +0.47 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 505 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 492 h before this step started: check it is not stale

### lock

**1728 of 1728 battles** (100%), 0 failed. Running 24 min, 4310 battles/h, about 0 min left (ends ~18:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.4 overall, first 100 15.2, last 100 12.9; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 864 | 0 | 96.75 | - | - | - | 13.2 |
| aa | 864 | 0 | 96.69 | -0.00 (36 robots) | ±0.00 | -0.01 .. +0.00 | 13.6 |

APS = mean difference over the robots read x 36 panel robots / 1217 pairings.
A/A: aa - c -0.06 pts over 36 robots; 1% band ±0.40 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1728 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.3 a battle over the last 24 (first 24: 17.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ta

**1728 of 1728 battles** (100%), 0 failed, 864 read back from an earlier run. Running 12 min, 4294 battles/h, about 0 min left (ends ~19:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.1 overall, first 100 13.8, last 100 12.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 864 | 0 | 96.75 | - | - | - | 13.2 |
| ta | 864 | 0 | 96.98 | +0.01 (36 robots) | ±0.01 | -0.00 .. +0.02 | 13.1 |

APS = mean difference over the robots read x 36 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1728 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.7 a battle over the last 24 (first 24: 17.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:31:14 livematch exit=0 in 486 s
18:31:14 start lock
18:31:14 watching lock: 4 stop rule(s)
18:53:47 progress lock: 1644/1728 (95%) battles, 4375/h, ETA 1 min, 0 failed, skips 12.9/battle (last 100), aa -0.00
18:55:18 lock exit=0 in 1443 s
18:55:18 start stage
18:55:29 stage exit=0 in 11 s
18:55:29 start lock-ta
18:55:29 watching lock-ta: 4 stop rule(s)
19:07:34 lock-ta exit=0 in 724 s
19:07:34 start gate
19:07:36 gate exit=0 in 1 s
19:07:36 start pr
19:07:42 pr exit=0 in 6 s
19:07:42 ALLDONE
```
