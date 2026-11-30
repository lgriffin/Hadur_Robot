# Queue pc-sweep45: progress

Updated 2026-11-30 16:14:19 PC time (16:14 UTC), runner pid 15620.

- `prep` done, exit 0 in 8 min
- `livematch` running
- `screen` pending
- `gate` pending
- `pr` pending

### livematch

**123 of 124 battles** (99%), 0 failed. Running 7 min, 1000 battles/h, about 0 min left (ends ~16:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 5.0, last 100 5.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 61 | 0 | 69.68 | - | - | - | 9.8 |
| bb | 62 | 0 | 84.31 | +0.37 (31 robots) | ±0.07 | +0.26 .. +0.48 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 123 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 358 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 345 h before this step started: check it is not stale

### Queue log (last lines)

```
15:59:11 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:59:11 start prep
15:59:14 progress pushed to origin claude/pc-sweep45-progress (every 15 min)
16:06:57 prep exit=0 in 465 s
16:06:57 start livematch
16:06:57 watching livematch: 3 stop rule(s)
16:07:15 progress livematch: 3/124 (2%) battles, 595/h, ETA 12 min, 0 failed, skips 5.3/battle (last 100)
```
