# Queue pc-dd17-cap: progress

Updated 2026-12-25 22:02:42 PC time (22:02 UTC), runner pid 212448.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `c` done, exit 0 in 5 min
- `aa` done, exit 0 in 5 min
- `pc` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 797 battles/h, about 0 min left (ends ~21:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 6.7, last 100 7.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.95 | - | - | - | 12.1 |
| bb | 62 | 0 | 83.93 | +0.36 (31 robots) | ±0.07 | +0.24 .. +0.47 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 964 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 951 h before this step started: check it is not stale

### c

**48 battles**, 0 failed. Running 5 min, 562 battles/h. Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 48 10.7, last 48 10.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 11.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### aa

**48 battles**, 0 failed. Running 5 min, 526 battles/h. Last battle 0 min ago.
Skipped turns a battle: 11.0 overall, first 48 11.0, last 48 11.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `skips 60 over 24` | halt | ok | 9.5 a battle over the last 24 (first 24: 12.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### pc

**37 battles**, 0 failed. Running 3 min, 660 battles/h. Last battle 0 min ago.
Skipped turns a battle: 11.9 overall, first 37 11.9, last 37 11.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 37 |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 12.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
21:37:28 start prep
21:37:32 progress pushed to origin claude/pc-dd17-cap-progress (every 15 min)
21:39:23 prep exit=0 in 115 s
21:39:23 start livematch
21:39:23 watching livematch: 3 stop rule(s)
21:39:30 progress livematch: 0/124 (0%) battles, 0 failed
21:48:44 livematch exit=0 in 560 s
21:48:44 start c
21:48:44 watching c: 3 stop rule(s)
21:53:51 c exit=0 in 307 s
21:53:51 start aa
21:53:51 watching aa: 3 stop rule(s)
21:59:20 aa exit=0 in 328 s
21:59:20 start pc
21:59:20 watching pc: 3 stop rule(s)
```
