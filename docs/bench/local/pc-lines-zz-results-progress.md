# Queue pc-lines-zz: progress

Updated 2026-12-29 22:58:24 PC time (22:58 UTC), runner pid 10584.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `screen` done, exit 0 in 7 min
- `select` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1075 battles/h, about 0 min left (ends ~22:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.2, last 100 7.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.44 | - | - | - | 12.3 |
| bb | 124 | 0 | 83.41 | +0.30 (31 robots) | ±0.07 | +0.20 .. +0.41 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1061 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1048 h before this step started: check it is not stale

### screen

**624 of 624 battles** (100%), 0 failed. Running 7 min, 5114 battles/h, about 0 min left (ends ~22:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.2 overall, first 100 15.9, last 100 15.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 312 | 0 | 94.92 | - | - | - | 16.4 |
| ln | 312 | 0 | 65.39 | -29.53 (78 robots) | ±5.00 | -37.19 .. -21.87 | 14.0 |

APS = mean difference over the robots read x 78 panel robots / 78 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 624 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 13.5 a battle over the last 24 (first 24: 16.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scan

**96 of 144 battles** (67%), 0 failed. Running 1 min, 6597 battles/h, about 0 min left (ends ~22:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.1 overall, first 96 18.1, last 96 18.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 32 | 0 | 96.26 | - | - | - | 18.5 |
| aa | 32 | 0 | 96.40 | +0.01 (2 robots) | ±0.03 | -0.03 .. +0.05 | 18.1 |
| ln | 32 | 0 | 96.80 | +0.03 (2 robots) | ±0.14 | -0.18 .. +0.24 | 17.8 |

APS = mean difference over the robots read x 2 panel robots / 31 pairings.
A/A: aa - c +0.14 pts over 2 robots; 1% band ±2.06 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 17.2 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 48 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:34:10 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:34:10 start prep
22:34:13 progress pushed to origin claude/pc-lines-zz-progress (every 15 min)
22:36:21 prep exit=0 in 131 s
22:36:21 start livematch
22:36:21 watching livematch: 3 stop rule(s)
22:37:12 progress livematch: 25/248 (10%) battles, 1788/h, ETA 7 min, 0 failed, skips 6.1/battle (last 100), bb +0.39
22:50:11 livematch exit=0 in 830 s
22:50:11 start screen
22:50:11 watching screen: 4 stop rule(s)
22:57:31 screen exit=0 in 439 s
22:57:31 start select
22:57:31 select exit=0 in 0 s
22:57:31 start scan
22:57:31 watching scan: 4 stop rule(s)
```
