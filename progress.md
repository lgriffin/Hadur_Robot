# Queue pc-strong: progress

Updated 2026-12-31 16:15:37 PC time (16:15 UTC), runner pid 39540.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `gaff` pending
- `solo` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1019 battles/h, about 0 min left (ends ~15:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.1, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.19 | - | - | - | 12.5 |
| bb | 124 | 0 | 83.64 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1101 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1088 h before this step started: check it is not stale

### scan

**1075 of 1080 battles** (100%), 0 failed. Running 58 min, 1070 battles/h, about 0 min left (ends ~16:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.3 overall, first 100 14.3, last 100 13.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 359 | 0 | 77.71 | - | - | - | 12.9 |
| aa | 358 | 0 | 77.56 | -0.15 (15 robots) | ±0.48 | -0.87 .. +0.58 | 13.0 |
| sl | 358 | 0 | 81.15 | +3.52 (15 robots) | ±1.21 | +1.67 .. +5.37 | 13.8 |

APS = mean difference over the robots read x 15 panel robots / 15 pairings.
A/A: aa - c -0.15 pts over 15 robots; 1% band ±0.62 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1075 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms sl` | halt | ok | 14.0 a battle over the last 24 (first 24: 15.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:59:59 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
14:59:59 start prep
15:00:02 progress pushed to origin claude/pc-strong-progress (every 15 min)
15:02:44 prep exit=0 in 165 s
15:02:44 start livematch
15:02:44 watching livematch: 3 stop rule(s)
15:03:00 progress livematch: 0/248 (0%) battles, 0 failed
15:17:20 livematch exit=0 in 876 s
15:17:20 start scan
15:17:20 watching scan: 4 stop rule(s)
15:33:15 progress scan: 340/1080 (31%) battles, 1282/h, ETA 35 min, 0 failed, skips 12.9/battle (last 100), aa -0.06, sl +2.81
16:03:31 progress scan: 923/1080 (85%) battles, 1158/h, ETA 8 min, 0 failed, skips 14.1/battle (last 100), aa -0.26, sl +3.53
```
