# Queue pc-gun-force-short: progress

Updated 2026-12-30 18:44:08 PC time (18:44 UTC), runner pid 51244.

- `prep` done, exit 0 in 2 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**246 of 248 battles** (99%), 0 failed. Running 13 min, 1126 battles/h, about 0 min left (ends ~18:44 PC time). Last battle 1 min ago.
Skipped turns a battle: 7.4 overall, first 100 6.6, last 100 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.93 | - | - | - | 13.1 |
| bb | 122 | 0 | 83.47 | +0.32 (31 robots) | ±0.07 | +0.21 .. +0.43 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 246 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1081 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1068 h before this step started: check it is not stale

### Queue log (last lines)

```
18:29:01 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:29:01 start prep
18:29:04 progress pushed to origin claude/pc-gun-force-short-progress (every 15 min)
18:31:02 prep exit=0 in 120 s
18:31:02 start livematch
18:31:02 watching livematch: 3 stop rule(s)
18:32:02 progress livematch: 30/248 (12%) battles, 1788/h, ETA 7 min, 0 failed, skips 7.1/battle (last 100), bb +0.37
```
