# Queue pc-new-form-screen2: progress

Updated 2026-12-28 23:14:17 PC time (23:14 UTC), runner pid 3392.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1132 battles/h, about 0 min left (ends ~23:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.4, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.60 | - | - | - | 12.1 |
| bb | 124 | 0 | 84.05 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1037 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1024 h before this step started: check it is not stale

### Queue log (last lines)

```
22:59:09 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:59:09 start prep
22:59:12 progress pushed to origin claude/pc-new-form-screen2-progress (every 15 min)
23:01:08 prep exit=0 in 119 s
23:01:08 start livematch
23:01:08 watching livematch: 3 stop rule(s)
23:01:10 progress livematch: 0/248 (0%) battles, 0 failed
```
