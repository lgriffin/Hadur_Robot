# Queue pc-losses-jan2: progress

Updated 2027-01-02 03:56:13 PC time (03:56 UTC), runner pid 38644.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1027 battles/h, about 0 min left (ends ~02:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.3 overall, first 100 8.4, last 100 7.8; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.92 | - | - | - | 14.6 |
| bb | 124 | 0 | 83.97 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1136 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1123 h before this step started: check it is not stale

### scan

**2699 of 4824 battles** (56%), 0 failed. Running 1.8 h, 1436 battles/h, about 1.5 h left (ends ~05:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.3 overall, first 100 20.2, last 100 13.9; engine disables 25.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 898 | 0 | 89.24 | - | - | - | 14.6 |
| aa | 901 | 0 | 89.18 | -0.06 (67 robots) | ±0.31 | -0.53 .. +0.40 | 14.5 |
| m | 900 | 0 | 88.60 | -0.62 (67 robots) | ±0.94 | -2.06 .. +0.81 | 13.9 |

APS = mean difference over the robots read x 67 panel robots / 67 pairings.
A/A: aa - c -0.06 pts over 67 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2699 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 13.3 a battle over the last 400 (first 400: 17.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 13.3 a battle over the last 400 (first 400: 17.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2125 battles unrun (about 1.5 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:55:03 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
01:55:03 start prep
01:55:06 progress pushed to origin claude/pc-losses-jan2-progress (every 15 min)
01:55:35 prep exit=0 in 31 s
01:55:35 start livematch
01:55:35 watching livematch: 3 stop rule(s)
01:56:04 progress livematch: 8/248 (3%) battles, 987/h, ETA 15 min, 0 failed, skips 9.9/battle (last 100), bb +0.21
02:10:04 livematch exit=0 in 869 s
02:10:04 start scan
02:10:04 watching scan: 5 stop rule(s)
02:26:20 progress scan: 507/4824 (11%) battles, 1870/h, ETA 2.3 h, 0 failed, skips 14.4/battle (last 100), aa -0.70, m -0.82
02:56:37 progress scan: 1301/4824 (27%) battles, 1568/h, ETA 2.2 h, 0 failed, skips 13.4/battle (last 100), aa -0.29, m -0.68
03:26:55 progress scan: 2005/4824 (42%) battles, 1400/h, ETA 2.0 h, 0 failed, skips 13.3/battle (last 100), aa -0.09, m -0.63
```
