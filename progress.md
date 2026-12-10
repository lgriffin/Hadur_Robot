# Queue pc-keepout: progress

Updated 2026-12-10 15:04:39 PC time (15:04 UTC), runner pid 155224.

- `prep` done, exit 0 in 8 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**121 of 124 battles** (98%), 0 failed. Running 7 min, 998 battles/h, about 0 min left (ends ~15:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.6 overall, first 100 1.6, last 100 1.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 60 | 0 | 71.00 | - | - | - | 3.3 |
| bb | 61 | 0 | 84.79 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.45 | 0.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 121 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 597 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 584 h before this step started: check it is not stale

### Queue log (last lines)

```
14:49:32 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:49:32 start prep
14:49:34 progress pushed to origin claude/pc-keepout-progress (every 15 min)
14:57:23 prep exit=0 in 471 s
14:57:23 start livematch
14:57:23 watching livematch: 3 stop rule(s)
14:57:36 progress livematch: 0/124 (0%) battles, 0 failed
```
