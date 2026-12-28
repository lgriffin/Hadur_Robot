# Queue pc-nv23: progress

Updated 2026-12-28 18:29:42 PC time (18:29 UTC), runner pid 56516.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 16 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 912 battles/h, about 0 min left (ends ~18:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.4, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.71 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.84 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.43 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1032 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1019 h before this step started: check it is not stale

### scan

**24 of 192 battles** (12%), 0 failed. Running 10 min, 140 battles/h, about 1.2 h left (ends ~19:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.3 overall, first 24 23.3, last 24 23.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 7 | 0 | 53.81 | - | - | - | 20.1 |
| aa | 6 | 0 | 59.25 | +5.44 (1 robots) | - | - | 19.3 |
| am | 6 | 0 | 61.00 | +4.69 (1 robots) | - | - | 27.5 |
| a2 | 5 | 0 | 57.25 | +0.94 (1 robots) | - | - | 27.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +5.44 pts over 1 robots; 1% band ±4.59 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 24 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 150 over 24` | halt | ok | 23.3 a battle over the last 24 (first 24: 23.3) |
| `stall 60m` | halt | ok | last battle 0 min ago |

Stopping now would leave 168 battles unrun (about 1.2 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:59:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
17:59:29 start prep
17:59:32 progress pushed to origin claude/pc-nv23-progress (every 15 min)
18:03:05 prep exit=0 in 216 s
18:03:05 start livematch
18:03:05 watching livematch: 3 stop rule(s)
18:03:31 progress livematch: 8/248 (3%) battles, 1145/h, ETA 13 min, 0 failed, skips 7.6/battle (last 100), bb +0.15
18:19:24 livematch exit=0 in 978 s
18:19:24 start scan
18:19:24 watching scan: 4 stop rule(s)
```
