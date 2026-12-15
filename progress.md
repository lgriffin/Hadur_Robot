# Queue pc-locks82: progress

Updated 2026-12-15 17:53:32 PC time (17:53 UTC), runner pid 164036.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-cp` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~17:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.92 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.20 | +0.34 (31 robots) | ±0.08 | +0.22 .. +0.46 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 720 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 707 h before this step started: check it is not stale

### lock

**776 of 1152 battles** (67%), 0 failed. Running 20 min, 2315 battles/h, about 10 min left (ends ~18:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.6 overall, first 100 11.5, last 100 11.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 390 | 0 | 79.31 | - | - | - | 10.6 |
| aa | 386 | 0 | 78.93 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.00 | 10.7 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.38 pts over 12 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 776 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 13.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 376 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:23:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
17:23:15 start prep
17:23:17 progress pushed to origin claude/pc-locks82-progress (every 15 min)
17:24:56 prep exit=0 in 101 s
17:24:56 start livematch
17:24:56 watching livematch: 3 stop rule(s)
17:25:15 progress livematch: 2/124 (2%) battles, 375/h, ETA 20 min, 0 failed, skips 0.5/battle (last 100)
17:33:25 livematch exit=0 in 509 s
17:33:25 start lock
17:33:25 watching lock: 4 stop rule(s)
```
