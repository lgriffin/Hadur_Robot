# Queue pc-locks49: progress

Updated 2026-12-05 13:34:58 PC time (13:34 UTC), runner pid 116544.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-kd30` done, exit 0 in 1 min
- `lock-kro` done, exit 0 in 0 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 952 battles/h, about 0 min left (ends ~13:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.2 overall, first 100 5.2, last 100 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.78 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.59 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 475 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 462 h before this step started: check it is not stale

### lock

**1344 of 1344 battles** (100%), 0 failed. Running 29 min, 2779 battles/h, about 0 min left (ends ~13:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.5, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 80.30 | - | - | - | 10.7 |
| aa | 672 | 0 | 80.49 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 10.8 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.19 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.0 a battle over the last 24 (first 24: 13.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kd30

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 5181 battles/h, about 0 min left (ends ~13:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.2 overall, first 48 17.2, last 48 17.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 88.26 | - | - | - | 11.1 |
| kd30 | 48 | 0 | 90.55 | +0.00 (1 robots) | - | - | 17.2 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.1 a battle over the last 24 (first 24: 19.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kro

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 0 min, 5911 battles/h, about 0 min left (ends ~13:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.6 overall, first 48 17.6, last 48 17.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 90.58 | - | - | - | 10.8 |
| kro | 48 | 0 | 92.54 | +0.00 (1 robots) | - | - | 17.6 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.9 a battle over the last 24 (first 24: 19.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:27:52 progress lock: 1122/1344 (83%) battles, 2910/h, ETA 5 min, 0 failed, skips 10.7/battle (last 100), aa +0.00
13:33:44 lock exit=0 in 1741 s
13:33:44 start stage
13:33:46 stage exit=0 in 1 s
13:33:46 start lock-kd30
13:33:46 watching lock-kd30: 4 stop rule(s)
13:34:20 lock-kd30 exit=0 in 33 s
13:34:20 start lock-kro
13:34:20 watching lock-kro: 4 stop rule(s)
13:34:49 lock-kro exit=0 in 29 s
13:34:49 start gate
13:34:51 gate exit=0 in 1 s
13:34:51 start pr
13:34:58 pr exit=0 in 7 s
13:34:58 ALLDONE
```
