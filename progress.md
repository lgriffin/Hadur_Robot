# Queue pc-fire-late: progress

Updated 2026-12-18 23:41:45 PC time (23:41 UTC), runner pid 197968.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 7 min
- `pilot` done, exit 0 in 2 min
- `screen` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 7 min, 994 battles/h, about 0 min left (ends ~21:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 5.8, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.34 | - | - | - | 10.6 |
| bb | 62 | 0 | 83.39 | +0.33 (31 robots) | ±0.07 | +0.23 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 796 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 783 h before this step started: check it is not stale

### pilot

**48 of 48 battles** (100%), 0 failed. Running 2 min, 1890 battles/h, about 0 min left (ends ~21:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 14.3 overall, first 48 14.3, last 48 14.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 96.88 | - | - | - | 15.0 |
| aa | 16 | 0 | 96.73 | -0.15 (8 robots) | ±0.20 | -0.45 .. +0.16 | 13.5 |
| fl | 16 | 0 | 96.37 | -0.43 (8 robots) | ±1.11 | -2.13 .. +1.26 | 14.5 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -0.15 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### screen

**5359 of 5760 battles** (93%), 0 failed. Running 2.1 h, 2568 battles/h, about 9 min left (ends ~23:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 29.7 overall, first 100 32.5, last 100 29.1; engine disables 1165.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1786 | 0 | 97.00 | - | - | - | 28.4 |
| aa | 1785 | 0 | 97.02 | +0.02 (320 robots) | ±0.17 | -0.24 .. +0.27 | 30.3 |
| fl | 1788 | 0 | 96.74 | -0.27 (320 robots) | ±0.23 | -0.62 .. +0.08 | 30.5 |

APS = mean difference over the robots read x 320 panel robots / 320 pairings.
A/A: aa - c +0.02 pts over 320 robots; 1% band ±0.28 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 5359 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 22.6 a battle over the last 100 (first 100: 27.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 401 battles unrun (about 9 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:25:35 progress pushed to origin claude/pc-fire-late-progress (every 15 min)
21:27:35 prep exit=0 in 122 s
21:27:35 start livematch
21:27:35 watching livematch: 3 stop rule(s)
21:28:34 progress livematch: 22/124 (18%) battles, 1356/h, ETA 5 min, 0 failed, skips 6.5/battle (last 100), bb +0.24
21:35:04 livematch exit=0 in 449 s
21:35:04 start pilot
21:35:04 watching pilot: 3 stop rule(s)
21:36:36 pilot exit=0 in 91 s
21:36:36 start screen
21:36:36 watching screen: 4 stop rule(s)
21:58:55 progress screen: 963/5760 (17%) battles, 2590/h, ETA 1.9 h, 0 failed, skips 29.9/battle (last 100), aa -0.17, fl -0.24
22:29:19 progress screen: 2288/5760 (40%) battles, 2614/h, ETA 1.3 h, 0 failed, skips 30.8/battle (last 100), aa -0.13, fl -0.12
22:59:34 progress screen: 3590/5760 (62%) battles, 2580/h, ETA 50 min, 0 failed, skips 27.5/battle (last 100), aa -0.06, fl -0.20
23:29:43 progress screen: 4850/5760 (84%) battles, 2504/h, ETA 22 min, 0 failed, skips 28.5/battle (last 100), aa -0.02, fl -0.25
```
