# Queue pc-stage0-ext: progress

Updated 2026-12-13 13:03:25 PC time (13:03 UTC), runner pid 6900.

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

**35 of 1800 battles** (2%), 0 failed. Running 1 min, 1760 battles/h, about 1.0 h left (ends ~14:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.0 overall, first 35 14.0, last 35 14.0; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 17 | 0 | 81.33 | - | - | - | 27.7 |
| bb | 18 | 0 | 86.90 | +5.60 (14 robots) | ±3.03 | +0.97 .. +10.23 | 1.1 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 35 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 17 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1765 battles unrun (about 1.0 h); every battle already fought is kept and a rerun resumes from it.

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
```
