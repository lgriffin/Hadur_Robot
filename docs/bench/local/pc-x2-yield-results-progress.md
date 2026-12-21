# Queue pc-x2-yield: progress

Updated 2026-12-21 00:45:55 PC time (00:45 UTC), runner pid 135872.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1061 battles/h, about 0 min left (ends ~00:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.5, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.80 | - | - | - | 11.5 |
| bb | 124 | 0 | 84.13 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 847 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 834 h before this step started: check it is not stale

### scan

**57 of 72 battles** (79%), 0 failed. Running 1 min, 2513 battles/h, about 0 min left (ends ~00:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.5 overall, first 57 20.5, last 57 20.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 19 | 0 | 82.01 | - | - | - | 15.5 |
| aa | 22 | 0 | 81.12 | -0.89 (1 robots) | - | - | 15.1 |
| py | 16 | 0 | 83.48 | +1.95 (1 robots) | - | - | 34.1 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.89 pts over 1 robots; 1% band ±2.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 57 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.3 a battle over the last 24 (first 24: 22.7) |
| `skips 60 over 24 arms py` | halt | waiting | 16 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 15 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:28:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:28:45 start prep
00:28:48 progress pushed to origin claude/pc-x2-yield-progress (every 15 min)
00:30:31 prep exit=0 in 105 s
00:30:31 start livematch
00:30:31 watching livematch: 3 stop rule(s)
00:30:46 progress livematch: 3/248 (1%) battles, 715/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
00:44:33 livematch exit=0 in 841 s
00:44:33 start scan
00:44:33 watching scan: 5 stop rule(s)
```
