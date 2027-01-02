# Queue pc-hadak-2: progress

Updated 2027-01-02 00:51:53 PC time (00:51 UTC), runner pid 16300.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**242 of 248 battles** (98%), 0 failed. Running 12 min, 1198 battles/h, about 0 min left (ends ~00:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 9.8, last 100 7.7; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.46 | - | - | - | 15.0 |
| bb | 120 | 0 | 83.73 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.42 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 242 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1135 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1122 h before this step started: check it is not stale

### Queue log (last lines)

```
00:36:46 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
00:36:46 start prep
00:36:49 progress pushed to origin claude/pc-hadak-2-progress (every 15 min)
00:39:46 prep exit=0 in 180 s
00:39:46 start livematch
00:39:46 watching livematch: 3 stop rule(s)
00:39:47 progress livematch: 0/248 (0%) battles, 0 failed
```
