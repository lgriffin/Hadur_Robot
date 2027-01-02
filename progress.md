# Queue pc-aps-check11: progress

Updated 2027-01-02 15:08:13 PC time (15:08 UTC), runner pid 32032.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 972 battles/h, about 0 min left (ends ~08:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 7.7, last 100 7.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.31 | - | - | - | 13.5 |
| bb | 62 | 0 | 84.06 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.45 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1143 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1130 h before this step started: check it is not stale

### census

**4587 of 7314 battles** (63%), 0 failed. Running 6.4 h, 624 battles/h, about 4.4 h left (ends ~19:30 PC time). Last battle -0 min ago.
Skipped turns a battle: 41.6 overall, first 100 37.8, last 100 39.4; engine disables 1977.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1527 | 0 | 95.85 | - | - | - | 42.3 |
| aa | 1528 | 0 | 95.77 | -0.08 (1051 robots) | ±0.13 | -0.28 .. +0.12 | 41.6 |
| m | 1532 | 0 | 96.03 | +0.21 (1051 robots) | ±0.14 | -0.00 .. +0.43 | 40.8 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c -0.08 pts over 1051 robots; 1% band ±0.30 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4587 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 42.6 a battle over the last 400 (first 400: 36.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 42.6 a battle over the last 400 (first 400: 36.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle -0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.08 pts over 1051 robots, stop band ±0.35 |

Stopping now would leave 2727 battles unrun (about 4.4 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:43:20 livematch exit=0 in 459 s
08:43:20 start census
08:43:20 watching census: 6 stop rule(s)
09:06:51 progress census: 326/7314 (4%) battles, 834/h, ETA 8.4 h, 0 failed, skips 35.3/battle (last 100), aa -0.14, m +0.26
09:37:05 progress census: 738/7314 (10%) battles, 814/h, ETA 8.1 h, 0 failed, skips 50.4/battle (last 100), aa -0.16, m +0.21
10:07:22 progress census: 1099/7314 (15%) battles, 720/h, ETA 8.6 h, 0 failed, skips 38.4/battle (last 100), aa -0.17, m +0.09
10:37:41 progress census: 1402/7314 (19%) battles, 592/h, ETA 10.0 h, 0 failed, skips 57.5/battle (last 100), aa -0.18, m +0.18
11:08:00 progress census: 1774/7314 (24%) battles, 738/h, ETA 7.5 h, 0 failed, skips 36.5/battle (last 100), aa -0.18, m +0.27
11:38:11 progress census: 2124/7314 (29%) battles, 698/h, ETA 7.4 h, 0 failed, skips 46.0/battle (last 100), aa -0.17, m +0.23
12:08:27 progress census: 2539/7314 (35%) battles, 812/h, ETA 5.9 h, 0 failed, skips 46.3/battle (last 100), aa -0.17, m +0.15
12:38:51 progress census: 2889/7314 (39%) battles, 674/h, ETA 6.6 h, 0 failed, skips 48.3/battle (last 100), aa -0.15, m +0.16
13:09:01 progress census: 3253/7314 (44%) battles, 726/h, ETA 5.6 h, 0 failed, skips 39.1/battle (last 100), aa -0.08, m +0.14
13:39:17 progress census: 3644/7314 (50%) battles, 778/h, ETA 4.7 h, 0 failed, skips 37.9/battle (last 100), aa -0.10, m +0.14
14:09:42 progress census: 3986/7314 (54%) battles, 684/h, ETA 4.9 h, 0 failed, skips 38.6/battle (last 100), aa -0.09, m +0.20
14:39:50 progress census: 4294/7314 (59%) battles, 616/h, ETA 4.9 h, 0 failed, skips 42.9/battle (last 100), aa -0.08, m +0.19
```
