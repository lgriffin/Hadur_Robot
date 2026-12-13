# Queue pc-sample-r3: progress

Updated 2026-12-13 16:32:08 PC time (16:32 UTC), runner pid 64884.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1111 battles/h, about 0 min left (ends ~16:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.51 | - | - | - | 11.4 |
| bb | 123 | 0 | 84.21 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 671 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 658 h before this step started: check it is not stale

### Queue log (last lines)

```
16:17:00 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:17:00 start prep
16:17:03 progress pushed to origin claude/pc-sample-r3-progress (every 15 min)
16:18:50 prep exit=0 in 109 s
16:18:50 start livematch
16:18:50 watching livematch: 3 stop rule(s)
16:19:01 progress livematch: 0/248 (0%) battles, 0 failed
```
