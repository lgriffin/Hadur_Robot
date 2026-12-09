# Queue pc-locks58: progress

Updated 2026-12-09 01:05:03 PC time (01:05 UTC), runner pid 88680.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-pg` done, exit 0 in 1 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 899 battles/h, about 0 min left (ends ~00:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 5.0, last 100 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.59 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.53 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.49 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 559 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 546 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 29 min, 2548 battles/h, about 0 min left (ends ~01:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 11.7, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 78.90 | - | - | - | 11.1 |
| aa | 624 | 0 | 78.62 | -0.00 (13 robots) | ±0.00 | -0.01 .. +0.00 | 11.1 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.28 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.8 a battle over the last 24 (first 24: 13.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-pg

**192 of 192 battles** (100%), 0 failed, 96 read back from an earlier run. Running 1 min, 5680 battles/h, about 0 min left (ends ~01:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.5 overall, first 96 15.5, last 96 15.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 81.95 | - | - | - | 11.0 |
| pg | 96 | 0 | 97.03 | +0.02 (2 robots) | ±0.03 | -0.02 .. +0.07 | 15.5 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 192 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.4 a battle over the last 24 (first 24: 17.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:34:29 livematch exit=0 in 496 s
00:34:29 start lock
00:34:29 watching lock: 4 stop rule(s)
00:56:43 progress lock: 1003/1248 (80%) battles, 2706/h, ETA 5 min, 0 failed, skips 11.3/battle (last 100), aa -0.00
01:03:52 lock exit=0 in 1763 s
01:03:52 start stage
01:03:54 stage exit=0 in 1 s
01:03:54 start lock-pg
01:03:54 watching lock-pg: 4 stop rule(s)
01:04:55 lock-pg exit=0 in 60 s
01:04:55 start gate
01:04:56 gate exit=0 in 1 s
01:04:56 start pr
01:05:03 pr exit=0 in 7 s
01:05:03 ALLDONE
```
