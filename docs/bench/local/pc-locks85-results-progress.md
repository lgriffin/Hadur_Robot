# Queue pc-locks85: progress

Updated 2026-12-15 22:17:48 PC time (22:17 UTC), runner pid 90720.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 28 min
- `stage` done, exit 0 in 0 min
- `lock-sfi` running
- `gate` pending
- `pr` pending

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

**48 of 96 battles** (50%), 0 failed, 48 read back from an earlier run. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 87.72 | - | - | - | 11.0 |
| sfi | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 48 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:39:26 start prep
21:39:29 progress pushed to origin claude/pc-locks85-progress (every 15 min)
21:41:11 prep exit=0 in 104 s
21:41:11 start livematch
21:41:11 watching livematch: 3 stop rule(s)
21:41:28 progress livematch: 1/124 (1%) battles, 210/h, ETA 35 min, 0 failed, skips 0.0/battle (last 100)
21:49:33 livematch exit=0 in 502 s
21:49:33 start lock
21:49:33 watching lock: 4 stop rule(s)
22:11:45 progress lock: 956/1152 (83%) battles, 2585/h, ETA 5 min, 0 failed, skips 10.6/battle (last 100), aa -0.00
22:17:30 lock exit=0 in 1677 s
22:17:30 start stage
22:17:32 stage exit=0 in 1 s
22:17:32 start lock-sfi
22:17:32 watching lock-sfi: 4 stop rule(s)
```
