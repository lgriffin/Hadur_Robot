# Queue pc-copy-own: progress

Updated 2026-12-20 07:18:58 PC time (07:18 UTC), runner pid 174896.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1100 battles/h, about 0 min left (ends ~07:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.5, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.04 | - | - | - | 11.6 |
| bb | 123 | 0 | 83.72 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 829 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 816 h before this step started: check it is not stale

### Queue log (last lines)

```
07:03:50 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:03:50 start prep
07:03:53 progress pushed to origin claude/pc-copy-own-progress (every 15 min)
07:05:33 prep exit=0 in 102 s
07:05:33 start livematch
07:05:33 watching livematch: 3 stop rule(s)
07:05:51 progress livematch: 4/248 (2%) battles, 793/h, ETA 18 min, 0 failed, skips 0.5/battle (last 100)
```
