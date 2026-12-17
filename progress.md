# Queue pc-pairing-2: progress

Updated 2026-12-17 00:22:01 PC time (00:22 UTC), runner pid 174624.

- `prep` done, exit 0 in 12 min
- `livematch` done, exit 0 in 23 min
- `pilot` running
- `scan` pending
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

**84 of 96 battles** (88%), 0 failed. Running 10 min, 484 battles/h, about 1 min left (ends ~00:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.7 overall, first 84 39.7, last 84 39.7; engine disables 13.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 14 | 0 | 73.53 | - | - | - | 49.4 |
| aa | 14 | 0 | 72.24 | -1.29 (7 robots) | ±4.89 | -8.77 .. +6.19 | 26.8 |
| bm | 14 | 0 | 72.37 | -0.12 (7 robots) | ±6.12 | -9.48 .. +9.24 | 54.4 |
| bp | 14 | 0 | 75.74 | +2.86 (7 robots) | ±6.17 | -6.58 .. +12.29 | 32.2 |
| bq | 13 | 0 | 77.91 | +5.00 (6 robots) | ±7.51 | -6.49 .. +16.49 | 75.5 |
| bb | 15 | 0 | 82.72 | +9.64 (7 robots) | ±4.82 | +2.26 .. +17.01 | 4.9 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -1.29 pts over 7 robots; 1% band ±3.12 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 84 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 12 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 737 h before this step started: check it is not stale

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
```
