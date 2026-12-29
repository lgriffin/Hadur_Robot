# Queue pc-lines-zx: progress

Updated 2026-12-29 13:25:44 PC time (13:25 UTC), runner pid 51012.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1156 battles/h, about 0 min left (ends ~12:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 7.1, last 100 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.40 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.94 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1050 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1038 h before this step started: check it is not stale

### scan

**3215 of 3528 battles** (91%), 0 failed. Running 1.0 h, 3152 battles/h, about 6 min left (ends ~13:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.1 overall, first 100 16.0, last 100 15.0; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1072 | 0 | 91.03 | - | - | - | 15.5 |
| aa | 1072 | 0 | 90.99 | -0.04 (49 robots) | ±0.22 | -0.38 .. +0.30 | 15.5 |
| rm | 1071 | 0 | 85.58 | -5.43 (49 robots) | ±1.75 | -8.12 .. -2.75 | 14.3 |

APS = mean difference over the robots read x 49 panel robots / 49 pairings.
A/A: aa - c -0.04 pts over 49 robots; 1% band ±0.36 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3215 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms rm` | halt | ok | 13.9 a battle over the last 24 (first 24: 15.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 313 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:09:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
12:09:51 start prep
12:09:54 progress pushed to origin claude/pc-lines-zx-progress (every 15 min)
12:11:43 prep exit=0 in 111 s
12:11:43 start livematch
12:11:43 watching livematch: 3 stop rule(s)
12:11:52 progress livematch: 0/248 (0%) battles, 0 failed
12:24:35 livematch exit=0 in 772 s
12:24:35 start scan
12:24:35 watching scan: 4 stop rule(s)
12:42:10 progress scan: 939/3528 (27%) battles, 3204/h, ETA 48 min, 0 failed, skips 14.9/battle (last 100), aa -0.40, rm -5.22
13:12:33 progress scan: 2523/3528 (72%) battles, 3130/h, ETA 19 min, 0 failed, skips 14.4/battle (last 100), aa -0.10, rm -5.52
```
