# Queue pc-scalarr-range: progress

Updated 2026-12-13 00:42:41 PC time (00:42 UTC), runner pid 132708.

- `prep` done, exit 0 in 4 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**242 of 248 battles** (98%), 0 failed. Running 12 min, 1252 battles/h, about 0 min left (ends ~00:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.1, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 71.55 | - | - | - | 11.2 |
| bb | 120 | 0 | 83.35 | +0.30 (31 robots) | ±0.06 | +0.20 .. +0.40 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 242 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 655 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 642 h before this step started: check it is not stale

### Queue log (last lines)

```
00:27:34 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:27:34 start prep
00:27:36 progress pushed to origin claude/pc-scalarr-range-progress (every 15 min)
00:31:05 prep exit=0 in 211 s
00:31:05 start livematch
00:31:05 watching livematch: 3 stop rule(s)
00:31:36 progress livematch: 12/248 (5%) battles, 1430/h, ETA 10 min, 0 failed, skips 7.7/battle (last 100), bb +0.17
```
