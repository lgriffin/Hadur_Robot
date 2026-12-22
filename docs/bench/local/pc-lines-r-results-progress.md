# Queue pc-lines-r: progress

Updated 2026-12-22 21:07:44 PC time (21:07 UTC), runner pid 178216.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~21:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 7.5, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.81 | - | - | - | 12.1 |
| bb | 124 | 0 | 84.28 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 891 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 878 h before this step started: check it is not stale

### scan

**366 of 432 battles** (85%), 0 failed. Running 4 min, 5046 battles/h, about 1 min left (ends ~21:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.5 overall, first 100 18.3, last 100 18.3; engine disables 9.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 123 | 0 | 97.83 | - | - | - | 20.1 |
| aa | 122 | 0 | 97.74 | -0.09 (6 robots) | ±0.15 | -0.32 .. +0.14 | 22.1 |
| ln | 121 | 0 | 99.07 | +1.28 (6 robots) | ±0.39 | +0.68 .. +1.88 | 22.2 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c -0.09 pts over 6 robots; 1% band ±1.05 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 366 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 18.3 a battle over the last 24 (first 24: 20.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 66 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:47:32 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:47:32 start prep
20:47:36 progress pushed to origin claude/pc-lines-r-progress (every 15 min)
20:49:34 prep exit=0 in 121 s
20:49:34 start livematch
20:49:34 watching livematch: 3 stop rule(s)
20:50:35 progress livematch: 35/248 (14%) battles, 2079/h, ETA 6 min, 0 failed, skips 7.9/battle (last 100), bb +0.33
21:03:22 livematch exit=0 in 828 s
21:03:22 start scan
21:03:22 watching scan: 4 stop rule(s)
```
