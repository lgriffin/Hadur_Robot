# Queue pc-removal-sweep: progress

Updated 2026-12-30 14:19:43 PC time (14:19 UTC), runner pid 4264.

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

**752 of 3870 battles** (19%), 0 failed. Running 24 min, 1908 battles/h, about 1.6 h left (ends ~15:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.8 overall, first 100 27.8, last 100 21.2; engine disables 89.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 74 | 0 | 81.21 | - | - | - | 23.6 |
| aa | 74 | 0 | 80.55 | -0.22 (61 robots) | ±1.18 | -2.03 .. +1.60 | 24.5 |
| vl | 76 | 0 | 80.30 | -0.66 (60 robots) | ±1.05 | -2.26 .. +0.94 | 22.1 |
| wv | 78 | 0 | 79.87 | -0.45 (59 robots) | ±0.98 | -1.95 .. +1.05 | 19.0 |
| wa | 74 | 0 | 80.83 | -0.15 (60 robots) | ±0.97 | -1.64 .. +1.34 | 24.9 |
| wb | 73 | 0 | 80.64 | -0.53 (59 robots) | ±1.03 | -2.11 .. +1.05 | 27.5 |
| sh | 74 | 0 | 79.89 | -1.11 (59 robots) | ±1.00 | -2.65 .. +0.43 | 20.9 |
| cc | 76 | 0 | 80.44 | -0.39 (60 robots) | ±0.99 | -1.91 .. +1.12 | 25.3 |
| em | 76 | 0 | 78.87 | -1.71 (59 robots) | ±1.09 | -3.38 .. -0.04 | 25.0 |
| ra | 77 | 0 | 80.06 | -0.51 (60 robots) | ±0.84 | -1.80 .. +0.78 | 25.4 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.22 pts over 61 robots; 1% band ±1.37 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 752 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 22.1 a battle over the last 100 (first 100: 27.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3118 battles unrun (about 1.6 h); every battle already fought is kept and a rerun resumes from it.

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
