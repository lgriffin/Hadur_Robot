# Queue pc-lines-h: progress

Updated 2026-12-21 09:17:21 PC time (09:17 UTC), runner pid 196628.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 18 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1067 battles/h, about 0 min left (ends ~08:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.1, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.18 | - | - | - | 12.1 |
| bb | 124 | 0 | 84.10 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 855 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 842 h before this step started: check it is not stale

### scan

**1440 of 1440 battles** (100%), 0 failed. Running 18 min, 4729 battles/h, about 0 min left (ends ~09:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 26.8 overall, first 100 28.0, last 100 26.2; engine disables 5.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 480 | 0 | 92.44 | - | - | - | 26.8 |
| aa | 480 | 0 | 92.47 | +0.03 (20 robots) | ±0.20 | -0.27 .. +0.33 | 26.5 |
| ln | 480 | 0 | 93.22 | +0.77 (20 robots) | ±0.32 | +0.28 .. +1.25 | 27.1 |

APS = mean difference over the robots read x 20 panel robots / 20 pairings.
A/A: aa - c +0.03 pts over 20 robots; 1% band ±0.53 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1440 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 26.1 a battle over the last 24 (first 24: 28.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:43:01 progress pushed to origin claude/pc-lines-h-progress (every 15 min)
08:44:59 prep exit=0 in 120 s
08:44:59 start livematch
08:44:59 watching livematch: 3 stop rule(s)
08:45:59 progress livematch: 37/248 (15%) battles, 2205/h, ETA 6 min, 0 failed, skips 7.4/battle (last 100), bb +0.34
08:58:56 livematch exit=0 in 837 s
08:58:56 start scan
08:58:56 watching scan: 4 stop rule(s)
09:16:10 progress scan: 1382/1440 (96%) battles, 4812/h, ETA 1 min, 0 failed, skips 26.7/battle (last 100), aa -0.00, ln +0.76
09:17:12 scan exit=0 in 1096 s
09:17:12 start read
09:17:14 read exit=0 in 2 s
09:17:14 start pr
09:17:21 pr exit=0 in 7 s
09:17:21 ALLDONE
```
