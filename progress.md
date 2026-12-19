# Queue pc-dg-cap: progress

Updated 2026-12-19 20:52:36 PC time (20:52 UTC), runner pid 158984.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1113 battles/h, about 0 min left (ends ~20:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.5, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.68 | - | - | - | 11.5 |
| bb | 123 | 0 | 84.16 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 819 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 806 h before this step started: check it is not stale

### Queue log (last lines)

```
20:37:28 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:37:28 start prep
20:37:30 progress pushed to origin claude/pc-dg-cap-progress (every 15 min)
20:39:17 prep exit=0 in 108 s
20:39:17 start livematch
20:39:17 watching livematch: 3 stop rule(s)
20:39:29 progress livematch: 0/248 (0%) battles, 0 failed
```
