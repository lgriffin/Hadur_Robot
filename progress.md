# Queue pc-glide-3: progress

Updated 2027-01-02 05:53:49 PC time (05:53 UTC), runner pid 54928.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1118 battles/h, about 0 min left (ends ~05:53 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.2, last 100 8.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.53 | - | - | - | 13.2 |
| bb | 124 | 0 | 83.91 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1140 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1127 h before this step started: check it is not stale

### Queue log (last lines)

```
05:38:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
05:38:42 start prep
05:38:44 progress pushed to origin claude/pc-glide-3-progress (every 15 min)
05:40:37 prep exit=0 in 115 s
05:40:37 start livematch
05:40:37 watching livematch: 3 stop rule(s)
05:40:43 progress livematch: 0/248 (0%) battles, 0 failed
```
