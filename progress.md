# Queue pc-rail: progress

Updated 2026-12-10 22:52:07 PC time (22:52 UTC), runner pid 141868.

- `prep` done, exit 0 in 9 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~20:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.98 | - | - | - | 13.5 |
| bb | 62 | 0 | 83.67 | +0.35 (31 robots) | ±0.07 | +0.23 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 603 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 590 h before this step started: check it is not stale

### screen

**2785 of 2800 battles** (99%), 0 failed. Running 2.0 h, 72 battles/h, about 12 min left (ends ~23:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.3 overall, first 100 17.4, last 100 10.8; engine disables 22.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 198 | 0 | 81.67 | - | - | - | 13.3 |
| aa | 197 | 0 | 81.95 | +0.01 (25 robots) | ±0.02 | -0.02 .. +0.03 | 13.8 |
| r01 | 199 | 0 | 81.29 | -0.01 (25 robots) | ±0.01 | -0.03 .. +0.01 | 13.5 |
| r02 | 199 | 0 | 81.15 | -0.01 (25 robots) | ±0.02 | -0.04 .. +0.01 | 13.4 |
| r03 | 200 | 0 | 81.85 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 13.1 |
| r04 | 199 | 0 | 81.79 | -0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 12.7 |
| r05 | 199 | 0 | 81.49 | -0.01 (25 robots) | ±0.01 | -0.03 .. +0.02 | 13.5 |
| r06 | 198 | 0 | 81.18 | -0.01 (25 robots) | ±0.02 | -0.04 .. +0.01 | 13.5 |
| r07 | 198 | 0 | 81.17 | -0.01 (25 robots) | ±0.02 | -0.04 .. +0.01 | 13.4 |
| r08 | 200 | 0 | 81.74 | -0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 13.5 |
| r09 | 199 | 0 | 82.00 | +0.00 (25 robots) | ±0.01 | -0.02 .. +0.03 | 13.1 |
| r10 | 200 | 0 | 82.25 | +0.01 (25 robots) | ±0.01 | -0.01 .. +0.03 | 13.4 |
| r11 | 200 | 0 | 81.70 | -0.00 (25 robots) | ±0.01 | -0.02 .. +0.02 | 13.5 |
| r12 | 199 | 0 | 80.78 | -0.02 (25 robots) | ±0.02 | -0.06 .. +0.01 | 13.0 |

APS = mean difference over the robots read x 25 panel robots / 1217 pairings.
A/A: aa - c +0.28 pts over 25 robots; 1% band ±0.83 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2785 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.7 a battle over the last 24 (first 24: 18.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 15 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:35:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:35:27 start prep
20:35:30 progress pushed to origin claude/pc-rail-progress (every 15 min)
20:44:51 prep exit=0 in 563 s
20:44:51 start livematch
20:44:51 watching livematch: 3 stop rule(s)
20:45:32 progress livematch: 20/124 (16%) battles, 1740/h, ETA 4 min, 0 failed, skips 9.3/battle (last 100), bb +0.11
20:53:11 livematch exit=0 in 500 s
20:53:11 start screen
20:53:11 watching screen: 4 stop rule(s)
21:15:55 progress screen: 912/2800 (33%) battles, 2408/h, ETA 47 min, 0 failed, skips 12.4/battle (last 100), aa +0.03, r01 -0.00, r02 -0.02, r03 +0.01, r04 +0.01, r05 +0.00, r06 +0.00, r07 -0.01, r08 -0.01, r09 +0.01, r10 +0.02, r11 +0.01, r12 -0.01
21:46:21 progress screen: 2077/2800 (74%) battles, 2298/h, ETA 19 min, 0 failed, skips 12.9/battle (last 100), aa +0.01, r01 -0.01, r02 -0.01, r03 +0.01, r04 +0.01, r05 -0.00, r06 -0.01, r07 -0.01, r08 -0.01, r09 +0.01, r10 +0.01, r11 +0.00, r12 -0.02
22:16:45 progress screen: 2741/2800 (98%) battles, 1296/h, ETA 3 min, 0 failed, skips 11.2/battle (last 100), aa +0.01, r01 -0.01, r02 -0.01, r03 +0.00, r04 -0.00, r05 -0.01, r06 -0.01, r07 -0.01, r08 -0.00, r09 +0.00, r10 +0.01, r11 -0.00, r12 -0.02
22:47:04 progress screen: 2778/2800 (99%) battles, 74/h, ETA 18 min, 0 failed, skips 10.9/battle (last 100), aa +0.01, r01 -0.01, r02 -0.01, r03 +0.00, r04 -0.00, r05 -0.01, r06 -0.01, r07 -0.01, r08 -0.00, r09 +0.00, r10 +0.01, r11 -0.00, r12 -0.02
```
