# Queue pc-locks86: progress

Updated 2026-12-16 09:12:33 PC time (09:12 UTC), runner pid 140892.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-cf` done, exit 0 in 2 min
- `lock-ed` done, exit 0 in 1 min
- `lock-sfi` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 876 battles/h, about 0 min left (ends ~08:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.7, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.31 | - | - | - | 10.7 |
| bb | 62 | 0 | 83.79 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 735 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 722 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 30 min, 2654 battles/h, about 0 min left (ends ~09:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 11.8, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 80.88 | - | - | - | 11.1 |
| aa | 672 | 0 | 80.58 | -0.00 (14 robots) | ±0.00 | -0.01 .. +0.00 | 11.1 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c -0.30 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.0 a battle over the last 24 (first 24: 13.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cf

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 2 min, 3129 battles/h, about 0 min left (ends ~09:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 96 13.6, last 96 13.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 90.21 | - | - | - | 11.4 |
| cf | 96 | 0 | 90.63 | +0.00 (2 robots) | ±0.01 | -0.01 .. +0.01 | 13.6 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.1 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ed

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 1 min, 4524 battles/h, about 0 min left (ends ~09:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 96 16.9, last 96 16.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 89.61 | - | - | - | 11.8 |
| ed | 96 | 0 | 89.29 | -0.00 (2 robots) | ±0.00 | -0.00 .. +0.00 | 16.9 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.1 a battle over the last 24 (first 24: 19.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-sfi

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 2808 battles/h, about 0 min left (ends ~09:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.3 overall, first 48 18.3, last 48 18.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 88.08 | - | - | - | 11.0 |
| sfi | 48 | 0 | 90.40 | +0.00 (1 robots) | - | - | 18.3 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.2 a battle over the last 24 (first 24: 20.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:08:14 stage exit=0 in 3 s
09:08:14 start lock-cf
09:08:14 watching lock-cf: 4 stop rule(s)
09:10:04 lock-cf exit=0 in 110 s
09:10:04 start lock-ed
09:10:04 watching lock-ed: 4 stop rule(s)
09:11:21 lock-ed exit=0 in 76 s
09:11:21 start lock-sfi
09:11:21 watching lock-sfi: 4 stop rule(s)
09:12:23 lock-sfi exit=0 in 61 s
09:12:23 start gate
09:12:25 gate exit=0 in 2 s
09:12:25 start pr
09:12:33 pr exit=0 in 8 s
09:12:33 ALLDONE
```
