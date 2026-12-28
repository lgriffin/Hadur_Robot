# Queue pc-matrix-low: progress

Updated 2026-12-28 01:42:21 PC time (01:42 UTC), runner pid 52408.

- `prep` done, exit 0 in 7 min
- `livematch` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**167 of 248 battles** (67%), 0 failed. Running 9 min, 1174 battles/h, about 4 min left (ends ~01:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.3, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 81 | 0 | 69.63 | - | - | - | 11.5 |
| bb | 86 | 0 | 83.77 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.46 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 167 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 81 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1016 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1003 h before this step started: check it is not stale

### Queue log (last lines)

```
01:27:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
01:27:13 start prep
01:27:16 progress pushed to origin claude/pc-matrix-low-progress (every 15 min)
01:33:49 prep exit=0 in 395 s
01:33:49 start livematch
01:33:49 watching livematch: 3 stop rule(s)
01:34:17 progress livematch: 11/248 (4%) battles, 1405/h, ETA 10 min, 0 failed, skips 6.3/battle (last 100), bb +0.33
```
