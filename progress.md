# Queue pc-lines-zx: progress

Updated 2026-12-29 12:24:58 PC time (12:24 UTC), runner pid 51012.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1156 battles/h, about 0 min left (ends ~12:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.1, last 100 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.40 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.94 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1050 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1038 h before this step started: check it is not stale

### scan

**9 of 3528 battles** (0%), 0 failed. Running 0 min, 1401 battles/h, about 2.5 h left (ends ~14:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.3 overall, first 9 19.3, last 9 19.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 4 | 0 | 97.52 | - | - | - | 20.2 |
| aa | 2 | 0 | 97.22 | - | - | - | 21.0 |
| rm | 3 | 0 | 97.10 | - | - | - | 17.0 |

APS = mean difference over the robots read x 49 panel robots / 49 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 9 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms rm` | halt | waiting | 3 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3519 battles unrun (about 2.5 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:09:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
12:09:51 start prep
12:09:54 progress pushed to origin claude/pc-lines-zx-progress (every 15 min)
12:11:43 prep exit=0 in 111 s
12:11:43 start livematch
12:11:43 watching livematch: 3 stop rule(s)
12:11:52 progress livematch: 0/248 (0%) battles, 0 failed
12:24:35 livematch exit=0 in 772 s
12:24:35 start scan
12:24:35 watching scan: 4 stop rule(s)
```
