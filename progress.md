# Queue pc-dg4-cap: progress

Updated 2026-12-25 22:33:50 PC time (22:33 UTC), runner pid 124620.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1045 battles/h, about 0 min left (ends ~22:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 7.8, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.07 | - | - | - | 13.0 |
| bb | 124 | 0 | 84.10 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.44 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 964 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 951 h before this step started: check it is not stale

### scan

**33 of 72 battles** (46%), 0 failed. Running 14 min, 141 battles/h, about 17 min left (ends ~22:50 PC time). Last battle 1 min ago.
Skipped turns a battle: 18.2 overall, first 33 18.2, last 33 18.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 7 | 0 | 66.82 | - | - | - | 24.1 |
| aa | 12 | 0 | 64.00 | -2.82 (1 robots) | - | - | 24.2 |
| nc | 14 | 0 | 46.07 | -18.97 (1 robots) | - | - | 9.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -2.82 pts over 1 robots; 1% band ±3.93 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 33 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 250 over 16 arms c aa` | halt | ok | 24.6 a battle over the last 16 (first 16: 25.6) |
| `skips 60 over 16 arms nc` | halt | waiting | 14 of 16 battles to read |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 39 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:03:31 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:03:31 start prep
22:03:34 progress pushed to origin claude/pc-dg4-cap-progress (every 15 min)
22:05:31 prep exit=0 in 120 s
22:05:31 start livematch
22:05:31 watching livematch: 3 stop rule(s)
22:05:32 progress livematch: 0/248 (0%) battles, 0 failed
22:19:46 livematch exit=0 in 854 s
22:19:46 start scan
22:19:46 watching scan: 5 stop rule(s)
```
