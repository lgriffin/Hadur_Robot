# Queue pc-pair: progress

Updated 2026-12-31 02:32:29 PC time (02:32 UTC), runner pid 16092.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan-pr` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1127 battles/h, about 0 min left (ends ~02:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.0 overall, first 100 7.5, last 100 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 71.48 | - | - | - | 13.2 |
| bb | 123 | 0 | 84.04 | +0.32 (31 robots) | ±0.06 | +0.22 .. +0.42 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1089 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1076 h before this step started: check it is not stale

### Queue log (last lines)

```
02:17:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
02:17:22 start prep
02:17:25 progress pushed to origin claude/pc-pair-progress (every 15 min)
02:19:27 prep exit=0 in 124 s
02:19:27 start livematch
02:19:27 watching livematch: 3 stop rule(s)
02:20:23 progress livematch: 23/248 (9%) battles, 1469/h, ETA 9 min, 0 failed, skips 8.3/battle (last 100), bb +0.34
```
