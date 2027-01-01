# Queue pc-glide-2: progress

Updated 2027-01-01 05:27:23 PC time (05:27 UTC), runner pid 19708.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1126 battles/h, about 0 min left (ends ~05:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.5, last 100 8.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.41 | - | - | - | 12.7 |
| bb | 124 | 0 | 83.91 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1116 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1103 h before this step started: check it is not stale

### Queue log (last lines)

```
05:12:16 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
05:12:16 start prep
05:12:18 progress pushed to origin claude/pc-glide-2-progress (every 15 min)
05:14:14 prep exit=0 in 117 s
05:14:14 start livematch
05:14:14 watching livematch: 3 stop rule(s)
05:14:17 progress livematch: 0/248 (0%) battles, 0 failed
```
