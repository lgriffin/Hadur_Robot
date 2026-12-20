# Queue pc-engine13: progress

Updated 2026-12-20 14:34:32 PC time (14:34 UTC), runner pid 155636.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 14 min
- `e113` running
- `e112` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1092 battles/h, about 0 min left (ends ~14:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.7, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.50 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.98 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 837 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 824 h before this step started: check it is not stale

### e113

**0 of 384 battles** (0%), 0 failed. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c13 | 0 | 0 | - | - | - | - | - |
| aa13 | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 16 panel robots / 16 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 0 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 384 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:19:23 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:19:23 start prep
14:19:26 progress pushed to origin claude/pc-engine13-progress (every 15 min)
14:20:34 prep exit=0 in 70 s
14:20:34 start livematch
14:20:34 watching livematch: 3 stop rule(s)
14:21:24 progress livematch: 30/248 (12%) battles, 2141/h, ETA 6 min, 0 failed, skips 8.2/battle (last 100), bb +0.26
14:34:12 livematch exit=0 in 817 s
14:34:12 start e113
14:34:12 watching e113: 4 stop rule(s)
```
