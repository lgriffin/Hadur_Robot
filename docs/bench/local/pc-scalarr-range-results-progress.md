# Queue pc-scalarr-range: progress

Updated 2026-12-13 00:54:46 PC time (00:54 UTC), runner pid 132708.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~00:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.1, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.61 | - | - | - | 11.2 |
| bb | 124 | 0 | 83.45 | +0.30 (31 robots) | ±0.06 | +0.21 .. +0.40 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 655 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 642 h before this step started: check it is not stale

### scan

**108 of 120 battles** (90%), 0 failed. Running 10 min, 656 battles/h, about 1 min left (ends ~00:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.5, last 100 7.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 19 | 0 | 41.49 | - | - | - | 7.6 |
| aa | 23 | 0 | 42.49 | +1.00 (1 robots) | - | - | 9.3 |
| d260 | 21 | 0 | 26.31 | -15.73 (1 robots) | - | - | 7.0 |
| d300 | 22 | 0 | 30.55 | -11.49 (1 robots) | - | - | 7.0 |
| d350 | 23 | 0 | 27.83 | -14.21 (1 robots) | - | - | 6.5 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.00 pts over 1 robots; 1% band ±2.56 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 108 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 6.5 a battle over the last 24 (first 24: 8.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 12 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:27:34 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:27:34 start prep
00:27:36 progress pushed to origin claude/pc-scalarr-range-progress (every 15 min)
00:31:05 prep exit=0 in 211 s
00:31:05 start livematch
00:31:05 watching livematch: 3 stop rule(s)
00:31:36 progress livematch: 12/248 (5%) battles, 1430/h, ETA 10 min, 0 failed, skips 7.7/battle (last 100), bb +0.17
00:44:54 livematch exit=0 in 828 s
00:44:54 start scan
00:44:54 watching scan: 4 stop rule(s)
```
