# Queue pc-cover-inc: progress

Updated 2026-12-14 12:59:04 PC time (12:59 UTC), runner pid 124764.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1100 battles/h, about 0 min left (ends ~12:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.8, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.63 | - | - | - | 11.5 |
| bb | 123 | 0 | 83.86 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.46 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 691 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 678 h before this step started: check it is not stale

### Queue log (last lines)

```
12:43:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:43:57 start prep
12:44:00 progress pushed to origin claude/pc-cover-inc-progress (every 15 min)
12:45:35 prep exit=0 in 98 s
12:45:35 start livematch
12:45:35 watching livematch: 3 stop rule(s)
12:45:58 progress livematch: 8/248 (3%) battles, 1301/h, ETA 11 min, 0 failed, skips 4.1/battle (last 100), bb +0.62
```
