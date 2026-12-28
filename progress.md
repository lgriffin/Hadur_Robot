# Queue pc-room: progress

Updated 2026-12-28 15:04:35 PC time (15:04 UTC), runner pid 52080.

- `prep` done, exit 0 in 11 min
- `livematch` done, exit 0 in 14 min
- `s1geomancy` done, exit 0 in 2 min
- `s1oldmanxp` done, exit 0 in 1 min
- `s1festis` running
- `s1cinnamon` pending
- `s1nan` pending
- `s1mirror` pending
- `s1mimic` pending
- `s1swim` pending
- `s1samekh` pending
- `s1wavesurferpg` pending
- `pickgeomancy` pending
- `pickoldmanxp` pending
- `pickfestis` pending
- `pickcinnamon` pending
- `picknan` pending
- `pickmirror` pending
- `pickmimic` pending
- `pickswim` pending
- `picksamekh` pending
- `pickwavesurferpg` pending
- `s2geomancy` pending
- `s2oldmanxp` pending
- `s2festis` pending
- `s2cinnamon` pending
- `s2nan` pending
- `s2mirror` pending
- `s2mimic` pending
- `s2swim` pending
- `s2samekh` pending
- `s2wavesurferpg` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1070 battles/h, about 0 min left (ends ~14:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 7.1, last 100 8.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.60 | - | - | - | 12.6 |
| bb | 124 | 0 | 83.67 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.42 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1029 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1016 h before this step started: check it is not stale

### s1geomancy

**160 battles**, 0 failed. Running 2 min, 3983 battles/h. Last battle 0 min ago.
Skipped turns a battle: 16.9 overall, first 100 17.1, last 100 16.6; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 77.96 | - | - | - | 18.1 |
| arm1 | 16 | 0 | 78.62 | +0.65 (1 robots) | - | - | 16.2 |
| arm2 | 16 | 0 | 77.90 | -0.06 (1 robots) | - | - | 16.6 |
| arm3 | 16 | 0 | 79.66 | +1.69 (1 robots) | - | - | 17.8 |
| arm4 | 16 | 0 | 78.63 | +0.67 (1 robots) | - | - | 16.9 |
| arm8 | 16 | 0 | 76.88 | -1.08 (1 robots) | - | - | 16.5 |
| arm9 | 16 | 0 | 77.66 | -0.31 (1 robots) | - | - | 16.8 |
| arm10 | 16 | 0 | 77.82 | -0.15 (1 robots) | - | - | 17.6 |
| arm11 | 16 | 0 | 77.71 | -0.25 (1 robots) | - | - | 15.8 |
| asp2 | 16 | 0 | 79.11 | +1.15 (1 robots) | - | - | 16.4 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 160 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm4 arm8 arm9 arm10 arm11 asp2` | halt | ok | 15.4 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1oldmanxp

**112 battles**, 0 failed. Running 1 min, 5136 battles/h. Last battle 0 min ago.
Skipped turns a battle: 20.1 overall, first 100 20.2, last 100 19.8; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 86.35 | - | - | - | 19.8 |
| arm1 | 16 | 0 | 88.33 | +1.98 (1 robots) | - | - | 18.6 |
| arm5 | 16 | 0 | 82.45 | -3.89 (1 robots) | - | - | 19.6 |
| arm9 | 16 | 0 | 87.15 | +0.80 (1 robots) | - | - | 19.6 |
| arm10 | 16 | 0 | 87.30 | +0.95 (1 robots) | - | - | 21.4 |
| arm11 | 16 | 0 | 86.94 | +0.59 (1 robots) | - | - | 21.6 |
| asp2 | 16 | 0 | 87.77 | +1.42 (1 robots) | - | - | 19.9 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 112 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm5 arm9 arm10 arm11 asp2` | halt | ok | 20.0 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### s1festis

**121 battles**, 0 failed. Running 1 min, 4908 battles/h. Last battle 0 min ago.
Skipped turns a battle: 17.8 overall, first 100 17.8, last 100 17.6; engine disables 0.

| arm | battles | failed | share | vs control (pts) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 10 | 0 | 96.37 | - | - | - | 17.5 |
| arm1 | 14 | 0 | 94.35 | -2.01 (1 robots) | - | - | 19.1 |
| arm2 | 15 | 0 | 95.96 | -0.41 (1 robots) | - | - | 17.3 |
| arm3 | 12 | 0 | 94.68 | -1.69 (1 robots) | - | - | 18.2 |
| arm4 | 11 | 0 | 96.19 | -0.18 (1 robots) | - | - | 18.1 |
| arm5 | 8 | 0 | 94.37 | -2.00 (1 robots) | - | - | 16.9 |
| arm8 | 15 | 0 | 95.40 | -0.96 (1 robots) | - | - | 17.3 |
| arm9 | 14 | 0 | 95.06 | -1.31 (1 robots) | - | - | 17.7 |
| arm10 | 12 | 0 | 95.98 | -0.39 (1 robots) | - | - | 17.5 |
| arm11 | 10 | 0 | 88.62 | -7.74 (1 robots) | - | - | 18.4 |

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 121 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms arm1 arm2 arm3 arm4 arm5 arm8 arm9 arm10 arm11` | halt | ok | 17.9 a battle over the last 24 (first 24: 18.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
14:34:21 start prep
14:34:24 progress pushed to origin claude/pc-room-progress (every 15 min)
14:45:29 prep exit=0 in 667 s
14:45:29 start livematch
14:45:29 watching livematch: 3 stop rule(s)
14:46:26 progress livematch: 27/248 (11%) battles, 1695/h, ETA 8 min, 0 failed, skips 8.5/battle (last 100), bb +0.23
14:59:23 livematch exit=0 in 834 s
14:59:23 start s1geomancy
14:59:23 watching s1geomancy: 4 stop rule(s)
15:01:47 s1geomancy exit=0 in 144 s
15:01:47 start s1oldmanxp
15:01:47 watching s1oldmanxp: 4 stop rule(s)
15:03:06 s1oldmanxp exit=0 in 78 s
15:03:06 start s1festis
15:03:06 watching s1festis: 4 stop rule(s)
```
