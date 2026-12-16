# Queue pc-gap-cover: progress

Updated 2026-12-16 06:52:46 PC time (06:52 UTC), runner pid 150100.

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

**1919 of 1920 battles** (100%), 0 failed. Running 1.3 h, 1124 battles/h, about 0 min left (ends ~06:52 PC time). Last battle 1 min ago.
Skipped turns a battle: 10.1 overall, first 100 11.0, last 100 9.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 480 | 0 | 74.75 | - | - | - | 10.0 |
| aa | 480 | 0 | 74.71 | -0.04 (20 robots) | ±0.39 | -0.64 .. +0.56 | 10.1 |
| cp | 479 | 0 | 73.89 | -0.85 (20 robots) | ±0.72 | -1.95 .. +0.26 | 10.0 |
| tp | 480 | 0 | 74.45 | -0.28 (20 robots) | ±0.70 | -1.35 .. +0.79 | 10.1 |

APS = mean difference over the robots read x 20 panel robots / 20 pairings.
A/A: aa - c -0.04 pts over 20 robots; 1% band ±0.53 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1919 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.2 a battle over the last 24 (first 24: 12.6) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
05:51:09 progress scan: 530/1920 (28%) battles, 1780/h, ETA 47 min, 0 failed, skips 10.2/battle (last 100), aa +0.05, cp -0.31, tp -0.20
06:21:28 progress scan: 1329/1920 (69%) battles, 1574/h, ETA 23 min, 0 failed, skips 9.7/battle (last 100), aa -0.11, cp -0.62, tp -0.14
06:51:46 progress scan: 1918/1920 (100%) battles, 1166/h, ETA 0 min, 0 failed, skips 9.9/battle (last 100), aa -0.05, cp -0.84, tp -0.27
```
