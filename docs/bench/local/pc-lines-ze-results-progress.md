# Queue pc-lines-ze: progress

Updated 2026-12-24 12:46:28 PC time (12:46 UTC), runner pid 206868.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1019 battles/h, about 0 min left (ends ~12:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.7 overall, first 100 8.6, last 100 9.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.68 | - | - | - | 14.6 |
| bb | 124 | 0 | 83.81 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.44 | 4.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 931 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 918 h before this step started: check it is not stale

### scan

**232 of 288 battles** (81%), 0 failed. Running 3 min, 5441 battles/h, about 1 min left (ends ~12:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.3 overall, first 100 16.8, last 100 16.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 76 | 0 | 96.30 | - | - | - | 15.8 |
| aa | 77 | 0 | 96.15 | -0.15 (4 robots) | ±0.33 | -0.66 .. +0.36 | 15.9 |
| ln | 79 | 0 | 97.52 | +1.30 (4 robots) | ±1.35 | -0.77 .. +3.37 | 17.3 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c -0.15 pts over 4 robots; 1% band ±1.33 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 232 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 16.7 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 56 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:27:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
12:27:15 start prep
12:27:17 progress pushed to origin claude/pc-lines-ze-progress (every 15 min)
12:29:17 prep exit=0 in 122 s
12:29:17 start livematch
12:29:17 watching livematch: 3 stop rule(s)
12:30:18 progress livematch: 34/248 (14%) battles, 2023/h, ETA 6 min, 0 failed, skips 8.4/battle (last 100), bb +0.32
12:43:54 livematch exit=0 in 876 s
12:43:54 start scan
12:43:54 watching scan: 4 stop rule(s)
```
