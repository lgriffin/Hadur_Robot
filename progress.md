# Queue pc-config2: progress

Updated 2026-12-04 01:29:02 PC time (01:29 UTC), runner pid 57160.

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

**13601 of 24000 battles** (57%), 0 failed. Running 5.0 h, 2622 battles/h, about 4.0 h left (ends ~05:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.2 overall, first 100 2.6, last 100 14.6; engine disables 17.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2723 | 0 | 87.02 | - | - | - | 10.2 |
| aa | 2719 | 0 | 87.05 | +0.00 (100 robots) | ±0.01 | -0.01 .. +0.02 | 10.1 |
| kgk4 | 2719 | 0 | 87.13 | +0.01 (100 robots) | ±0.01 | -0.01 .. +0.03 | 10.2 |
| kgk2 | 2719 | 0 | 86.90 | -0.01 (100 robots) | ±0.02 | -0.04 .. +0.01 | 10.2 |
| kgdm | 2721 | 0 | 87.00 | -0.00 (100 robots) | ±0.01 | -0.02 .. +0.02 | 10.2 |

APS = mean difference over the robots read x 100 panel robots / 1217 pairings.
A/A: aa - c +0.03 pts over 100 robots; 1% band ±0.22 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 13601 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.9 a battle over the last 24 (first 24: 3.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 10399 battles unrun (about 4.0 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:46:35 progress derived: 1373/3360 (41%) battles, 3595/h, ETA 33 min, 0 failed, skips 11.5/battle (last 100), aa +0.00, kdd +0.00, kdp -0.00, kdb -0.01
20:17:00 progress derived: 2858/3360 (85%) battles, 2914/h, ETA 10 min, 0 failed, skips 5.8/battle (last 100), aa +0.00, kdd +0.00, kdp -0.01, kdb -0.01
20:29:31 derived exit=0 in 3951 s
20:29:31 start gun
20:29:31 watching gun: 4 stop rule(s)
20:47:20 progress gun: 791/24000 (3%) battles, 2665/h, ETA 8.7 h, 0 failed, skips 3.3/battle (last 100), aa -0.06, kgk4 -0.01, kgk2 -0.05, kgdm -0.03
21:17:46 progress gun: 2095/24000 (9%) battles, 2568/h, ETA 8.5 h, 0 failed, skips 3.7/battle (last 100), aa +0.00, kgk4 +0.04, kgk2 -0.00, kgdm -0.02
21:48:11 progress gun: 3316/24000 (14%) battles, 2410/h, ETA 8.6 h, 0 failed, skips 3.4/battle (last 100), aa -0.01, kgk4 +0.02, kgk2 -0.01, kgdm -0.01
22:18:27 progress gun: 4631/24000 (19%) battles, 2612/h, ETA 7.4 h, 0 failed, skips 11.3/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
22:48:33 progress gun: 6061/24000 (25%) battles, 2850/h, ETA 6.3 h, 0 failed, skips 13.5/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
23:18:42 progress gun: 7473/24000 (31%) battles, 2810/h, ETA 5.9 h, 0 failed, skips 12.2/battle (last 100), aa -0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.01
23:48:54 progress gun: 8878/24000 (37%) battles, 2792/h, ETA 5.4 h, 0 failed, skips 12.7/battle (last 100), aa -0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
00:19:10 progress gun: 10372/24000 (43%) battles, 2956/h, ETA 4.6 h, 0 failed, skips 13.1/battle (last 100), aa -0.00, kgk4 +0.00, kgk2 -0.01, kgdm -0.00
00:49:30 progress gun: 11813/24000 (49%) battles, 2844/h, ETA 4.3 h, 0 failed, skips 13.3/battle (last 100), aa -0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
01:19:54 progress gun: 13164/24000 (55%) battles, 2664/h, ETA 4.1 h, 0 failed, skips 13.8/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
```
