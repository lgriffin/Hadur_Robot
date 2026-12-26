# Queue pc-lines-zn: progress

Updated 2026-12-26 19:17:50 PC time (19:17 UTC), runner pid 40508.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1102 battles/h, about 0 min left (ends ~19:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.8, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.66 | - | - | - | 12.2 |
| bb | 124 | 0 | 84.21 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 985 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 972 h before this step started: check it is not stale

### Queue log (last lines)

```
19:02:44 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:02:44 start prep
19:02:47 progress pushed to origin claude/pc-lines-zn-progress (every 15 min)
19:04:20 prep exit=0 in 96 s
19:04:20 start livematch
19:04:20 watching livematch: 3 stop rule(s)
19:04:45 progress livematch: 8/248 (3%) battles, 1191/h, ETA 12 min, 0 failed, skips 3.1/battle (last 100), bb +0.75
19:17:50 livematch exit=0 in 810 s
```
