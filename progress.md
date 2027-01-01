# Queue pc-aps-check9: progress

Updated 2027-01-01 02:11:17 PC time (02:11 UTC), runner pid 22296.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` done, exit 0 in 7.9 h
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min
- `own` done, exit 0 in 31 min
- `ownread` done, exit 0 in 0 min
- `prown` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~17:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.9, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.44 | - | - | - | 12.9 |
| bb | 62 | 0 | 82.97 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1104 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1091 h before this step started: check it is not stale

### census

**7314 of 7314 battles** (100%), 0 failed. Running 7.9 h, 780 battles/h, about 0 min left (ends ~01:40 PC time). Last battle 1 min ago.
Skipped turns a battle: 42.6 overall, first 100 37.3, last 100 44.0; engine disables 3369.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2438 | 0 | 95.59 | - | - | - | 43.8 |
| aa | 2438 | 0 | 95.61 | +0.02 (1219 robots) | ±0.10 | -0.14 .. +0.18 | 42.3 |
| m | 2438 | 0 | 95.25 | -0.34 (1219 robots) | ±0.15 | -0.57 .. -0.12 | 41.6 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.02 pts over 1219 robots; 1% band ±0.24 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 7314 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 43.8 a battle over the last 400 (first 400: 41.0) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 43.8 a battle over the last 400 (first 400: 41.0), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 1 min ago |
| `aa after 20%` | halt | ok | aa - c +0.02 pts over 1219 robots, stop band ±0.27 |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### own

**1128 of 1128 battles** (100%), 0 failed. Running 31 min, 2210 battles/h, about 0 min left (ends ~02:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.1 overall, first 100 18.9, last 100 17.2; engine disables 41.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| m | 564 | 0 | 91.09 | - | - | - | 19.8 |
| o | 564 | 0 | 90.11 | - | - | - | 20.3 |

APS = mean difference over the robots read x 282 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1128 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms m o` | halt | ok | 19.9 a battle over the last 400 (first 400: 21.2) |
| `skips 80 over 400 rise 2 arms m o` | halt | ok | 19.9 a battle over the last 400 (first 400: 21.2), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:10:58 progress census: 6937/7314 (95%) battles, 754/h, ETA 30 min, 0 failed, skips 38.0/battle (last 100), aa +0.04, m -0.31
01:40:16 census exit=0 in 28592 s
01:40:16 start read
01:40:17 read exit=0 in 0 s
01:40:17 start pr
01:40:24 pr exit=0 in 6 s
01:40:24 start own
01:40:24 watching own: 5 stop rule(s)
01:41:17 progress own: 27/1128 (2%) battles, 1823/h, ETA 36 min, 0 failed, skips 19.9/battle (last 100)
02:11:12 own exit=0 in 1848 s
02:11:12 start ownread
02:11:13 ownread exit=0 in 0 s
02:11:13 start prown
02:11:17 prown exit=0 in 4 s
02:11:17 ALLDONE
```
