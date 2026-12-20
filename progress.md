# Queue pc-lines85b: progress

Updated 2026-12-20 09:37:11 PC time (09:37 UTC), runner pid 190576.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1106 battles/h, about 0 min left (ends ~09:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.7, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.70 | - | - | - | 11.8 |
| bb | 123 | 0 | 84.07 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 832 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 819 h before this step started: check it is not stale

### Queue log (last lines)

```
09:22:03 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:22:03 start prep
09:22:05 progress pushed to origin claude/pc-lines85b-progress (every 15 min)
09:23:47 prep exit=0 in 103 s
09:23:47 start livematch
09:23:47 watching livematch: 3 stop rule(s)
09:24:04 progress livematch: 4/248 (2%) battles, 840/h, ETA 17 min, 0 failed, skips 0.2/battle (last 100)
```
