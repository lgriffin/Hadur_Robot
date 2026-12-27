# Queue pc-copy-scalarr: progress

Updated 2026-12-17 22:13:03 PC time (22:13 UTC), runner pid 173116.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1105 battles/h, about 0 min left (ends ~21:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 8.1, last 100 6.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.31 | - | - | - | 13.7 |
| bb | 124 | 0 | 84.10 | +0.35 (31 robots) | ±0.06 | +0.25 .. +0.45 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 772 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 759 h before this step started: check it is not stale

### scan

**114 of 120 battles** (95%), 0 failed. Running 20 min, 342 battles/h, about 1 min left (ends ~22:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.8 overall, first 100 11.8, last 100 10.3; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 22 | 0 | 52.05 | - | - | - | 8.6 |
| aa | 23 | 0 | 51.65 | -0.40 (1 robots) | - | - | 14.1 |
| cp | 24 | 0 | 64.54 | +12.69 (1 robots) | - | - | 10.5 |
| ca | 24 | 0 | 72.37 | +20.53 (1 robots) | - | - | 13.7 |
| c2 | 21 | 0 | 75.20 | +23.36 (1 robots) | - | - | 11.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.40 pts over 1 robots; 1% band ±2.46 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 114 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.3 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:35:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:35:42 start prep
21:35:44 progress pushed to origin claude/pc-copy-scalarr-progress (every 15 min)
21:39:37 prep exit=0 in 235 s
21:39:37 start livematch
21:39:37 watching livematch: 3 stop rule(s)
21:39:43 progress livematch: 0/248 (0%) battles, 0 failed
21:53:04 livematch exit=0 in 807 s
21:53:04 start scan
21:53:05 watching scan: 4 stop rule(s)
22:10:02 progress scan: 102/120 (85%) battles, 361/h, ETA 3 min, 0 failed, skips 11.1/battle (last 100), aa -0.45, cp +11.68, ca +20.47, c2 +23.05
```
