# Queue pc-transplant-2: progress

Updated 2026-12-16 21:37:22 PC time (21:37 UTC), runner pid 192484.

- `prep` done, exit 0 in 13 min
- `livematch` done, exit 0 in 21 min
- `pilot` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed, 124 read back from an earlier run. Running 21 min, 354 battles/h, about 0 min left (ends ~20:40 PC time). Last battle 1 min ago.
Skipped turns a battle: 22.4 overall, first 100 18.1, last 100 26.9; engine disables 17.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.45 | - | - | - | 26.5 |
| bb | 124 | 0 | 83.96 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 747 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 734 h before this step started: check it is not stale

### pilot

**820 of 400 battles** (205%), 0 failed, 432 read back from an earlier run. Running 16 min, 1461 battles/h, about -17 min left (ends ~20:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 29.8 overall, first 100 36.5, last 100 13.2; engine disables 30.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 148 | 0 | 79.56 | - | - | - | 23.2 |
| aa | 148 | 0 | 79.65 | +0.09 (74 robots) | ±0.72 | -1.01 .. +1.20 | 24.3 |
| hp | 148 | 0 | 79.60 | -0.00 (74 robots) | ±0.80 | -1.22 .. +1.22 | 26.4 |
| bm | 148 | 1 | 77.26 | -2.34 (74 robots) | ±2.51 | -6.19 .. +1.51 | 32.8 |
| bb | 148 | 0 | 84.53 | +4.93 (74 robots) | ±1.68 | +2.36 .. +7.50 | 4.9 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c +0.09 pts over 74 robots; 1% band ±0.96 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 820 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave -420 battles unrun (about -17 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 734 h before this step started: check it is not stale

### scan

**7687 of 14016 battles** (55%), 0 failed, 7365 read back from an earlier run. Running 41 min, 350 battles/h, about 18.1 h left (ends ~15:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.5 overall, first 100 28.3, last 100 19.9; engine disables 57.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 130 | 0 | 89.46 | - | - | - | 31.2 |
| aa | 124 | 0 | 89.52 | -0.32 (104 robots) | ±0.71 | -1.40 .. +0.76 | 23.4 |
| bm | 1252 | 0 | 91.22 | -0.98 (103 robots) | ±1.26 | -2.91 .. +0.94 | 31.5 |
| bb | 2100 | 0 | 92.12 | +1.18 (104 robots) | ±1.08 | -0.48 .. +2.84 | 0.9 |

APS = mean difference over the robots read x 292 panel robots / 292 pairings.
A/A: aa - c -0.32 pts over 104 robots; 1% band ±1.07 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7687 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 87 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6329 battles unrun (about 18.1 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 734 h before this step started: check it is not stale

### Queue log (last lines)

```
20:06:04 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:06:04 start prep
20:06:48 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
20:19:26 prep exit=0 in 802 s
20:19:26 start livematch
20:19:26 watching livematch: 3 stop rule(s)
20:20:40 progress livematch: 124/248 (50%) battles, 0 failed, bb +0.34
20:40:26 livematch exit=0 in 1259 s
20:40:26 start pilot
20:40:26 watching pilot: 3 stop rule(s)
20:50:30 progress pilot: 733/400 (183%) battles, 1794/h, ETA -11 min, 0 failed, skips 38.8/battle (last 100), aa -0.26, hp +0.23, bm -2.22, bb +5.09
20:56:21 pilot exit=0 in 955 s
20:56:21 start scan
20:56:21 watching scan: 4 stop rule(s)
21:21:16 progress scan: 7625/14016 (54%) battles, 629/h, ETA 10.2 h, 0 failed, skips 20.9/battle (last 100), aa -0.19, bm -1.34, bb +0.72
```
