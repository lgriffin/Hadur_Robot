# Queue pc-wall-group: progress

Updated 2027-01-01 07:51:47 PC time (07:51 UTC), runner pid 48364.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1123 battles/h, about 0 min left (ends ~07:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.7, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.83 | - | - | - | 12.2 |
| bb | 124 | 0 | 83.19 | +0.31 (31 robots) | ±0.06 | +0.22 .. +0.41 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1118 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1105 h before this step started: check it is not stale

### scan

**1168 of 3072 battles** (38%), 0 failed. Running 15 min, 4637 battles/h, about 25 min left (ends ~08:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.7 overall, first 100 16.6, last 100 17.2; engine disables 14.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 391 | 0 | 91.44 | - | - | - | 16.6 |
| aa | 390 | 0 | 91.38 | -0.06 (64 robots) | ±0.26 | -0.45 .. +0.33 | 16.4 |
| wg | 387 | 0 | 92.08 | +0.67 (64 robots) | ±0.42 | +0.04 .. +1.31 | 16.9 |

APS = mean difference over the robots read x 64 panel robots / 64 pairings.
A/A: aa - c -0.06 pts over 64 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1168 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 16 arms wg` | halt | ok | 23.3 a battle over the last 16 (first 16: 16.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1904 battles unrun (about 25 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:21:28 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
07:21:28 start prep
07:21:30 progress pushed to origin claude/pc-wall-group-progress (every 15 min)
07:23:24 prep exit=0 in 116 s
07:23:24 start livematch
07:23:24 watching livematch: 3 stop rule(s)
07:23:28 progress livematch: 0/248 (0%) battles, 0 failed
07:36:40 livematch exit=0 in 795 s
07:36:40 start scan
07:36:40 watching scan: 4 stop rule(s)
```
