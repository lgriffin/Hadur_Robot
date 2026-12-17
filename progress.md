# Queue pc-pairing-2: progress

Updated 2026-12-17 01:07:24 PC time (01:07 UTC), runner pid 174624.

- `prep` done, exit 0 in 12 min
- `livematch` done, exit 0 in 23 min
- `pilot` done, exit 0 in 22 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 23 min, 635 battles/h, about 0 min left (ends ~00:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 27.8 overall, first 100 24.3, last 100 38.3; engine disables 42.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.29 | - | - | - | 50.3 |
| bb | 124 | 0 | 83.42 | +0.36 (31 robots) | ±0.06 | +0.28 .. +0.44 | 5.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 750 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 737 h before this step started: check it is not stale

### pilot

**96 of 96 battles** (100%), 0 failed. Running 22 min, 258 battles/h, about 0 min left (ends ~00:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 40.4 overall, first 96 40.4, last 96 40.4; engine disables 14.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 72.96 | - | - | - | 45.1 |
| aa | 16 | 0 | 70.59 | -2.37 (8 robots) | ±4.73 | -9.61 .. +4.87 | 24.6 |
| bm | 16 | 0 | 72.69 | +0.92 (8 robots) | ±5.51 | -7.51 .. +9.35 | 49.3 |
| bp | 16 | 0 | 75.40 | +3.63 (8 robots) | ±5.55 | -4.87 .. +12.13 | 29.8 |
| bq | 16 | 0 | 78.50 | +6.73 (8 robots) | ±6.05 | -2.54 .. +15.99 | 88.6 |
| bb | 16 | 0 | 82.85 | +11.07 (8 robots) | ±4.92 | +3.55 .. +18.60 | 4.9 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -2.37 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 96 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 737 h before this step started: check it is not stale

### scan

**401 of 2088 battles** (19%), 0 failed. Running 34 min, 698 battles/h, about 2.4 h left (ends ~03:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 38.5 overall, first 100 15.9, last 100 51.7; engine disables 49.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 68 | 0 | 75.03 | - | - | - | 22.6 |
| aa | 68 | 0 | 75.30 | +0.03 (27 robots) | ±1.59 | -2.40 .. +2.46 | 20.8 |
| bm | 66 | 0 | 72.78 | -2.52 (27 robots) | ±2.96 | -7.05 .. +2.00 | 36.7 |
| bp | 65 | 0 | 74.93 | -0.10 (26 robots) | ±2.81 | -4.39 .. +4.19 | 39.0 |
| bq | 66 | 0 | 78.98 | +3.68 (27 robots) | ±3.03 | -0.95 .. +8.32 | 102.0 |
| bb | 68 | 0 | 81.98 | +6.66 (27 robots) | ±2.41 | +2.97 .. +10.35 | 12.0 |

APS = mean difference over the robots read x 29 panel robots / 29 pairings.
A/A: aa - c +0.03 pts over 27 robots; 1% band ±1.43 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 401 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 68 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1687 battles unrun (about 2.4 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 738 h before this step started: check it is not stale

### Queue log (last lines)

```
23:36:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:36:35 start prep
23:36:48 progress pushed to origin claude/pc-pairing-2-progress (every 15 min)
23:48:07 prep exit=0 in 691 s
23:48:07 start livematch
23:48:07 watching livematch: 3 stop rule(s)
23:48:41 progress livematch: 0/248 (0%) battles, 0 failed
00:11:32 livematch exit=0 in 1405 s
00:11:32 start pilot
00:11:32 watching pilot: 3 stop rule(s)
00:18:56 progress pilot: 70/96 (73%) battles, 569/h, ETA 3 min, 0 failed, skips 44.9/battle (last 100), aa -2.08, bm +0.34, bp +2.32, bq +5.49, bb +12.34
00:33:52 pilot exit=0 in 1339 s
00:33:52 start scan
00:33:52 watching scan: 4 stop rule(s)
00:49:16 progress scan: 197/2088 (9%) battles, 770/h, ETA 2.5 h, 0 failed, skips 24.3/battle (last 100), aa +0.94, bm -2.18, bp +1.21, bq +2.90, bb +7.62
```
