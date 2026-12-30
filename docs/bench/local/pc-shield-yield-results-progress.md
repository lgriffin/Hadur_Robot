# Queue pc-shield-yield: progress

Updated 2026-12-28 22:44:31 PC time (22:44 UTC), runner pid 27204.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1037 battles/h, about 0 min left (ends ~22:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 7.9, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 71.27 | - | - | - | 12.9 |
| bb | 124 | 0 | 83.92 | +0.32 (31 robots) | ±0.06 | +0.23 .. +0.42 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1037 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1024 h before this step started: check it is not stale

### scan

**267 of 288 battles** (93%), 0 failed. Running 4 min, 3897 battles/h, about 0 min left (ends ~22:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.5 overall, first 100 16.8, last 100 16.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 67 | 0 | 91.90 | - | - | - | 15.7 |
| aa | 64 | 0 | 91.72 | -0.19 (3 robots) | ±1.28 | -2.16 .. +1.78 | 15.2 |
| ln | 68 | 0 | 94.02 | +2.21 (3 robots) | ±0.51 | +1.43 .. +2.99 | 17.8 |
| lz | 68 | 0 | 92.89 | +1.08 (3 robots) | ±2.21 | -2.30 .. +4.47 | 17.1 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c -0.19 pts over 3 robots; 1% band ±1.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 267 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 21 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:23:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:23:20 start prep
22:23:23 progress pushed to origin claude/pc-shield-yield-progress (every 15 min)
22:26:03 prep exit=0 in 163 s
22:26:03 start livematch
22:26:03 watching livematch: 3 stop rule(s)
22:26:21 progress livematch: 2/248 (1%) battles, 398/h, ETA 37 min, 0 failed, skips 10.5/battle (last 100)
22:40:24 livematch exit=0 in 860 s
22:40:24 start scan
22:40:24 watching scan: 3 stop rule(s)
```
