# Queue pc-transplant-2: progress

Updated 2026-12-16 20:36:27 PC time (20:36 UTC), runner pid 192484.

- `prep` done, exit 0 in 13 min
- `livematch` running
- `pilot` pending
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**244 of 248 battles** (98%), 0 failed, 124 read back from an earlier run. Running 17 min, 426 battles/h, about 1 min left (ends ~20:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.1 overall, first 100 18.1, last 100 25.8; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.47 | - | - | - | 25.9 |
| bb | 122 | 0 | 84.00 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 244 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 747 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 734 h before this step started: check it is not stale

### Queue log (last lines)

```
20:06:04 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:06:04 start prep
20:06:48 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
20:19:26 prep exit=0 in 802 s
20:19:26 start livematch
20:19:26 watching livematch: 3 stop rule(s)
20:20:40 progress livematch: 124/248 (50%) battles, 0 failed, bb +0.34
```
