# Queue pc-pool-rebuild: progress

Updated 2026-12-18 11:45:38 PC time (11:45 UTC), runner pid 121224.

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

**88 of 9360 battles** (1%), 0 failed. Running 3 min, 1593 battles/h, about 5.8 h left (ends ~17:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.8 overall, first 88 22.8, last 88 22.8; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 17 | 0 | 82.53 | - | - | - | 17.5 |
| aa | 18 | 0 | 80.74 | -0.14 (14 robots) | ±0.24 | -0.51 .. +0.23 | 15.7 |
| pq | 16 | 0 | 88.52 | +0.49 (11 robots) | ±0.32 | +0.01 .. +0.98 | 33.2 |
| rb | 19 | 0 | 81.25 | +0.18 (13 robots) | ±0.19 | -0.11 .. +0.47 | 22.4 |
| pp | 18 | 0 | 85.71 | +0.66 (12 robots) | ±0.46 | -0.04 .. +1.36 | 26.2 |

APS = mean difference over the robots read x 156 panel robots / 1217 pairings.
A/A: aa - c -1.09 pts over 14 robots; 1% band ±3.12 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 88 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24 arms c aa pq rb` | halt | ok | 16.4 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9272 battles unrun (about 5.8 h); every battle already fought is kept and a rerun resumes from it.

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
```
