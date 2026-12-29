# Queue pc-yield-open: progress

Updated 2026-12-29 23:14:06 PC time (23:14 UTC), runner pid 54832.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1116 battles/h, about 0 min left (ends ~23:14 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.8 overall, first 100 6.5, last 100 7.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.87 | - | - | - | 13.0 |
| bb | 122 | 0 | 83.18 | +0.31 (31 robots) | ±0.06 | +0.22 .. +0.41 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1061 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1048 h before this step started: check it is not stale

### Queue log (last lines)

```
22:58:59 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:58:59 start prep
22:59:01 progress pushed to origin claude/pc-yield-open-progress (every 15 min)
23:00:53 prep exit=0 in 114 s
23:00:53 start livematch
23:00:53 watching livematch: 3 stop rule(s)
23:01:00 progress livematch: 0/248 (0%) battles, 0 failed
```
