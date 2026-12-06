# Queue pc-aabase: progress

Updated 2026-12-06 21:15:46 PC time (21:15 UTC), runner pid 117856.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 961 battles/h, about 0 min left (ends ~20:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.2, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.50 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.40 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.49 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 507 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 494 h before this step started: check it is not stale

### scan

**1076 of 5580 battles** (19%), 0 failed. Running 22 min, 2990 battles/h, about 1.5 h left (ends ~22:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.8 overall, first 100 27.7, last 100 36.2; engine disables 278.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 535 | 0 | 94.79 | - | - | - | 31.7 |
| aa | 541 | 0 | 95.00 | +0.22 (338 robots) | ±0.23 | -0.13 .. +0.57 | 33.9 |

APS = mean difference over the robots read x 465 panel robots / 465 pairings.
A/A: aa - c +0.22 pts over 338 robots; 1% band ±0.50 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1076 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 32.3 a battle over the last 200 (first 200: 31.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4504 battles unrun (about 1.5 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:45:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:45:26 start prep
20:45:28 progress pushed to origin claude/pc-aabase-progress (every 15 min)
20:46:26 prep exit=0 in 59 s
20:46:26 start livematch
20:46:26 watching livematch: 3 stop rule(s)
20:46:27 progress livematch: 0/124 (0%) battles, 0 failed
20:54:10 livematch exit=0 in 464 s
20:54:10 start scan
20:54:10 watching scan: 4 stop rule(s)
```
