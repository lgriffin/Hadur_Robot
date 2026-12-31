# Queue pc-strong: progress

Updated 2026-12-31 15:15:06 PC time (15:15 UTC), runner pid 39540.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `gaff` pending
- `solo` pending
- `read` pending
- `pr` pending

### livematch

**244 of 248 battles** (98%), 0 failed. Running 12 min, 1184 battles/h, about 0 min left (ends ~15:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.1, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.19 | - | - | - | 12.5 |
| bb | 121 | 0 | 83.62 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 244 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1101 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1088 h before this step started: check it is not stale

### Queue log (last lines)

```
14:59:59 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:59:59 start prep
15:00:02 progress pushed to origin claude/pc-strong-progress (every 15 min)
15:02:44 prep exit=0 in 165 s
15:02:44 start livematch
15:02:44 watching livematch: 3 stop rule(s)
15:03:00 progress livematch: 0/248 (0%) battles, 0 failed
```
