# Queue pc-glide-wall: progress

Updated 2027-01-01 21:31:03 PC time (21:31 UTC), runner pid 55908.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1008 battles/h, about 0 min left (ends ~21:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.3, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.12 | - | - | - | 12.1 |
| bb | 124 | 0 | 83.65 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1131 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1118 h before this step started: check it is not stale

### scan

**1110 of 2664 battles** (42%), 0 failed. Running 14 min, 4896 battles/h, about 19 min left (ends ~21:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.2 overall, first 100 17.7, last 100 17.2; engine disables 5.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 371 | 0 | 86.60 | - | - | - | 17.2 |
| aa | 371 | 0 | 86.81 | +0.21 (37 robots) | ±0.46 | -0.49 .. +0.91 | 17.3 |
| gw | 368 | 0 | 90.00 | +3.29 (37 robots) | ±0.86 | +1.97 .. +4.61 | 17.2 |

APS = mean difference over the robots read x 37 panel robots / 37 pairings.
A/A: aa - c +0.21 pts over 37 robots; 1% band ±0.61 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1110 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms gw` | halt | ok | 16.9 a battle over the last 100 (first 100: 17.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1554 battles unrun (about 19 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:00:43 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:00:43 start prep
21:00:45 progress pushed to origin claude/pc-glide-wall-progress (every 15 min)
21:02:40 prep exit=0 in 117 s
21:02:40 start livematch
21:02:40 watching livematch: 3 stop rule(s)
21:02:43 progress livematch: 0/248 (0%) battles, 0 failed
21:17:26 livematch exit=0 in 885 s
21:17:26 start scan
21:17:26 watching scan: 4 stop rule(s)
```
