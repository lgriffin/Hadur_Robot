# Queue pc-nv18: progress

Updated 2026-12-26 23:12:10 PC time (23:12 UTC), runner pid 8008.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 930 battles/h, about 0 min left (ends ~22:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 5.9, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.84 | - | - | - | 11.4 |
| bb | 124 | 0 | 83.84 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.44 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 989 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 976 h before this step started: check it is not stale

### scan

**55 of 144 battles** (38%), 0 failed. Running 12 min, 265 battles/h, about 20 min left (ends ~23:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.9 overall, first 55 14.9, last 55 14.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 32.61 | - | - | - | 14.8 |
| aa | 19 | 0 | 33.10 | +0.49 (2 robots) | ±1.24 | -1.41 .. +2.39 | 14.8 |
| nt | 20 | 0 | 40.31 | +7.41 (2 robots) | ±39.83 | -53.56 .. +68.37 | 14.9 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.49 pts over 2 robots; 1% band ±2.80 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 55 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.6 a battle over the last 24 (first 24: 12.2) |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 89 battles unrun (about 20 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:41:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
22:41:57 start prep
22:42:00 progress pushed to origin claude/pc-nv18-progress (every 15 min)
22:43:44 prep exit=0 in 106 s
22:43:44 start livematch
22:43:44 watching livematch: 3 stop rule(s)
22:43:58 progress livematch: 2/248 (1%) battles, 511/h, ETA 29 min, 0 failed, skips 7.5/battle (last 100), bb +0.15
22:59:44 livematch exit=0 in 960 s
22:59:44 start scan
22:59:44 watching scan: 4 stop rule(s)
```
