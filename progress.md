# Queue pc-rail: progress

Updated 2026-12-10 20:50:35 PC time (20:50 UTC), runner pid 141868.

- `prep` done, exit 0 in 9 min
- `livematch` running
- `screen` pending
- `gate` pending
- `pr` pending

### livematch

**116 of 124 battles** (94%), 0 failed. Running 6 min, 1212 battles/h, about 0 min left (ends ~20:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.1, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 56 | 0 | 70.44 | - | - | - | 14.1 |
| bb | 60 | 0 | 83.56 | +0.34 (28 robots) | ±0.08 | +0.22 .. +0.47 | 0.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 116 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 603 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 590 h before this step started: check it is not stale

### Queue log (last lines)

```
20:35:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:35:27 start prep
20:35:30 progress pushed to origin claude/pc-rail-progress (every 15 min)
20:44:51 prep exit=0 in 563 s
20:44:51 start livematch
20:44:51 watching livematch: 3 stop rule(s)
20:45:32 progress livematch: 20/124 (16%) battles, 1740/h, ETA 4 min, 0 failed, skips 9.3/battle (last 100), bb +0.11
```
