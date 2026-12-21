# Queue pc-lines-f: progress

Updated 2026-12-21 00:27:42 PC time (00:27 UTC), runner pid 170036.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1082 battles/h, about 0 min left (ends ~00:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.0, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.84 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.05 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.43 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 846 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 833 h before this step started: check it is not stale

### scan

**539 of 576 battles** (94%), 0 failed. Running 6 min, 4990 battles/h, about 0 min left (ends ~00:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.8 overall, first 100 18.4, last 100 17.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 178 | 0 | 97.42 | - | - | - | 14.3 |
| aa | 183 | 0 | 97.38 | -0.04 (8 robots) | ±0.18 | -0.32 .. +0.23 | 14.3 |
| ln | 178 | 0 | 98.27 | +0.88 (8 robots) | ±0.50 | +0.10 .. +1.65 | 24.9 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -0.04 pts over 8 robots; 1% band ±0.87 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 539 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.1 a battle over the last 24 (first 24: 19.9) |
| `skips 60 over 24 arms ln` | halt | ok | 24.4 a battle over the last 24 (first 24: 25.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 37 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:05:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:05:29 start prep
00:05:32 progress pushed to origin claude/pc-lines-f-progress (every 15 min)
00:07:27 prep exit=0 in 118 s
00:07:27 start livematch
00:07:27 watching livematch: 3 stop rule(s)
00:07:30 progress livematch: 0/248 (0%) battles, 0 failed
00:21:12 livematch exit=0 in 825 s
00:21:12 start scan
00:21:12 watching scan: 5 stop rule(s)
```
