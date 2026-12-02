# Queue pc-locks47: progress

Updated 2026-12-02 19:27:58 PC time (19:27 UTC), runner pid 113464.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-pmx` done, exit 0 in 1 min
- `lock-zl` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 914 battles/h, about 0 min left (ends ~18:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.2, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.30 | - | - | - | 10.2 |
| bb | 62 | 0 | 84.56 | +0.39 (31 robots) | ±0.07 | +0.29 .. +0.49 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 409 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 396 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 30 min, 2680 battles/h, about 0 min left (ends ~19:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.9, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 80.73 | - | - | - | 10.8 |
| aa | 672 | 0 | 80.47 | -0.00 (14 robots) | ±0.00 | -0.01 .. +0.00 | 10.9 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c -0.26 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.2 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pmx

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4506 battles/h, about 0 min left (ends ~19:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.1 overall, first 48 16.1, last 48 16.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 86.35 | - | - | - | 10.9 |
| pmx | 48 | 0 | 97.57 | +0.01 (1 robots) | - | - | 16.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.6 a battle over the last 24 (first 24: 17.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-zl

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3048 battles/h, about 0 min left (ends ~19:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.4 overall, first 48 16.4, last 48 16.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 95.94 | - | - | - | 11.1 |
| zl | 48 | 0 | 98.02 | +0.00 (1 robots) | - | - | 16.4 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.6 a battle over the last 24 (first 24: 18.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:18:43 progress lock: 1044/1344 (78%) battles, 2737/h, ETA 7 min, 0 failed, skips 10.5/battle (last 100), aa -0.01
19:26:11 lock exit=0 in 1821 s
19:26:11 start stage
19:26:12 stage exit=0 in 1 s
19:26:12 start lock-pmx
19:26:12 watching lock-pmx: 4 stop rule(s)
19:26:51 lock-pmx exit=0 in 38 s
19:26:51 start lock-zl
19:26:51 watching lock-zl: 4 stop rule(s)
19:27:48 lock-zl exit=0 in 56 s
19:27:48 start gate
19:27:49 gate exit=0 in 1 s
19:27:49 start pr
19:27:58 pr exit=0 in 8 s
19:27:58 ALLDONE
```
