# Queue pc-lines-g: progress

Updated 2026-12-20 20:21:48 PC time (20:21 UTC), runner pid 105476.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**244 of 248 battles** (98%), 0 failed. Running 13 min, 1124 battles/h, about 0 min left (ends ~20:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.9 overall, first 100 3.2, last 100 2.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.42 | - | - | - | 5.4 |
| bb | 122 | 0 | 84.31 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.44 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 244 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 842 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 829 h before this step started: check it is not stale

### Queue log (last lines)

```
20:06:40 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:06:40 start prep
20:06:43 progress pushed to origin claude/pc-lines-g-progress (every 15 min)
20:08:46 prep exit=0 in 125 s
20:08:46 start livematch
20:08:46 watching livematch: 3 stop rule(s)
20:09:41 progress livematch: 31/248 (12%) battles, 2016/h, ETA 6 min, 0 failed, skips 2.7/battle (last 100), bb +0.25
```
