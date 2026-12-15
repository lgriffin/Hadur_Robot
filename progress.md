# Queue pc-cover-pk: progress

Updated 2026-12-15 10:42:07 PC time (10:42 UTC), runner pid 160084.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1105 battles/h, about 0 min left (ends ~10:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.0, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.72 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.98 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 713 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 700 h before this step started: check it is not stale

### scan

**389 of 480 battles** (81%), 0 failed. Running 14 min, 1612 battles/h, about 3 min left (ends ~10:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.6 overall, first 100 11.1, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 99 | 0 | 67.19 | - | - | - | 10.6 |
| aa | 98 | 0 | 66.71 | -0.47 (5 robots) | ±0.56 | -1.33 .. +0.39 | 10.5 |
| cp | 97 | 0 | 68.91 | +1.96 (5 robots) | ±1.19 | +0.15 .. +3.78 | 10.6 |
| pk | 95 | 0 | 67.61 | +0.66 (5 robots) | ±1.04 | -0.93 .. +2.26 | 10.6 |

APS = mean difference over the robots read x 5 panel robots / 5 pairings.
A/A: aa - c -0.47 pts over 5 robots; 1% band ±1.18 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 389 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.0 a battle over the last 24 (first 24: 12.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 91 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:11:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:11:51 start prep
10:11:53 progress pushed to origin claude/pc-cover-pk-progress (every 15 min)
10:14:09 prep exit=0 in 138 s
10:14:09 start livematch
10:14:09 watching livematch: 3 stop rule(s)
10:14:52 progress livematch: 27/248 (11%) battles, 2298/h, ETA 6 min, 0 failed, skips 7.8/battle (last 100), bb +0.26
10:27:38 livematch exit=0 in 808 s
10:27:38 start scan
10:27:38 watching scan: 4 stop rule(s)
```
