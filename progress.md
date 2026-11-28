# Queue pc-clinch: progress

Updated 2026-11-28 23:43:12 PC time (23:43 UTC), runner pid 55448.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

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

**7374 of 9696 battles** (76%), 0 failed. Running 8.7 h, 774 battles/h, about 3.0 h left (ends ~02:43 PC time). Last battle -0 min ago.
Skipped turns a battle: 41.0 overall, first 100 43.1, last 100 45.4; engine disables 3305.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1846 | 0 | 93.95 | - | - | - | 40.6 |
| aa | 1842 | 0 | 93.93 | -0.02 (1143 robots) | ±0.16 | -0.28 .. +0.23 | 41.6 |
| cb | 1842 | 0 | 93.97 | +0.03 (1142 robots) | ±0.15 | -0.20 .. +0.27 | 41.1 |
| cbe | 1844 | 0 | 94.18 | +0.23 (1143 robots) | ±0.14 | +0.02 .. +0.45 | 40.9 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.03 pts over 1143 robots; 1% band ±0.27 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7374 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 45.8 a battle over the last 200 (first 200: 41.4) |
| `stall 30m` | halt | ok | last battle -0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.03 pts over 1143 robots, stop band ±0.32 |
| `futility cb,cbe below 0.02 after 30%` | finish | ok | cb +0.03, best case +0.27; cbe +0.23, best case +0.45 APS vs bar +0.02 |

Stopping now would leave 2322 battles unrun (about 3.0 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:25:31 progress census: 1516/9696 (16%) battles, 900/h, ETA 9.1 h, 0 failed, skips 45.0/battle (last 100), aa +0.03, cb +0.08, cbe +0.09
16:55:48 progress census: 1899/9696 (20%) battles, 742/h, ETA 10.5 h, 0 failed, skips 37.5/battle (last 100), aa +0.01, cb +0.09, cbe +0.22
17:26:08 progress census: 2350/9696 (24%) battles, 892/h, ETA 8.2 h, 0 failed, skips 35.1/battle (last 100), aa +0.03, cb +0.08, cbe +0.16
17:56:27 progress census: 2787/9696 (29%) battles, 860/h, ETA 8.0 h, 0 failed, skips 35.4/battle (last 100), aa -0.03, cb +0.12, cbe +0.19
18:27:01 progress census: 3187/9696 (33%) battles, 774/h, ETA 8.4 h, 0 failed, skips 44.1/battle (last 100), aa -0.02, cb +0.08, cbe +0.17
18:57:08 progress census: 3567/9696 (37%) battles, 756/h, ETA 8.1 h, 0 failed, skips 38.6/battle (last 100), aa +0.01, cb +0.03, cbe +0.13
19:27:26 progress census: 3951/9696 (41%) battles, 756/h, ETA 7.6 h, 0 failed, skips 40.4/battle (last 100), aa -0.04, cb -0.01, cbe +0.18
19:57:37 progress census: 4359/9696 (45%) battles, 804/h, ETA 6.6 h, 0 failed, skips 35.6/battle (last 100), aa -0.07, cb -0.01, cbe +0.21
20:27:53 progress census: 4760/9696 (49%) battles, 792/h, ETA 6.2 h, 0 failed, skips 40.8/battle (last 100), aa -0.02, cb -0.01, cbe +0.21
20:58:06 progress census: 5163/9696 (53%) battles, 784/h, ETA 5.8 h, 0 failed, skips 35.0/battle (last 100), aa -0.03, cb +0.02, cbe +0.23
21:28:19 progress census: 5560/9696 (57%) battles, 788/h, ETA 5.2 h, 0 failed, skips 46.8/battle (last 100), aa +0.00, cb +0.03, cbe +0.25
21:58:27 progress census: 5961/9696 (61%) battles, 790/h, ETA 4.7 h, 0 failed, skips 33.3/battle (last 100), aa +0.02, cb +0.04, cbe +0.26
22:28:40 progress census: 6397/9696 (66%) battles, 868/h, ETA 3.8 h, 0 failed, skips 46.0/battle (last 100), aa +0.02, cb +0.06, cbe +0.25
22:58:50 progress census: 6808/9696 (70%) battles, 812/h, ETA 3.6 h, 0 failed, skips 40.2/battle (last 100), aa -0.01, cb +0.06, cbe +0.22
23:28:59 progress census: 7188/9696 (74%) battles, 746/h, ETA 3.4 h, 0 failed, skips 39.6/battle (last 100), aa -0.02, cb +0.07, cbe +0.24
```
