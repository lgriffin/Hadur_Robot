# Queue pc-lines-zo: progress

Updated 2026-12-27 13:02:31 PC time (13:02 UTC), runner pid 40908.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1049 battles/h, about 0 min left (ends ~12:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 7.6, last 100 7.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.67 | - | - | - | 13.6 |
| bb | 124 | 0 | 84.17 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1003 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 990 h before this step started: check it is not stale

### scan

**211 of 216 battles** (98%), 0 failed. Running 6 min, 2158 battles/h, about 0 min left (ends ~13:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.5 overall, first 100 14.1, last 100 14.9; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 70 | 0 | 84.44 | - | - | - | 13.5 |
| aa | 71 | 0 | 84.13 | -0.31 (3 robots) | ±1.19 | -2.13 .. +1.51 | 13.7 |
| ln | 70 | 0 | 85.92 | +1.63 (3 robots) | ±1.16 | -0.14 .. +3.40 | 16.2 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c -0.31 pts over 3 robots; 1% band ±1.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 211 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 18.5 a battle over the last 24 (first 24: 15.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:40:19 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
12:40:19 start prep
12:40:22 progress pushed to origin claude/pc-lines-zo-progress (every 15 min)
12:42:28 prep exit=0 in 128 s
12:42:28 start livematch
12:42:28 watching livematch: 3 stop rule(s)
12:43:21 progress livematch: 31/248 (12%) battles, 2092/h, ETA 6 min, 0 failed, skips 7.6/battle (last 100), bb +0.31
12:56:39 livematch exit=0 in 850 s
12:56:39 start scan
12:56:39 watching scan: 4 stop rule(s)
```
