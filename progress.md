# Queue pc-locks43: progress

Updated 2026-11-30 09:01:54 PC time (09:01 UTC), runner pid 34276.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-x0` pending
- `lock-sfr` pending
- `lock-stp` pending
- `lock-zl` pending
- `lock-ty` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 919 battles/h, about 0 min left (ends ~08:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.0 overall, first 100 5.0, last 100 5.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.16 | - | - | - | 9.7 |
| bb | 62 | 0 | 84.58 | +0.39 (31 robots) | ±0.07 | +0.29 .. +0.50 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 351 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 338 h before this step started: check it is not stale

### lock

**877 of 1824 battles** (48%), 0 failed. Running 18 min, 2948 battles/h, about 19 min left (ends ~09:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 13.0, last 100 11.3; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 439 | 0 | 81.96 | - | - | - | 11.4 |
| aa | 438 | 0 | 81.63 | -0.01 (19 robots) | ±0.01 | -0.02 .. +0.01 | 11.7 |

APS = mean difference over the robots read x 19 panel robots / 1217 pairings.
A/A: aa - c -0.33 pts over 19 robots; 1% band ±0.56 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 877 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.5 a battle over the last 24 (first 24: 16.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 947 battles unrun (about 19 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:31:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:31:35 start prep
08:31:38 progress pushed to origin claude/pc-locks43-progress (every 15 min)
08:35:57 prep exit=0 in 261 s
08:35:57 start livematch
08:35:57 watching livematch: 3 stop rule(s)
08:36:37 progress livematch: 17/124 (14%) battles, 1521/h, ETA 4 min, 0 failed, skips 4.9/battle (last 100), bb +0.20
08:44:02 livematch exit=0 in 485 s
08:44:02 start lock
08:44:02 watching lock: 4 stop rule(s)
```
