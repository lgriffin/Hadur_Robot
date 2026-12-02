# Queue pc-locks47: progress

Updated 2026-12-02 16:45:56 PC time (16:45 UTC), runner pid 15612.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-pmx` done, exit 0 in 1 min
- `lock-zl` done, exit 0 in 1 min
- `gate` failed, exit 1 in 0 min
- `pr` skipped

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 927 battles/h, about 0 min left (ends ~16:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 4.9, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.27 | - | - | - | 10.0 |
| bb | 62 | 0 | 84.17 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.47 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 406 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 393 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 30 min, 2682 battles/h, about 0 min left (ends ~16:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.8, last 100 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 80.53 | - | - | - | 10.8 |
| aa | 672 | 0 | 81.01 | +0.01 (14 robots) | ±0.00 | -0.00 .. +0.01 | 10.8 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.49 pts over 14 robots; 1% band ±0.45 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.5 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pmx

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4538 battles/h, about 0 min left (ends ~16:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.0 overall, first 48 17.0, last 48 17.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 85.43 | - | - | - | 10.9 |
| pmx | 48 | 0 | 97.65 | +0.01 (1 robots) | - | - | 17.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.5 a battle over the last 24 (first 24: 18.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-zl

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3119 battles/h, about 0 min left (ends ~16:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.6 overall, first 48 16.6, last 48 16.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 96.05 | - | - | - | 11.0 |
| zl | 48 | 0 | 98.39 | +0.00 (1 robots) | - | - | 16.6 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.7 a battle over the last 24 (first 24: 18.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:14:01 watching lock: 4 stop rule(s)
16:37:02 progress lock: 1027/1344 (76%) battles, 2678/h, ETA 7 min, 0 failed, skips 10.7/battle (last 100), aa +0.01
16:44:20 lock exit=0 in 1818 s
16:44:20 start stage
16:44:22 stage exit=0 in 1 s
16:44:22 start lock-pmx
16:44:22 watching lock-pmx: 4 stop rule(s)
16:45:00 lock-pmx exit=0 in 38 s
16:45:00 start lock-zl
16:45:00 watching lock-zl: 4 stop rule(s)
16:45:55 lock-zl exit=0 in 55 s
16:45:55 start gate
16:45:56 gate exit=1 in 1 s
16:45:56 skip pr (after gate, which has not finished exit=0)
16:45:56 ALLDONE
```
