# Queue pc-pool-rebuild: progress

Updated 2026-12-18 13:47:06 PC time (13:47 UTC), runner pid 121224.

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

**3139 of 9360 battles** (34%), 0 failed. Running 2.1 h, 1562 battles/h, about 4.0 h left (ends ~17:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.2 overall, first 100 22.6, last 100 26.2; engine disables 195.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 628 | 0 | 80.25 | - | - | - | 18.5 |
| aa | 630 | 0 | 80.00 | -0.03 (155 robots) | ±0.05 | -0.11 .. +0.04 | 19.0 |
| pq | 627 | 0 | 84.13 | +0.51 (155 robots) | ±0.09 | +0.37 .. +0.66 | 32.9 |
| rb | 626 | 0 | 79.73 | -0.05 (155 robots) | ±0.06 | -0.15 .. +0.05 | 19.3 |
| pp | 628 | 0 | 84.09 | +0.51 (155 robots) | ±0.10 | +0.36 .. +0.65 | 31.5 |

APS = mean difference over the robots read x 156 panel robots / 1217 pairings.
A/A: aa - c -0.25 pts over 155 robots; 1% band ±0.47 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3139 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24 arms c aa pq rb` | halt | ok | 37.2 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6221 battles unrun (about 4.0 h); every battle already fought is kept and a rerun resumes from it.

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
```
