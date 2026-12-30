# Queue pc-removal-sweep: progress

Updated 2026-12-30 14:04:35 PC time (14:04 UTC), runner pid 4264.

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

**283 of 3870 battles** (7%), 0 failed. Running 9 min, 1996 battles/h, about 1.8 h left (ends ~15:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 27.0 overall, first 100 27.8, last 100 28.4; engine disables 47.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 28 | 0 | 81.41 | - | - | - | 29.9 |
| aa | 28 | 0 | 80.78 | -0.38 (24 robots) | ±1.89 | -3.28 .. +2.52 | 29.2 |
| vl | 30 | 0 | 79.54 | -1.14 (24 robots) | ±1.99 | -4.20 .. +1.91 | 24.5 |
| wv | 27 | 0 | 80.44 | -0.31 (23 robots) | ±1.41 | -2.46 .. +1.84 | 19.9 |
| wa | 29 | 0 | 81.78 | +0.11 (24 robots) | ±1.80 | -2.65 .. +2.87 | 28.9 |
| wb | 27 | 0 | 81.18 | -0.04 (23 robots) | ±1.77 | -2.74 .. +2.67 | 26.1 |
| sh | 27 | 0 | 79.92 | -1.55 (23 robots) | ±1.50 | -3.84 .. +0.75 | 23.8 |
| cc | 30 | 0 | 79.97 | -0.80 (24 robots) | ±1.64 | -3.30 .. +1.70 | 31.8 |
| em | 29 | 0 | 79.85 | -1.09 (23 robots) | ±1.76 | -3.78 .. +1.59 | 30.0 |
| ra | 28 | 0 | 79.35 | -1.49 (23 robots) | ±1.54 | -3.85 .. +0.86 | 24.8 |

APS = mean difference over the robots read x 129 panel robots / 129 pairings.
A/A: aa - c -0.38 pts over 24 robots; 1% band ±2.27 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 283 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 100 arms c aa` | halt | waiting | 56 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3587 battles unrun (about 1.8 h); every battle already fought is kept and a rerun resumes from it.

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
```
