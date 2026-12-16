# Queue pc-gap-read: progress

Updated 2026-12-16 04:16:06 PC time (04:16 UTC), runner pid 160744.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending
- `clean` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1123 battles/h, about 0 min left (ends ~03:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 7.9, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.79 | - | - | - | 11.3 |
| bb | 124 | 0 | 83.48 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 730 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 717 h before this step started: check it is not stale

### scan

**1021 of 2160 battles** (47%), 0 failed. Running 46 min, 1340 battles/h, about 51 min left (ends ~05:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.8 overall, first 100 7.4, last 100 6.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 342 | 0 | 70.20 | - | - | - | 9.9 |
| aa | 337 | 0 | 70.36 | +0.17 (20 robots) | ±0.60 | -0.75 .. +1.08 | 10.0 |
| bb | 342 | 0 | 79.93 | +9.65 (20 robots) | ±0.93 | +8.23 .. +11.07 | 0.6 |

APS = mean difference over the robots read x 20 panel robots / 20 pairings.
A/A: aa - c +0.17 pts over 20 robots; 1% band ±0.63 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1021 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | ok | 9.7 a battle over the last 200 (first 200: 9.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1139 battles unrun (about 51 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 717 h before this step started: check it is not stale

### Queue log (last lines)

```
03:15:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:15:33 start prep
03:15:35 progress pushed to origin claude/pc-gap-read-progress (every 15 min)
03:16:26 prep exit=0 in 52 s
03:16:26 start livematch
03:16:26 watching livematch: 3 stop rule(s)
03:16:34 progress livematch: 0/248 (0%) battles, 0 failed
03:29:41 livematch exit=0 in 795 s
03:29:41 start scan
03:29:41 watching scan: 4 stop rule(s)
03:46:49 progress scan: 371/2160 (17%) battles, 1299/h, ETA 1.4 h, 0 failed, skips 7.1/battle (last 100), aa -0.29, bb +9.36
```
