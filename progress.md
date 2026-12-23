# Queue pc-dd16: progress

Updated 2026-12-23 12:41:47 PC time (12:41 UTC), runner pid 181400.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 870 battles/h, about 0 min left (ends ~12:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 5.8, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.70 | - | - | - | 10.6 |
| bb | 62 | 0 | 84.02 | +0.34 (31 robots) | ±0.07 | +0.23 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 907 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 894 h before this step started: check it is not stale

### lock

**28 of 384 battles** (7%), 0 failed. Running 4 min, 417 battles/h, about 51 min left (ends ~13:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.3 overall, first 28 10.3, last 28 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 7 | 0 | 46.25 | - | - | - | 7.0 |
| aa | 9 | 0 | 64.54 | +0.02 (1 robots) | - | - | 13.8 |
| dp | 8 | 0 | 52.69 | -0.00 (1 robots) | - | - | 9.5 |
| dc | 4 | 0 | 54.27 | -0.00 (1 robots) | - | - | 9.8 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.
A/A: aa - c +18.28 pts over 1 robots; 1% band ±4.16 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 28 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 10.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 356 battles unrun (about 51 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:26:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
12:26:38 start prep
12:26:41 progress pushed to origin claude/pc-dd16-progress (every 15 min)
12:29:12 prep exit=0 in 153 s
12:29:12 start livematch
12:29:12 watching livematch: 3 stop rule(s)
12:29:40 progress livematch: 9/124 (7%) battles, 1147/h, ETA 6 min, 0 failed, skips 9.0/battle (last 100), bb -0.08
12:37:45 livematch exit=0 in 513 s
12:37:45 start lock
12:37:45 watching lock: 4 stop rule(s)
```
