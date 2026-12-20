# Queue pc-pair4: progress

Updated 2026-12-20 11:11:50 PC time (11:11 UTC), runner pid 161796.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1176 battles/h, about 0 min left (ends ~11:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.6, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.73 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.21 | +0.32 (31 robots) | ±0.07 | +0.21 .. +0.42 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 833 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 820 h before this step started: check it is not stale

### scan

**92 of 144 battles** (64%), 0 failed. Running 2 min, 3416 battles/h, about 1 min left (ends ~11:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.9 overall, first 92 19.9, last 92 19.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 29 | 0 | 80.58 | - | - | - | 14.9 |
| aa | 32 | 0 | 80.15 | -0.43 (1 robots) | - | - | 15.4 |
| pa | 31 | 0 | 84.49 | +4.14 (1 robots) | - | - | 29.1 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.43 pts over 1 robots; 1% band ±2.12 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 92 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 20.8 a battle over the last 24 (first 24: 19.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 52 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:55:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:55:41 start prep
10:55:43 progress pushed to origin claude/pc-pair4-progress (every 15 min)
10:57:33 prep exit=0 in 112 s
10:57:33 start livematch
10:57:33 watching livematch: 3 stop rule(s)
10:57:42 progress livematch: 0/248 (0%) battles, 0 failed
11:10:12 livematch exit=0 in 759 s
11:10:12 start scan
11:10:12 watching scan: 4 stop rule(s)
```
