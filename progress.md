# Queue pc-hadak-2: progress

Updated 2027-01-02 01:52:24 PC time (01:52 UTC), runner pid 16300.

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

**1078 of 1080 battles** (100%), 0 failed. Running 58 min, 1006 battles/h, about 0 min left (ends ~01:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.1 overall, first 100 17.2, last 100 12.8; engine disables 6.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 359 | 0 | 83.86 | - | - | - | 14.2 |
| aa | 360 | 0 | 83.95 | +0.09 (30 robots) | ±0.41 | -0.53 .. +0.72 | 13.7 |
| hk | 359 | 0 | 84.19 | +0.28 (30 robots) | ±0.33 | -0.23 .. +0.79 | 14.3 |

APS = mean difference over the robots read x 30 panel robots / 30 pairings.
A/A: aa - c +0.09 pts over 30 robots; 1% band ±0.62 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1078 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
01:10:02 progress scan: 339/1080 (31%) battles, 1316/h, ETA 34 min, 0 failed, skips 13.3/battle (last 100), aa +0.02, hk +0.39
01:40:18 progress scan: 931/1080 (86%) battles, 1172/h, ETA 8 min, 0 failed, skips 14.4/battle (last 100), aa +0.21, hk +0.38
```
