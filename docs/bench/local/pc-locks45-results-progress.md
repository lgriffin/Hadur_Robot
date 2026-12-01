# Queue pc-locks45: progress

Updated 2026-12-01 22:23:00 PC time (22:23 UTC), runner pid 111852.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 29 min
- `stage` done, exit 0 in 0 min
- `lock-vj` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed, 6 read back from an earlier run. Running 8 min, 879 battles/h, about 0 min left (ends ~21:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 100 4.9, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.54 | - | - | - | 9.9 |
| bb | 62 | 0 | 84.51 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.45 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 388 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 375 h before this step started: check it is not stale

### lock

**1248 of 1248 battles** (100%), 0 failed. Running 29 min, 2612 battles/h, about 0 min left (ends ~22:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.8, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 624 | 0 | 79.68 | - | - | - | 10.9 |
| aa | 624 | 0 | 79.75 | +0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 10.9 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.07 pts over 13 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.1 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-vj

**82 of 96 battles** (85%), 0 failed, 48 read back from an earlier run. Running 1 min, 2964 battles/h, about 0 min left (ends ~22:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.0 overall, first 34 18.0, last 34 18.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 88.44 | - | - | - | 11.2 |
| vj | 34 | 0 | 91.73 | +0.00 (1 robots) | - | - | 18.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 82 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.9 a battle over the last 24 (first 24: 18.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 14 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:45:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:45:33 skip prep (already exit=0)
21:45:33 start livematch
21:45:33 watching livematch: 3 stop rule(s)
21:45:36 progress pushed to origin claude/pc-locks45-progress (every 15 min)
21:46:34 progress livematch: 35/124 (28%) battles, 1728/h, ETA 3 min, 0 failed, skips 4.6/battle (last 100), bb +0.24
21:53:37 livematch exit=0 in 483 s
21:53:37 start lock
21:53:37 watching lock: 4 stop rule(s)
22:16:55 progress lock: 1053/1248 (84%) battles, 2712/h, ETA 4 min, 0 failed, skips 11.2/battle (last 100), aa +0.00
22:22:17 lock exit=0 in 1720 s
22:22:17 start stage
22:22:18 stage exit=0 in 1 s
22:22:18 start lock-vj
22:22:18 watching lock-vj: 4 stop rule(s)
```
