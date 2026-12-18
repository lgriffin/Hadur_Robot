# Queue pc-pool-rebuild: progress

Updated 2026-12-18 14:17:32 PC time (14:17 UTC), runner pid 121224.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 868 battles/h, about 0 min left (ends ~11:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.7, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.31 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.36 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.46 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 786 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 773 h before this step started: check it is not stale

### lock

**3893 of 9360 battles** (42%), 0 failed. Running 2.6 h, 1484 battles/h, about 3.7 h left (ends ~17:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.6 overall, first 100 22.6, last 100 24.8; engine disables 271.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 779 | 0 | 80.32 | - | - | - | 18.5 |
| aa | 781 | 0 | 80.14 | -0.02 (156 robots) | ±0.04 | -0.09 .. +0.04 | 19.1 |
| pq | 776 | 0 | 84.15 | +0.50 (156 robots) | ±0.09 | +0.36 .. +0.64 | 33.4 |
| rb | 777 | 0 | 79.85 | -0.05 (156 robots) | ±0.06 | -0.14 .. +0.05 | 19.5 |
| pp | 780 | 0 | 84.15 | +0.50 (156 robots) | ±0.09 | +0.36 .. +0.64 | 32.6 |

APS = mean difference over the robots read x 156 panel robots / 1217 pairings.
A/A: aa - c -0.18 pts over 156 robots; 1% band ±0.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3893 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24 arms c aa pq rb` | halt | ok | 21.3 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 5467 battles unrun (about 3.7 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:30:31 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
11:30:31 start prep
11:30:33 progress pushed to origin claude/pc-pool-rebuild-progress (every 15 min)
11:33:45 prep exit=0 in 193 s
11:33:45 start livematch
11:33:45 watching livematch: 3 stop rule(s)
11:34:32 progress livematch: 20/124 (16%) battles, 1519/h, ETA 4 min, 0 failed, skips 4.8/battle (last 100), bb +0.28
11:42:19 livematch exit=0 in 514 s
11:42:19 start lock
11:42:19 watching lock: 4 stop rule(s)
12:04:50 progress lock: 658/9360 (7%) battles, 1754/h, ETA 5.0 h, 0 failed, skips 27.2/battle (last 100), aa -0.11, pq +0.43, rb -0.07, pp +0.45
12:35:11 progress lock: 1365/9360 (15%) battles, 1394/h, ETA 5.7 h, 0 failed, skips 25.0/battle (last 100), aa -0.08, pq +0.47, rb -0.04, pp +0.48
13:05:33 progress lock: 2105/9360 (22%) battles, 1464/h, ETA 5.0 h, 0 failed, skips 20.6/battle (last 100), aa -0.08, pq +0.49, rb -0.06, pp +0.49
13:35:57 progress lock: 2846/9360 (30%) battles, 1474/h, ETA 4.4 h, 0 failed, skips 25.7/battle (last 100), aa -0.06, pq +0.51, rb -0.05, pp +0.50
14:06:23 progress lock: 3631/9360 (39%) battles, 1558/h, ETA 3.7 h, 0 failed, skips 25.5/battle (last 100), aa -0.03, pq +0.50, rb -0.05, pp +0.49
```
