# Queue pc-lines-jan1: progress

Updated 2027-01-01 20:55:22 PC time (20:55 UTC), runner pid 61280.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1128 battles/h, about 0 min left (ends ~20:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 7.1, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.46 | - | - | - | 12.8 |
| bb | 123 | 0 | 83.73 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1131 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1118 h before this step started: check it is not stale

### Queue log (last lines)

```
20:40:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:40:15 start prep
20:40:18 progress pushed to origin claude/pc-lines-jan1-progress (every 15 min)
20:42:14 prep exit=0 in 118 s
20:42:14 start livematch
20:42:14 watching livematch: 3 stop rule(s)
20:42:16 progress livematch: 0/248 (0%) battles, 0 failed
```
