# Queue pc-gauntlet: progress

Updated 2026-12-27 23:57:14 PC time (23:57 UTC), runner pid 49804.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `c` done, exit 0 in 14 min
- `aa` done, exit 0 in 14 min
- `ct` done, exit 0 in 41 min
- `rc` running
- `hb` pending
- `gate` pending
- `host` pending
- `pr` pending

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

**12 battles**, 0 failed. Running 10 min, 74 battles/h. Last battle 2 min ago.
Skipped turns a battle: 20.4 overall, first 12 20.4, last 12 20.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 12 |
| `skips 150 over 24` | halt | waiting | 12 of 24 battles to read |
| `stall 60m` | halt | ok | last battle 2 min ago |

### Queue log (last lines)

```
22:30:40 progress livematch: 7/124 (6%) battles, 834/h, ETA 8 min, 0 failed, skips 9.1/battle (last 100), bb +0.16
22:38:38 livematch exit=0 in 508 s
22:38:38 start c
22:38:38 watching c: 3 stop rule(s)
22:52:34 c exit=0 in 836 s
22:52:34 start aa
22:52:34 watching aa: 3 stop rule(s)
23:00:52 progress aa: 63 battles, 455/h, 0 failed, skips 15.6/battle (last 100)
23:06:18 aa exit=0 in 824 s
23:06:18 start ct
23:06:18 watching ct: 3 stop rule(s)
23:31:03 progress ct: 36 battles, 87/h, 0 failed, skips 20.9/battle (last 100)
23:47:30 ct exit=0 in 2471 s
23:47:30 start rc
23:47:30 watching rc: 3 stop rule(s)
```
