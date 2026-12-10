# Queue pc-stopgo-audit: progress

Updated 2026-12-10 13:44:15 PC time (13:44 UTC), runner pid 158512.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 10 min
- `audit` done, exit 0 in 1.2 h
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 10 min, 774 battles/h, about 0 min left (ends ~12:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.7 overall, first 100 2.9, last 100 2.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.61 | - | - | - | 4.8 |
| bb | 62 | 0 | 83.52 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.44 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 595 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 582 h before this step started: check it is not stale

### audit

**4320 of 4320 battles** (100%), 0 failed. Running 1.2 h, 3354 battles/h, about 0 min left (ends ~13:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.5 overall, first 100 3.4, last 100 32.1; engine disables 485.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1440 | 0 | 94.61 | - | - | - | 15.8 |
| aa | 1440 | 0 | 94.70 | +0.01 (90 robots) | ±0.02 | -0.02 .. +0.04 | 15.3 |
| off | 1440 | 0 | 86.48 | -0.60 (90 robots) | ±0.12 | -0.79 .. -0.42 | 15.5 |

APS = mean difference over the robots read x 90 panel robots / 1217 pairings.
A/A: aa - c +0.10 pts over 90 robots; 1% band ±0.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4320 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 35.6 a battle over the last 24 (first 24: 1.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:21:51 prep exit=0 in 128 s
12:21:51 start livematch
12:21:51 watching livematch: 3 stop rule(s)
12:22:44 progress livematch: 21/124 (17%) battles, 1444/h, ETA 4 min, 0 failed, skips 2.5/battle (last 100), bb +0.37
12:31:28 livematch exit=0 in 576 s
12:31:28 start audit
12:31:28 watching audit: 4 stop rule(s)
12:53:04 progress audit: 1417/4320 (33%) battles, 3941/h, ETA 44 min, 0 failed, skips 5.5/battle (last 100), aa +0.02, off -0.60
13:23:14 progress audit: 3152/4320 (73%) battles, 3450/h, ETA 20 min, 0 failed, skips 27.7/battle (last 100), aa +0.01, off -0.60
13:44:05 audit exit=0 in 4357 s
13:44:05 start gate
13:44:07 gate exit=0 in 1 s
13:44:07 start pr
13:44:15 pr exit=0 in 8 s
13:44:15 ALLDONE
```
