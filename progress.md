# Queue pc-ghost-probe: progress

Updated 2026-12-11 15:59:19 PC time (15:59 UTC), runner pid 151664.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `probe` done, exit 0 in 2.4 h
- `read` done, exit 0 in 2 min
- `pr` done, exit 0 in 0 min

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 943 battles/h, about 0 min left (ends ~13:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.1 overall, first 100 6.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.11 | - | - | - | 11.3 |
| bb | 62 | 0 | 83.47 | +0.31 (31 robots) | ±0.07 | +0.21 .. +0.42 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 620 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 607 h before this step started: check it is not stale

### probe

**2424 of 2424 battles** (100%), 0 failed. Running 2.4 h, 904 battles/h, about 0 min left (ends ~15:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.8 overall, first 100 29.5, last 100 24.8; engine disables 471.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1212 | 0 | 93.99 | - | - | - | 25.5 |
| gall | 1212 | 0 | 41.01 | -52.98 (1212 robots) | ±2.04 | -56.10 .. -49.86 | 12.1 |

APS = mean difference over the robots read x 1212 panel robots / 1212 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 60` | halt | ok | 0 failed of 2424 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:24:08 progress livematch: 0/124 (0%) battles, 0 failed
13:31:57 livematch exit=0 in 473 s
13:31:57 start probe
13:31:57 watching probe: 3 stop rule(s)
13:54:28 progress probe: 462/2424 (19%) battles, 1234/h, ETA 1.6 h, 0 failed, skips 35.2/battle (last 100), gall -49.05
14:24:47 progress probe: 1048/2424 (43%) battles, 1148/h, ETA 1.2 h, 0 failed, skips 6.5/battle (last 100), gall -51.42
14:55:05 progress probe: 1538/2424 (63%) battles, 962/h, ETA 55 min, 0 failed, skips 7.2/battle (last 100), gall -52.76
15:25:28 progress probe: 1942/2424 (80%) battles, 796/h, ETA 36 min, 0 failed, skips 5.6/battle (last 100), gall -53.08
15:55:42 progress probe: 2401/2424 (99%) battles, 916/h, ETA 2 min, 0 failed, skips 27.9/battle (last 100), gall -53.09
15:56:53 probe exit=0 in 8696 s
15:56:53 start read
15:59:12 read exit=0 in 138 s
15:59:12 start pr
15:59:19 pr exit=0 in 7 s
15:59:19 ALLDONE
```
