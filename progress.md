# Queue pc-lines97: progress

Updated 2026-12-20 09:11:33 PC time (09:11 UTC), runner pid 179404.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1104 battles/h, about 0 min left (ends ~09:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.4, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 71.04 | - | - | - | 12.1 |
| bb | 123 | 0 | 83.70 | +0.32 (31 robots) | ±0.06 | +0.24 .. +0.41 | 1.4 |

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
08:56:25 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:56:25 start prep
08:56:27 progress pushed to origin claude/pc-lines97-progress (every 15 min)
08:58:11 prep exit=0 in 105 s
08:58:11 start livematch
08:58:11 watching livematch: 3 stop rule(s)
08:58:26 progress livematch: 3/248 (1%) battles, 713/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
```
