# Queue pc-yield-close: progress

Updated 2026-12-30 00:02:27 PC time (00:02 UTC), runner pid 56560.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1131 battles/h, about 0 min left (ends ~00:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.2, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.08 | - | - | - | 12.5 |
| bb | 122 | 0 | 83.46 | +0.32 (31 robots) | ±0.07 | +0.21 .. +0.42 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1062 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1049 h before this step started: check it is not stale

### Queue log (last lines)

```
23:47:19 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
23:47:19 start prep
23:47:22 progress pushed to origin claude/pc-yield-close-progress (every 15 min)
23:49:24 prep exit=0 in 124 s
23:49:24 start livematch
23:49:24 watching livematch: 3 stop rule(s)
23:50:21 progress livematch: 30/248 (12%) battles, 1884/h, ETA 7 min, 0 failed, skips 6.3/battle (last 100), bb +0.36
```
