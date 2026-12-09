# Queue pc-aps-check3: progress

Updated 2026-12-09 09:58:08 PC time (09:58 UTC), runner pid 124988.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 927 battles/h, about 0 min left (ends ~04:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.3, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.88 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.33 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 562 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 549 h before this step started: check it is not stale

### census

**6523 of 7272 battles** (90%), 0 failed. Running 5.9 h, 924 battles/h, about 49 min left (ends ~10:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 36.5 overall, first 100 35.1, last 100 47.5; engine disables 2223.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2173 | 0 | 93.79 | - | - | - | 36.3 |
| aa | 2175 | 0 | 93.78 | -0.01 (1200 robots) | ±0.14 | -0.23 .. +0.21 | 37.0 |
| m | 2175 | 0 | 94.24 | +0.45 (1200 robots) | ±0.17 | +0.19 .. +0.72 | 36.2 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.01 pts over 1200 robots; 1% band ±0.25 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6523 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 37.2 a battle over the last 200 (first 200: 36.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.01 pts over 1200 robots, stop band ±0.29 |

Stopping now would leave 749 battles unrun (about 49 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
04:01:41 livematch exit=0 in 481 s
04:01:41 start census
04:01:41 watching census: 5 stop rule(s)
04:24:15 progress census: 529/7272 (7%) battles, 1409/h, ETA 4.8 h, 0 failed, skips 30.2/battle (last 100), aa +0.28, m +0.67
04:54:31 progress census: 1170/7272 (16%) battles, 1272/h, ETA 4.8 h, 0 failed, skips 33.9/battle (last 100), aa -0.06, m +0.55
05:24:51 progress census: 1801/7272 (25%) battles, 1258/h, ETA 4.3 h, 0 failed, skips 37.8/battle (last 100), aa -0.07, m +0.35
05:55:11 progress census: 2398/7272 (33%) battles, 1188/h, ETA 4.1 h, 0 failed, skips 30.8/battle (last 100), aa -0.02, m +0.38
06:25:28 progress census: 2979/7272 (41%) battles, 1144/h, ETA 3.8 h, 0 failed, skips 33.3/battle (last 100), aa +0.00, m +0.33
06:55:51 progress census: 3509/7272 (48%) battles, 1038/h, ETA 3.6 h, 0 failed, skips 33.0/battle (last 100), aa -0.02, m +0.36
07:26:12 progress census: 4036/7272 (56%) battles, 1032/h, ETA 3.1 h, 0 failed, skips 34.6/battle (last 100), aa -0.01, m +0.39
07:56:31 progress census: 4568/7272 (63%) battles, 1062/h, ETA 2.5 h, 0 failed, skips 37.1/battle (last 100), aa -0.01, m +0.47
08:26:35 progress census: 5052/7272 (69%) battles, 964/h, ETA 2.3 h, 0 failed, skips 40.7/battle (last 100), aa -0.02, m +0.47
08:56:43 progress census: 5563/7272 (76%) battles, 1016/h, ETA 1.7 h, 0 failed, skips 42.5/battle (last 100), aa +0.00, m +0.46
09:26:57 progress census: 6039/7272 (83%) battles, 932/h, ETA 1.3 h, 0 failed, skips 38.7/battle (last 100), aa +0.01, m +0.47
09:57:06 progress census: 6509/7272 (90%) battles, 930/h, ETA 49 min, 0 failed, skips 47.1/battle (last 100), aa -0.00, m +0.45
```
