# Queue pc-locks51: progress

Updated 2026-12-06 09:42:21 PC time (09:42 UTC), runner pid 127980.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 37 min
- `stage` done, exit 0 in 0 min
- `lock-ty` done, exit 0 in 4 min
- `lock-kb` done, exit 0 in 1 min
- `lock-ky` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 944 battles/h, about 0 min left (ends ~08:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.1, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.72 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.32 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.47 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 495 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 482 h before this step started: check it is not stale

### lock

**1920 of 1920 battles** (100%), 0 failed. Running 37 min, 3034 battles/h, about 0 min left (ends ~09:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.3 overall, first 100 12.3, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 960 | 0 | 85.76 | - | - | - | 11.3 |
| aa | 960 | 0 | 85.56 | -0.00 (20 robots) | ±0.00 | -0.01 .. +0.00 | 11.4 |

APS = mean difference over the robots read x 20 panel robots / 1217 pairings.
A/A: aa - c -0.20 pts over 20 robots; 1% band ±0.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1920 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.5 a battle over the last 24 (first 24: 15.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ty

**576 of 576 battles** (100%), 0 failed, 288 read back from an earlier run. Running 4 min, 4657 battles/h, about 0 min left (ends ~09:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.4 overall, first 100 13.9, last 100 12.7; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 288 | 0 | 97.41 | - | - | - | 11.5 |
| ty | 288 | 0 | 98.07 | +0.00 (6 robots) | ±0.00 | -0.00 .. +0.01 | 13.4 |

APS = mean difference over the robots read x 6 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.8 a battle over the last 24 (first 24: 17.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kb

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3543 battles/h, about 0 min left (ends ~09:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.1 overall, first 48 17.1, last 48 17.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 91.97 | - | - | - | 11.0 |
| kb | 48 | 0 | 98.89 | +0.01 (1 robots) | - | - | 17.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.6 a battle over the last 24 (first 24: 18.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ky

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3221 battles/h, about 0 min left (ends ~09:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.2 overall, first 48 16.2, last 48 16.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 91.18 | - | - | - | 12.7 |
| ky | 48 | 0 | 94.93 | +0.00 (1 robots) | - | - | 16.2 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.0 a battle over the last 24 (first 24: 17.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:36:47 stage exit=0 in 5 s
09:36:47 start lock-ty
09:36:47 watching lock-ty: 4 stop rule(s)
09:40:29 lock-ty exit=0 in 222 s
09:40:29 start lock-kb
09:40:29 watching lock-kb: 4 stop rule(s)
09:41:18 lock-kb exit=0 in 48 s
09:41:18 start lock-ky
09:41:18 watching lock-ky: 4 stop rule(s)
09:42:12 lock-ky exit=0 in 53 s
09:42:12 start gate
09:42:14 gate exit=0 in 1 s
09:42:14 start pr
09:42:21 pr exit=0 in 7 s
09:42:21 ALLDONE
```
