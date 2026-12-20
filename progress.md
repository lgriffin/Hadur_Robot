# Queue pc-lines85: progress

Updated 2026-12-20 08:49:02 PC time (08:49 UTC), runner pid 172884.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1109 battles/h, about 0 min left (ends ~08:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.4, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.72 | - | - | - | 11.5 |
| bb | 123 | 0 | 83.96 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.46 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 831 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 818 h before this step started: check it is not stale

### Queue log (last lines)

```
08:33:55 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:33:55 start prep
08:33:58 progress pushed to origin claude/pc-lines85-progress (every 15 min)
08:35:43 prep exit=0 in 108 s
08:35:43 start livematch
08:35:43 watching livematch: 3 stop rule(s)
08:35:56 progress livematch: 2/248 (1%) battles, 595/h, ETA 25 min, 0 failed, skips 0.0/battle (last 100)
```
