# Queue pc-orbit-hold: progress

Updated 2026-12-11 03:18:08 PC time (03:18 UTC), runner pid 153564.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 940 battles/h, about 0 min left (ends ~03:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 7.9, last 100 6.7; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.10 | - | - | - | 14.1 |
| bb | 62 | 0 | 83.32 | +0.31 (31 robots) | ±0.08 | +0.19 .. +0.43 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 609 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 596 h before this step started: check it is not stale

### screen

**92 of 1600 battles** (6%), 0 failed. Running 2 min, 2601 battles/h, about 35 min left (ends ~03:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.0 overall, first 92 13.0, last 92 13.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 11 | 0 | 81.97 | - | - | - | 11.7 |
| aa | 14 | 0 | 78.74 | -0.05 (9 robots) | ±0.06 | -0.14 .. +0.04 | 13.3 |
| oh01 | 14 | 0 | 80.86 | +0.00 (9 robots) | ±0.05 | -0.07 .. +0.08 | 14.3 |
| oh02 | 12 | 0 | 82.60 | +0.04 (8 robots) | ±0.09 | -0.09 .. +0.18 | 11.9 |
| oh03 | 11 | 0 | 83.49 | +0.08 (7 robots) | ±0.08 | -0.04 .. +0.20 | 14.1 |
| oh04 | 13 | 0 | 82.38 | +0.04 (9 robots) | ±0.07 | -0.07 .. +0.15 | 13.4 |
| oh05 | 8 | 0 | 80.92 | +0.01 (6 robots) | ±0.08 | -0.11 .. +0.13 | 11.8 |
| oh06 | 9 | 0 | 77.10 | -0.14 (7 robots) | ±0.34 | -0.66 .. +0.38 | 13.1 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c -2.29 pts over 9 robots; 1% band ±3.61 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 92 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.1 a battle over the last 24 (first 24: 15.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1508 battles unrun (about 35 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:03:00 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:03:00 start prep
03:03:03 progress pushed to origin claude/pc-orbit-hold-progress (every 15 min)
03:08:06 prep exit=0 in 305 s
03:08:06 start livematch
03:08:06 watching livematch: 3 stop rule(s)
03:09:03 progress livematch: 34/124 (27%) battles, 2130/h, ETA 3 min, 0 failed, skips 11.4/battle (last 100), bb +0.22
03:16:00 livematch exit=0 in 474 s
03:16:00 start screen
03:16:00 watching screen: 4 stop rule(s)
```
