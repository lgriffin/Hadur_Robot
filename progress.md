# Queue pc-range-read: progress

Updated 2026-12-13 22:45:38 PC time (22:45 UTC), runner pid 105476.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending
- `clean` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1110 battles/h, about 0 min left (ends ~22:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.4 overall, first 100 2.6, last 100 2.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.12 | - | - | - | 4.5 |
| bb | 122 | 0 | 83.20 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.43 | 0.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 677 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 664 h before this step started: check it is not stale

### Queue log (last lines)

```
22:30:30 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:30:30 start prep
22:30:32 progress pushed to origin claude/pc-range-read-progress (every 15 min)
22:32:20 prep exit=0 in 110 s
22:32:20 start livematch
22:32:20 watching livematch: 3 stop rule(s)
22:32:31 progress livematch: 0/248 (0%) battles, 0 failed
```
