# Queue pc-lines-j: progress

Updated 2026-12-21 13:16:28 PC time (13:16 UTC), runner pid 192500.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1071 battles/h, about 0 min left (ends ~13:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.9, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.44 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.23 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 859 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 846 h before this step started: check it is not stale

### scan

**139 of 144 battles** (97%), 0 failed. Running 13 min, 620 battles/h, about 0 min left (ends ~13:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 35.0 overall, first 100 33.2, last 100 38.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 47 | 0 | 68.13 | - | - | - | 26.1 |
| aa | 46 | 0 | 69.40 | +1.27 (2 robots) | ±1.44 | -0.93 .. +3.48 | 24.0 |
| ln | 46 | 0 | 75.53 | +6.77 (2 robots) | ±2.90 | +2.33 .. +11.21 | 55.1 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +1.27 pts over 2 robots; 1% band ±1.71 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 139 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 100 over 16 arms c aa` | halt | ok | 23.7 a battle over the last 16 (first 16: 27.6) |
| `skips 400 over 8 arms ln` | halt | ok | 76.2 a battle over the last 8 (first 8: 31.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:47:12 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:47:12 start prep
12:47:16 progress pushed to origin claude/pc-lines-j-progress (every 15 min)
12:49:07 prep exit=0 in 115 s
12:49:07 start livematch
12:49:07 watching livematch: 3 stop rule(s)
12:49:13 progress livematch: 0/248 (0%) battles, 0 failed
13:03:01 livematch exit=0 in 833 s
13:03:01 start scan
13:03:01 watching scan: 5 stop rule(s)
```
