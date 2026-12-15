# Queue pc-bullgf: progress

Updated 2026-12-15 12:47:10 PC time (12:47 UTC), runner pid 130052.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 30 min
- `stage` done, exit 0 in 0 min
- `lock-gfd` done, exit 0 in 0 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 878 battles/h, about 0 min left (ends ~12:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.0, last 100 7.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.10 | - | - | - | 13.0 |
| bb | 62 | 0 | 83.96 | +0.33 (31 robots) | ±0.08 | +0.21 .. +0.45 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 714 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 701 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 30 min, 2509 battles/h, about 0 min left (ends ~12:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 4.3, last 100 5.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 80.30 | - | - | - | 5.5 |
| aa | 624 | 0 | 80.35 | +0.00 (13 robots) | ±0.00 | -0.00 .. +0.00 | 5.6 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.05 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 5.4 a battle over the last 24 (first 24: 2.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-gfd

**96 of 96 battles** (100%), 0 failed, 48 read back from an earlier run. Running 0 min, 5843 battles/h, about 0 min left (ends ~12:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.0 overall, first 48 14.0, last 48 14.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 88.16 | - | - | - | 5.6 |
| gfd | 48 | 0 | 91.85 | +0.00 (1 robots) | - | - | 14.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.0 a battle over the last 24 (first 24: 14.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:16:37 livematch exit=0 in 508 s
12:16:37 start lock
12:16:37 watching lock: 4 stop rule(s)
12:38:40 progress lock: 967/1248 (77%) battles, 2630/h, ETA 6 min, 0 failed, skips 5.8/battle (last 100), aa +0.00
12:46:28 lock exit=0 in 1790 s
12:46:28 start stage
12:46:30 stage exit=0 in 1 s
12:46:30 start lock-gfd
12:46:30 watching lock-gfd: 4 stop rule(s)
12:46:59 lock-gfd exit=0 in 29 s
12:46:59 start gate
12:47:02 gate exit=0 in 2 s
12:47:02 start pr
12:47:10 pr exit=0 in 8 s
12:47:10 ALLDONE
```
