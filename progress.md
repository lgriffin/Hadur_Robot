# Queue pc-nv16: progress

Updated 2026-12-26 18:48:35 PC time (18:48 UTC), runner pid 18360.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 915 battles/h, about 0 min left (ends ~18:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.9, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.68 | - | - | - | 12.3 |
| bb | 124 | 0 | 83.50 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 985 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 972 h before this step started: check it is not stale

### scan

**75 of 144 battles** (52%), 0 failed. Running 11 min, 392 battles/h, about 11 min left (ends ~18:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 75 13.9, last 75 13.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 27 | 0 | 67.01 | - | - | - | 13.5 |
| aa | 24 | 0 | 67.77 | +0.76 (2 robots) | ±0.79 | -0.45 .. +1.98 | 14.2 |
| nt | 24 | 0 | 74.26 | +6.92 (2 robots) | ±12.12 | -11.63 .. +25.46 | 14.2 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.76 pts over 2 robots; 1% band ±2.32 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 75 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.0 a battle over the last 24 (first 24: 13.4) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 69 battles unrun (about 11 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:18:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:18:22 start prep
18:18:24 progress pushed to origin claude/pc-nv16-progress (every 15 min)
18:20:50 prep exit=0 in 148 s
18:20:50 start livematch
18:20:50 watching livematch: 3 stop rule(s)
18:21:23 progress livematch: 11/248 (4%) battles, 1228/h, ETA 12 min, 0 failed, skips 8.2/battle (last 100), bb +0.30
18:37:06 livematch exit=0 in 976 s
18:37:06 start scan
18:37:06 watching scan: 4 stop rule(s)
```
