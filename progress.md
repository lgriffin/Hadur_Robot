# Queue pc-gap-cover: progress

Updated 2026-12-16 05:33:00 PC time (05:33 UTC), runner pid 150100.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1147 battles/h, about 0 min left (ends ~05:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 6.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 69.96 | - | - | - | 10.8 |
| bb | 124 | 0 | 83.67 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 732 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 719 h before this step started: check it is not stale

### Queue log (last lines)

```
05:17:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:17:52 start prep
05:17:54 progress pushed to origin claude/pc-gap-cover-progress (every 15 min)
05:20:04 prep exit=0 in 132 s
05:20:04 start livematch
05:20:04 watching livematch: 3 stop rule(s)
05:20:54 progress livematch: 29/248 (12%) battles, 2113/h, ETA 6 min, 0 failed, skips 6.9/battle (last 100), bb +0.33
```
