# Queue pc-ghost-probe: progress

Updated 2026-12-11 14:53:04 PC time (14:53 UTC), runner pid 151664.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `probe` running
- `read` pending
- `pr` pending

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

**1511 of 2424 battles** (62%), 0 failed. Running 1.4 h, 982 battles/h, about 56 min left (ends ~15:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.5 overall, first 100 29.5, last 100 10.6; engine disables 319.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 756 | 0 | 94.08 | - | - | - | 27.1 |
| gall | 755 | 0 | 41.52 | -52.53 (752 robots) | ±2.59 | -56.50 .. -48.57 | 13.8 |

APS = mean difference over the robots read x 1212 panel robots / 1212 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 60` | halt | ok | 0 failed of 1511 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 913 battles unrun (about 56 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:22:07 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:22:07 start prep
13:22:09 progress pushed to origin claude/pc-ghost-probe-progress (every 15 min)
13:24:04 prep exit=0 in 116 s
13:24:04 start livematch
13:24:04 watching livematch: 3 stop rule(s)
13:24:08 progress livematch: 0/124 (0%) battles, 0 failed
13:31:57 livematch exit=0 in 473 s
13:31:57 start probe
13:31:57 watching probe: 3 stop rule(s)
13:54:28 progress probe: 462/2424 (19%) battles, 1234/h, ETA 1.6 h, 0 failed, skips 35.2/battle (last 100), gall -49.05
14:24:47 progress probe: 1048/2424 (43%) battles, 1148/h, ETA 1.2 h, 0 failed, skips 6.5/battle (last 100), gall -51.42
```
