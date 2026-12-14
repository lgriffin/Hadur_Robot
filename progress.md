# Queue pc-nanodeath: progress

Updated 2026-12-14 11:03:55 PC time (11:03 UTC), runner pid 136248.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 1 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1054 battles/h, about 0 min left (ends ~11:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.7, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.98 | - | - | - | 11.3 |
| bb | 124 | 0 | 84.10 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 689 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 676 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 1 min, 8158 battles/h, about 0 min left (ends ~11:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.5 overall, first 100 18.3, last 100 17.2; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 84.24 | - | - | - | 16.7 |
| aa | 48 | 0 | 84.34 | +0.10 (1 robots) | - | - | 17.1 |
| rn | 48 | 0 | 85.57 | +1.28 (1 robots) | - | - | 18.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.10 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.6 a battle over the last 24 (first 24: 18.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:46:41 start prep
10:46:43 progress pushed to origin claude/pc-nanodeath-progress (every 15 min)
10:48:23 prep exit=0 in 102 s
10:48:23 start livematch
10:48:23 watching livematch: 3 stop rule(s)
10:48:42 progress livematch: 4/248 (2%) battles, 753/h, ETA 19 min, 0 failed, skips 0.2/battle (last 100)
11:02:30 livematch exit=0 in 847 s
11:02:30 start scan
11:02:30 watching scan: 4 stop rule(s)
11:03:34 scan exit=0 in 63 s
11:03:34 start read
11:03:48 read exit=0 in 13 s
11:03:48 start pr
11:03:55 pr exit=0 in 6 s
11:03:55 ALLDONE
```
