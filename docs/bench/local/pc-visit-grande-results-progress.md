# Queue pc-visit-grande: progress

Updated 2026-12-31 05:39:37 PC time (05:39 UTC), runner pid 56108.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1082 battles/h, about 0 min left (ends ~05:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 6.3, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.51 | - | - | - | 12.6 |
| bb | 124 | 0 | 83.22 | +0.30 (31 robots) | ±0.06 | +0.20 .. +0.40 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1092 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1079 h before this step started: check it is not stale

### scan

**66 of 72 battles** (92%), 0 failed. Running 7 min, 534 battles/h, about 1 min left (ends ~05:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.4 overall, first 66 15.4, last 66 15.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 22 | 0 | 61.09 | - | - | - | 15.0 |
| aa | 22 | 0 | 59.59 | -0.00 (1 robots) | - | - | 15.0 |
| vg | 22 | 0 | 62.67 | +0.00 (1 robots) | - | - | 16.1 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.
A/A: aa - c -1.50 pts over 1 robots; 1% band ±2.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 66 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms vg` | halt | waiting | 22 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:16:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
05:16:26 start prep
05:16:29 progress pushed to origin claude/pc-visit-grande-progress (every 15 min)
05:18:26 prep exit=0 in 120 s
05:18:26 start livematch
05:18:26 watching livematch: 3 stop rule(s)
05:18:27 progress livematch: 0/248 (0%) battles, 0 failed
05:32:11 livematch exit=0 in 825 s
05:32:11 start scan
05:32:11 watching scan: 4 stop rule(s)
```
