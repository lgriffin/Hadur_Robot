# Queue pc-plan-tie: progress

Updated 2026-12-09 20:35:46 PC time (20:35 UTC), runner pid 146044.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 8 min
- `scan` done, exit 0 in 51 min
- `read` failed, exit 2 in 0 min
- `pr` skipped

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 929 battles/h, about 0 min left (ends ~19:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.42 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.11 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 578 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 565 h before this step started: check it is not stale

### scan

**1728 of 1728 battles** (100%), 0 failed. Running 51 min, 1632 battles/h, about 0 min left (ends ~20:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.7 overall, first 100 14.7, last 100 10.7; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 288 | 0 | 86.20 | - | - | - | 11.7 |
| aa | 288 | 0 | 86.64 | +0.44 (24 robots) | ±0.56 | -0.41 .. +1.30 | 11.8 |
| pla | 288 | 0 | 85.68 | -0.74 (24 robots) | ±0.62 | -1.68 .. +0.21 | 11.6 |
| pt0 | 288 | 0 | 85.63 | -0.78 (24 robots) | ±0.47 | -1.50 .. -0.07 | 11.8 |
| pt5 | 288 | 0 | 85.06 | -1.36 (24 robots) | ±2.39 | -5.02 .. +2.31 | 11.7 |
| pt10 | 288 | 0 | 83.12 | -3.29 (24 robots) | ±3.94 | -9.33 .. +2.74 | 11.7 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c +0.44 pts over 24 robots; 1% band ±0.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1728 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 11.3 a battle over the last 200 (first 200: 11.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:31:44 start prep
19:31:46 progress pushed to origin claude/pc-plan-tie-progress (every 15 min)
19:36:15 prep exit=0 in 271 s
19:36:15 start livematch
19:36:15 watching livematch: 3 stop rule(s)
19:36:47 progress livematch: 13/124 (10%) battles, 1494/h, ETA 4 min, 0 failed, skips 6.6/battle (last 100), bb +0.20
19:44:16 livematch exit=0 in 480 s
19:44:16 start scan
19:44:16 watching scan: 4 stop rule(s)
20:07:08 progress scan: 953/1728 (55%) battles, 2500/h, ETA 19 min, 0 failed, skips 11.1/battle (last 100), aa +0.67, pla -0.72, pt0 -0.92, pt5 -1.18, pt10 -3.29
20:35:45 scan exit=0 in 3088 s
20:35:45 start read
20:35:46 read exit=2 in 1 s
20:35:46 skip pr (after read, which has not finished exit=0)
20:35:46 ALLDONE
```
