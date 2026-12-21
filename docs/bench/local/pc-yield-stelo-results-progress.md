# Queue pc-yield-stelo: progress

Updated 2026-12-21 21:21:56 PC time (21:21 UTC), runner pid 178300.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1072 battles/h, about 0 min left (ends ~21:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 6.9, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.06 | - | - | - | 11.9 |
| bb | 124 | 0 | 84.41 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 867 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 854 h before this step started: check it is not stale

### scan

**20 of 72 battles** (28%), 0 failed. Running 0 min, 2863 battles/h, about 1 min left (ends ~21:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.9 overall, first 20 20.9, last 20 20.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 4 | 0 | 97.28 | - | - | - | 21.0 |
| aa | 6 | 0 | 95.99 | -1.29 (1 robots) | - | - | 20.8 |
| yr | 10 | 0 | 95.58 | -0.92 (1 robots) | - | - | 20.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.29 pts over 1 robots; 1% band ±5.33 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 20 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 20 of 24 battles to read |
| `skips 60 over 24 arms yr` | halt | waiting | 10 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 52 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:05:47 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:05:47 start prep
21:05:50 progress pushed to origin claude/pc-yield-stelo-progress (every 15 min)
21:07:38 prep exit=0 in 110 s
21:07:38 start livematch
21:07:38 watching livematch: 3 stop rule(s)
21:07:48 progress livematch: 0/248 (0%) battles, 0 failed
21:21:31 livematch exit=0 in 832 s
21:21:31 start scan
21:21:31 watching scan: 5 stop rule(s)
```
