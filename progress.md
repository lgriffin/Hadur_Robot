# Queue pc-dg-pair: progress

Updated 2026-12-19 12:04:44 PC time (12:04 UTC), runner pid 179472.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` halted, exit 75 in 8 min, HALTED by skips 60 over 24: 79.0 a battle over the last 24 (first 24: 79.1)
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1083 battles/h, about 0 min left (ends ~11:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.8, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.17 | - | - | - | 11.8 |
| bb | 124 | 0 | 83.60 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 810 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 797 h before this step started: check it is not stale

### scan

**25 of 96 battles** (26%), 0 failed. Running 8 min, 186 battles/h, about 23 min left (ends ~12:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 76.1 overall, first 25 76.1, last 25 76.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 7 | 0 | 58.33 | - | - | - | 11.4 |
| aa | 4 | 0 | 52.83 | -5.50 (1 robots) | - | - | 11.0 |
| dp | 9 | 0 | 70.18 | +13.86 (1 robots) | - | - | 31.0 |
| dq | 5 | 0 | 71.13 | +14.80 (1 robots) | - | - | 299.8 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -5.50 pts over 1 robots; 1% band ±5.17 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 25 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | TRIPPED | 79.0 a battle over the last 24 (first 24: 79.1) |
| `skips 60 over 8 arms dq` | halt | waiting | 5 of 8 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 71 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:40:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
11:40:29 start prep
11:40:32 progress pushed to origin claude/pc-dg-pair-progress (every 15 min)
11:42:55 prep exit=0 in 145 s
11:42:55 start livematch
11:42:55 watching livematch: 3 stop rule(s)
11:43:30 progress livematch: 20/248 (8%) battles, 2045/h, ETA 7 min, 0 failed, skips 8.7/battle (last 100), bb +0.34
11:56:39 livematch exit=0 in 824 s
11:56:39 start scan
11:56:39 watching scan: 5 stop rule(s)
12:04:41 STOP scan by rule skips 60 over 24: 79.0 a battle over the last 24 (first 24: 79.1); 25 battles fought and kept, 71 battles left unrun (about 23 min)
12:04:42 scan exit=75 in 482 s (halted, skips 60 over 24)
12:04:44 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/2164
12:04:44 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
```
