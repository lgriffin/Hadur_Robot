# Queue pc-orbit-hold: progress

Updated 2026-12-11 04:18:49 PC time (04:18 UTC), runner pid 153564.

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

**1595 of 1600 battles** (100%), 0 failed. Running 1.0 h, 934 battles/h, about 0 min left (ends ~04:19 PC time). Last battle 1 min ago.
Skipped turns a battle: 11.9 overall, first 100 12.9, last 100 11.1; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 199 | 0 | 81.60 | - | - | - | 11.7 |
| aa | 200 | 0 | 81.75 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 11.8 |
| oh01 | 200 | 0 | 81.43 | -0.01 (25 robots) | ±0.01 | -0.02 .. +0.01 | 12.1 |
| oh02 | 199 | 0 | 81.71 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 12.2 |
| oh03 | 198 | 0 | 81.43 | -0.01 (25 robots) | ±0.01 | -0.02 .. +0.01 | 11.8 |
| oh04 | 199 | 0 | 81.67 | -0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 11.6 |
| oh05 | 200 | 0 | 81.70 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 11.9 |
| oh06 | 200 | 0 | 81.78 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 11.7 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c +0.15 pts over 25 robots; 1% band ±0.83 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1595 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.7 a battle over the last 24 (first 24: 15.6) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 5 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
03:39:23 progress screen: 840/1600 (52%) battles, 2157/h, ETA 21 min, 0 failed, skips 11.9/battle (last 100), aa +0.01, oh01 -0.02, oh02 +0.00, oh03 +0.00, oh04 -0.01, oh05 -0.02, oh06 -0.00
04:09:43 progress screen: 1588/1600 (99%) battles, 1478/h, ETA 0 min, 0 failed, skips 11.3/battle (last 100), aa +0.00, oh01 -0.00, oh02 +0.00, oh03 -0.00, oh04 -0.00, oh05 +0.00, oh06 +0.00
```
