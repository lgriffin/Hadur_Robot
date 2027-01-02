# Queue pc-wall-rule: progress

Updated 2027-01-02 00:06:52 PC time (00:06 UTC), runner pid 48288.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2.0 h
- `ordinary` running
- `pick` pending
- `doubt` pending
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

**0 of 720 battles** (0%), 0 failed. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 0 | 0 | - | - | - | - | - |
| aa | 0 | 0 | - | - | - | - | - |
| wr | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 30 panel robots / 30 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms wr` | halt | waiting | 0 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 720 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:50:31 progress pushed to origin claude/pc-wall-rule-progress (every 15 min)
21:52:35 prep exit=0 in 125 s
21:52:35 start livematch
21:52:35 watching livematch: 3 stop rule(s)
21:53:30 progress livematch: 26/248 (10%) battles, 1691/h, ETA 8 min, 0 failed, skips 8.2/battle (last 100), bb +0.20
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
```
