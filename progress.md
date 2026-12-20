# Queue pc-lines-d: progress

Updated 2026-12-20 16:19:02 PC time (16:19 UTC), runner pid 196884.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**245 of 248 battles** (99%), 0 failed. Running 13 min, 1115 battles/h, about 0 min left (ends ~16:19 PC time). Last battle 1 min ago.
Skipped turns a battle: 6.8 overall, first 100 6.7, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 122 | 0 | 70.23 | - | - | - | 11.2 |
| bb | 123 | 0 | 83.63 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 245 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 838 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 825 h before this step started: check it is not stale

### Queue log (last lines)

```
16:03:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:03:54 start prep
16:03:56 progress pushed to origin claude/pc-lines-d-progress (every 15 min)
16:05:50 prep exit=0 in 116 s
16:05:50 start livematch
16:05:50 watching livematch: 3 stop rule(s)
16:05:54 progress livematch: 0/248 (0%) battles, 0 failed
```
