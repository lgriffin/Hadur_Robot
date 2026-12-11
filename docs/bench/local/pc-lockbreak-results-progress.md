# Queue pc-lockbreak: progress

Updated 2026-12-11 21:39:20 PC time (21:39 UTC), runner pid 149892.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 934 battles/h, about 0 min left (ends ~20:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.6, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.33 | - | - | - | 12.3 |
| bb | 62 | 0 | 84.48 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.45 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 626 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 613 h before this step started: check it is not stale

### scan

**2158 of 2160 battles** (100%), 0 failed. Running 1.4 h, 1096 battles/h, about 0 min left (ends ~21:39 PC time). Last battle 1 min ago.
Skipped turns a battle: 11.5 overall, first 100 12.7, last 100 10.8; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 720 | 0 | 81.31 | - | - | - | 11.3 |
| aa | 720 | 0 | 81.31 | +0.00 (60 robots) | ±0.36 | -0.56 .. +0.56 | 11.4 |
| lk | 718 | 0 | 81.27 | -0.04 (60 robots) | ±0.40 | -0.65 .. +0.57 | 11.7 |

APS = mean difference over the robots read x 60 panel robots / 60 pairings.
A/A: aa - c +0.00 pts over 60 robots; 1% band ±0.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2158 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.3 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
20:06:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:06:14 start prep
20:06:17 progress pushed to origin claude/pc-lockbreak-progress (every 15 min)
20:08:02 prep exit=0 in 107 s
20:08:02 start livematch
20:08:02 watching livematch: 3 stop rule(s)
20:08:15 progress livematch: 0/124 (0%) battles, 0 failed
20:16:00 livematch exit=0 in 478 s
20:16:00 start scan
20:16:00 watching scan: 4 stop rule(s)
20:38:34 progress scan: 730/2160 (34%) battles, 1941/h, ETA 44 min, 0 failed, skips 10.5/battle (last 100), aa -0.11, lk -0.20
21:08:57 progress scan: 1601/2160 (74%) battles, 1722/h, ETA 19 min, 0 failed, skips 10.8/battle (last 100), aa -0.24, lk -0.07
21:39:20 progress scan: 2158/2160 (100%) battles, 1096/h, ETA 0 min, 0 failed, skips 10.8/battle (last 100), aa +0.00, lk -0.04
```
