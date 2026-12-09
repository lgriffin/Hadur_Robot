# Queue pc-locks63: progress

Updated 2026-12-09 15:24:10 PC time (15:24 UTC), runner pid 131456.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-fa8` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 822 battles/h, about 0 min left (ends ~15:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.7 overall, first 100 3.0, last 100 2.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.16 | - | - | - | 5.3 |
| bb | 62 | 0 | 84.23 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.46 | 0.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 573 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 560 h before this step started: check it is not stale

### lock

**799 of 1152 battles** (69%), 0 failed. Running 19 min, 2490 battles/h, about 9 min left (ends ~15:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.1 overall, first 100 4.1, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 402 | 0 | 79.31 | - | - | - | 5.2 |
| aa | 397 | 0 | 79.16 | -0.00 (12 robots) | ±0.01 | -0.01 .. +0.01 | 5.1 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.15 pts over 12 robots; 1% band ±0.58 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 799 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 5.8 a battle over the last 24 (first 24: 2.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 353 battles unrun (about 9 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:53:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:53:51 start prep
14:53:54 progress pushed to origin claude/pc-locks63-progress (every 15 min)
14:55:52 prep exit=0 in 121 s
14:55:52 start livematch
14:55:52 watching livematch: 3 stop rule(s)
14:56:52 progress livematch: 30/124 (24%) battles, 1788/h, ETA 3 min, 0 failed, skips 5.0/battle (last 100), bb +0.15
15:04:55 livematch exit=0 in 542 s
15:04:55 start lock
15:04:55 watching lock: 4 stop rule(s)
```
