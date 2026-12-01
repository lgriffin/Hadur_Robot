# Queue pc-locks45: progress

Updated 2026-12-01 22:15:54 PC time (22:15 UTC), runner pid 111852.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-vj` pending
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

**1000 of 1248 battles** (80%), 0 failed. Running 22 min, 2692 battles/h, about 6 min left (ends ~22:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.8, last 100 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 498 | 0 | 79.74 | - | - | - | 10.9 |
| aa | 502 | 0 | 79.87 | +0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 10.9 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.13 pts over 13 robots; 1% band ±0.52 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1000 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.1 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 248 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:43:10 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:43:10 start prep
21:43:13 progress pushed to origin claude/pc-locks45-progress (every 15 min)
21:44:57 prep exit=0 in 106 s
21:44:57 start livematch
21:44:57 watching livematch: 3 stop rule(s)
21:45:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:45:33 skip prep (already exit=0)
21:45:33 start livematch
21:45:33 watching livematch: 3 stop rule(s)
21:45:36 progress pushed to origin claude/pc-locks45-progress (every 15 min)
21:46:34 progress livematch: 35/124 (28%) battles, 1728/h, ETA 3 min, 0 failed, skips 4.6/battle (last 100), bb +0.24
21:53:37 livematch exit=0 in 483 s
21:53:37 start lock
21:53:37 watching lock: 4 stop rule(s)
```
