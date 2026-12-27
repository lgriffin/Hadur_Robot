# Queue pc-lines-zo: progress

Updated 2026-12-27 12:55:27 PC time (12:55 UTC), runner pid 40908.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1132 battles/h, about 0 min left (ends ~12:55 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.8 overall, first 100 7.6, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.71 | - | - | - | 13.7 |
| bb | 123 | 0 | 84.17 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1003 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 990 h before this step started: check it is not stale

### Queue log (last lines)

```
12:40:19 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
12:40:19 start prep
12:40:22 progress pushed to origin claude/pc-lines-zo-progress (every 15 min)
12:42:28 prep exit=0 in 128 s
12:42:28 start livematch
12:42:28 watching livematch: 3 stop rule(s)
12:43:21 progress livematch: 31/248 (12%) battles, 2092/h, ETA 6 min, 0 failed, skips 7.6/battle (last 100), bb +0.31
```
