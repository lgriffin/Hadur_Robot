# Queue pc-peak-k-inc: progress

Updated 2026-12-13 00:16:32 PC time (00:16 UTC), runner pid 96180.

- `prep` done, exit 0 in 5 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**235 of 248 battles** (95%), 0 failed. Running 10 min, 1392 battles/h, about 1 min left (ends ~00:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.3 overall, first 100 8.4, last 100 12.0; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 117 | 0 | 70.19 | - | - | - | 19.6 |
| bb | 118 | 0 | 83.62 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 235 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 13 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 654 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 641 h before this step started: check it is not stale

### Queue log (last lines)

```
00:01:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:01:24 start prep
00:01:29 progress pushed to origin claude/pc-peak-k-inc-progress (every 15 min)
00:06:24 prep exit=0 in 299 s
00:06:24 start livematch
00:06:24 watching livematch: 3 stop rule(s)
00:06:26 progress livematch: 0/248 (0%) battles, 0 failed
```
