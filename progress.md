# Queue pc-lines-p: progress

Updated 2026-12-22 18:59:17 PC time (18:59 UTC), runner pid 154160.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**237 of 248 battles** (96%), 0 failed. Running 13 min, 1112 battles/h, about 1 min left (ends ~18:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.6 overall, first 100 16.3, last 100 27.6; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 119 | 0 | 69.91 | - | - | - | 33.3 |
| bb | 118 | 0 | 83.78 | +0.35 (31 robots) | ±0.06 | +0.27 .. +0.44 | 13.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 237 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 11 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 889 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 876 h before this step started: check it is not stale

### Queue log (last lines)

```
18:44:06 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:44:06 start prep
18:44:24 progress pushed to origin claude/pc-lines-p-progress (every 15 min)
18:46:29 prep exit=0 in 142 s
18:46:29 start livematch
18:46:29 watching livematch: 3 stop rule(s)
18:47:08 progress livematch: 8/248 (3%) battles, 749/h, ETA 19 min, 0 failed, skips 5.9/battle (last 100), bb +0.42
```
