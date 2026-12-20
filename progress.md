# Queue pc-lines-g: progress

Updated 2026-12-20 20:26:32 PC time (20:26 UTC), runner pid 105476.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1028 battles/h, about 0 min left (ends ~20:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.9 overall, first 100 3.2, last 100 2.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.54 | - | - | - | 5.3 |
| bb | 124 | 0 | 84.31 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.43 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 842 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 829 h before this step started: check it is not stale

### scan

**288 of 288 battles** (100%), 0 failed. Running 3 min, 5526 battles/h, about 0 min left (ends ~20:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.2 overall, first 100 10.8, last 100 13.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 98.25 | - | - | - | 8.5 |
| aa | 96 | 0 | 98.36 | +0.11 (4 robots) | ±0.25 | -0.27 .. +0.50 | 8.4 |
| ln | 96 | 0 | 98.97 | +0.66 (4 robots) | ±0.37 | +0.10 .. +1.23 | 19.8 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c +0.11 pts over 4 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.8 a battle over the last 24 (first 24: 5.1) |
| `skips 60 over 24 arms ln` | halt | ok | 20.9 a battle over the last 24 (first 24: 16.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:06:40 start prep
20:06:43 progress pushed to origin claude/pc-lines-g-progress (every 15 min)
20:08:46 prep exit=0 in 125 s
20:08:46 start livematch
20:08:46 watching livematch: 3 stop rule(s)
20:09:41 progress livematch: 31/248 (12%) battles, 2016/h, ETA 6 min, 0 failed, skips 2.7/battle (last 100), bb +0.25
20:23:14 livematch exit=0 in 868 s
20:23:14 start scan
20:23:14 watching scan: 5 stop rule(s)
20:26:22 scan exit=0 in 187 s
20:26:22 start read
20:26:24 read exit=0 in 2 s
20:26:24 start pr
20:26:32 pr exit=0 in 7 s
20:26:32 ALLDONE
```
