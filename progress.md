# Queue pc-wall-rule: progress

Updated 2027-01-02 00:22:03 PC time (00:22 UTC), runner pid 48288.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2.0 h
- `ordinary` done, exit 0 in 8 min
- `pick` done, exit 0 in 0 min
- `doubt` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1081 battles/h, about 0 min left (ends ~22:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.8 overall, first 100 10.8, last 100 8.7; engine disables 8.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.59 | - | - | - | 17.1 |
| bb | 124 | 0 | 83.38 | +0.33 (31 robots) | ±0.06 | +0.23 .. +0.42 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1132 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1119 h before this step started: check it is not stale

### scan

**3456 of 3456 battles** (100%), 0 failed. Running 2.0 h, 1370 battles/h, about 0 min left (ends ~00:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.1 overall, first 100 24.8, last 100 19.2; engine disables 144.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1152 | 0 | 83.26 | - | - | - | 16.9 |
| aa | 1152 | 0 | 83.15 | -0.11 (72 robots) | ±0.21 | -0.42 .. +0.21 | 17.7 |
| wr | 1152 | 0 | 84.12 | +0.92 (72 robots) | ±0.23 | +0.57 .. +1.26 | 16.8 |

APS = mean difference over the robots read x 72 panel robots / 72 pairings.
A/A: aa - c -0.11 pts over 72 robots; 1% band ±0.34 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3456 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms wr` | halt | ok | 17.1 a battle over the last 100 (first 100: 22.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### ordinary

**720 of 720 battles** (100%), 0 failed. Running 8 min, 5119 battles/h, about 0 min left (ends ~00:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.4 overall, first 100 18.3, last 100 16.8; engine disables 6.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 240 | 0 | 97.67 | - | - | - | 18.4 |
| aa | 240 | 0 | 97.83 | +0.16 (30 robots) | ±0.19 | -0.13 .. +0.45 | 18.3 |
| wr | 240 | 0 | 97.77 | +0.02 (30 robots) | ±0.16 | -0.22 .. +0.26 | 18.6 |

APS = mean difference over the robots read x 30 panel robots / 30 pairings.
A/A: aa - c +0.16 pts over 30 robots; 1% band ±0.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 720 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms wr` | halt | ok | 18.1 a battle over the last 100 (first 100: 18.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### doubt

**379 of 1152 battles** (33%), 0 failed. Running 6 min, 3504 battles/h, about 13 min left (ends ~00:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.2 overall, first 100 17.8, last 100 17.2; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 125 | 0 | 92.12 | - | - | - | 17.2 |
| aa | 128 | 0 | 92.25 | +0.12 (16 robots) | ±0.39 | -0.47 .. +0.72 | 17.1 |
| wr | 126 | 0 | 92.43 | +0.24 (16 robots) | ±0.49 | -0.51 .. +0.99 | 17.3 |

APS = mean difference over the robots read x 16 panel robots / 16 pairings.
A/A: aa - c +0.12 pts over 16 robots; 1% band ±1.04 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 379 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms wr` | halt | ok | 16.9 a battle over the last 100 (first 100: 17.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 773 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:06:20 livematch exit=0 in 825 s
22:06:20 start scan
22:06:20 watching scan: 4 stop rule(s)
22:23:47 progress scan: 509/3456 (15%) battles, 1752/h, ETA 1.7 h, 0 failed, skips 19.3/battle (last 100), aa -0.50, wr +1.01
22:54:05 progress scan: 1547/3456 (45%) battles, 2058/h, ETA 56 min, 0 failed, skips 17.1/battle (last 100), aa -0.27, wr +0.75
23:24:25 progress scan: 2416/3456 (70%) battles, 1716/h, ETA 36 min, 0 failed, skips 13.9/battle (last 100), aa -0.12, wr +0.78
23:54:45 progress scan: 3286/3456 (95%) battles, 1720/h, ETA 6 min, 0 failed, skips 17.6/battle (last 100), aa -0.07, wr +0.91
00:06:50 scan exit=0 in 7229 s
00:06:50 start ordinary
00:06:50 watching ordinary: 4 stop rule(s)
00:15:16 ordinary exit=0 in 506 s
00:15:16 start pick
00:15:34 pick exit=0 in 17 s
00:15:34 start doubt
00:15:34 watching doubt: 4 stop rule(s)
```
