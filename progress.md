# Queue pc-lines-s: progress

Updated 2026-12-22 22:30:12 PC time (22:30 UTC), runner pid 156744.

- `prep` done, exit 0 in 3 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**242 of 248 battles** (98%), 0 failed. Running 13 min, 1161 battles/h, about 0 min left (ends ~22:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.2 overall, first 100 11.8, last 100 17.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 69.34 | - | - | - | 17.6 |
| bb | 120 | 0 | 84.33 | +0.38 (31 robots) | ±0.07 | +0.28 .. +0.48 | 10.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 242 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 893 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 880 h before this step started: check it is not stale

### Queue log (last lines)

```
22:15:01 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:15:01 start prep
22:15:04 progress pushed to origin claude/pc-lines-s-progress (every 15 min)
22:17:42 prep exit=0 in 160 s
22:17:42 start livematch
22:17:42 watching livematch: 3 stop rule(s)
22:18:03 progress livematch: 4/248 (2%) battles, 679/h, ETA 22 min, 0 failed, skips 0.2/battle (last 100)
```
