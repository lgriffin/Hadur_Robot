# Queue pc-dg-cap: progress

Updated 2026-12-19 21:07:43 PC time (21:07 UTC), runner pid 158984.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1086 battles/h, about 0 min left (ends ~20:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.68 | - | - | - | 11.5 |
| bb | 124 | 0 | 84.15 | +0.34 (31 robots) | ±0.05 | +0.26 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 819 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 806 h before this step started: check it is not stale

### scan

**54 of 72 battles** (75%), 0 failed. Running 15 min, 220 battles/h, about 5 min left (ends ~21:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 42.0 overall, first 54 42.0, last 54 42.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 21 | 0 | 53.94 | - | - | - | 15.9 |
| aa | 17 | 0 | 56.25 | +2.31 (1 robots) | - | - | 16.0 |
| dq | 16 | 0 | 73.56 | +18.59 (1 robots) | - | - | 103.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +2.31 pts over 1 robots; 1% band ±2.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 54 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 16 arms c aa` | halt | ok | 14.9 a battle over the last 16 (first 16: 17.0) |
| `skips 150 over 8 arms dq` | halt | ok | 96.9 a battle over the last 8 (first 8: 110.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 18 battles unrun (about 5 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:37:28 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:37:28 start prep
20:37:30 progress pushed to origin claude/pc-dg-cap-progress (every 15 min)
20:39:17 prep exit=0 in 108 s
20:39:17 start livematch
20:39:17 watching livematch: 3 stop rule(s)
20:39:29 progress livematch: 0/248 (0%) battles, 0 failed
20:52:59 livematch exit=0 in 822 s
20:52:59 start scan
20:52:59 watching scan: 5 stop rule(s)
```
