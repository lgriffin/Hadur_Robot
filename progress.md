# Queue pc-dd17-ref: progress

Updated 2026-12-24 14:26:47 PC time (14:26 UTC), runner pid 200244.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 9 min
- `c` done, exit 0 in 3 min
- `aa` done, exit 0 in 3 min
- `po` done, exit 0 in 3 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 862 battles/h, about 0 min left (ends ~14:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.8, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.82 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.12 | +0.34 (31 robots) | ±0.08 | +0.21 .. +0.46 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 932 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 919 h before this step started: check it is not stale

### c

**48 battles**, 0 failed. Running 3 min, 972 battles/h. Last battle 0 min ago.
Skipped turns a battle: 8.1 overall, first 48 8.1, last 48 8.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `skips 60 over 24` | halt | ok | 7.3 a battle over the last 24 (first 24: 8.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### aa

**48 battles**, 0 failed. Running 3 min, 997 battles/h. Last battle 0 min ago.
Skipped turns a battle: 8.4 overall, first 48 8.4, last 48 8.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `skips 60 over 24` | halt | ok | 7.4 a battle over the last 24 (first 24: 9.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### po

**48 battles**, 0 failed. Running 3 min, 936 battles/h. Last battle 0 min ago.
Skipped turns a battle: 14.7 overall, first 48 14.7, last 48 14.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `skips 60 over 24` | halt | ok | 10.4 a battle over the last 24 (first 24: 19.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
14:17:41 livematch exit=0 in 517 s
14:17:41 start c
14:17:41 watching c: 3 stop rule(s)
14:20:39 c exit=0 in 177 s
14:20:39 start aa
14:20:39 watching aa: 3 stop rule(s)
14:23:33 aa exit=0 in 173 s
14:23:33 start po
14:23:33 watching po: 3 stop rule(s)
14:26:37 po exit=0 in 184 s
14:26:37 start gate
14:26:39 gate exit=0 in 2 s
14:26:39 start pr
14:26:47 pr exit=0 in 7 s
14:26:47 ALLDONE
```
