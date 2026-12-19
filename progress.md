# Queue pc-nv-ghost: progress

Updated 2026-12-19 20:31:53 PC time (20:31 UTC), runner pid 151020.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1115 battles/h, about 0 min left (ends ~20:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.1, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.73 | - | - | - | 11.1 |
| bb | 124 | 0 | 83.33 | +0.32 (31 robots) | ±0.06 | +0.23 .. +0.41 | 1.4 |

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
20:16:46 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:16:46 start prep
20:16:48 progress pushed to origin claude/pc-nv-ghost-progress (every 15 min)
20:18:36 prep exit=0 in 110 s
20:18:36 start livematch
20:18:36 watching livematch: 3 stop rule(s)
20:18:46 progress livematch: 0/248 (0%) battles, 0 failed
```
