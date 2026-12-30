# Queue pc-removal-sweep: progress

Updated 2026-12-30 15:50:41 PC time (15:50 UTC), runner pid 4264.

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

**3187 of 3870 battles** (82%), 0 failed. Running 1.9 h, 1482 battles/h, about 28 min left (ends ~16:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.9 overall, first 100 27.8, last 100 18.7; engine disables 272.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 318 | 0 | 78.93 | - | - | - | 20.3 |
| aa | 319 | 0 | 78.26 | -0.64 (126 robots) | ±0.59 | -1.55 .. +0.27 | 20.1 |
| vl | 319 | 0 | 78.06 | -0.47 (126 robots) | ±0.48 | -1.20 .. +0.26 | 20.7 |
| wv | 316 | 0 | 78.70 | +0.03 (126 robots) | ±0.50 | -0.73 .. +0.79 | 20.7 |
| wa | 321 | 0 | 78.49 | -0.20 (126 robots) | ±0.51 | -0.98 .. +0.58 | 20.0 |
| wb | 318 | 0 | 78.06 | -0.58 (126 robots) | ±0.57 | -1.44 .. +0.29 | 22.8 |
| sh | 320 | 0 | 77.77 | -0.92 (126 robots) | ±0.58 | -1.81 .. -0.03 | 18.4 |
| cc | 316 | 0 | 78.32 | -0.30 (126 robots) | ±0.54 | -1.12 .. +0.52 | 23.0 |
| em | 321 | 0 | 77.62 | -0.92 (126 robots) | ±0.61 | -1.85 .. +0.01 | 21.7 |
| ra | 319 | 0 | 78.25 | -0.34 (126 robots) | ±0.55 | -1.19 .. +0.50 | 21.7 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.64 pts over 126 robots; 1% band ±0.66 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3187 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 16.3 a battle over the last 100 (first 100: 27.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 683 battles unrun (about 28 min); every battle already fought is kept and a rerun resumes from it.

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
