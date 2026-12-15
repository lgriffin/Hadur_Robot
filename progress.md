# Queue pc-locks85: progress

Updated 2026-12-15 22:18:30 PC time (22:18 UTC), runner pid 90720.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 28 min
- `stage` done, exit 0 in 0 min
- `lock-sfi` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 889 battles/h, about 0 min left (ends ~21:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.9, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.18 | - | - | - | 11.0 |
| bb | 62 | 0 | 83.75 | +0.35 (31 robots) | ±0.09 | +0.21 .. +0.48 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 724 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 711 h before this step started: check it is not stale

### lock

**1152 of 1152 battles** (100%), 0 failed. Running 28 min, 2473 battles/h, about 0 min left (ends ~22:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.6 overall, first 100 11.6, last 100 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 576 | 0 | 79.05 | - | - | - | 10.6 |
| aa | 576 | 0 | 78.75 | -0.00 (12 robots) | ±0.01 | -0.01 .. +0.01 | 10.6 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.30 pts over 12 robots; 1% band ±0.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1152 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.1 a battle over the last 24 (first 24: 14.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-sfi

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 1 min, 3534 battles/h, about 0 min left (ends ~22:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 48 16.9, last 48 16.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 87.72 | - | - | - | 11.0 |
| sfi | 48 | 0 | 90.51 | +0.00 (1 robots) | - | - | 16.9 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.2 a battle over the last 24 (first 24: 18.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:49:33 livematch exit=0 in 502 s
21:49:33 start lock
21:49:33 watching lock: 4 stop rule(s)
22:11:45 progress lock: 956/1152 (83%) battles, 2585/h, ETA 5 min, 0 failed, skips 10.6/battle (last 100), aa -0.00
22:17:30 lock exit=0 in 1677 s
22:17:30 start stage
22:17:32 stage exit=0 in 1 s
22:17:32 start lock-sfi
22:17:32 watching lock-sfi: 4 stop rule(s)
22:18:21 lock-sfi exit=0 in 49 s
22:18:21 start gate
22:18:23 gate exit=0 in 1 s
22:18:23 start pr
22:18:30 pr exit=0 in 7 s
22:18:30 ALLDONE
```
