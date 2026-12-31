# Queue pc-span-aim: progress

Updated 2026-12-31 00:19:31 PC time (00:19 UTC), runner pid 20368.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `screen` pending
- `select` pending
- `scan-sp` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1134 battles/h, about 0 min left (ends ~00:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.5 overall, first 100 7.2, last 100 9.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.23 | - | - | - | 13.4 |
| bb | 123 | 0 | 83.68 | +0.34 (31 robots) | ±0.08 | +0.22 .. +0.46 | 3.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1086 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1073 h before this step started: check it is not stale

### Queue log (last lines)

```
00:04:23 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
00:04:23 start prep
00:04:26 progress pushed to origin claude/pc-span-aim-progress (every 15 min)
00:06:26 prep exit=0 in 123 s
00:06:26 start livematch
00:06:26 watching livematch: 3 stop rule(s)
00:07:25 progress livematch: 36/248 (15%) battles, 2221/h, ETA 6 min, 0 failed, skips 7.0/battle (last 100), bb +0.15
```
