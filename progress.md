# Queue pc-lines-j: progress

Updated 2026-12-21 13:17:30 PC time (13:17 UTC), runner pid 192500.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 14 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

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

**144 of 144 battles** (100%), 0 failed. Running 14 min, 604 battles/h, about 0 min left (ends ~13:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 34.9 overall, first 100 33.2, last 100 38.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 68.29 | - | - | - | 25.9 |
| aa | 48 | 0 | 69.29 | +1.00 (2 robots) | ±1.97 | -2.02 .. +4.02 | 23.8 |
| ln | 48 | 0 | 75.55 | +6.76 (2 robots) | ±2.87 | +2.36 .. +11.15 | 55.0 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +1.00 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 100 over 16 arms c aa` | halt | ok | 22.4 a battle over the last 16 (first 16: 27.6) |
| `skips 400 over 8 arms ln` | halt | ok | 66.5 a battle over the last 8 (first 8: 31.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
13:17:20 scan exit=0 in 858 s
13:17:20 start read
13:17:22 read exit=0 in 2 s
13:17:22 start pr
13:17:30 pr exit=0 in 7 s
```
