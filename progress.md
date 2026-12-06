# Queue pc-aabase: progress

Updated 2026-12-06 23:01:30 PC time (23:01 UTC), runner pid 117856.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 961 battles/h, about 0 min left (ends ~20:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.2, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.50 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.40 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.49 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 507 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 494 h before this step started: check it is not stale

### scan

**5519 of 5580 battles** (99%), 0 failed. Running 2.1 h, 2352 battles/h, about 2 min left (ends ~23:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 31.2 overall, first 100 27.7, last 100 28.1; engine disables 1424.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2759 | 0 | 94.91 | - | - | - | 31.0 |
| aa | 2760 | 0 | 94.98 | +0.07 (465 robots) | ±0.11 | -0.10 .. +0.24 | 31.5 |

APS = mean difference over the robots read x 465 panel robots / 465 pairings.
A/A: aa - c +0.07 pts over 465 robots; 1% band ±0.22 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 5519 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 27.5 a battle over the last 200 (first 200: 31.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 61 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:45:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:45:26 start prep
20:45:28 progress pushed to origin claude/pc-aabase-progress (every 15 min)
20:46:26 prep exit=0 in 59 s
20:46:26 start livematch
20:46:26 watching livematch: 3 stop rule(s)
20:46:27 progress livematch: 0/124 (0%) battles, 0 failed
20:54:10 livematch exit=0 in 464 s
20:54:10 start scan
20:54:10 watching scan: 4 stop rule(s)
21:16:47 progress scan: 1134/5580 (20%) battles, 3010/h, ETA 1.5 h, 0 failed, skips 36.6/battle (last 100), aa +0.18
21:47:02 progress scan: 2547/5580 (46%) battles, 2812/h, ETA 1.1 h, 0 failed, skips 32.2/battle (last 100), aa +0.12
22:17:12 progress scan: 3794/5580 (68%) battles, 2476/h, ETA 43 min, 0 failed, skips 29.2/battle (last 100), aa +0.10
22:47:22 progress scan: 4963/5580 (89%) battles, 2320/h, ETA 16 min, 0 failed, skips 31.0/battle (last 100), aa +0.05
```
