# Queue pc-pairing: progress

Updated 2026-12-16 16:45:05 PC time (16:45 UTC), runner pid 190300.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `pilot` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 966 battles/h, about 0 min left (ends ~16:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 3.6, last 100 6.1; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.03 | - | - | - | 13.9 |
| bb | 124 | 0 | 83.64 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.47 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 742 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 729 h before this step started: check it is not stale

### pilot

**96 of 96 battles** (100%), 0 failed. Running 15 min, 380 battles/h, about 0 min left (ends ~16:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.7 overall, first 96 26.7, last 96 26.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 77.16 | - | - | - | 20.0 |
| aa | 16 | 0 | 78.65 | +1.49 (8 robots) | ±1.98 | -1.55 .. +4.52 | 15.4 |
| bm | 16 | 0 | 66.44 | -11.47 (8 robots) | ±10.69 | -27.82 .. +4.89 | 28.2 |
| bp | 16 | 0 | 71.96 | -5.95 (8 robots) | ±9.14 | -19.94 .. +8.04 | 27.9 |
| bq | 16 | 0 | 73.54 | -4.36 (8 robots) | ±10.54 | -20.49 .. +11.77 | 50.6 |
| bb | 16 | 0 | 82.33 | +4.43 (8 robots) | ±5.64 | -4.21 .. +13.06 | 18.1 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c +1.49 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 729 h before this step started: check it is not stale

### scan

**435 of 2088 battles** (21%), 0 failed. Running 29 min, 914 battles/h, about 1.8 h left (ends ~18:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.6 overall, first 100 18.2, last 100 25.9; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 71 | 0 | 74.52 | - | - | - | 17.7 |
| aa | 73 | 0 | 74.62 | +0.10 (27 robots) | ±2.34 | -3.48 .. +3.67 | 16.3 |
| bm | 72 | 0 | 67.80 | -6.87 (27 robots) | ±5.20 | -14.82 .. +1.08 | 28.8 |
| bp | 76 | 0 | 70.22 | -4.45 (27 robots) | ±5.12 | -12.28 .. +3.38 | 31.5 |
| bq | 71 | 0 | 74.62 | -0.23 (26 robots) | ±4.58 | -7.24 .. +6.78 | 38.6 |
| bb | 72 | 0 | 81.63 | +6.96 (27 robots) | ±1.56 | +4.58 .. +9.34 | 8.6 |

APS = mean difference over the robots read x 29 panel robots / 29 pairings.
A/A: aa - c +0.10 pts over 27 robots; 1% band ±1.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 435 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 71 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1653 battles unrun (about 1.8 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 730 h before this step started: check it is not stale

### Queue log (last lines)

```
15:44:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:44:26 start prep
15:44:29 progress pushed to origin claude/pc-pairing-progress (every 15 min)
15:45:57 prep exit=0 in 91 s
15:45:57 start livematch
15:45:57 watching livematch: 3 stop rule(s)
15:46:28 progress livematch: 12/248 (5%) battles, 1429/h, ETA 10 min, 0 failed, skips 1.9/battle (last 100), bb +0.20
16:01:21 livematch exit=0 in 923 s
16:01:21 start pilot
16:01:21 watching pilot: 3 stop rule(s)
16:16:30 pilot exit=0 in 908 s
16:16:30 start scan
16:16:30 watching scan: 4 stop rule(s)
16:16:44 progress scan: 0/2088 (0%) battles, 0 failed
```
