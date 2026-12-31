# Queue pc-visit-grande: progress

Updated 2026-12-31 05:31:33 PC time (05:31 UTC), runner pid 56108.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1125 battles/h, about 0 min left (ends ~05:31 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.3, last 100 7.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.51 | - | - | - | 12.6 |
| bb | 122 | 0 | 83.14 | +0.30 (31 robots) | ±0.06 | +0.20 .. +0.39 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1092 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1079 h before this step started: check it is not stale

### Queue log (last lines)

```
05:16:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
05:16:26 start prep
05:16:29 progress pushed to origin claude/pc-visit-grande-progress (every 15 min)
05:18:26 prep exit=0 in 120 s
05:18:26 start livematch
05:18:26 watching livematch: 3 stop rule(s)
05:18:27 progress livematch: 0/248 (0%) battles, 0 failed
```
