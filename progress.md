# Queue pc-removal-sweep: progress

Updated 2026-12-30 14:50:01 PC time (14:50 UTC), runner pid 4264.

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

**1557 of 3870 battles** (40%), 0 failed. Running 54 min, 1596 battles/h, about 1.4 h left (ends ~16:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.0 overall, first 100 27.8, last 100 17.7; engine disables 154.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 156 | 0 | 79.19 | - | - | - | 21.9 |
| aa | 155 | 0 | 78.96 | -0.25 (102 robots) | ±0.91 | -1.65 .. +1.15 | 21.5 |
| vl | 157 | 0 | 78.13 | -0.91 (102 robots) | ±0.73 | -2.03 .. +0.21 | 21.9 |
| wv | 157 | 0 | 78.35 | -0.61 (102 robots) | ±0.67 | -1.64 .. +0.42 | 19.7 |
| wa | 158 | 0 | 79.00 | +0.06 (102 robots) | ±0.74 | -1.07 .. +1.19 | 21.8 |
| wb | 153 | 0 | 78.75 | -0.70 (100 robots) | ±0.68 | -1.74 .. +0.33 | 23.9 |
| sh | 157 | 0 | 77.99 | -1.10 (101 robots) | ±0.78 | -2.30 .. +0.09 | 19.2 |
| cc | 156 | 0 | 78.59 | -0.39 (102 robots) | ±0.65 | -1.39 .. +0.60 | 24.4 |
| em | 153 | 0 | 78.20 | -1.11 (99 robots) | ±0.89 | -2.48 .. +0.26 | 23.3 |
| ra | 155 | 0 | 78.60 | -0.60 (100 robots) | ±0.77 | -1.78 .. +0.57 | 22.9 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.25 pts over 102 robots; 1% band ±0.94 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1557 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 19.8 a battle over the last 100 (first 100: 27.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2313 battles unrun (about 1.4 h); every battle already fought is kept and a rerun resumes from it.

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
```
