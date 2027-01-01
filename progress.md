# Queue pc-wall-rule: progress

Updated 2027-01-01 22:05:36 PC time (22:05 UTC), runner pid 48288.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `ordinary` pending
- `pick` pending
- `doubt` pending
- `read` pending
- `pr` pending

### livematch

**247 of 248 battles** (100%), 0 failed. Running 13 min, 1138 battles/h, about 0 min left (ends ~22:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.8 overall, first 100 10.8, last 100 8.7; engine disables 8.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 70.57 | - | - | - | 17.2 |
| bb | 124 | 0 | 83.38 | +0.33 (31 robots) | ±0.06 | +0.23 .. +0.42 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 247 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1132 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1119 h before this step started: check it is not stale

### Queue log (last lines)

```
21:50:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:50:29 start prep
21:50:31 progress pushed to origin claude/pc-wall-rule-progress (every 15 min)
21:52:35 prep exit=0 in 125 s
21:52:35 start livematch
21:52:35 watching livematch: 3 stop rule(s)
21:53:30 progress livematch: 26/248 (10%) battles, 1691/h, ETA 8 min, 0 failed, skips 8.2/battle (last 100), bb +0.20
```
