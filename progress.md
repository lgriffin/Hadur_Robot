# Queue pc-locks88: progress

Updated 2026-12-16 19:39:32 PC time (19:39 UTC), runner pid 173652.

- `prep` done, exit 0 in 11 min
- `livematch` running
- `lock` pending
- `stage` pending
- `lock-wx` pending
- `gate` pending
- `pr` pending

### livematch

**121 of 124 battles** (98%), 0 failed. Running 19 min, 380 battles/h, about 0 min left (ends ~19:40 PC time). Last battle 1 min ago.
Skipped turns a battle: 26.3 overall, first 100 19.7, last 100 26.3; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 60 | 0 | 67.02 | - | - | - | 35.7 |
| bb | 61 | 0 | 83.85 | +0.43 (31 robots) | ±0.08 | +0.31 .. +0.55 | 17.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 121 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 746 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 733 h before this step started: check it is not stale

### Queue log (last lines)

```
19:09:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:09:13 start prep
19:09:54 progress pushed to origin claude/pc-locks88-progress (every 15 min)
19:20:26 prep exit=0 in 672 s
19:20:26 start livematch
19:20:26 watching livematch: 3 stop rule(s)
19:21:16 progress livematch: 0/124 (0%) battles, 0 failed
```
