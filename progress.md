# Queue pc-aps-check6: progress

Updated 2026-12-22 04:54:55 PC time (04:54 UTC), runner pid 184080.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 890 battles/h, about 0 min left (ends ~22:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.5, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.16 | - | - | - | 12.2 |
| bb | 62 | 0 | 83.10 | +0.33 (31 robots) | ±0.07 | +0.23 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 869 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 856 h before this step started: check it is not stale

### census

**6030 of 7272 battles** (83%), 0 failed. Running 6.1 h, 726 battles/h, about 1.7 h left (ends ~06:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.6 overall, first 100 39.9, last 100 35.4; engine disables 2458.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2010 | 0 | 94.58 | - | - | - | 39.5 |
| aa | 2010 | 0 | 94.51 | -0.07 (1190 robots) | ±0.16 | -0.32 .. +0.18 | 38.9 |
| m | 2010 | 0 | 95.57 | +1.03 (1190 robots) | ±0.21 | +0.71 .. +1.34 | 40.3 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.07 pts over 1190 robots; 1% band ±0.26 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6030 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 41.3 a battle over the last 200 (first 200: 37.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.07 pts over 1190 robots, stop band ±0.30 |

Stopping now would leave 1242 battles unrun (about 1.7 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:46:44 livematch exit=0 in 501 s
22:46:44 start census
22:46:44 watching census: 5 stop rule(s)
23:08:47 progress census: 492/7272 (7%) battles, 1338/h, ETA 5.1 h, 0 failed, skips 41.9/battle (last 100), aa +0.37, m +1.19
23:39:06 progress census: 1124/7272 (15%) battles, 1246/h, ETA 4.9 h, 0 failed, skips 36.1/battle (last 100), aa +0.27, m +1.16
00:09:24 progress census: 1725/7272 (24%) battles, 1186/h, ETA 4.7 h, 0 failed, skips 44.9/battle (last 100), aa +0.20, m +0.87
00:39:51 progress census: 2300/7272 (32%) battles, 1132/h, ETA 4.4 h, 0 failed, skips 39.5/battle (last 100), aa +0.09, m +0.88
01:10:03 progress census: 2798/7272 (38%) battles, 990/h, ETA 4.5 h, 0 failed, skips 42.7/battle (last 100), aa -0.02, m +0.95
01:40:26 progress census: 3329/7272 (46%) battles, 1036/h, ETA 3.8 h, 0 failed, skips 38.9/battle (last 100), aa -0.05, m +0.97
02:10:47 progress census: 3852/7272 (53%) battles, 1034/h, ETA 3.3 h, 0 failed, skips 34.7/battle (last 100), aa -0.07, m +0.95
02:40:59 progress census: 4258/7272 (59%) battles, 812/h, ETA 3.7 h, 0 failed, skips 37.8/battle (last 100), aa -0.07, m +1.02
03:11:12 progress census: 4680/7272 (64%) battles, 834/h, ETA 3.1 h, 0 failed, skips 36.7/battle (last 100), aa -0.08, m +1.01
03:41:26 progress census: 5094/7272 (70%) battles, 816/h, ETA 2.7 h, 0 failed, skips 42.0/battle (last 100), aa -0.05, m +0.98
04:11:37 progress census: 5498/7272 (76%) battles, 804/h, ETA 2.2 h, 0 failed, skips 37.6/battle (last 100), aa -0.04, m +0.98
04:41:50 progress census: 5869/7272 (81%) battles, 742/h, ETA 1.9 h, 0 failed, skips 31.0/battle (last 100), aa -0.07, m +1.03
```
