# Queue pc-config2: progress

Updated 2026-12-04 05:00:48 PC time (05:00 UTC), runner pid 57160.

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

**23455 of 24000 battles** (98%), 0 failed. Running 8.5 h, 2764 battles/h, about 12 min left (ends ~05:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.8 overall, first 100 2.6, last 100 12.4; engine disables 35.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 4693 | 0 | 86.95 | - | - | - | 11.7 |
| aa | 4690 | 0 | 87.01 | +0.00 (100 robots) | ±0.01 | -0.01 .. +0.02 | 11.7 |
| kgk4 | 4693 | 0 | 87.08 | +0.01 (100 robots) | ±0.01 | -0.01 .. +0.02 | 11.8 |
| kgk2 | 4688 | 0 | 86.90 | -0.01 (100 robots) | ±0.02 | -0.03 .. +0.02 | 11.8 |
| kgdm | 4691 | 0 | 86.99 | +0.00 (100 robots) | ±0.01 | -0.01 .. +0.01 | 11.8 |

APS = mean difference over the robots read x 100 panel robots / 1217 pairings.
A/A: aa - c +0.06 pts over 100 robots; 1% band ±0.17 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 23455 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.7 a battle over the last 24 (first 24: 3.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 545 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:48:11 progress gun: 3316/24000 (14%) battles, 2410/h, ETA 8.6 h, 0 failed, skips 3.4/battle (last 100), aa -0.01, kgk4 +0.02, kgk2 -0.01, kgdm -0.01
22:18:27 progress gun: 4631/24000 (19%) battles, 2612/h, ETA 7.4 h, 0 failed, skips 11.3/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
22:48:33 progress gun: 6061/24000 (25%) battles, 2850/h, ETA 6.3 h, 0 failed, skips 13.5/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
23:18:42 progress gun: 7473/24000 (31%) battles, 2810/h, ETA 5.9 h, 0 failed, skips 12.2/battle (last 100), aa -0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.01
23:48:54 progress gun: 8878/24000 (37%) battles, 2792/h, ETA 5.4 h, 0 failed, skips 12.7/battle (last 100), aa -0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
00:19:10 progress gun: 10372/24000 (43%) battles, 2956/h, ETA 4.6 h, 0 failed, skips 13.1/battle (last 100), aa -0.00, kgk4 +0.00, kgk2 -0.01, kgdm -0.00
00:49:30 progress gun: 11813/24000 (49%) battles, 2844/h, ETA 4.3 h, 0 failed, skips 13.3/battle (last 100), aa -0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
01:19:54 progress gun: 13164/24000 (55%) battles, 2664/h, ETA 4.1 h, 0 failed, skips 13.8/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
01:50:15 progress gun: 14545/24000 (61%) battles, 2724/h, ETA 3.5 h, 0 failed, skips 13.0/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
02:20:32 progress gun: 15854/24000 (66%) battles, 2596/h, ETA 3.1 h, 0 failed, skips 14.4/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
02:50:40 progress gun: 17298/24000 (72%) battles, 2876/h, ETA 2.3 h, 0 failed, skips 12.8/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
03:20:49 progress gun: 18724/24000 (78%) battles, 2840/h, ETA 1.9 h, 0 failed, skips 15.9/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
03:51:03 progress gun: 20168/24000 (84%) battles, 2862/h, ETA 1.3 h, 0 failed, skips 14.4/battle (last 100), aa +0.01, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
04:21:20 progress gun: 21619/24000 (90%) battles, 2878/h, ETA 50 min, 0 failed, skips 14.3/battle (last 100), aa +0.01, kgk4 +0.01, kgk2 -0.01, kgdm -0.00
04:51:41 progress gun: 22993/24000 (96%) battles, 2706/h, ETA 22 min, 0 failed, skips 14.6/battle (last 100), aa +0.00, kgk4 +0.01, kgk2 -0.01, kgdm +0.00
```
