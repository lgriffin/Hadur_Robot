# Queue pc-lines-zz: progress

Updated 2026-12-29 22:49:17 PC time (22:49 UTC), runner pid 10584.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1141 battles/h, about 0 min left (ends ~22:49 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.2, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.44 | - | - | - | 12.3 |
| bb | 122 | 0 | 83.34 | +0.30 (31 robots) | ±0.07 | +0.20 .. +0.41 | 1.8 |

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
22:34:10 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:34:10 start prep
22:34:13 progress pushed to origin claude/pc-lines-zz-progress (every 15 min)
22:36:21 prep exit=0 in 131 s
22:36:21 start livematch
22:36:21 watching livematch: 3 stop rule(s)
22:37:12 progress livematch: 25/248 (10%) battles, 1788/h, ETA 7 min, 0 failed, skips 6.1/battle (last 100), bb +0.39
```
