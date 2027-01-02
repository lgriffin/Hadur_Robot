# Queue pc-losses-jan2: progress

Updated 2027-01-02 04:41:45 PC time (04:41 UTC), runner pid 38644.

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

**4056 of 4824 battles** (84%), 0 failed. Running 2.5 h, 1736 battles/h, about 27 min left (ends ~05:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.3 overall, first 100 20.2, last 100 14.1; engine disables 28.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1353 | 0 | 89.28 | - | - | - | 14.5 |
| aa | 1349 | 0 | 89.20 | -0.07 (67 robots) | ±0.27 | -0.48 .. +0.34 | 14.5 |
| m | 1354 | 0 | 88.59 | -0.65 (67 robots) | ±0.91 | -2.04 .. +0.74 | 13.9 |

APS = mean difference over the robots read x 67 panel robots / 67 pairings.
A/A: aa - c -0.07 pts over 67 robots; 1% band ±0.32 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4056 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 14.1 a battle over the last 400 (first 400: 17.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 14.1 a battle over the last 400 (first 400: 17.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 768 battles unrun (about 27 min); every battle already fought is kept and a rerun resumes from it.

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
03:57:13 progress scan: 2732/4824 (57%) battles, 1436/h, ETA 1.5 h, 0 failed, skips 14.1/battle (last 100), aa -0.10, m -0.63
04:27:35 progress scan: 3671/4824 (76%) battles, 1858/h, ETA 37 min, 0 failed, skips 15.0/battle (last 100), aa -0.04, m -0.71
```
