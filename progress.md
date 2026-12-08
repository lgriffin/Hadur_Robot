# Queue pc-plan-price: progress

Updated 2026-12-08 21:03:16 PC time (21:03 UTC), runner pid 89404.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 890 battles/h, about 0 min left (ends ~20:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.83 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.40 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 555 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 542 h before this step started: check it is not stale

### scan

**267 of 576 battles** (46%), 0 failed. Running 5 min, 3198 battles/h, about 6 min left (ends ~21:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.6 overall, first 100 13.2, last 100 12.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| ctr | 135 | 0 | 84.63 | - | - | - | 12.4 |
| plt | 132 | 0 | 85.88 | - | - | - | 12.8 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 267 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms ctr` | halt | waiting | 135 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 309 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:48:06 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:48:06 start prep
20:48:09 progress pushed to origin claude/pc-plan-price-progress (every 15 min)
20:49:53 prep exit=0 in 107 s
20:49:53 start livematch
20:49:53 watching livematch: 3 stop rule(s)
20:50:07 progress livematch: 2/124 (2%) battles, 511/h, ETA 14 min, 0 failed, skips 0.5/battle (last 100)
20:58:15 livematch exit=0 in 501 s
20:58:15 start scan
20:58:15 watching scan: 4 stop rule(s)
```
