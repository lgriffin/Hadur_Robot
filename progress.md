# Queue pc-lines-za: progress

Updated 2026-12-23 16:58:57 PC time (16:58 UTC), runner pid 200600.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1108 battles/h, about 0 min left (ends ~16:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.0, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.39 | - | - | - | 11.8 |
| bb | 123 | 0 | 83.81 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 911 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 898 h before this step started: check it is not stale

### Queue log (last lines)

```
16:43:49 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
16:43:49 start prep
16:43:52 progress pushed to origin claude/pc-lines-za-progress (every 15 min)
16:45:35 prep exit=0 in 105 s
16:45:35 start livematch
16:45:35 watching livematch: 3 stop rule(s)
16:45:50 progress livematch: 3/248 (1%) battles, 714/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
```
