# Queue pc-lines-zm: progress

Updated 2026-12-27 03:36:49 PC time (03:36 UTC), runner pid 20096.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1100 battles/h, about 0 min left (ends ~03:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.33 | - | - | - | 12.1 |
| bb | 123 | 0 | 84.10 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 994 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 981 h before this step started: check it is not stale

### Queue log (last lines)

```
03:21:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
03:21:42 start prep
03:21:45 progress pushed to origin claude/pc-lines-zm-progress (every 15 min)
03:23:24 prep exit=0 in 101 s
03:23:24 start livematch
03:23:24 watching livematch: 3 stop rule(s)
03:23:43 progress livematch: 4/248 (2%) battles, 754/h, ETA 19 min, 0 failed, skips 0.0/battle (last 100)
```
