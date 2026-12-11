# Queue pc-shield-hold: progress

Updated 2026-12-11 02:10:10 PC time (02:10 UTC), runner pid 153480.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `aajar` done, exit 0 in 1 min
- `pin` done, exit 0 in 31 min
- `mid` done, exit 0 in 31 min
- `tight` running
- `read` skipped
- `pr` skipped

### pin

**1800 of 1800 battles** (100%), 0 failed. Running 31 min, 3462 battles/h, about 0 min left (ends ~01:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.7 overall, first 100 23.0, last 100 15.4; engine disables 100.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 900 | 0 | 94.39 | - | - | - | 18.7 |
| aa | 900 | 0 | 94.33 | -0.07 (150 robots) | ±0.25 | -0.45 .. +0.32 | 18.6 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.
A/A: aa - c -0.07 pts over 150 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1800 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### mid

**1800 of 1800 battles** (100%), 0 failed. Running 31 min, 3544 battles/h, about 0 min left (ends ~01:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.7 overall, first 100 21.6, last 100 21.6; engine disables 26.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 900 | 0 | 94.36 | - | - | - | 20.7 |
| aa | 900 | 0 | 94.49 | +0.13 (150 robots) | ±0.32 | -0.36 .. +0.62 | 20.8 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.
A/A: aa - c +0.13 pts over 150 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1800 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tight

**772 of 1800 battles** (43%), 0 failed. Running 13 min, 3622 battles/h, about 17 min left (ends ~02:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 34.9 overall, first 100 34.5, last 100 33.9; engine disables 20.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 385 | 0 | 93.51 | - | - | - | 35.4 |
| aa | 387 | 0 | 93.92 | +0.39 (145 robots) | ±0.67 | -0.63 .. +1.42 | 34.4 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.
A/A: aa - c +0.39 pts over 145 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 772 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1028 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:54:15 skip livematch (already exit=0)
00:54:15 start aajar
00:54:18 progress pushed to origin claude/pc-shield-hold-progress (every 15 min)
00:55:11 aajar exit=0 in 55 s
00:55:11 start pin
00:55:11 watching pin: 3 stop rule(s)
00:55:16 progress pin: 0/1800 (0%) battles, 0 failed
01:25:41 progress pin: 1765/1800 (98%) battles, 3508/h, ETA 1 min, 0 failed, skips 17.0/battle (last 100), aa -0.10
01:26:40 pin exit=0 in 1889 s
01:26:40 start mid
01:26:40 watching mid: 3 stop rule(s)
01:56:01 progress mid: 1742/1800 (97%) battles, 3563/h, ETA 1 min, 0 failed, skips 22.4/battle (last 100), aa +0.10
01:57:22 mid exit=0 in 1842 s
01:57:22 start tight
01:57:22 watching tight: 3 stop rule(s)
```
