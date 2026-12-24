# Queue pc-lines3-a: progress

Updated 2026-12-24 11:49:19 PC time (11:49 UTC), runner pid 206340.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1082 battles/h, about 0 min left (ends ~11:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.77 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.18 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 930 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 917 h before this step started: check it is not stale

### scan

**32 of 72 battles** (44%), 0 failed. Running 0 min, 4561 battles/h, about 1 min left (ends ~11:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.6 overall, first 32 20.6, last 32 20.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 10 | 0 | 95.42 | - | - | - | 19.4 |
| aa | 11 | 0 | 95.63 | +0.21 (1 robots) | - | - | 20.1 |
| ln | 11 | 0 | 96.25 | +0.72 (1 robots) | - | - | 22.1 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.21 pts over 1 robots; 1% band ±3.61 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 32 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | waiting | 11 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 40 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:33:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
11:33:11 start prep
11:33:13 progress pushed to origin claude/pc-lines3-a-progress (every 15 min)
11:35:08 prep exit=0 in 117 s
11:35:08 start livematch
11:35:08 watching livematch: 3 stop rule(s)
11:35:11 progress livematch: 0/248 (0%) battles, 0 failed
11:48:54 livematch exit=0 in 825 s
11:48:54 start scan
11:48:54 watching scan: 4 stop rule(s)
```
