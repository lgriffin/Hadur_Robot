# Queue pc-lines-zh: progress

Updated 2026-12-25 17:59:00 PC time (17:59 UTC), runner pid 195688.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1120 battles/h, about 0 min left (ends ~17:59 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.8, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.93 | - | - | - | 13.1 |
| bb | 123 | 0 | 84.10 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 960 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 947 h before this step started: check it is not stale

### Queue log (last lines)

```
17:43:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
17:43:51 start prep
17:43:54 progress pushed to origin claude/pc-lines-zh-progress (every 15 min)
17:45:53 prep exit=0 in 121 s
17:45:53 start livematch
17:45:53 watching livematch: 3 stop rule(s)
17:46:53 progress livematch: 34/248 (14%) battles, 2022/h, ETA 6 min, 0 failed, skips 8.8/battle (last 100), bb +0.32
```
