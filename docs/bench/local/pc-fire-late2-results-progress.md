# Queue pc-fire-late2: progress

Updated 2026-12-20 00:40:39 PC time (00:40 UTC), runner pid 143472.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1091 battles/h, about 0 min left (ends ~00:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.7, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.07 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.18 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 823 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 810 h before this step started: check it is not stale

### scan

**701 of 720 battles** (97%), 0 failed. Running 12 min, 3561 battles/h, about 0 min left (ends ~00:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.3 overall, first 100 20.9, last 100 23.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 235 | 0 | 94.14 | - | - | - | 20.2 |
| aa | 232 | 0 | 94.22 | +0.08 (10 robots) | ±0.37 | -0.49 .. +0.65 | 20.4 |
| fl | 234 | 0 | 95.28 | +1.10 (10 robots) | ±1.26 | -0.83 .. +3.03 | 20.3 |

APS = mean difference over the robots read x 10 panel robots / 10 pairings.
A/A: aa - c +0.08 pts over 10 robots; 1% band ±0.76 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 701 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 21.5 a battle over the last 24 (first 24: 26.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 19 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:13:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:13:22 start prep
00:13:24 progress pushed to origin claude/pc-fire-late2-progress (every 15 min)
00:15:12 prep exit=0 in 110 s
00:15:12 start livematch
00:15:12 watching livematch: 3 stop rule(s)
00:15:22 progress livematch: 0/248 (0%) battles, 0 failed
00:28:50 livematch exit=0 in 818 s
00:28:50 start scan
00:28:50 watching scan: 4 stop rule(s)
```
