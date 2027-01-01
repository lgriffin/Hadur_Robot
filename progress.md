# Queue pc-holders: progress

Updated 2027-01-01 02:26:44 PC time (02:26 UTC), runner pid 1832.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**244 of 248 battles** (98%), 0 failed. Running 13 min, 1123 battles/h, about 0 min left (ends ~02:26 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.2, last 100 7.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.81 | - | - | - | 12.5 |
| bb | 121 | 0 | 83.63 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.45 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 244 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1113 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1100 h before this step started: check it is not stale

### Queue log (last lines)

```
02:11:37 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
02:11:37 start prep
02:11:39 progress pushed to origin claude/pc-holders-progress (every 15 min)
02:13:42 prep exit=0 in 125 s
02:13:42 start livematch
02:13:42 watching livematch: 3 stop rule(s)
02:14:38 progress livematch: 20/248 (8%) battles, 1277/h, ETA 11 min, 0 failed, skips 7.0/battle (last 100), bb +0.38
```
