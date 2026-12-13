# Queue pc-peak-k-inc: progress

Updated 2026-12-13 00:26:36 PC time (00:26 UTC), runner pid 96180.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1003 battles/h, about 0 min left (ends ~00:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.1 overall, first 100 8.4, last 100 9.5; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.22 | - | - | - | 19.2 |
| bb | 124 | 0 | 83.75 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 654 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 641 h before this step started: check it is not stale

### scan

**88 of 96 battles** (92%), 0 failed. Running 5 min, 986 battles/h, about 0 min left (ends ~00:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.1 overall, first 88 8.1, last 88 8.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 23 | 0 | 31.55 | - | - | - | 8.4 |
| aa | 22 | 0 | 30.59 | -0.95 (1 robots) | - | - | 7.8 |
| k3 | 21 | 0 | 31.80 | +0.72 (1 robots) | - | - | 6.8 |
| k5 | 22 | 0 | 34.58 | +3.50 (1 robots) | - | - | 9.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.95 pts over 1 robots; 1% band ±2.46 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 88 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 7.0 a battle over the last 24 (first 24: 9.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:01:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:01:24 start prep
00:01:29 progress pushed to origin claude/pc-peak-k-inc-progress (every 15 min)
00:06:24 prep exit=0 in 299 s
00:06:24 start livematch
00:06:24 watching livematch: 3 stop rule(s)
00:06:26 progress livematch: 0/248 (0%) battles, 0 failed
00:21:14 livematch exit=0 in 890 s
00:21:14 start scan
00:21:15 watching scan: 4 stop rule(s)
```
