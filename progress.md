# Queue pc-dodge: progress

Updated 2026-12-31 08:23:42 PC time (08:23 UTC), runner pid 24396.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan-pd` pending
- `scan-pg` pending
- `read` pending
- `results` pending

### livematch

**244 of 248 battles** (98%), 0 failed. Running 12 min, 1194 battles/h, about 0 min left (ends ~08:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.5, last 100 8.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 121 | 0 | 70.38 | - | - | - | 13.1 |
| bb | 123 | 0 | 83.78 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.42 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 244 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1094 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1081 h before this step started: check it is not stale

### Queue log (last lines)

```
08:08:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
08:08:35 start prep
08:08:37 progress pushed to origin claude/pc-dodge-progress (every 15 min)
08:11:26 prep exit=0 in 171 s
08:11:26 start livematch
08:11:26 watching livematch: 3 stop rule(s)
08:11:36 progress livematch: 0/248 (0%) battles, 0 failed
```
