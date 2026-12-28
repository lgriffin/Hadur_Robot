# Queue pc-gauntlet: progress

Updated 2026-12-28 00:32:34 PC time (00:32 UTC), runner pid 49804.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `c` done, exit 0 in 14 min
- `aa` done, exit 0 in 14 min
- `ct` done, exit 0 in 41 min
- `rc` done, exit 0 in 38 min
- `hb` done, exit 0 in 7 min
- `gate` done, exit 0 in 0 min
- `host` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 878 battles/h, about 0 min left (ends ~22:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.5, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.59 | - | - | - | 11.3 |
| bb | 62 | 0 | 83.70 | +0.33 (31 robots) | ±0.08 | +0.22 .. +0.45 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1013 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1000 h before this step started: check it is not stale

### c

**112 battles**, 0 failed. Running 14 min, 482 battles/h. Last battle 0 min ago.
Skipped turns a battle: 12.6 overall, first 100 13.3, last 100 12.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 112 |
| `skips 150 over 24` | halt | ok | 7.6 a battle over the last 24 (first 24: 15.2) |
| `stall 60m` | halt | ok | last battle 0 min ago |

### aa

**112 battles**, 0 failed. Running 14 min, 489 battles/h. Last battle 0 min ago.
Skipped turns a battle: 12.4 overall, first 100 13.0, last 100 12.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 112 |
| `skips 150 over 24` | halt | ok | 7.6 a battle over the last 24 (first 24: 15.5) |
| `stall 60m` | halt | ok | last battle 0 min ago |

### ct

**112 battles**, 0 failed. Running 41 min, 163 battles/h. Last battle 0 min ago.
Skipped turns a battle: 15.9 overall, first 100 16.6, last 100 15.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 112 |
| `skips 150 over 24` | halt | ok | 10.2 a battle over the last 24 (first 24: 21.6) |
| `stall 60m` | halt | ok | last battle 0 min ago |

### rc

**64 battles**, 0 failed. Running 38 min, 102 battles/h. Last battle 0 min ago.
Skipped turns a battle: 19.5 overall, first 64 19.5, last 64 19.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `skips 150 over 24` | halt | ok | 18.2 a battle over the last 24 (first 24: 20.0) |
| `stall 60m` | halt | ok | last battle 0 min ago |

### hb

**48 battles**, 0 failed. Running 7 min, 395 battles/h. Last battle 0 min ago.
Skipped turns a battle: 11.4 overall, first 48 11.4, last 48 11.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 48 |
| `skips 60 over 24` | halt | ok | 11.4 a battle over the last 24 (first 24: 11.5) |
| `stall 60m` | halt | ok | last battle 0 min ago |

### Queue log (last lines)

```
23:47:30 start rc
23:47:30 watching rc: 3 stop rule(s)
00:01:15 progress rc: 12 battles, 52/h, 0 failed, skips 20.4/battle (last 100)
00:25:07 rc exit=0 in 2257 s
00:25:07 start hb
00:25:07 watching hb: 3 stop rule(s)
00:31:27 progress hb: 45 battles, 427/h, 0 failed, skips 11.4/battle (last 100)
00:32:25 hb exit=0 in 437 s
00:32:25 start gate
00:32:26 gate exit=0 in 1 s
00:32:26 start host
00:32:27 host exit=0 in 0 s
00:32:27 start pr
00:32:34 pr exit=0 in 6 s
00:32:34 ALLDONE
```
