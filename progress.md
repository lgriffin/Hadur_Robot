# Queue pc-aps-check10: progress

Updated 2027-01-01 19:18:01 PC time (19:18 UTC), runner pid 32164.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 7 min
- `census` done, exit 0 in 10.9 h
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 7 min, 1041 battles/h, about 0 min left (ends ~08:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.7, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.59 | - | - | - | 12.3 |
| bb | 62 | 0 | 84.21 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1119 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1106 h before this step started: check it is not stale

### census

**7314 of 7314 battles** (100%), 0 failed. Running 10.9 h, 552 battles/h, about 0 min left (ends ~19:17 PC time). Last battle 1 min ago.
Skipped turns a battle: 43.0 overall, first 100 42.2, last 100 33.5; engine disables 3109.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2438 | 0 | 95.56 | - | - | - | 43.2 |
| aa | 2438 | 0 | 95.56 | +0.01 (1219 robots) | ±0.11 | -0.16 .. +0.17 | 43.1 |
| m | 2438 | 0 | 95.69 | +0.13 (1219 robots) | ±0.16 | -0.11 .. +0.38 | 42.5 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.01 pts over 1219 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7314 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 33.9 a battle over the last 400 (first 400: 46.1) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 33.9 a battle over the last 400 (first 400: 46.1), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 1 min ago |
| `aa after 20%` | halt | ok | aa - c +0.01 pts over 1219 robots, stop band ±0.27 |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:48:54 progress census: 4477/7314 (61%) battles, 634/h, ETA 4.5 h, 0 failed, skips 70.3/battle (last 100), aa -0.06, m +0.20
15:19:14 progress census: 4794/7314 (66%) battles, 628/h, ETA 4.0 h, 0 failed, skips 58.5/battle (last 100), aa -0.06, m +0.16
15:49:17 progress census: 5093/7314 (70%) battles, 596/h, ETA 3.7 h, 0 failed, skips 63.0/battle (last 100), aa -0.04, m +0.13
16:19:28 progress census: 5410/7314 (74%) battles, 634/h, ETA 3.0 h, 0 failed, skips 57.4/battle (last 100), aa -0.05, m +0.11
16:49:43 progress census: 5741/7314 (78%) battles, 656/h, ETA 2.4 h, 0 failed, skips 32.6/battle (last 100), aa -0.05, m +0.12
17:20:01 progress census: 6091/7314 (83%) battles, 694/h, ETA 1.8 h, 0 failed, skips 45.4/battle (last 100), aa -0.02, m +0.14
17:50:19 progress census: 6402/7314 (88%) battles, 618/h, ETA 1.5 h, 0 failed, skips 36.8/battle (last 100), aa +0.01, m +0.16
18:20:40 progress census: 6748/7314 (92%) battles, 670/h, ETA 51 min, 0 failed, skips 43.0/battle (last 100), aa +0.01, m +0.14
18:51:11 progress census: 7077/7314 (97%) battles, 644/h, ETA 22 min, 0 failed, skips 38.0/battle (last 100), aa +0.00, m +0.14
19:17:48 census exit=0 in 39321 s
19:17:48 start read
19:17:52 read exit=0 in 3 s
19:17:52 start pr
19:18:01 pr exit=0 in 8 s
19:18:01 ALLDONE
```
