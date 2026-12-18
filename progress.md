# Queue pc-pool-rebuild: progress

Updated 2026-12-18 13:01:30 PC time (13:01 UTC), runner pid 121224.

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

**2019 of 9360 battles** (22%), 0 failed. Running 1.3 h, 1466 battles/h, about 5.0 h left (ends ~18:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.1 overall, first 100 22.6, last 100 25.6; engine disables 122.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 405 | 0 | 80.52 | - | - | - | 17.7 |
| aa | 403 | 0 | 79.98 | -0.07 (150 robots) | ±0.07 | -0.17 .. +0.04 | 18.8 |
| pq | 404 | 0 | 83.93 | +0.48 (150 robots) | ±0.10 | +0.33 .. +0.63 | 33.7 |
| rb | 404 | 0 | 79.80 | -0.06 (150 robots) | ±0.07 | -0.17 .. +0.06 | 18.7 |
| pp | 403 | 0 | 84.17 | +0.50 (150 robots) | ±0.10 | +0.35 .. +0.65 | 31.6 |

APS = mean difference over the robots read x 156 panel robots / 1217 pairings.
A/A: aa - c -0.53 pts over 150 robots; 1% band ±0.58 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2019 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24 arms c aa pq rb` | halt | ok | 25.2 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7341 battles unrun (about 5.0 h); every battle already fought is kept and a rerun resumes from it.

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
```
