# Queue pc-removal-sweep: progress

Updated 2026-12-30 15:05:10 PC time (15:05 UTC), runner pid 4264.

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

**1981 of 3870 battles** (51%), 0 failed. Running 1.2 h, 1672 battles/h, about 1.1 h left (ends ~16:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.4 overall, first 100 27.8, last 100 19.9; engine disables 181.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 200 | 0 | 78.78 | - | - | - | 21.2 |
| aa | 197 | 0 | 78.34 | -0.44 (115 robots) | ±0.81 | -1.68 .. +0.80 | 21.2 |
| vl | 199 | 0 | 78.02 | -0.60 (115 robots) | ±0.65 | -1.59 .. +0.39 | 20.8 |
| wv | 199 | 0 | 78.42 | -0.17 (115 robots) | ±0.60 | -1.09 .. +0.75 | 20.2 |
| wa | 200 | 0 | 78.66 | +0.14 (115 robots) | ±0.62 | -0.82 .. +1.09 | 20.8 |
| wb | 195 | 0 | 78.16 | -0.51 (113 robots) | ±0.66 | -1.51 .. +0.50 | 23.4 |
| sh | 197 | 0 | 77.59 | -1.04 (114 robots) | ±0.73 | -2.16 .. +0.07 | 18.6 |
| cc | 197 | 0 | 78.38 | -0.36 (113 robots) | ±0.65 | -1.35 .. +0.64 | 22.6 |
| em | 199 | 0 | 77.54 | -0.98 (114 robots) | ±0.80 | -2.20 .. +0.24 | 22.3 |
| ra | 198 | 0 | 78.28 | -0.37 (113 robots) | ±0.69 | -1.43 .. +0.68 | 22.7 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.44 pts over 115 robots; 1% band ±0.83 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1981 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | ok | 20.1 a battle over the last 100 (first 100: 27.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1889 battles unrun (about 1.1 h); every battle already fought is kept and a rerun resumes from it.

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
