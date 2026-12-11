# Queue pc-locks74: progress

Updated 2026-12-11 23:13:34 PC time (23:13 UTC), runner pid 129096.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-fq` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 881 battles/h, about 0 min left (ends ~22:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.8, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.76 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.28 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 629 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 616 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 30 min, 2496 battles/h, about 0 min left (ends ~23:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 11.1, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 75.53 | - | - | - | 10.7 |
| aa | 624 | 0 | 75.84 | +0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 10.7 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.31 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.6 a battle over the last 24 (first 24: 13.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-fq

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 2410 battles/h, about 0 min left (ends ~23:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.1 overall, first 48 14.1, last 48 14.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 64.24 | - | - | - | 9.8 |
| fq | 48 | 0 | 69.55 | +0.00 (1 robots) | - | - | 14.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.8 a battle over the last 24 (first 24: 15.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:42:07 livematch exit=0 in 506 s
22:42:08 start lock
22:42:08 watching lock: 4 stop rule(s)
23:04:19 progress lock: 934/1248 (75%) battles, 2526/h, ETA 7 min, 0 failed, skips 10.7/battle (last 100), aa +0.00
23:12:11 lock exit=0 in 1803 s
23:12:11 start stage
23:12:13 stage exit=0 in 1 s
23:12:13 start lock-fq
23:12:13 watching lock-fq: 4 stop rule(s)
23:13:25 lock-fq exit=0 in 71 s
23:13:25 start gate
23:13:27 gate exit=0 in 2 s
23:13:27 start pr
23:13:34 pr exit=0 in 7 s
23:13:34 ALLDONE
```
