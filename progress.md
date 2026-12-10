# Queue pc-locks66: progress

Updated 2026-12-10 11:53:33 PC time (11:53 UTC), runner pid 137524.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ah2` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 894 battles/h, about 0 min left (ends ~11:48 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.4, last 100 6.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.00 | - | - | - | 11.8 |
| bb | 62 | 0 | 83.13 | +0.31 (31 robots) | ±0.06 | +0.21 .. +0.40 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 594 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 581 h before this step started: check it is not stale

### lock

**224 of 1152 battles** (19%), 0 failed. Running 5 min, 2591 battles/h, about 21 min left (ends ~12:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 11.6, last 100 10.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 112 | 0 | 77.89 | - | - | - | 11.2 |
| aa | 112 | 0 | 77.99 | +0.00 (12 robots) | ±0.01 | -0.02 .. +0.02 | 11.2 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.10 pts over 12 robots; 1% band ±1.10 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 224 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.3 a battle over the last 24 (first 24: 12.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 928 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:38:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
11:38:22 start prep
11:38:25 progress pushed to origin claude/pc-locks66-progress (every 15 min)
11:40:02 prep exit=0 in 100 s
11:40:02 start livematch
11:40:02 watching livematch: 3 stop rule(s)
11:40:23 progress livematch: 4/124 (3%) battles, 680/h, ETA 11 min, 0 failed, skips 3.5/battle (last 100), bb +0.24
11:48:21 livematch exit=0 in 499 s
11:48:21 start lock
11:48:21 watching lock: 4 stop rule(s)
```
