# Queue pc-locks43: progress

Updated 2026-11-30 09:27:05 PC time (09:27 UTC), runner pid 34276.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 37 min
- `stage` done, exit 0 in 0 min
- `lock-x0` done, exit 0 in 2 min
- `lock-sfr` done, exit 0 in 1 min
- `lock-stp` done, exit 0 in 2 min
- `lock-zl` done, exit 0 in 1 min
- `lock-ty` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 919 battles/h, about 0 min left (ends ~08:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.0 overall, first 100 5.0, last 100 5.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.16 | - | - | - | 9.7 |
| bb | 62 | 0 | 84.58 | +0.39 (31 robots) | ±0.07 | +0.29 .. +0.50 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 351 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 338 h before this step started: check it is not stale

### lock

**1824 of 1824 battles** (100%), 0 failed. Running 37 min, 2906 battles/h, about 0 min left (ends ~09:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 13.0, last 100 11.5; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 912 | 0 | 82.05 | - | - | - | 11.4 |
| aa | 912 | 0 | 81.86 | -0.00 (19 robots) | ±0.01 | -0.01 .. +0.01 | 11.5 |

APS = mean difference over the robots read x 19 panel robots / 1217 pairings.
A/A: aa - c -0.19 pts over 19 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1824 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 16.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-x0

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 2 min, 3768 battles/h, about 0 min left (ends ~09:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.2 overall, first 96 15.2, last 96 15.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 74.55 | - | - | - | 11.3 |
| x0 | 96 | 0 | 78.26 | +0.01 (2 robots) | ±0.00 | +0.00 .. +0.01 | 15.2 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.8 a battle over the last 24 (first 24: 17.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-sfr

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 5569 battles/h, about 0 min left (ends ~09:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.0 overall, first 48 17.0, last 48 17.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 87.31 | - | - | - | 11.4 |
| sfr | 48 | 0 | 92.81 | +0.00 (1 robots) | - | - | 17.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.8 a battle over the last 24 (first 24: 18.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-stp

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 2 min, 3773 battles/h, about 0 min left (ends ~09:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.0 overall, first 96 15.0, last 96 15.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 93.85 | - | - | - | 12.1 |
| stp | 96 | 0 | 94.35 | +0.00 (2 robots) | ±0.00 | -0.00 .. +0.00 | 15.0 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.7 a battle over the last 24 (first 24: 17.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-zl

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 1 min, 4500 battles/h, about 0 min left (ends ~09:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.5 overall, first 96 14.5, last 96 14.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 86.08 | - | - | - | 11.3 |
| zl | 96 | 0 | 86.22 | +0.00 (2 robots) | ±0.01 | -0.01 .. +0.01 | 14.5 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.4 a battle over the last 24 (first 24: 17.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ty

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 1 min, 5106 battles/h, about 0 min left (ends ~09:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.5 overall, first 96 16.5, last 96 16.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 94.52 | - | - | - | 11.7 |
| ty | 96 | 0 | 95.18 | +0.00 (2 robots) | ±0.00 | +0.00 .. +0.00 | 16.5 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.1 a battle over the last 24 (first 24: 17.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:22:59 lock-sfr exit=0 in 31 s
09:22:59 start lock-stp
09:22:59 watching lock-stp: 4 stop rule(s)
09:24:31 lock-stp exit=0 in 91 s
09:24:31 start lock-zl
09:24:31 watching lock-zl: 4 stop rule(s)
09:25:48 lock-zl exit=0 in 76 s
09:25:48 start lock-ty
09:25:48 watching lock-ty: 4 stop rule(s)
09:26:56 lock-ty exit=0 in 67 s
09:26:56 start gate
09:26:57 gate exit=0 in 1 s
09:26:57 start pr
09:27:05 pr exit=0 in 7 s
09:27:05 ALLDONE
```
