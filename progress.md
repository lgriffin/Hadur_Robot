# Queue pc-config2: progress

Updated 2026-12-03 22:12:23 PC time (22:12 UTC), runner pid 57160.

- `prep` done, exit 0 in 6 min
- `livematch` done, exit 0 in 8 min
- `derived` done, exit 0 in 1.1 h
- `gun` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 954 battles/h, about 0 min left (ends ~19:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 5.0, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.77 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.77 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 434 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 421 h before this step started: check it is not stale

### derived

**3360 of 3360 battles** (100%), 0 failed. Running 1.1 h, 2544 battles/h, about 0 min left (ends ~20:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.2 overall, first 100 12.6, last 100 5.3; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 86.88 | - | - | - | 8.1 |
| aa | 672 | 0 | 87.07 | +0.00 (14 robots) | ±0.00 | -0.00 .. +0.01 | 8.1 |
| kdd | 672 | 0 | 87.18 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 8.2 |
| kdp | 672 | 0 | 86.16 | -0.01 (14 robots) | ±0.01 | -0.02 .. +0.00 | 8.1 |
| kdb | 672 | 0 | 86.16 | -0.01 (14 robots) | ±0.02 | -0.03 .. +0.01 | 8.2 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.19 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3360 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 5.0 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### gun

**4407 of 24000 battles** (18%), 0 failed. Running 1.7 h, 2602 battles/h, about 7.5 h left (ends ~05:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 4.5 overall, first 100 2.6, last 100 11.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 882 | 0 | 87.10 | - | - | - | 4.5 |
| aa | 883 | 0 | 87.12 | +0.00 (100 robots) | ±0.02 | -0.03 .. +0.03 | 4.5 |
| kgk4 | 885 | 0 | 87.29 | +0.01 (100 robots) | ±0.02 | -0.02 .. +0.05 | 4.6 |
| kgk2 | 879 | 0 | 87.04 | -0.01 (100 robots) | ±0.02 | -0.04 .. +0.03 | 4.5 |
| kgdm | 878 | 0 | 87.08 | -0.00 (100 robots) | ±0.02 | -0.03 .. +0.03 | 4.5 |

APS = mean difference over the robots read x 100 panel robots / 1217 pairings.
A/A: aa - c +0.03 pts over 100 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4407 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.2 a battle over the last 24 (first 24: 3.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 19593 battles unrun (about 7.5 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:15:52 prep exit=0 in 342 s
19:15:52 start livematch
19:15:52 watching livematch: 3 stop rule(s)
19:16:12 progress livematch: 4/124 (3%) battles, 713/h, ETA 10 min, 0 failed, skips 3.0/battle (last 100), bb -0.10
19:23:40 livematch exit=0 in 467 s
19:23:40 start derived
19:23:40 watching derived: 4 stop rule(s)
19:46:35 progress derived: 1373/3360 (41%) battles, 3595/h, ETA 33 min, 0 failed, skips 11.5/battle (last 100), aa +0.00, kdd +0.00, kdp -0.00, kdb -0.01
20:17:00 progress derived: 2858/3360 (85%) battles, 2914/h, ETA 10 min, 0 failed, skips 5.8/battle (last 100), aa +0.00, kdd +0.00, kdp -0.01, kdb -0.01
20:29:31 derived exit=0 in 3951 s
20:29:31 start gun
20:29:31 watching gun: 4 stop rule(s)
20:47:20 progress gun: 791/24000 (3%) battles, 2665/h, ETA 8.7 h, 0 failed, skips 3.3/battle (last 100), aa -0.06, kgk4 -0.01, kgk2 -0.05, kgdm -0.03
21:17:46 progress gun: 2095/24000 (9%) battles, 2568/h, ETA 8.5 h, 0 failed, skips 3.7/battle (last 100), aa +0.00, kgk4 +0.04, kgk2 -0.00, kgdm -0.02
21:48:11 progress gun: 3316/24000 (14%) battles, 2410/h, ETA 8.6 h, 0 failed, skips 3.4/battle (last 100), aa -0.01, kgk4 +0.02, kgk2 -0.01, kgdm -0.01
```
