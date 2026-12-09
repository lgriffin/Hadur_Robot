# Queue pc-stopgo-gun: progress

Updated 2026-12-09 19:02:27 PC time (19:02 UTC), runner pid 137200.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 925 battles/h, about 0 min left (ends ~19:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.3, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.82 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.60 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 577 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 564 h before this step started: check it is not stale

### scan

**248 of 288 battles** (86%), 0 failed. Running 2 min, 6603 battles/h, about 0 min left (ends ~19:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.7 overall, first 100 20.1, last 100 19.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 38 | 0 | 89.77 | - | - | - | 19.7 |
| aa | 43 | 0 | 89.93 | +0.15 (2 robots) | ±0.58 | -0.74 .. +1.04 | 18.9 |
| gt | 39 | 0 | 89.51 | -0.33 (2 robots) | ±0.24 | -0.70 .. +0.03 | 20.4 |
| gf | 43 | 0 | 90.12 | +0.27 (2 robots) | ±1.11 | -1.43 .. +1.98 | 19.5 |
| gm | 41 | 0 | 90.51 | +0.66 (2 robots) | ±1.99 | -2.39 .. +3.70 | 19.6 |
| gk | 44 | 0 | 89.89 | +0.05 (2 robots) | ±0.40 | -0.56 .. +0.65 | 20.0 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.15 pts over 2 robots; 1% band ±1.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 40 arms c` | halt | waiting | 38 of 40 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 40 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:48:18 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:48:18 start prep
18:48:20 progress pushed to origin claude/pc-stopgo-gun-progress (every 15 min)
18:52:08 prep exit=0 in 230 s
18:52:08 start livematch
18:52:08 watching livematch: 3 stop rule(s)
18:52:19 progress livematch: 0/124 (0%) battles, 0 failed
19:00:11 livematch exit=0 in 482 s
19:00:11 start scan
19:00:11 watching scan: 4 stop rule(s)
```
