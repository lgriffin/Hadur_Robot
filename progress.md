# Queue pc-tempo-a: progress

Updated 2026-12-10 19:16:40 PC time (19:16 UTC), runner pid 115364.

- `prep` done, exit 0 in 9 min
- `livematch` running
- `screen` pending
- `gate` pending
- `pr` pending

### livematch

**117 of 124 battles** (94%), 0 failed. Running 6 min, 1238 battles/h, about 0 min left (ends ~19:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.3, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 59 | 0 | 70.83 | - | - | - | 11.8 |
| bb | 58 | 0 | 84.26 | +0.35 (30 robots) | ±0.06 | +0.26 .. +0.44 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 117 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 601 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 588 h before this step started: check it is not stale

### Queue log (last lines)

```
19:01:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:01:33 start prep
19:01:36 progress pushed to origin claude/pc-tempo-a-progress (every 15 min)
19:11:00 prep exit=0 in 566 s
19:11:00 start livematch
19:11:00 watching livematch: 3 stop rule(s)
19:11:37 progress livematch: 16/124 (13%) battles, 1544/h, ETA 4 min, 0 failed, skips 7.3/battle (last 100), bb +0.19
```
