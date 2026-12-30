# Queue pc-aps-check8: progress

Updated 2026-12-30 09:37:48 PC time (09:37 UTC), runner pid 51468.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 875 battles/h, about 0 min left (ends ~01:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.9, last 100 8.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.64 | - | - | - | 15.4 |
| bb | 62 | 0 | 83.18 | +0.32 (31 robots) | ±0.06 | +0.23 .. +0.41 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1064 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1051 h before this step started: check it is not stale

### census

**6669 of 7272 battles** (92%), 0 failed. Running 8.1 h, 728 battles/h, about 50 min left (ends ~10:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 49.0 overall, first 100 58.2, last 100 58.5; engine disables 3628.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2225 | 0 | 95.76 | - | - | - | 49.4 |
| aa | 2221 | 0 | 95.72 | -0.05 (1202 robots) | ±0.12 | -0.24 .. +0.14 | 49.0 |
| m | 2223 | 0 | 94.86 | -0.87 (1202 robots) | ±0.19 | -1.17 .. -0.58 | 48.7 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.05 pts over 1202 robots; 1% band ±0.25 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6669 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 45.3 a battle over the last 200 (first 200: 58.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | ok | aa - c -0.05 pts over 1202 robots, stop band ±0.29 |

Stopping now would leave 603 battles unrun (about 50 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:22:24 progress census: 839/7272 (12%) battles, 916/h, ETA 7.0 h, 0 failed, skips 52.3/battle (last 100), aa -0.21, m -0.82
02:52:40 progress census: 1303/7272 (18%) battles, 920/h, ETA 6.5 h, 0 failed, skips 50.9/battle (last 100), aa -0.19, m -0.74
03:22:57 progress census: 1698/7272 (23%) battles, 780/h, ETA 7.1 h, 0 failed, skips 49.4/battle (last 100), aa -0.11, m -0.75
03:53:19 progress census: 2117/7272 (29%) battles, 832/h, ETA 6.2 h, 0 failed, skips 52.5/battle (last 100), aa -0.11, m -0.81
04:23:33 progress census: 2504/7272 (34%) battles, 768/h, ETA 6.2 h, 0 failed, skips 43.5/battle (last 100), aa -0.15, m -0.81
04:53:50 progress census: 2936/7272 (40%) battles, 862/h, ETA 5.0 h, 0 failed, skips 50.7/battle (last 100), aa -0.05, m -0.86
05:24:11 progress census: 3349/7272 (46%) battles, 812/h, ETA 4.8 h, 0 failed, skips 47.4/battle (last 100), aa -0.03, m -0.88
05:54:30 progress census: 3731/7272 (51%) battles, 762/h, ETA 4.6 h, 0 failed, skips 53.4/battle (last 100), aa -0.06, m -0.86
06:24:51 progress census: 4173/7272 (57%) battles, 882/h, ETA 3.5 h, 0 failed, skips 45.8/battle (last 100), aa -0.12, m -0.81
06:55:05 progress census: 4577/7272 (63%) battles, 796/h, ETA 3.4 h, 0 failed, skips 42.0/battle (last 100), aa -0.14, m -0.90
07:25:26 progress census: 5000/7272 (69%) battles, 822/h, ETA 2.8 h, 0 failed, skips 38.0/battle (last 100), aa -0.13, m -0.95
07:55:46 progress census: 5399/7272 (74%) battles, 794/h, ETA 2.4 h, 0 failed, skips 46.7/battle (last 100), aa -0.12, m -0.91
08:26:06 progress census: 5807/7272 (80%) battles, 794/h, ETA 1.8 h, 0 failed, skips 40.6/battle (last 100), aa -0.11, m -0.90
08:56:24 progress census: 6173/7272 (85%) battles, 732/h, ETA 1.5 h, 0 failed, skips 49.0/battle (last 100), aa -0.09, m -0.88
09:26:42 progress census: 6528/7272 (90%) battles, 706/h, ETA 1.1 h, 0 failed, skips 40.0/battle (last 100), aa -0.07, m -0.88
```
