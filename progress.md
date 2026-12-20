# Queue pc-lines98: progress

Updated 2026-12-20 10:47:47 PC time (10:47 UTC), runner pid 177160.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1101 battles/h, about 0 min left (ends ~10:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.04 | - | - | - | 11.7 |
| bb | 123 | 0 | 83.99 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 833 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 820 h before this step started: check it is not stale

### Queue log (last lines)

```
10:32:39 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:32:39 start prep
10:32:42 progress pushed to origin claude/pc-lines98-progress (every 15 min)
10:34:23 prep exit=0 in 103 s
10:34:23 start livematch
10:34:23 watching livematch: 3 stop rule(s)
10:34:40 progress livematch: 4/248 (2%) battles, 839/h, ETA 17 min, 0 failed, skips 0.2/battle (last 100)
```
