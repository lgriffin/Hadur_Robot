# Queue pc-locks48: progress

Updated 2026-12-03 09:36:56 PC time (09:36 UTC), runner pid 88588.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-gl` done, exit 0 in 1 min
- `lock-zl` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 923 battles/h, about 0 min left (ends ~09:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.2 overall, first 100 4.6, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.80 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.42 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.47 | 0.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 423 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 410 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 30 min, 2668 battles/h, about 0 min left (ends ~09:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 11.8, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 80.36 | - | - | - | 11.3 |
| aa | 672 | 0 | 80.41 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 11.1 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.05 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 14.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-gl

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3151 battles/h, about 0 min left (ends ~09:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 48 17.3, last 48 17.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 85.53 | - | - | - | 11.7 |
| gl | 48 | 0 | 85.11 | -0.00 (1 robots) | - | - | 17.3 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.4 a battle over the last 24 (first 24: 20.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-zl

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3830 battles/h, about 0 min left (ends ~09:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.8 overall, first 48 19.8, last 48 19.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.77 | - | - | - | 12.3 |
| zl | 48 | 0 | 97.97 | +0.00 (1 robots) | - | - | 19.8 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 18.8 a battle over the last 24 (first 24: 20.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:27:17 progress lock: 1014/1344 (75%) battles, 2685/h, ETA 7 min, 0 failed, skips 10.9/battle (last 100), aa +0.00
09:35:04 lock exit=0 in 1827 s
09:35:04 start stage
09:35:06 stage exit=0 in 2 s
09:35:06 start lock-gl
09:35:06 watching lock-gl: 4 stop rule(s)
09:36:01 lock-gl exit=0 in 55 s
09:36:01 start lock-zl
09:36:01 watching lock-zl: 4 stop rule(s)
09:36:46 lock-zl exit=0 in 45 s
09:36:46 start gate
09:36:48 gate exit=0 in 1 s
09:36:48 start pr
09:36:56 pr exit=0 in 8 s
09:36:56 ALLDONE
```
