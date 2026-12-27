# Queue pc-matrix-shield: progress

Updated 2026-12-27 18:56:39 PC time (18:56 UTC), runner pid 40048.

- `prep` done, exit 0 in 7 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**166 of 248 battles** (67%), 0 failed. Running 8 min, 1193 battles/h, about 4 min left (ends ~19:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.2, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 83 | 0 | 70.39 | - | - | - | 10.9 |
| bb | 83 | 0 | 83.49 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 166 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 82 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1009 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 996 h before this step started: check it is not stale

### Queue log (last lines)

```
18:41:32 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:41:32 start prep
18:41:35 progress pushed to origin claude/pc-matrix-shield-progress (every 15 min)
18:48:18 prep exit=0 in 405 s
18:48:18 start livematch
18:48:18 watching livematch: 3 stop rule(s)
18:48:35 progress livematch: 2/248 (1%) battles, 421/h, ETA 35 min, 0 failed, skips 8.0/battle (last 100), bb +0.15
```
