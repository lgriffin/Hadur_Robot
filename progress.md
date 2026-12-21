# Queue pc-preaim: progress

Updated 2026-12-21 09:56:33 PC time (09:56 UTC), runner pid 131632.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1080 battles/h, about 0 min left (ends ~09:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.2, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.48 | - | - | - | 11.9 |
| bb | 124 | 0 | 84.18 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 856 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 843 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 2 min, 3953 battles/h, about 0 min left (ends ~09:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.0 overall, first 100 16.1, last 100 14.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 94.42 | - | - | - | 15.0 |
| aa | 48 | 0 | 94.41 | -0.02 (2 robots) | ±1.23 | -1.90 .. +1.86 | 15.0 |
| pa | 48 | 0 | 96.97 | +2.56 (2 robots) | ±2.88 | -1.86 .. +6.97 | 15.0 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c -0.02 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.8 a battle over the last 24 (first 24: 18.8) |
| `skips 60 over 24 arms pa` | halt | ok | 13.6 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:38:33 start prep
09:38:36 progress pushed to origin claude/pc-preaim-progress (every 15 min)
09:40:25 prep exit=0 in 112 s
09:40:25 start livematch
09:40:25 watching livematch: 3 stop rule(s)
09:40:34 progress livematch: 0/248 (0%) battles, 0 failed
09:54:12 livematch exit=0 in 826 s
09:54:12 start scan
09:54:12 watching scan: 5 stop rule(s)
09:56:23 scan exit=0 in 131 s
09:56:23 start read
09:56:25 read exit=0 in 2 s
09:56:25 start pr
09:56:33 pr exit=0 in 8 s
09:56:33 ALLDONE
```
