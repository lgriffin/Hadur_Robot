# Queue pc-tiny44: progress

Updated 2026-11-30 11:28:35 PC time (11:28 UTC), runner pid 37168.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 27 min
- `stage` done, exit 0 in 0 min
- `lock-ty` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 945 battles/h, about 0 min left (ends ~10:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.0, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 68.69 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.70 | +0.41 (31 robots) | ±0.07 | +0.31 .. +0.51 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 353 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 340 h before this step started: check it is not stale

### lock

**1872 of 1872 battles** (100%), 0 failed. Running 27 min, 4134 battles/h, about 0 min left (ends ~11:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.5 overall, first 100 13.8, last 100 13.5; engine disables 8.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 936 | 0 | 96.71 | - | - | - | 13.4 |
| aa | 936 | 0 | 96.74 | +0.00 (78 robots) | ±0.01 | -0.02 .. +0.02 | 13.6 |

APS = mean difference over the robots read x 78 panel robots / 1217 pairings.
A/A: aa - c +0.03 pts over 78 robots; 1% band ±0.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1872 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.9 a battle over the last 24 (first 24: 17.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ty

**1516 of 1872 battles** (81%), 0 failed, 936 read back from an earlier run. Running 9 min, 4009 battles/h, about 5 min left (ends ~11:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.5 overall, first 100 14.6, last 100 12.9; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 936 | 0 | 96.71 | - | - | - | 13.4 |
| ty | 580 | 0 | 96.69 | -0.00 (78 robots) | ±0.02 | -0.03 .. +0.03 | 13.5 |

APS = mean difference over the robots read x 78 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1516 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.8 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 356 battles unrun (about 5 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:43:05 start prep
10:43:07 progress pushed to origin claude/pc-tiny44-progress (every 15 min)
10:44:38 prep exit=0 in 93 s
10:44:38 start livematch
10:44:38 watching livematch: 3 stop rule(s)
10:45:05 progress livematch: 11/124 (9%) battles, 1458/h, ETA 5 min, 0 failed, skips 6.3/battle (last 100), bb +0.20
10:52:30 livematch exit=0 in 472 s
10:52:30 start lock
10:52:30 watching lock: 4 stop rule(s)
11:15:28 progress lock: 1569/1872 (84%) battles, 4103/h, ETA 4 min, 0 failed, skips 13.3/battle (last 100), aa +0.00
11:19:41 lock exit=0 in 1630 s
11:19:41 start stage
11:19:54 stage exit=0 in 13 s
11:19:54 start lock-ty
11:19:54 watching lock-ty: 4 stop rule(s)
```
