# Queue pc-removal-sweep: progress

Updated 2026-12-30 14:34:52 PC time (14:34 UTC), runner pid 4264.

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

**1136 of 3870 battles** (29%), 0 failed. Running 39 min, 1688 battles/h, about 1.6 h left (ends ~16:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.4 overall, first 100 27.8, last 100 20.2; engine disables 118.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 114 | 0 | 79.90 | - | - | - | 22.4 |
| aa | 112 | 0 | 79.97 | -0.04 (82 robots) | ±1.03 | -1.62 .. +1.53 | 21.8 |
| vl | 115 | 0 | 78.52 | -1.32 (80 robots) | ±0.87 | -2.65 .. +0.01 | 21.6 |
| wv | 116 | 0 | 78.87 | -0.79 (82 robots) | ±0.83 | -2.06 .. +0.49 | 20.0 |
| wa | 112 | 0 | 80.03 | -0.09 (81 robots) | ±0.80 | -1.30 .. +1.13 | 22.1 |
| wb | 114 | 0 | 79.01 | -0.97 (82 robots) | ±0.83 | -2.23 .. +0.29 | 23.5 |
| sh | 113 | 0 | 78.77 | -1.27 (82 robots) | ±0.89 | -2.64 .. +0.10 | 20.9 |
| cc | 113 | 0 | 78.97 | -0.73 (81 robots) | ±0.74 | -1.86 .. +0.40 | 24.3 |
| em | 114 | 0 | 78.37 | -1.55 (81 robots) | ±0.96 | -3.02 .. -0.09 | 23.9 |
| ra | 113 | 0 | 79.41 | -0.41 (81 robots) | ±0.81 | -1.65 .. +0.83 | 24.0 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.04 pts over 82 robots; 1% band ±1.10 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1136 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 17.9 a battle over the last 100 (first 100: 27.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2734 battles unrun (about 1.6 h); every battle already fought is kept and a rerun resumes from it.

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
```
