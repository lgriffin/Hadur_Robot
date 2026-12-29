# Queue pc-lines-zy: progress

Updated 2026-12-29 21:07:02 PC time (21:07 UTC), runner pid 55584.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**244 of 248 battles** (98%), 0 failed. Running 13 min, 1164 battles/h, about 0 min left (ends ~21:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.5, last 100 8.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.28 | - | - | - | 14.3 |
| bb | 121 | 0 | 83.33 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.44 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 244 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1059 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1046 h before this step started: check it is not stale

### Queue log (last lines)

```
20:51:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:51:54 start prep
20:51:57 progress pushed to origin claude/pc-lines-zy-progress (every 15 min)
20:54:28 prep exit=0 in 153 s
20:54:28 start livematch
20:54:28 watching livematch: 3 stop rule(s)
20:54:55 progress livematch: 8/248 (3%) battles, 1057/h, ETA 14 min, 0 failed, skips 4.8/battle (last 100), bb +0.30
```
