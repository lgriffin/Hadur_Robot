# Queue pc-x2-yield: progress

Updated 2026-12-21 00:43:54 PC time (00:43 UTC), runner pid 135872.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1104 battles/h, about 0 min left (ends ~00:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.5, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.80 | - | - | - | 11.5 |
| bb | 123 | 0 | 84.13 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 847 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 834 h before this step started: check it is not stale

### Queue log (last lines)

```
00:28:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:28:45 start prep
00:28:48 progress pushed to origin claude/pc-x2-yield-progress (every 15 min)
00:30:31 prep exit=0 in 105 s
00:30:31 start livematch
00:30:31 watching livematch: 3 stop rule(s)
00:30:46 progress livematch: 3/248 (1%) battles, 715/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
```
