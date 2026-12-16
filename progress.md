# Queue pc-gap-cover: progress

Updated 2026-12-16 05:48:08 PC time (05:48 UTC), runner pid 150100.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1125 battles/h, about 0 min left (ends ~05:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.1 overall, first 100 6.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.98 | - | - | - | 10.8 |
| bb | 124 | 0 | 83.67 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 732 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 719 h before this step started: check it is not stale

### scan

**438 of 1920 battles** (23%), 0 failed. Running 15 min, 1772 battles/h, about 50 min left (ends ~06:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.1 overall, first 100 11.0, last 100 9.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 106 | 0 | 74.49 | - | - | - | 10.1 |
| aa | 109 | 0 | 74.54 | +0.05 (20 robots) | ±0.91 | -1.35 .. +1.44 | 10.0 |
| cp | 113 | 0 | 74.33 | -0.22 (20 robots) | ±1.24 | -2.12 .. +1.67 | 10.3 |
| tp | 110 | 0 | 74.68 | +0.13 (20 robots) | ±1.26 | -1.81 .. +2.07 | 10.1 |

APS = mean difference over the robots read x 20 panel robots / 20 pairings.
A/A: aa - c +0.05 pts over 20 robots; 1% band ±1.13 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 438 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.9 a battle over the last 24 (first 24: 12.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1482 battles unrun (about 50 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:17:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:17:52 start prep
05:17:54 progress pushed to origin claude/pc-gap-cover-progress (every 15 min)
05:20:04 prep exit=0 in 132 s
05:20:04 start livematch
05:20:04 watching livematch: 3 stop rule(s)
05:20:54 progress livematch: 29/248 (12%) battles, 2113/h, ETA 6 min, 0 failed, skips 6.9/battle (last 100), bb +0.33
05:33:17 livematch exit=0 in 793 s
05:33:17 start scan
05:33:17 watching scan: 4 stop rule(s)
```
