# Queue pc-locks84: progress

Updated 2026-12-15 19:17:21 PC time (19:17 UTC), runner pid 160568.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-md` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 864 battles/h, about 0 min left (ends ~18:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.7, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.89 | - | - | - | 10.6 |
| bb | 62 | 0 | 84.82 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.49 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 721 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 708 h before this step started: check it is not stale

### lock

**748 of 1152 battles** (65%), 0 failed. Running 20 min, 2245 battles/h, about 11 min left (ends ~19:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.4 overall, first 100 11.2, last 100 11.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 373 | 0 | 79.80 | - | - | - | 10.5 |
| aa | 375 | 0 | 79.79 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.01 | 10.3 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.01 pts over 12 robots; 1% band ±0.60 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 748 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.8 a battle over the last 24 (first 24: 12.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 404 battles unrun (about 11 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:47:04 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:47:04 start prep
18:47:07 progress pushed to origin claude/pc-locks84-progress (every 15 min)
18:48:45 prep exit=0 in 100 s
18:48:45 start livematch
18:48:45 watching livematch: 3 stop rule(s)
18:49:05 progress livematch: 3/124 (2%) battles, 536/h, ETA 14 min, 0 failed, skips 4.3/battle (last 100)
18:57:22 livematch exit=0 in 516 s
18:57:22 start lock
18:57:22 watching lock: 4 stop rule(s)
```
