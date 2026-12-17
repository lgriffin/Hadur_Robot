# Queue pc-copy-scalarr: progress

Updated 2026-12-17 21:50:51 PC time (21:50 UTC), runner pid 173116.

- `prep` done, exit 0 in 4 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**242 of 248 battles** (98%), 0 failed. Running 11 min, 1293 battles/h, about 0 min left (ends ~21:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 8.1, last 100 6.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.38 | - | - | - | 13.8 |
| bb | 120 | 0 | 84.07 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 242 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 772 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 759 h before this step started: check it is not stale

### Queue log (last lines)

```
21:35:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:35:42 start prep
21:35:44 progress pushed to origin claude/pc-copy-scalarr-progress (every 15 min)
21:39:37 prep exit=0 in 235 s
21:39:37 start livematch
21:39:37 watching livematch: 3 stop rule(s)
21:39:43 progress livematch: 0/248 (0%) battles, 0 failed
```
