# Queue pc-sample-r3: progress

Updated 2026-12-13 16:47:14 PC time (16:47 UTC), runner pid 64884.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1088 battles/h, about 0 min left (ends ~16:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.52 | - | - | - | 11.4 |
| bb | 124 | 0 | 84.22 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 671 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 658 h before this step started: check it is not stale

### scan

**143 of 216 battles** (66%), 0 failed. Running 15 min, 583 battles/h, about 8 min left (ends ~16:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.2 overall, first 100 8.5, last 100 8.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 47 | 0 | 42.66 | - | - | - | 8.5 |
| aa | 46 | 0 | 41.34 | -1.32 (3 robots) | ±2.24 | -4.75 .. +2.11 | 8.2 |
| sr | 50 | 0 | 41.29 | -0.76 (3 robots) | ±0.84 | -2.05 .. +0.53 | 7.8 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c -1.32 pts over 3 robots; 1% band ±1.71 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 143 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 7.0 a battle over the last 24 (first 24: 8.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 73 battles unrun (about 8 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:17:00 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:17:00 start prep
16:17:03 progress pushed to origin claude/pc-sample-r3-progress (every 15 min)
16:18:50 prep exit=0 in 109 s
16:18:50 start livematch
16:18:50 watching livematch: 3 stop rule(s)
16:19:01 progress livematch: 0/248 (0%) battles, 0 failed
16:32:31 livematch exit=0 in 820 s
16:32:31 start scan
16:32:31 watching scan: 4 stop rule(s)
```
