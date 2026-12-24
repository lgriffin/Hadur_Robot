# Queue pc-bail-tight: progress

Updated 2026-12-24 20:57:04 PC time (20:57 UTC), runner pid 149968.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `half` pending
- `quarter` pending
- `live` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1101 battles/h, about 0 min left (ends ~20:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 7.5, last 100 6.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.41 | - | - | - | 12.1 |
| bb | 123 | 0 | 83.94 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 939 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 926 h before this step started: check it is not stale

### Queue log (last lines)

```
20:41:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:41:54 start prep
20:41:56 progress pushed to origin claude/pc-bail-tight-progress (every 15 min)
20:43:40 prep exit=0 in 106 s
20:43:40 start livematch
20:43:40 watching livematch: 3 stop rule(s)
20:43:54 progress livematch: 3/248 (1%) battles, 763/h, ETA 19 min, 0 failed, skips 0.0/battle (last 100)
```
