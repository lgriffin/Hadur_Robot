# Queue pc-engine13: progress

Updated 2026-12-20 15:23:39 PC time (15:23 UTC), runner pid 155636.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 14 min
- `e113` done, exit 0 in 25 min
- `e112` done, exit 0 in 25 min
- `read` done, exit 0 in 0 min
- `pr` failed, exit 2 in 0 min

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1092 battles/h, about 0 min left (ends ~14:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.7, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.50 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.98 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 837 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 824 h before this step started: check it is not stale

### e113

**384 of 384 battles** (100%), 0 failed. Running 25 min, 934 battles/h, about 0 min left (ends ~14:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.7 overall, first 100 19.4, last 100 24.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c13 | 192 | 0 | 86.46 | - | - | - | 20.8 |
| aa13 | 192 | 0 | 86.71 | - | - | - | 20.7 |

APS = mean difference over the robots read x 16 panel robots / 16 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 384 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 33.2 a battle over the last 24 (first 24: 20.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### e112

**384 of 384 battles** (100%), 0 failed. Running 25 min, 932 battles/h, about 0 min left (ends ~15:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.2 overall, first 100 19.3, last 100 24.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c12 | 192 | 0 | 86.09 | - | - | - | 20.2 |
| aa12 | 192 | 0 | 86.44 | - | - | - | 20.1 |

APS = mean difference over the robots read x 16 panel robots / 16 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 384 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 32.2 a battle over the last 24 (first 24: 19.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:34:12 livematch exit=0 in 817 s
14:34:12 start e113
14:34:12 watching e113: 4 stop rule(s)
14:51:41 progress e113: 331/384 (86%) battles, 1135/h, ETA 3 min, 0 failed, skips 20.4/battle (last 100)
14:58:52 e113 exit=0 in 1480 s
14:58:52 start e112
14:58:52 watching e112: 4 stop rule(s)
15:21:57 progress e112: 381/384 (99%) battles, 990/h, ETA 0 min, 0 failed, skips 23.0/battle (last 100)
15:23:36 e112 exit=0 in 1484 s
15:23:36 start read
15:23:38 read exit=0 in 1 s
15:23:38 start pr
15:23:39 pr exit=2 in 1 s
15:23:39   pr: open_results_pr: missing report ../docs/bench/local/pc-engine13-livematch.md
15:23:39 ALLDONE
```
