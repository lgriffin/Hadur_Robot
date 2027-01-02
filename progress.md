# Queue pc-open-lines: progress

Updated 2027-01-02 07:33:32 PC time (07:33 UTC), runner pid 17832.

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

**827 of 2340 battles** (35%), 0 failed. Running 12 min, 4253 battles/h, about 21 min left (ends ~07:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.9 overall, first 100 24.9, last 100 27.3; engine disables 71.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 138 | 0 | 92.90 | - | - | - | 23.9 |
| aa | 137 | 0 | 92.66 | -0.24 (95 robots) | ±0.34 | -0.76 .. +0.28 | 22.6 |
| k1 | 139 | 0 | 88.56 | -4.24 (95 robots) | ±2.62 | -8.25 .. -0.23 | 26.1 |
| k2 | 138 | 0 | 82.27 | -9.93 (95 robots) | ±3.93 | -15.94 .. -3.91 | 20.5 |
| k3 | 137 | 0 | 92.06 | -0.78 (95 robots) | ±0.44 | -1.46 .. -0.11 | 22.0 |
| k4 | 138 | 0 | 91.27 | -1.39 (95 robots) | ±0.95 | -2.84 .. +0.06 | 22.3 |

APS = mean difference over the robots read x 130 panel robots / 130 pairings.
A/A: aa - c -0.24 pts over 95 robots; 1% band ±1.00 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 827 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 24.2 a battle over the last 100 (first 100: 24.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1513 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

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
```
