# Queue pc-dd19: progress

Updated 2026-12-27 21:10:37 PC time (21:10 UTC), runner pid 43668.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `c` done, exit 0 in 5 min
- `aa` done, exit 0 in 5 min
- `po` done, exit 0 in 5 min
- `pc` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 851 battles/h, about 0 min left (ends ~20:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.2 overall, first 100 6.3, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.71 | - | - | - | 11.0 |
| bb | 62 | 0 | 84.33 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.47 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1011 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 998 h before this step started: check it is not stale

### c

**36 battles**, 0 failed. Running 5 min, 433 battles/h. Last battle 0 min ago.
Skipped turns a battle: 10.0 overall, first 36 10.0, last 36 10.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 36 |
| `skips 60 over 24` | halt | ok | 8.5 a battle over the last 24 (first 24: 11.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### aa

**36 battles**, 0 failed. Running 5 min, 469 battles/h. Last battle 0 min ago.
Skipped turns a battle: 9.6 overall, first 36 9.6, last 36 9.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 36 |
| `skips 60 over 24` | halt | ok | 8.4 a battle over the last 24 (first 24: 10.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### po

**36 battles**, 0 failed. Running 5 min, 394 battles/h. Last battle 0 min ago.
Skipped turns a battle: 11.8 overall, first 36 11.8, last 36 11.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 36 |
| `skips 60 over 24` | halt | ok | 12.2 a battle over the last 24 (first 24: 12.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### pc

**18 battles**, 0 failed. Running 4 min, 241 battles/h. Last battle 0 min ago.
Skipped turns a battle: 13.7 overall, first 18 13.7, last 18 13.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 18 |
| `skips 60 over 24` | halt | waiting | 18 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
20:42:18 start livematch
20:42:18 watching livematch: 3 stop rule(s)
20:42:25 progress livematch: 0/124 (0%) battles, 0 failed
20:51:03 livematch exit=0 in 524 s
20:51:03 start c
20:51:03 watching c: 3 stop rule(s)
20:56:02 c exit=0 in 299 s
20:56:02 start aa
20:56:02 watching aa: 3 stop rule(s)
21:00:39 aa exit=0 in 276 s
21:00:39 start po
21:00:39 watching po: 3 stop rule(s)
21:06:08 po exit=0 in 329 s
21:06:08 start pc
21:06:08 watching pc: 3 stop rule(s)
```
