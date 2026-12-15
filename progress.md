# Queue pc-ramwide: progress

Updated 2026-12-15 12:06:15 PC time (12:06 UTC), runner pid 125500.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 24 min
- `stage` done, exit 0 in 0 min
- `lock-rwd` done, exit 0 in 2 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 953 battles/h, about 0 min left (ends ~11:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.2, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.83 | - | - | - | 13.0 |
| bb | 62 | 0 | 84.17 | +0.37 (31 robots) | ±0.09 | +0.23 .. +0.50 | 1.0 |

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

**1248 of 1248 battles** (100%), 0 failed. Running 24 min, 3175 battles/h, about 0 min left (ends ~12:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 12.4, last 100 11.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 79.42 | - | - | - | 11.1 |
| aa | 624 | 0 | 79.73 | +0.00 (13 robots) | ±0.01 | -0.00 .. +0.01 | 11.2 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.32 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.2 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-rwd

**672 of 672 battles** (100%), 0 failed, 336 read back from an earlier run. Running 2 min, 10114 battles/h, about 0 min left (ends ~12:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.6 overall, first 100 18.0, last 100 15.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 336 | 0 | 82.91 | - | - | - | 11.4 |
| rwd | 336 | 0 | 83.04 | +0.00 (7 robots) | ±0.00 | -0.00 .. +0.01 | 16.6 |

APS = mean difference over the robots read x 7 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 672 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.0 a battle over the last 24 (first 24: 20.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:40:26 livematch exit=0 in 468 s
11:40:26 start lock
11:40:26 watching lock: 4 stop rule(s)
12:03:19 progress lock: 1246/1248 (100%) battles, 3267/h, ETA 0 min, 0 failed, skips 11.4/battle (last 100), aa +0.00
12:04:01 lock exit=0 in 1415 s
12:04:01 start stage
12:04:06 stage exit=0 in 4 s
12:04:06 start lock-rwd
12:04:06 watching lock-rwd: 4 stop rule(s)
12:06:05 lock-rwd exit=0 in 119 s
12:06:05 start gate
12:06:07 gate exit=0 in 1 s
12:06:07 start pr
12:06:15 pr exit=0 in 7 s
12:06:15 ALLDONE
```
