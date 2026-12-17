# Queue pc-pairing-2: progress

Updated 2026-12-17 00:06:54 PC time (00:06 UTC), runner pid 174624.

- `prep` done, exit 0 in 12 min
- `livematch` running
- `pilot` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**230 of 248 battles** (93%), 0 failed. Running 19 min, 738 battles/h, about 1 min left (ends ~00:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.3 overall, first 100 24.3, last 100 25.3; engine disables 37.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 113 | 0 | 68.75 | - | - | - | 42.4 |
| bb | 117 | 0 | 83.49 | +0.38 (31 robots) | ±0.05 | +0.30 .. +0.45 | 4.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 230 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 18 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 750 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 737 h before this step started: check it is not stale

### Queue log (last lines)

```
23:36:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:36:35 start prep
23:36:48 progress pushed to origin claude/pc-pairing-2-progress (every 15 min)
23:48:07 prep exit=0 in 691 s
23:48:07 start livematch
23:48:07 watching livematch: 3 stop rule(s)
23:48:41 progress livematch: 0/248 (0%) battles, 0 failed
```
