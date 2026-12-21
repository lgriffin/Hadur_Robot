# Queue pc-lines-m: progress

Updated 2026-12-21 14:31:17 PC time (14:31 UTC), runner pid 177584.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1076 battles/h, about 0 min left (ends ~14:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.0, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.72 | - | - | - | 11.6 |
| bb | 124 | 0 | 84.06 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 861 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 848 h before this step started: check it is not stale

### scan

**56 of 72 battles** (78%), 0 failed. Running 1 min, 2244 battles/h, about 0 min left (ends ~14:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.1 overall, first 56 32.1, last 56 32.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 20 | 0 | 80.21 | - | - | - | 30.4 |
| aa | 19 | 0 | 78.97 | -1.25 (1 robots) | - | - | 32.1 |
| ln | 17 | 0 | 81.83 | +2.23 (1 robots) | - | - | 34.0 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -1.25 pts over 1 robots; 1% band ±2.64 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 56 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | waiting | 17 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 16 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:14:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:14:08 start prep
14:14:11 progress pushed to origin claude/pc-lines-m-progress (every 15 min)
14:15:57 prep exit=0 in 109 s
14:15:57 start livematch
14:15:57 watching livematch: 3 stop rule(s)
14:16:09 progress livematch: 0/248 (0%) battles, 0 failed
14:29:47 livematch exit=0 in 829 s
14:29:47 start scan
14:29:47 watching scan: 4 stop rule(s)
```
