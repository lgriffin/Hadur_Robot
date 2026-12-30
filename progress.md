# Queue pc-gun-force-short: progress

Updated 2026-12-30 18:53:11 PC time (18:53 UTC), runner pid 51244.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 8 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1079 battles/h, about 0 min left (ends ~18:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.4 overall, first 100 6.6, last 100 7.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.93 | - | - | - | 13.1 |
| bb | 124 | 0 | 83.56 | +0.32 (31 robots) | ±0.07 | +0.22 .. +0.43 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1081 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1068 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 8 min, 1049 battles/h, about 0 min left (ends ~18:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.2 overall, first 100 17.5, last 100 14.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 77.33 | - | - | - | 16.5 |
| aa | 48 | 0 | 77.51 | +0.18 (2 robots) | ±0.27 | -0.23 .. +0.58 | 15.5 |
| g | 48 | 0 | 78.39 | +0.96 (2 robots) | ±0.68 | -0.07 .. +2.00 | 16.7 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.18 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 80 over 24 arms c aa g` | halt | ok | 11.8 a battle over the last 24 (first 24: 21.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:29:01 start prep
18:29:04 progress pushed to origin claude/pc-gun-force-short-progress (every 15 min)
18:31:02 prep exit=0 in 120 s
18:31:02 start livematch
18:31:02 watching livematch: 3 stop rule(s)
18:32:02 progress livematch: 30/248 (12%) battles, 1788/h, ETA 7 min, 0 failed, skips 7.1/battle (last 100), bb +0.37
18:44:49 livematch exit=0 in 827 s
18:44:49 start scan
18:44:49 watching scan: 4 stop rule(s)
18:53:03 scan exit=0 in 494 s
18:53:03 start read
18:53:05 read exit=0 in 1 s
18:53:05 start pr
18:53:11 pr exit=0 in 6 s
18:53:11 ALLDONE
```
