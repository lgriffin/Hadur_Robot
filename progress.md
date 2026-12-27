# Queue pc-lines-zl: progress

Updated 2026-12-27 03:21:34 PC time (03:21 UTC), runner pid 3988.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 29 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1072 battles/h, about 0 min left (ends ~02:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.2, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.91 | - | - | - | 12.5 |
| bb | 124 | 0 | 84.02 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.45 | 1.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 993 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 980 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 29 min, 148 battles/h, about 0 min left (ends ~03:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.5 overall, first 72 13.5, last 72 13.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 59.59 | - | - | - | 12.6 |
| aa | 24 | 0 | 57.23 | -2.36 (1 robots) | - | - | 12.6 |
| ln | 24 | 0 | 69.26 | +10.85 (1 robots) | - | - | 15.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -2.36 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 15.2 a battle over the last 24 (first 24: 15.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:36:46 progress pushed to origin claude/pc-lines-zl-progress (every 15 min)
02:38:20 prep exit=0 in 96 s
02:38:20 start livematch
02:38:20 watching livematch: 3 stop rule(s)
02:38:44 progress livematch: 9/248 (4%) battles, 1341/h, ETA 11 min, 0 failed, skips 5.2/battle (last 100), bb +0.37
02:52:13 livematch exit=0 in 833 s
02:52:13 start scan
02:52:13 watching scan: 4 stop rule(s)
03:08:58 progress scan: 46/72 (64%) battles, 165/h, ETA 9 min, 0 failed, skips 14.2/battle (last 100), aa -1.59, ln +9.39
03:21:27 scan exit=0 in 1753 s
03:21:27 start read
03:21:28 read exit=0 in 1 s
03:21:28 start pr
03:21:34 pr exit=0 in 6 s
03:21:34 ALLDONE
```
