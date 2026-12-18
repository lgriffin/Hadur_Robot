# Queue pc-flat1: progress

Updated 2026-12-18 10:51:08 PC time (10:51 UTC), runner pid 146068.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 881 battles/h, about 0 min left (ends ~10:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.4, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.41 | - | - | - | 12.1 |
| bb | 62 | 0 | 84.09 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 785 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 772 h before this step started: check it is not stale

### lock

**463 of 576 battles** (80%), 0 failed. Running 19 min, 1433 battles/h, about 5 min left (ends ~10:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.3 overall, first 100 22.6, last 100 17.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 118 | 0 | 70.84 | - | - | - | 16.2 |
| aa | 114 | 0 | 71.72 | +0.00 (6 robots) | ±0.00 | +0.00 .. +0.01 | 16.9 |
| pr | 115 | 0 | 76.57 | +0.03 (6 robots) | ±0.01 | +0.02 .. +0.04 | 27.4 |
| nm | 116 | 0 | 72.04 | +0.00 (6 robots) | ±0.01 | -0.00 .. +0.01 | 16.5 |

APS = mean difference over the robots read x 6 panel robots / 1217 pairings.
A/A: aa - c +0.88 pts over 6 robots; 1% band ±1.08 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 463 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 24` | halt | ok | 18.8 a battle over the last 24 (first 24: 22.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 113 battles unrun (about 5 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:20:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:20:51 start prep
10:20:54 progress pushed to origin claude/pc-flat1-progress (every 15 min)
10:23:19 prep exit=0 in 147 s
10:23:19 start livematch
10:23:19 watching livematch: 3 stop rule(s)
10:23:53 progress livematch: 11/124 (9%) battles, 1158/h, ETA 6 min, 0 failed, skips 7.9/battle (last 100), bb +0.15
10:31:45 livematch exit=0 in 506 s
10:31:45 start lock
10:31:45 watching lock: 4 stop rule(s)
```
