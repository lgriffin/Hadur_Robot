# Queue pc-lines-e: progress

Updated 2026-12-20 17:12:45 PC time (17:12 UTC), runner pid 191004.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1108 battles/h, about 0 min left (ends ~17:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.6, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.96 | - | - | - | 11.4 |
| bb | 123 | 0 | 84.40 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 839 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 826 h before this step started: check it is not stale

### Queue log (last lines)

```
16:57:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:57:36 start prep
16:57:39 progress pushed to origin claude/pc-lines-e-progress (every 15 min)
16:59:25 prep exit=0 in 109 s
16:59:25 start livematch
16:59:25 watching livematch: 3 stop rule(s)
16:59:37 progress livematch: 2/248 (1%) battles, 594/h, ETA 25 min, 0 failed, skips 0.5/battle (last 100)
```
