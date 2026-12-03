# Queue pc-config2: progress

Updated 2026-12-03 19:40:30 PC time (19:40 UTC), runner pid 57160.

- `prep` done, exit 0 in 6 min
- `livematch` done, exit 0 in 8 min
- `derived` running
- `gun` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 954 battles/h, about 0 min left (ends ~19:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 5.0, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.77 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.77 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 434 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 421 h before this step started: check it is not stale

### derived

**986 of 3360 battles** (29%), 0 failed. Running 17 min, 3515 battles/h, about 41 min left (ends ~20:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.7 overall, first 100 12.6, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 195 | 0 | 86.76 | - | - | - | 11.7 |
| aa | 198 | 0 | 86.76 | -0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 11.7 |
| kdd | 198 | 0 | 86.82 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 11.7 |
| kdp | 196 | 0 | 86.49 | -0.00 (14 robots) | ±0.01 | -0.02 .. +0.01 | 11.7 |
| kdb | 199 | 0 | 85.89 | -0.01 (14 robots) | ±0.02 | -0.04 .. +0.02 | 11.7 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c -0.00 pts over 14 robots; 1% band ±0.83 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 986 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.5 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2374 battles unrun (about 41 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:10:10 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:10:10 start prep
19:10:12 progress pushed to origin claude/pc-config2-progress (every 15 min)
19:15:52 prep exit=0 in 342 s
19:15:52 start livematch
19:15:52 watching livematch: 3 stop rule(s)
19:16:12 progress livematch: 4/124 (3%) battles, 713/h, ETA 10 min, 0 failed, skips 3.0/battle (last 100), bb -0.10
19:23:40 livematch exit=0 in 467 s
19:23:40 start derived
19:23:40 watching derived: 4 stop rule(s)
```
