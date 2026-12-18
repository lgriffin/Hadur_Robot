# Queue pc-pool-rebuild: progress

Updated 2026-12-18 12:00:48 PC time (12:00 UTC), runner pid 121224.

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

**544 of 9360 battles** (6%), 0 failed. Running 18 min, 1767 battles/h, about 5.0 h left (ends ~17:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.9 overall, first 100 22.6, last 100 24.4; engine disables 35.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 110 | 0 | 82.06 | - | - | - | 18.5 |
| aa | 108 | 0 | 80.93 | -0.16 (78 robots) | ±0.11 | -0.33 .. +0.01 | 17.2 |
| pq | 110 | 0 | 85.06 | +0.45 (78 robots) | ±0.14 | +0.23 .. +0.67 | 33.6 |
| rb | 108 | 0 | 81.22 | -0.05 (77 robots) | ±0.10 | -0.20 .. +0.10 | 19.8 |
| pp | 108 | 0 | 85.33 | +0.48 (78 robots) | ±0.14 | +0.27 .. +0.70 | 35.3 |

APS = mean difference over the robots read x 156 panel robots / 1217 pairings.
A/A: aa - c -1.26 pts over 78 robots; 1% band ±1.12 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 544 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24 arms c aa pq rb` | halt | ok | 21.6 a battle over the last 24 (first 24: 21.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8816 battles unrun (about 5.0 h); every battle already fought is kept and a rerun resumes from it.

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
