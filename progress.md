# Queue pc-stage0-ext: progress

Updated 2026-12-13 13:48:55 PC time (13:48 UTC), runner pid 6900.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1096 battles/h, about 0 min left (ends ~13:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.5, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.23 | - | - | - | 11.0 |
| bb | 124 | 0 | 83.81 | +0.32 (31 robots) | ±0.06 | +0.22 .. +0.42 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 667 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 654 h before this step started: check it is not stale

### scan

**1408 of 1800 battles** (78%), 0 failed. Running 47 min, 1724 battles/h, about 14 min left (ends ~14:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 12.6, last 100 9.2; engine disables 44.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 703 | 0 | 82.61 | - | - | - | 20.1 |
| bb | 705 | 0 | 86.07 | +3.45 (150 robots) | ±0.81 | +2.21 .. +4.70 | 1.3 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1408 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 20.0 a battle over the last 200 (first 200: 20.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 392 battles unrun (about 14 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 654 h before this step started: check it is not stale

### Queue log (last lines)

```
12:48:16 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:48:16 start prep
12:48:18 progress pushed to origin claude/pc-stage0-ext-progress (every 15 min)
12:48:38 prep exit=0 in 22 s
12:48:38 start livematch
12:48:38 watching livematch: 3 stop rule(s)
12:49:17 progress livematch: 15/248 (6%) battles, 1410/h, ETA 10 min, 0 failed, skips 5.1/battle (last 100), bb +0.39
13:02:13 livematch exit=0 in 814 s
13:02:13 start scan
13:02:13 watching scan: 4 stop rule(s)
13:19:36 progress scan: 569/1800 (32%) battles, 1965/h, ETA 38 min, 0 failed, skips 13.9/battle (last 100), bb +3.51
```
