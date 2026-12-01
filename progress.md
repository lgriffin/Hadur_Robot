# Queue pc-locks46: progress

Updated 2026-12-01 22:38:28 PC time (22:38 UTC), runner pid 102916.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-pk` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 918 battles/h, about 0 min left (ends ~22:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 100 5.3, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.87 | - | - | - | 10.0 |
| bb | 62 | 0 | 84.74 | +0.38 (31 robots) | ±0.06 | +0.28 .. +0.47 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 389 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 376 h before this step started: check it is not stale

### lock

**237 of 1248 battles** (19%), 0 failed. Running 5 min, 2613 battles/h, about 23 min left (ends ~23:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 12.3, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 117 | 0 | 80.85 | - | - | - | 11.3 |
| aa | 120 | 0 | 79.97 | -0.01 (13 robots) | ±0.01 | -0.03 .. +0.01 | 11.1 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.89 pts over 13 robots; 1% band ±1.07 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 237 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.7 a battle over the last 24 (first 24: 13.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1011 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:23:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:23:20 start prep
22:23:22 progress pushed to origin claude/pc-locks46-progress (every 15 min)
22:24:55 prep exit=0 in 95 s
22:24:55 start livematch
22:24:55 watching livematch: 3 stop rule(s)
22:25:21 progress livematch: 10/124 (8%) battles, 1428/h, ETA 5 min, 0 failed, skips 5.8/battle (last 100), bb +0.08
22:33:02 livematch exit=0 in 486 s
22:33:02 start lock
22:33:02 watching lock: 4 stop rule(s)
```
