# Queue pc-flower-pair: progress

Updated 2026-12-21 17:52:53 PC time (17:52 UTC), runner pid 141856.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1113 battles/h, about 0 min left (ends ~17:53 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.2, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.13 | - | - | - | 12.5 |
| bb | 123 | 0 | 84.03 | +0.35 (31 robots) | ±0.06 | +0.27 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 864 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 851 h before this step started: check it is not stale

### Queue log (last lines)

```
17:37:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
17:37:45 start prep
17:37:47 progress pushed to origin claude/pc-flower-pair-progress (every 15 min)
17:39:41 prep exit=0 in 115 s
17:39:41 start livematch
17:39:41 watching livematch: 3 stop rule(s)
17:39:46 progress livematch: 0/248 (0%) battles, 0 failed
```
