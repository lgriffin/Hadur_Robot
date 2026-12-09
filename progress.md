# Queue pc-stopgo-gun: progress

Updated 2026-12-09 19:03:09 PC time (19:03 UTC), runner pid 137200.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `scan` done, exit 0 in 3 min
- `read` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 925 battles/h, about 0 min left (ends ~19:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.3, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.82 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.60 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 577 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 564 h before this step started: check it is not stale

### scan

**288 of 288 battles** (100%), 0 failed. Running 3 min, 6168 battles/h, about 0 min left (ends ~19:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.2 overall, first 100 20.1, last 100 18.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 89.81 | - | - | - | 19.3 |
| aa | 48 | 0 | 89.95 | +0.14 (2 robots) | ±0.61 | -0.80 .. +1.08 | 18.7 |
| gt | 48 | 0 | 89.69 | -0.19 (2 robots) | ±0.93 | -1.61 .. +1.22 | 19.3 |
| gf | 48 | 0 | 90.10 | +0.22 (2 robots) | ±1.12 | -1.49 .. +1.93 | 19.4 |
| gm | 48 | 0 | 90.17 | +0.29 (2 robots) | ±1.19 | -1.53 .. +2.11 | 19.3 |
| gk | 48 | 0 | 89.97 | +0.08 (2 robots) | ±0.39 | -0.52 .. +0.69 | 19.4 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.14 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 40 arms c` | halt | ok | 19.2 a battle over the last 40 (first 40: 19.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:48:18 start prep
18:48:20 progress pushed to origin claude/pc-stopgo-gun-progress (every 15 min)
18:52:08 prep exit=0 in 230 s
18:52:08 start livematch
18:52:08 watching livematch: 3 stop rule(s)
18:52:19 progress livematch: 0/124 (0%) battles, 0 failed
19:00:11 livematch exit=0 in 482 s
19:00:11 start scan
19:00:11 watching scan: 4 stop rule(s)
19:02:59 scan exit=0 in 168 s
19:02:59 start read
19:03:01 read exit=0 in 1 s
19:03:01 start pr
19:03:09 pr exit=0 in 8 s
19:03:09 ALLDONE
```
