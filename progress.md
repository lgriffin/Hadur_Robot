# Queue pc-tempo-b: progress

Updated 2026-12-10 13:59:35 PC time (13:59 UTC), runner pid 130820.

- `prep` done, exit 0 in 10 min
- `livematch` running
- `screen` pending
- `gate` pending
- `pr` pending

### livematch

**115 of 124 battles** (93%), 0 failed. Running 5 min, 1416 battles/h, about 0 min left (ends ~13:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.5, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 57 | 0 | 70.20 | - | - | - | 12.0 |
| bb | 58 | 0 | 84.28 | +0.36 (29 robots) | ±0.07 | +0.24 .. +0.47 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 115 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 596 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 583 h before this step started: check it is not stale

### Queue log (last lines)

```
13:44:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:44:26 start prep
13:44:28 progress pushed to origin claude/pc-tempo-b-progress (every 15 min)
13:54:43 prep exit=0 in 617 s
13:54:43 start livematch
13:54:43 watching livematch: 3 stop rule(s)
13:55:32 progress livematch: 21/124 (17%) battles, 1528/h, ETA 4 min, 0 failed, skips 6.8/battle (last 100), bb +0.33
```
