# Queue pc-locks69: progress

Updated 2026-12-11 07:01:07 PC time (07:01 UTC), runner pid 50464.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-kbkz` done, exit 0 in 1 min
- `lock-pv` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~06:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.8, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.17 | - | - | - | 10.7 |
| bb | 62 | 0 | 83.78 | +0.35 (31 robots) | ±0.08 | +0.23 .. +0.46 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 613 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 600 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 29 min, 2616 battles/h, about 0 min left (ends ~06:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.1, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 79.26 | - | - | - | 10.7 |
| aa | 624 | 0 | 79.48 | +0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 11.0 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.23 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.3 a battle over the last 24 (first 24: 12.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-kbkz

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 4781 battles/h, about 0 min left (ends ~07:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.2 overall, first 48 19.2, last 48 19.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.12 | - | - | - | 11.2 |
| kbkz | 48 | 0 | 98.43 | +0.00 (1 robots) | - | - | 19.2 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.3 a battle over the last 24 (first 24: 21.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pv

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3353 battles/h, about 0 min left (ends ~07:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.5 overall, first 48 14.5, last 48 14.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 78.12 | - | - | - | 10.8 |
| pv | 48 | 0 | 79.35 | +0.00 (1 robots) | - | - | 14.5 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.8 a battle over the last 24 (first 24: 15.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:53:30 progress lock: 1025/1248 (82%) battles, 2714/h, ETA 5 min, 0 failed, skips 10.7/battle (last 100), aa +0.00
06:59:28 lock exit=0 in 1717 s
06:59:28 start stage
06:59:30 stage exit=0 in 1 s
06:59:30 start lock-kbkz
06:59:30 watching lock-kbkz: 4 stop rule(s)
07:00:06 lock-kbkz exit=0 in 36 s
07:00:06 start lock-pv
07:00:06 watching lock-pv: 4 stop rule(s)
07:00:57 lock-pv exit=0 in 51 s
07:00:57 start gate
07:00:59 gate exit=0 in 1 s
07:00:59 start pr
07:01:07 pr exit=0 in 7 s
07:01:07 ALLDONE
```
