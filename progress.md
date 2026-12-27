# Queue pc-dd19: progress

Updated 2026-12-27 21:14:16 PC time (21:14 UTC), runner pid 43668.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `c` done, exit 0 in 5 min
- `aa` done, exit 0 in 5 min
- `po` done, exit 0 in 5 min
- `pc` done, exit 0 in 8 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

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

**36 battles**, 0 failed. Running 8 min, 270 battles/h. Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 36 12.7, last 36 12.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 36 |
| `skips 60 over 24` | halt | ok | 13.0 a battle over the last 24 (first 24: 12.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
20:56:02 start aa
20:56:02 watching aa: 3 stop rule(s)
21:00:39 aa exit=0 in 276 s
21:00:39 start po
21:00:39 watching po: 3 stop rule(s)
21:06:08 po exit=0 in 329 s
21:06:08 start pc
21:06:08 watching pc: 3 stop rule(s)
21:12:37 progress pc: 26 battles, 240/h, 0 failed, skips 13.0/battle (last 100)
21:14:09 pc exit=0 in 480 s
21:14:09 start gate
21:14:09 gate exit=0 in 0 s
21:14:09 start pr
21:14:16 pr exit=0 in 6 s
21:14:16 ALLDONE
```
