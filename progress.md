# Queue pc-heavy-first: progress

Updated 2026-12-19 23:59:47 PC time (23:59 UTC), runner pid 104892.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `pilot` done, exit 0 in 2 min
- `screen` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 980 battles/h, about 0 min left (ends ~21:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.5, last 100 5.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.43 | - | - | - | 10.4 |
| bb | 62 | 0 | 83.97 | +0.32 (31 robots) | ±0.07 | +0.22 .. +0.42 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 820 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 807 h before this step started: check it is not stale

### pilot

**48 of 48 battles** (100%), 0 failed. Running 2 min, 1860 battles/h, about 0 min left (ends ~21:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.8 overall, first 48 13.8, last 48 13.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 96.62 | - | - | - | 14.9 |
| aa | 16 | 0 | 95.77 | -0.85 (8 robots) | ±2.12 | -4.09 .. +2.39 | 12.9 |
| hf | 16 | 0 | 96.76 | +0.56 (8 robots) | ±0.93 | -0.87 .. +1.99 | 13.5 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -0.85 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### screen

**5268 of 5778 battles** (91%), 0 failed. Running 2.1 h, 2554 battles/h, about 12 min left (ends ~00:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.2 overall, first 100 34.1, last 100 33.0; engine disables 1283.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1758 | 0 | 97.10 | - | - | - | 33.3 |
| aa | 1756 | 0 | 97.03 | -0.07 (321 robots) | ±0.19 | -0.37 .. +0.22 | 31.4 |
| hf | 1754 | 0 | 97.02 | -0.04 (321 robots) | ±0.16 | -0.29 .. +0.20 | 31.8 |

APS = mean difference over the robots read x 321 panel robots / 321 pairings.
A/A: aa - c -0.07 pts over 321 robots; 1% band ±0.28 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 5268 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 34.2 a battle over the last 100 (first 100: 34.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 510 battles unrun (about 12 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:43:34 progress pushed to origin claude/pc-heavy-first-progress (every 15 min)
21:45:30 prep exit=0 in 118 s
21:45:30 start livematch
21:45:30 watching livematch: 3 stop rule(s)
21:45:32 progress livematch: 0/124 (0%) battles, 0 failed
21:53:05 livematch exit=0 in 455 s
21:53:05 start pilot
21:53:05 watching pilot: 3 stop rule(s)
21:54:38 pilot exit=0 in 93 s
21:54:38 start screen
21:54:38 watching screen: 4 stop rule(s)
22:15:53 progress screen: 884/5778 (15%) battles, 2498/h, ETA 2.0 h, 0 failed, skips 34.5/battle (last 100), aa -0.07, hf +0.23
22:46:17 progress screen: 2183/5778 (38%) battles, 2562/h, ETA 1.4 h, 0 failed, skips 31.7/battle (last 100), aa -0.01, hf -0.08
23:16:37 progress screen: 3453/5778 (60%) battles, 2516/h, ETA 55 min, 0 failed, skips 29.7/battle (last 100), aa -0.08, hf -0.13
23:46:45 progress screen: 4720/5778 (82%) battles, 2522/h, ETA 25 min, 0 failed, skips 33.2/battle (last 100), aa -0.08, hf -0.03
```
