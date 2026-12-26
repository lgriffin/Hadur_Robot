# Queue pc-nv18: progress

Updated 2026-12-26 22:57:04 PC time (22:57 UTC), runner pid 8008.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**241 of 248 battles** (97%), 0 failed. Running 13 min, 1084 battles/h, about 0 min left (ends ~22:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 5.9, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 120 | 0 | 69.85 | - | - | - | 11.5 |
| bb | 121 | 0 | 83.79 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.44 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 241 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 989 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 976 h before this step started: check it is not stale

### Queue log (last lines)

```
22:41:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:41:57 start prep
22:42:00 progress pushed to origin claude/pc-nv18-progress (every 15 min)
22:43:44 prep exit=0 in 106 s
22:43:44 start livematch
22:43:44 watching livematch: 3 stop rule(s)
22:43:58 progress livematch: 2/248 (1%) battles, 511/h, ETA 29 min, 0 failed, skips 7.5/battle (last 100), bb +0.15
```
