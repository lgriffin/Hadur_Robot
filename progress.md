# Queue pc-late-aim-sh: progress

Updated 2026-12-25 21:29:25 PC time (21:29 UTC), runner pid 211180.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `half` done, exit 0 in 9 min
- `live` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1040 battles/h, about 0 min left (ends ~20:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.7, last 100 7.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.62 | - | - | - | 12.8 |
| bb | 124 | 0 | 84.05 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 963 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 950 h before this step started: check it is not stale

### half

**450 of 450 battles** (100%), 0 failed. Running 9 min, 2999 battles/h, about 0 min left (ends ~21:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 37.7 overall, first 100 37.5, last 100 39.1; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 150 | 0 | 89.91 | - | - | - | 37.0 |
| aa | 150 | 0 | 90.11 | +5.10 (25 robots) | ±21.49 | -27.79 .. +37.99 | 36.3 |
| sh | 150 | 0 | 87.16 | -71.09 (25 robots) | ±49.88 | -147.43 .. +5.26 | 39.9 |

APS = mean difference over the robots read x 25 panel robots / 1 pairings.
A/A: aa - c +0.20 pts over 25 robots; 1% band ±0.95 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 450 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### live

**900 of 1200 battles** (75%), 0 failed. Running 20 min, 2645 battles/h, about 7 min left (ends ~21:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.5 overall, first 100 14.4, last 100 13.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 298 | 0 | 94.56 | - | - | - | 13.5 |
| aa | 302 | 0 | 94.16 | -9.92 (25 robots) | ±16.85 | -35.71 .. +15.87 | 13.4 |
| sh | 300 | 0 | 90.96 | -84.92 (25 robots) | ±67.50 | -188.24 .. +18.41 | 13.5 |

APS = mean difference over the robots read x 25 panel robots / 1 pairings.
A/A: aa - c -0.40 pts over 25 robots; 1% band ±0.67 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 900 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 300 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:43:46 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
20:43:46 start prep
20:43:49 progress pushed to origin claude/pc-late-aim-sh-progress (every 15 min)
20:45:41 prep exit=0 in 114 s
20:45:41 start livematch
20:45:41 watching livematch: 3 stop rule(s)
20:45:48 progress livematch: 0/248 (0%) battles, 0 failed
20:59:59 livematch exit=0 in 858 s
20:59:59 start half
20:59:59 watching half: 3 stop rule(s)
21:08:59 half exit=0 in 540 s
21:08:59 start live
21:08:59 watching live: 3 stop rule(s)
21:16:13 progress live: 306/1200 (26%) battles, 2545/h, ETA 21 min, 0 failed, skips 13.2/battle (last 100), aa -22.15, sh -81.24
```
