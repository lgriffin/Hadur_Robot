# Queue pc-glide: progress

Updated 2027-01-01 03:36:29 PC time (03:36 UTC), runner pid 27472.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1129 battles/h, about 0 min left (ends ~03:36 PC time). Last battle 1 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.5, last 100 9.8; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.73 | - | - | - | 14.0 |
| bb | 124 | 0 | 83.53 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 3.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1114 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1101 h before this step started: check it is not stale

### Queue log (last lines)

```
03:21:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
03:21:22 start prep
03:21:25 progress pushed to origin claude/pc-glide-progress (every 15 min)
03:23:22 prep exit=0 in 119 s
03:23:22 start livematch
03:23:22 watching livematch: 3 stop rule(s)
03:23:23 progress livematch: 0/248 (0%) battles, 0 failed
```
