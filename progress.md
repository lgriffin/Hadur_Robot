# Queue pc-nv23b: progress

Updated 2026-12-29 09:06:04 PC time (09:06 UTC), runner pid 46424.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 917 battles/h, about 0 min left (ends ~08:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.4, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.86 | - | - | - | 12.0 |
| bb | 124 | 0 | 84.04 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1046 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1033 h before this step started: check it is not stale

### scan

**108 of 144 battles** (75%), 0 failed. Running 41 min, 168 battles/h, about 13 min left (ends ~09:18 PC time). Last battle 1 min ago.
Skipped turns a battle: 23.2 overall, first 100 23.1, last 100 23.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 36 | 0 | 58.68 | - | - | - | 23.1 |
| aa | 36 | 0 | 58.04 | -0.64 (1 robots) | - | - | 23.5 |
| am | 36 | 0 | 60.58 | +2.22 (1 robots) | - | - | 23.1 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.64 pts over 1 robots; 1% band ±1.95 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 108 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 24.0 a battle over the last 24 (first 24: 23.3) |
| `stall 60m` | halt | ok | last battle 1 min ago |

Stopping now would leave 36 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:05:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
08:05:38 start prep
08:05:41 progress pushed to origin claude/pc-nv23b-progress (every 15 min)
08:08:25 prep exit=0 in 166 s
08:08:25 start livematch
08:08:25 watching livematch: 3 stop rule(s)
08:08:39 progress livematch: 2/248 (1%) battles, 511/h, ETA 29 min, 0 failed, skips 8.0/battle (last 100), bb +0.15
08:24:39 livematch exit=0 in 973 s
08:24:39 start scan
08:24:39 watching scan: 4 stop rule(s)
08:38:53 progress scan: 36/144 (25%) battles, 152/h, ETA 43 min, 0 failed, skips 23.7/battle (last 100), aa +2.57, am +1.19
```
