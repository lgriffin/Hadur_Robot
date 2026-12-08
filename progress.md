# Queue pc-plan-exec: progress

Updated 2026-12-08 17:15:31 PC time (17:15 UTC), runner pid 137336.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `scan` done, exit 0 in 18 min
- `read` running
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 927 battles/h, about 0 min left (ends ~16:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.1, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.21 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.15 | +0.35 (31 robots) | ±0.07 | +0.25 .. +0.46 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 551 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 538 h before this step started: check it is not stale

### scan

**576 of 576 battles** (100%), 0 failed. Running 19 min, 1867 battles/h, about 0 min left (ends ~17:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.0 overall, first 100 12.3, last 100 10.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 288 | 0 | 84.64 | - | - | - | 11.0 |
| plt | 288 | 0 | 84.29 | -0.35 (24 robots) | ±0.50 | -1.12 .. +0.42 | 11.0 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 10.6 a battle over the last 200 (first 200: 11.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:45:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:45:14 start prep
16:45:16 progress pushed to origin claude/pc-plan-exec-progress (every 15 min)
16:46:16 prep exit=0 in 62 s
16:46:16 start livematch
16:46:16 watching livematch: 3 stop rule(s)
16:47:14 progress livematch: 31/124 (25%) battles, 1911/h, ETA 3 min, 0 failed, skips 5.2/battle (last 100), bb +0.18
16:54:17 livematch exit=0 in 481 s
16:54:17 start scan
16:54:17 watching scan: 4 stop rule(s)
17:12:48 scan exit=0 in 1110 s
17:12:48 start read
```
