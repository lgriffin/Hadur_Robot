# Queue pc-open-lines: progress

Updated 2027-01-02 07:48:45 PC time (07:48 UTC), runner pid 17832.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 14 min
- `screen` running
- `select` pending
- `scan-k1` pending
- `scan-k2` pending
- `scan-k3` pending
- `scan-k4` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1063 battles/h, about 0 min left (ends ~07:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.1, last 100 7.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.97 | - | - | - | 12.2 |
| bb | 124 | 0 | 83.64 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1141 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1128 h before this step started: check it is not stale

### screen

**1926 of 2340 battles** (82%), 0 failed. Running 27 min, 4300 battles/h, about 6 min left (ends ~07:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.0 overall, first 100 24.9, last 100 24.3; engine disables 195.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 320 | 0 | 92.83 | - | - | - | 24.5 |
| aa | 319 | 0 | 92.67 | -0.16 (129 robots) | ±0.23 | -0.51 .. +0.19 | 24.2 |
| k1 | 322 | 0 | 88.84 | -3.91 (129 robots) | ±2.15 | -7.19 .. -0.62 | 26.6 |
| k2 | 321 | 0 | 82.76 | -9.99 (129 robots) | ±3.54 | -15.41 .. -4.57 | 22.3 |
| k3 | 322 | 0 | 92.14 | -0.60 (129 robots) | ±0.34 | -1.12 .. -0.09 | 22.6 |
| k4 | 322 | 0 | 91.73 | -1.02 (129 robots) | ±0.69 | -2.08 .. +0.04 | 23.8 |

APS = mean difference over the robots read x 130 panel robots / 130 pairings.
A/A: aa - c -0.16 pts over 129 robots; 1% band ±0.65 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1926 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 24.1 a battle over the last 100 (first 100: 24.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 414 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:03:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
07:03:14 start prep
07:03:17 progress pushed to origin claude/pc-open-lines-progress (every 15 min)
07:07:52 prep exit=0 in 277 s
07:07:52 start livematch
07:07:52 watching livematch: 3 stop rule(s)
07:08:16 progress livematch: 6/248 (2%) battles, 893/h, ETA 16 min, 0 failed, skips 9.2/battle (last 100), bb +0.20
07:21:52 livematch exit=0 in 839 s
07:21:52 start screen
07:21:52 watching screen: 4 stop rule(s)
07:38:36 progress screen: 1201/2340 (51%) battles, 4305/h, ETA 16 min, 0 failed, skips 24.6/battle (last 100), aa -0.27, k1 -3.71, k2 -9.45, k3 -0.65, k4 -1.25
```
