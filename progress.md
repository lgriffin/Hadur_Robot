# Queue pc-nv16: progress

Updated 2026-12-26 18:33:29 PC time (18:33 UTC), runner pid 18360.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**238 of 248 battles** (96%), 0 failed. Running 13 min, 1130 battles/h, about 1 min left (ends ~18:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.9, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 118 | 0 | 69.81 | - | - | - | 12.5 |
| bb | 120 | 0 | 83.39 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 238 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 10 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 985 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 972 h before this step started: check it is not stale

### Queue log (last lines)

```
18:18:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:18:22 start prep
18:18:24 progress pushed to origin claude/pc-nv16-progress (every 15 min)
18:20:50 prep exit=0 in 148 s
18:20:50 start livematch
18:20:50 watching livematch: 3 stop rule(s)
18:21:23 progress livematch: 11/248 (4%) battles, 1228/h, ETA 12 min, 0 failed, skips 8.2/battle (last 100), bb +0.30
```
