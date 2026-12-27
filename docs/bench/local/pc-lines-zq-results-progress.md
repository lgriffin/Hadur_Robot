# Queue pc-lines-zq: progress

Updated 2026-12-27 21:30:28 PC time (21:30 UTC), runner pid 23776.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~21:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.7, last 100 7.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.22 | - | - | - | 12.9 |
| bb | 124 | 0 | 84.07 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1012 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 999 h before this step started: check it is not stale

### scan

**22 of 72 battles** (31%), 0 failed. Running 0 min, 2910 battles/h, about 1 min left (ends ~21:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.4 overall, first 22 16.4, last 22 16.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 8 | 0 | 94.96 | - | - | - | 15.1 |
| aa | 7 | 0 | 95.20 | +0.24 (1 robots) | - | - | 16.0 |
| ln | 7 | 0 | 96.22 | +1.14 (1 robots) | - | - | 18.3 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.24 pts over 1 robots; 1% band ±4.27 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 22 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | waiting | 7 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 50 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:14:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:14:20 start prep
21:14:23 progress pushed to origin claude/pc-lines-zq-progress (every 15 min)
21:16:13 prep exit=0 in 112 s
21:16:13 start livematch
21:16:13 watching livematch: 3 stop rule(s)
21:16:22 progress livematch: 0/248 (0%) battles, 0 failed
21:30:01 livematch exit=0 in 828 s
21:30:01 start scan
21:30:01 watching scan: 4 stop rule(s)
```
