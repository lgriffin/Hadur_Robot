# Queue pc-clinch: progress

Updated 2026-11-29 02:50:17 PC time (02:50 UTC), runner pid 55448.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` done, exit 0 in 11.8 h
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 925 battles/h, about 0 min left (ends ~15:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.3, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.91 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.54 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 309 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 296 h before this step started: check it is not stale

### census

**9696 of 9696 battles** (100%), 0 failed. Running 11.8 h, 652 battles/h, about 0 min left (ends ~02:50 PC time). Last battle 1 min ago.
Skipped turns a battle: 41.1 overall, first 100 43.1, last 100 40.7; engine disables 4379.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2424 | 0 | 93.96 | - | - | - | 40.8 |
| aa | 2424 | 0 | 94.00 | +0.04 (1212 robots) | ±0.13 | -0.17 .. +0.24 | 41.3 |
| cb | 2424 | 0 | 93.99 | +0.01 (1212 robots) | ±0.12 | -0.18 .. +0.20 | 41.3 |
| cbe | 2424 | 0 | 94.17 | +0.18 (1212 robots) | ±0.12 | +0.00 .. +0.36 | 41.0 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.04 pts over 1212 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 9696 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 45.1 a battle over the last 200 (first 200: 41.4) |
| `stall 30m` | halt | ok | last battle 1 min ago |
| `aa after 20%` | halt | ok | aa - c +0.04 pts over 1212 robots, stop band ±0.28 |
| `futility cb,cbe below 0.02 after 30%` | finish | ok | cb +0.01, best case +0.20; cbe +0.18, best case +0.36 APS vs bar +0.02 |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:28:40 progress census: 6397/9696 (66%) battles, 868/h, ETA 3.8 h, 0 failed, skips 46.0/battle (last 100), aa +0.02, cb +0.06, cbe +0.25
22:58:50 progress census: 6808/9696 (70%) battles, 812/h, ETA 3.6 h, 0 failed, skips 40.2/battle (last 100), aa -0.01, cb +0.06, cbe +0.22
23:28:59 progress census: 7188/9696 (74%) battles, 746/h, ETA 3.4 h, 0 failed, skips 39.6/battle (last 100), aa -0.02, cb +0.07, cbe +0.24
23:59:13 progress census: 7580/9696 (78%) battles, 772/h, ETA 2.7 h, 0 failed, skips 40.9/battle (last 100), aa -0.03, cb +0.04, cbe +0.23
00:29:22 progress census: 7957/9696 (82%) battles, 752/h, ETA 2.3 h, 0 failed, skips 34.2/battle (last 100), aa -0.01, cb -0.00, cbe +0.18
00:59:37 progress census: 8338/9696 (86%) battles, 752/h, ETA 1.8 h, 0 failed, skips 40.4/battle (last 100), aa -0.03, cb -0.00, cbe +0.19
01:29:49 progress census: 8718/9696 (90%) battles, 752/h, ETA 1.3 h, 0 failed, skips 43.5/battle (last 100), aa +0.01, cb -0.01, cbe +0.19
02:00:04 progress census: 9105/9696 (94%) battles, 770/h, ETA 46 min, 0 failed, skips 44.5/battle (last 100), aa +0.03, cb -0.00, cbe +0.17
02:30:19 progress census: 9494/9696 (98%) battles, 770/h, ETA 16 min, 0 failed, skips 42.5/battle (last 100), aa +0.06, cb -0.01, cbe +0.18
02:50:07 census exit=0 in 42470 s
02:50:07 start gate
02:50:08 gate exit=0 in 1 s
02:50:08 start pr
02:50:17 pr exit=0 in 8 s
02:50:17 ALLDONE
```
