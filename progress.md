# Queue pc-removal-sweep: progress

Updated 2026-12-30 16:05:51 PC time (16:05 UTC), runner pid 4264.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 14 min
- `screen` running
- `select` pending
- `scan-vl` pending
- `scan-wv` pending
- `scan-wa` pending
- `scan-wb` pending
- `scan-sh` pending
- `scan-cc` pending
- `scan-em` pending
- `scan-ra` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1078 battles/h, about 0 min left (ends ~13:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 7.3, last 100 7.4; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.40 | - | - | - | 13.4 |
| bb | 124 | 0 | 83.34 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.44 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1076 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1063 h before this step started: check it is not stale

### screen

**3579 of 3870 battles** (92%), 0 failed. Running 2.2 h, 1484 battles/h, about 12 min left (ends ~16:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.6 overall, first 100 27.8, last 100 16.9; engine disables 294.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 356 | 0 | 78.96 | - | - | - | 19.9 |
| aa | 358 | 0 | 78.45 | -0.52 (128 robots) | ±0.51 | -1.31 .. +0.26 | 19.8 |
| vl | 358 | 0 | 78.13 | -0.57 (128 robots) | ±0.44 | -1.25 .. +0.11 | 20.3 |
| wv | 360 | 0 | 78.61 | -0.06 (128 robots) | ±0.43 | -0.71 .. +0.59 | 20.4 |
| wa | 358 | 0 | 78.59 | -0.11 (128 robots) | ±0.47 | -0.82 .. +0.60 | 19.7 |
| wb | 353 | 0 | 78.08 | -0.62 (128 robots) | ±0.54 | -1.44 .. +0.20 | 22.7 |
| sh | 359 | 0 | 77.91 | -0.79 (128 robots) | ±0.51 | -1.57 .. -0.01 | 18.1 |
| cc | 357 | 0 | 78.38 | -0.32 (128 robots) | ±0.47 | -1.04 .. +0.40 | 22.8 |
| em | 361 | 0 | 77.65 | -1.04 (128 robots) | ±0.54 | -1.87 .. -0.22 | 21.2 |
| ra | 359 | 0 | 78.40 | -0.31 (128 robots) | ±0.48 | -1.05 .. +0.43 | 21.0 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.52 pts over 128 robots; 1% band ±0.62 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3579 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 16.6 a battle over the last 100 (first 100: 27.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 291 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:34:19 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
13:34:19 start prep
13:34:22 progress pushed to origin claude/pc-removal-sweep-progress (every 15 min)
13:42:16 prep exit=0 in 476 s
13:42:16 start livematch
13:42:16 watching livematch: 3 stop rule(s)
13:42:23 progress livematch: 0/248 (0%) battles, 0 failed
13:56:04 livematch exit=0 in 827 s
13:56:04 start screen
13:56:04 watching screen: 4 stop rule(s)
14:12:39 progress screen: 538/3870 (14%) battles, 1946/h, ETA 1.7 h, 0 failed, skips 21.2/battle (last 100), aa -0.45, vl -0.87, wv -0.22, wa +0.01, wb -0.65, sh -1.65, cc -0.69, em -1.54, ra -1.17
14:42:57 progress screen: 1358/3870 (35%) battles, 1626/h, ETA 1.5 h, 0 failed, skips 23.6/battle (last 100), aa -0.31, vl -1.03, wv -0.60, wa +0.01, wb -0.75, sh -1.09, cc -0.51, em -1.32, ra -0.63
15:13:16 progress screen: 2220/3870 (57%) battles, 1702/h, ETA 58 min, 0 failed, skips 22.9/battle (last 100), aa -0.51, vl -0.63, wv -0.23, wa +0.02, wb -0.45, sh -0.98, cc -0.28, em -0.86, ra -0.29
15:43:36 progress screen: 3007/3870 (78%) battles, 1550/h, ETA 33 min, 0 failed, skips 17.0/battle (last 100), aa -0.64, vl -0.51, wv +0.04, wa -0.19, wb -0.55, sh -0.97, cc -0.30, em -0.90, ra -0.38
```
