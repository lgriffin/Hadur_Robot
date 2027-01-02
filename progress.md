# Queue pc-hadak-2: progress

Updated 2027-01-02 01:07:01 PC time (01:07 UTC), runner pid 16300.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1005 battles/h, about 0 min left (ends ~00:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 9.8, last 100 7.8; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.49 | - | - | - | 14.9 |
| bb | 124 | 0 | 83.73 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.42 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1135 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1122 h before this step started: check it is not stale

### scan

**287 of 1080 battles** (27%), 0 failed. Running 12 min, 1385 battles/h, about 34 min left (ends ~01:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.9 overall, first 100 17.2, last 100 14.5; engine disables 6.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 95 | 0 | 85.23 | - | - | - | 16.7 |
| aa | 95 | 0 | 83.89 | +0.36 (29 robots) | ±0.89 | -1.00 .. +1.72 | 14.7 |
| hk | 97 | 0 | 85.55 | +0.12 (29 robots) | ±0.67 | -0.91 .. +1.15 | 16.5 |

APS = mean difference over the robots read x 30 panel robots / 30 pairings.
A/A: aa - c +0.36 pts over 29 robots; 1% band ±1.20 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 287 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 793 battles unrun (about 34 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:36:46 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
00:36:46 start prep
00:36:49 progress pushed to origin claude/pc-hadak-2-progress (every 15 min)
00:39:46 prep exit=0 in 180 s
00:39:46 start livematch
00:39:46 watching livematch: 3 stop rule(s)
00:39:47 progress livematch: 0/248 (0%) battles, 0 failed
00:54:34 livematch exit=0 in 888 s
00:54:34 start scan
00:54:34 watching scan: 3 stop rule(s)
```
