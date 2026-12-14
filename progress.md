# Queue pc-cover: progress

Updated 2026-12-14 04:56:51 PC time (04:56 UTC), runner pid 142712.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1076 battles/h, about 0 min left (ends ~04:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.6, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.42 | - | - | - | 11.5 |
| bb | 124 | 0 | 84.44 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 683 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 670 h before this step started: check it is not stale

### scan

**127 of 216 battles** (59%), 0 failed. Running 15 min, 525 battles/h, about 10 min left (ends ~05:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.8 overall, first 100 8.9, last 100 8.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 41 | 0 | 42.95 | - | - | - | 8.0 |
| aa | 42 | 0 | 43.19 | +0.23 (3 robots) | ±1.94 | -2.73 .. +3.20 | 8.8 |
| cv | 44 | 0 | 46.86 | +3.79 (3 robots) | ±2.04 | +0.67 .. +6.91 | 9.6 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c +0.23 pts over 3 robots; 1% band ±1.81 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 127 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 8.4 a battle over the last 24 (first 24: 8.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 89 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
04:26:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
04:26:37 start prep
04:26:39 progress pushed to origin claude/pc-cover-progress (every 15 min)
04:28:29 prep exit=0 in 112 s
04:28:29 start livematch
04:28:29 watching livematch: 3 stop rule(s)
04:28:37 progress livematch: 0/248 (0%) battles, 0 failed
04:42:19 livematch exit=0 in 829 s
04:42:19 start scan
04:42:19 watching scan: 4 stop rule(s)
```
