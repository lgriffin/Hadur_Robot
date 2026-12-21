# Queue pc-yield-stelo: progress

Updated 2026-12-21 21:20:55 PC time (21:20 UTC), runner pid 178300.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1107 battles/h, about 0 min left (ends ~21:21 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.2 overall, first 100 6.9, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.01 | - | - | - | 12.0 |
| bb | 123 | 0 | 84.42 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 867 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 854 h before this step started: check it is not stale

### Queue log (last lines)

```
21:05:47 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:05:47 start prep
21:05:50 progress pushed to origin claude/pc-yield-stelo-progress (every 15 min)
21:07:38 prep exit=0 in 110 s
21:07:38 start livematch
21:07:38 watching livematch: 3 stop rule(s)
21:07:48 progress livematch: 0/248 (0%) battles, 0 failed
```
