# Queue pc-ref3: progress

Updated 2026-12-19 00:57:52 PC time (00:57 UTC), runner pid 180268.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 9 min
- `lock` done, exit 0 in 35 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 872 battles/h, about 0 min left (ends ~00:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.0, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.14 | - | - | - | 10.9 |
| bb | 62 | 0 | 84.02 | +0.35 (31 robots) | ±0.08 | +0.24 .. +0.47 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 799 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 786 h before this step started: check it is not stale

### lock

**2640 of 2640 battles** (100%), 0 failed. Running 35 min, 4498 battles/h, about 0 min left (ends ~00:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.3 overall, first 100 22.9, last 100 19.6; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 528 | 0 | 90.75 | - | - | - | 14.8 |
| aa | 528 | 0 | 90.70 | -0.00 (22 robots) | ±0.00 | -0.01 .. +0.00 | 15.0 |
| rf | 528 | 0 | 92.57 | +0.03 (22 robots) | ±0.02 | +0.01 .. +0.06 | 23.5 |
| sm | 528 | 0 | 93.50 | +0.05 (22 robots) | ±0.02 | +0.02 .. +0.08 | 26.5 |
| so | 528 | 0 | 93.52 | +0.05 (22 robots) | ±0.02 | +0.02 .. +0.09 | 26.5 |

APS = mean difference over the robots read x 22 panel robots / 1217 pairings.
A/A: aa - c -0.05 pts over 22 robots; 1% band ±0.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2640 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24` | halt | ok | 16.2 a battle over the last 24 (first 24: 25.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:10:35 progress pushed to origin claude/pc-ref3-progress (every 15 min)
00:13:42 prep exit=0 in 190 s
00:13:42 start livematch
00:13:42 watching livematch: 3 stop rule(s)
00:14:34 progress livematch: 22/124 (18%) battles, 1542/h, ETA 4 min, 0 failed, skips 5.5/battle (last 100), bb +0.33
00:22:14 livematch exit=0 in 511 s
00:22:14 start lock
00:22:14 watching lock: 4 stop rule(s)
00:44:45 progress lock: 1722/2640 (65%) battles, 4590/h, ETA 12 min, 0 failed, skips 21.8/battle (last 100), aa -0.00, rf +0.04, sm +0.05, so +0.05
00:57:42 lock exit=0 in 2127 s
00:57:42 start gate
00:57:44 gate exit=0 in 2 s
00:57:44 start pr
00:57:52 pr exit=0 in 8 s
00:57:52 ALLDONE
```
