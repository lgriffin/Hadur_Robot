# Queue pc-pairing-2: progress

Updated 2026-12-16 23:51:43 PC time (23:51 UTC), runner pid 174624.

- `prep` done, exit 0 in 12 min
- `livematch` running
- `pilot` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**44 of 248 battles** (18%), 0 failed. Running 4 min, 736 battles/h, about 17 min left (ends ~00:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 44 13.9, last 44 13.9; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 19 | 0 | 70.02 | - | - | - | 29.1 |
| bb | 25 | 0 | 83.78 | +0.41 (12 robots) | ±0.09 | +0.27 .. +0.55 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 44 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 204 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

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
