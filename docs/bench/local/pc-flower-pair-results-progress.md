# Queue pc-flower-pair: progress

Updated 2026-12-21 17:53:54 PC time (17:53 UTC), runner pid 141856.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1079 battles/h, about 0 min left (ends ~17:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.2, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.23 | - | - | - | 12.4 |
| bb | 124 | 0 | 84.02 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 864 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 851 h before this step started: check it is not stale

### scan

**16 of 72 battles** (22%), 0 failed. Running 0 min, 2197 battles/h, about 2 min left (ends ~17:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.4 overall, first 16 26.4, last 16 26.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 6 | 0 | 90.16 | - | - | - | 24.3 |
| aa | 6 | 0 | 89.82 | -0.34 (1 robots) | - | - | 23.2 |
| pd | 4 | 0 | 95.23 | +5.24 (1 robots) | - | - | 34.5 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.34 pts over 1 robots; 1% band ±4.77 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 16 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 16 of 24 battles to read |
| `skips 60 over 24 arms pd` | halt | waiting | 4 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 56 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:37:45 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
17:37:45 start prep
17:37:47 progress pushed to origin claude/pc-flower-pair-progress (every 15 min)
17:39:41 prep exit=0 in 115 s
17:39:41 start livematch
17:39:41 watching livematch: 3 stop rule(s)
17:39:46 progress livematch: 0/248 (0%) battles, 0 failed
17:53:28 livematch exit=0 in 827 s
17:53:28 start scan
17:53:28 watching scan: 5 stop rule(s)
```
