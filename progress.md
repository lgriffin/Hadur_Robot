# Queue pc-locks41: progress

Updated 2026-11-29 05:06:29 PC time (05:06 UTC), runner pid 15140.

- `prep` done, exit 0 in 7 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 1.6 h
- `stage` done, exit 0 in 0 min
- `lock-fgp` done, exit 0 in 13 min
- `lock-rbx4` done, exit 0 in 2 min
- `lock-dn` done, exit 0 in 2 min
- `lock-pm` done, exit 0 in 1 min
- `lock-pmx` done, exit 0 in 1 min
- `lock-x0` done, exit 0 in 1 min
- `lock-cpl` done, exit 0 in 1 min
- `lock-pb` done, exit 0 in 3 min
- `lock-mt` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 913 battles/h, about 0 min left (ends ~03:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.86 | - | - | - | 10.2 |
| bb | 62 | 0 | 84.22 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.45 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 321 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 308 h before this step started: check it is not stale

### lock

**1536 of 1536 battles** (100%), 0 failed. Running 1.6 h, 932 battles/h, about 0 min left (ends ~04:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.5, last 100 11.0; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 768 | 0 | 74.02 | - | - | - | 10.8 |
| aa | 768 | 0 | 73.76 | -0.00 (16 robots) | ±0.00 | -0.01 .. +0.00 | 10.9 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.
A/A: aa - c -0.26 pts over 16 robots; 1% band ±0.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1536 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.3 a battle over the last 24 (first 24: 13.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-fgp

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 13 min, 216 battles/h, about 0 min left (ends ~04:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.0 overall, first 48 10.0, last 48 10.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 32.09 | - | - | - | 8.6 |
| fgp | 48 | 0 | 38.61 | +0.01 (1 robots) | - | - | 10.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-rbx4

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 2 min, 1166 battles/h, about 0 min left (ends ~04:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.0 overall, first 48 15.0, last 48 15.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 98.08 | - | - | - | 11.1 |
| rbx4 | 48 | 0 | 97.46 | -0.00 (1 robots) | - | - | 15.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-dn

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 2 min, 3283 battles/h, about 0 min left (ends ~04:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.2 overall, first 96 13.2, last 96 13.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 79.19 | - | - | - | 11.3 |
| dn | 96 | 0 | 79.92 | +0.00 (2 robots) | ±0.01 | -0.01 .. +0.01 | 13.2 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pm

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4249 battles/h, about 0 min left (ends ~04:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.7 overall, first 48 15.7, last 48 15.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 86.33 | - | - | - | 10.7 |
| pm | 48 | 0 | 97.50 | +0.01 (1 robots) | - | - | 15.7 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pmx

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 1 min, 4111 battles/h, about 0 min left (ends ~05:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 96 13.6, last 96 13.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 84.06 | - | - | - | 10.7 |
| pmx | 96 | 0 | 88.15 | +0.01 (2 robots) | ±0.00 | +0.01 .. +0.01 | 13.6 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-x0

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3257 battles/h, about 0 min left (ends ~05:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.4 overall, first 48 15.4, last 48 15.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 78.54 | - | - | - | 10.5 |
| x0 | 48 | 0 | 81.90 | +0.00 (1 robots) | - | - | 15.4 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-cpl

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 2540 battles/h, about 0 min left (ends ~05:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.5 overall, first 48 13.5, last 48 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 90.16 | - | - | - | 11.2 |
| cpl | 48 | 0 | 91.56 | +0.00 (1 robots) | - | - | 13.5 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pb

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 3 min, 917 battles/h, about 0 min left (ends ~05:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.9 overall, first 48 11.9, last 48 11.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 85.55 | - | - | - | 11.0 |
| pb | 48 | 0 | 87.24 | +0.00 (1 robots) | - | - | 11.9 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-mt

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4523 battles/h, about 0 min left (ends ~05:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.8 overall, first 48 18.8, last 48 18.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 90.49 | - | - | - | 10.9 |
| mt | 48 | 0 | 91.94 | +0.00 (1 robots) | - | - | 18.8 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:01:25 lock-x0 exit=0 in 53 s
05:01:25 start lock-cpl
05:01:25 watching lock-cpl: 3 stop rule(s)
05:02:34 lock-cpl exit=0 in 68 s
05:02:34 start lock-pb
05:02:34 watching lock-pb: 3 stop rule(s)
05:05:42 lock-pb exit=0 in 188 s
05:05:42 start lock-mt
05:05:42 watching lock-mt: 3 stop rule(s)
05:06:20 lock-mt exit=0 in 38 s
05:06:20 start gate
05:06:22 gate exit=0 in 1 s
05:06:22 start pr
05:06:29 pr exit=0 in 7 s
05:06:29 ALLDONE
```
