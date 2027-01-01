# Queue pc-glide-wall: progress

Updated 2027-01-01 21:15:50 PC time (21:15 UTC), runner pid 55908.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1122 battles/h, about 0 min left (ends ~21:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.3, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.08 | - | - | - | 12.1 |
| bb | 123 | 0 | 83.66 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1131 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1118 h before this step started: check it is not stale

### Queue log (last lines)

```
21:00:43 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:00:43 start prep
21:00:45 progress pushed to origin claude/pc-glide-wall-progress (every 15 min)
21:02:40 prep exit=0 in 117 s
21:02:40 start livematch
21:02:40 watching livematch: 3 stop rule(s)
21:02:43 progress livematch: 0/248 (0%) battles, 0 failed
```
