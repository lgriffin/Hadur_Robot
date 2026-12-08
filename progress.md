# Queue pc-locks55: progress

Updated 2026-12-08 08:56:37 PC time (08:56 UTC), runner pid 136260.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 33 min
- `stage` done, exit 0 in 0 min
- `lock-mtky` done, exit 0 in 1 min
- `lock-pl` done, exit 0 in 1 min
- `lock-cx` done, exit 0 in 5 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 923 battles/h, about 0 min left (ends ~08:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.6, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.61 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.42 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.48 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 542 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 529 h before this step started: check it is not stale

### lock

**1632 of 1632 battles** (100%), 0 failed. Running 33 min, 2956 battles/h, about 0 min left (ends ~08:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 12.7, last 100 11.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 816 | 0 | 82.23 | - | - | - | 11.4 |
| aa | 816 | 0 | 82.18 | -0.00 (17 robots) | ±0.01 | -0.01 .. +0.01 | 11.6 |

APS = mean difference over the robots read x 17 panel robots / 1217 pairings.
A/A: aa - c -0.06 pts over 17 robots; 1% band ±0.41 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1632 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 15.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-mtky

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3682 battles/h, about 0 min left (ends ~08:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.0 overall, first 48 18.0, last 48 18.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 94.70 | - | - | - | 11.8 |
| mtky | 48 | 0 | 97.95 | +0.00 (1 robots) | - | - | 18.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.9 a battle over the last 24 (first 24: 19.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pl

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3571 battles/h, about 0 min left (ends ~08:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.1 overall, first 48 15.1, last 48 15.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 89.64 | - | - | - | 11.5 |
| pl | 48 | 0 | 91.06 | +0.00 (1 robots) | - | - | 15.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.3 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cx

**288 of 288 battles** (100%), 0 failed, 144 read back from an earlier run. Running 5 min, 1819 battles/h, about 0 min left (ends ~08:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.4 overall, first 100 13.0, last 100 11.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 89.13 | - | - | - | 11.7 |
| cx | 144 | 0 | 93.34 | +0.01 (3 robots) | ±0.01 | +0.00 .. +0.02 | 12.4 |

APS = mean difference over the robots read x 3 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.9 a battle over the last 24 (first 24: 17.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:50:07 stage exit=0 in 3 s
08:50:07 start lock-mtky
08:50:07 watching lock-mtky: 4 stop rule(s)
08:50:54 lock-mtky exit=0 in 46 s
08:50:54 start lock-pl
08:50:54 watching lock-pl: 4 stop rule(s)
08:51:43 lock-pl exit=0 in 48 s
08:51:43 start lock-cx
08:51:43 watching lock-cx: 4 stop rule(s)
08:56:28 lock-cx exit=0 in 285 s
08:56:28 start gate
08:56:30 gate exit=0 in 1 s
08:56:30 start pr
08:56:37 pr exit=0 in 7 s
08:56:37 ALLDONE
```
