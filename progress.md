# Queue pc-orbit-hold: progress

Updated 2026-12-11 03:33:18 PC time (03:33 UTC), runner pid 153564.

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

**660 of 1600 battles** (41%), 0 failed. Running 17 min, 2289 battles/h, about 25 min left (ends ~03:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.6 overall, first 100 12.9, last 100 12.0; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 85 | 0 | 81.20 | - | - | - | 12.0 |
| aa | 80 | 0 | 81.59 | +0.01 (23 robots) | ±0.02 | -0.02 .. +0.04 | 12.6 |
| oh01 | 81 | 0 | 81.25 | -0.01 (23 robots) | ±0.02 | -0.04 .. +0.03 | 12.9 |
| oh02 | 84 | 0 | 82.43 | +0.01 (23 robots) | ±0.03 | -0.02 .. +0.05 | 13.4 |
| oh03 | 83 | 0 | 82.22 | +0.01 (23 robots) | ±0.02 | -0.01 .. +0.04 | 12.8 |
| oh04 | 84 | 0 | 81.09 | -0.01 (23 robots) | ±0.02 | -0.04 .. +0.03 | 12.0 |
| oh05 | 83 | 0 | 81.14 | -0.01 (23 robots) | ±0.02 | -0.04 .. +0.02 | 12.5 |
| oh06 | 80 | 0 | 81.28 | +0.00 (23 robots) | ±0.03 | -0.04 .. +0.05 | 12.4 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c +0.46 pts over 23 robots; 1% band ±1.29 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 660 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.9 a battle over the last 24 (first 24: 15.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 940 battles unrun (about 25 min); every battle already fought is kept and a rerun resumes from it.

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
