# Queue pc-ram-pre: progress

Updated 2026-12-13 09:22:54 PC time (09:22 UTC), runner pid 117992.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 9 min
- `read` running
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1037 battles/h, about 0 min left (ends ~09:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.2 overall, first 100 6.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.26 | - | - | - | 11.2 |
| bb | 124 | 0 | 84.02 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 663 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 650 h before this step started: check it is not stale

### scan

**1296 of 1296 battles** (100%), 0 failed. Running 9 min, 8464 battles/h, about 0 min left (ends ~09:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.4 overall, first 100 16.5, last 100 13.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 216 | 0 | 82.13 | - | - | - | 15.5 |
| aa | 216 | 0 | 82.25 | +0.12 (9 robots) | ±0.41 | -0.51 .. +0.74 | 15.6 |
| p1a | 216 | 0 | 78.73 | -3.46 (9 robots) | ±0.85 | -4.76 .. -2.16 | 15.2 |
| p1b | 216 | 0 | 78.33 | -3.86 (9 robots) | ±1.23 | -5.74 .. -1.98 | 15.5 |
| p2a | 216 | 0 | 75.06 | -7.13 (9 robots) | ±1.02 | -8.69 .. -5.57 | 15.2 |
| p0a | 216 | 0 | 77.12 | -5.07 (9 robots) | ±1.08 | -6.72 .. -3.41 | 15.6 |

APS = mean difference over the robots read x 9 panel robots / 9 pairings.
A/A: aa - c +0.12 pts over 9 robots; 1% band ±0.79 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1296 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.7 a battle over the last 24 (first 24: 18.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:53:40 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:53:40 start prep
08:53:42 progress pushed to origin claude/pc-ram-pre-progress (every 15 min)
08:57:46 prep exit=0 in 246 s
08:57:46 start livematch
08:57:46 watching livematch: 3 stop rule(s)
08:58:42 progress livematch: 33/248 (13%) battles, 2143/h, ETA 6 min, 0 failed, skips 6.5/battle (last 100), bb +0.31
09:12:08 livematch exit=0 in 861 s
09:12:08 start scan
09:12:08 watching scan: 4 stop rule(s)
09:21:19 scan exit=0 in 551 s
09:21:19 start read
```
