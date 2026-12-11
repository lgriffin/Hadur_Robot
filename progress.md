# Queue pc-shield-hold: progress

Updated 2026-12-11 02:28:30 PC time (02:28 UTC), runner pid 153480.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `aajar` done, exit 0 in 1 min
- `pin` done, exit 0 in 31 min
- `mid` done, exit 0 in 31 min
- `tight` done, exit 0 in 31 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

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

**1800 of 1800 battles** (100%), 0 failed. Running 31 min, 3504 battles/h, about 0 min left (ends ~02:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.3 overall, first 100 34.5, last 100 40.7; engine disables 205.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 900 | 0 | 93.52 | - | - | - | 39.4 |
| aa | 900 | 0 | 93.46 | -0.05 (150 robots) | ±0.34 | -0.58 .. +0.47 | 39.2 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.
A/A: aa - c -0.05 pts over 150 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1800 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:25:41 progress pin: 1765/1800 (98%) battles, 3508/h, ETA 1 min, 0 failed, skips 17.0/battle (last 100), aa -0.10
01:26:40 pin exit=0 in 1889 s
01:26:40 start mid
01:26:40 watching mid: 3 stop rule(s)
01:56:01 progress mid: 1742/1800 (97%) battles, 3563/h, ETA 1 min, 0 failed, skips 22.4/battle (last 100), aa +0.10
01:57:22 mid exit=0 in 1842 s
01:57:22 start tight
01:57:22 watching tight: 3 stop rule(s)
02:26:22 progress tight: 1702/1800 (95%) battles, 3523/h, ETA 2 min, 0 failed, skips 36.5/battle (last 100), aa -0.02
02:28:23 tight exit=0 in 1860 s
02:28:23 start read
02:28:24 read exit=0 in 1 s
02:28:24 start pr
02:28:30 pr exit=0 in 6 s
02:28:30 ALLDONE
```
