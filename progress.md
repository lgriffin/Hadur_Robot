# Queue pc-four-read: progress

Updated 2026-12-10 16:50:37 PC time (16:50 UTC), runner pid 130248.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 9 min
- `read` done, exit 0 in 38 min
- `incbb` done, exit 0 in 5 min
- `dginc` done, exit 0 in 3 min
- `ledger` running
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 808 battles/h, about 0 min left (ends ~16:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.1 overall, first 100 2.4, last 100 2.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.13 | - | - | - | 3.8 |
| bb | 62 | 0 | 84.14 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 598 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 585 h before this step started: check it is not stale

### read

**336 of 336 battles** (100%), 0 failed. Running 38 min, 510 battles/h, about 0 min left (ends ~16:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 2.2, last 100 8.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 168 | 0 | 47.02 | - | - | - | 6.6 |
| aa | 168 | 0 | 46.89 | -0.13 (7 robots) | ±1.85 | -2.96 .. +2.70 | 6.6 |

APS = mean difference over the robots read x 7 panel robots / 7 pairings.
A/A: aa - c -0.13 pts over 7 robots; 1% band ±0.90 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 336 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 8.5 a battle over the last 100 (first 100: 5.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### incbb

**24 of 24 battles** (100%), 0 failed. Running 5 min, 308 battles/h, about 0 min left (ends ~16:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 24 5.5, last 24 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| inc | 12 | 0 | 71.91 | +32.33 (1 robots) | - | - | 0.4 |
| c | 12 | 0 | 39.57 | - | - | - | 10.7 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 24 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

> warning: arm inc's jar opponents/frst.Incognito_1.1.jar was built 122 h before this step started: check it is not stale

### dginc

**24 of 24 battles** (100%), 0 failed. Running 3 min, 464 battles/h, about 0 min left (ends ~16:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 3.8 overall, first 24 3.8, last 24 3.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| dg | 12 | 0 | 54.34 | +21.81 (1 robots) | - | - | 0.2 |
| c | 12 | 0 | 32.53 | - | - | - | 7.4 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 24 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: jobs are in set order (no --shuffle-jobs): running means read the set's first robots

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 405 h before this step started: check it is not stale

### Queue log (last lines)

```
15:51:20 start livematch
15:51:20 watching livematch: 3 stop rule(s)
15:52:07 progress livematch: 19/124 (15%) battles, 1447/h, ETA 4 min, 0 failed, skips 0.9/battle (last 100), bb +0.35
16:00:32 livematch exit=0 in 552 s
16:00:32 start read
16:00:32 watching read: 4 stop rule(s)
16:22:23 progress read: 197/336 (59%) battles, 541/h, ETA 15 min, 0 failed, skips 8.0/battle (last 100), aa -0.36
16:38:28 read exit=0 in 2275 s
16:38:28 start incbb
16:38:28 watching incbb: 3 stop rule(s)
16:43:08 incbb exit=0 in 280 s
16:43:08 start dginc
16:43:08 watching dginc: 3 stop rule(s)
16:46:14 dginc exit=0 in 186 s
16:46:14 start ledger
```
