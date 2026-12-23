# Queue pc-dd16: progress

Updated 2026-12-23 12:56:54 PC time (12:56 UTC), runner pid 181400.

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

**167 of 384 battles** (43%), 0 failed. Running 19 min, 523 battles/h, about 25 min left (ends ~13:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.3 overall, first 100 9.3, last 100 9.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 41 | 0 | 48.90 | - | - | - | 9.0 |
| aa | 41 | 0 | 53.57 | +0.00 (1 robots) | - | - | 10.7 |
| dp | 42 | 0 | 51.87 | +0.00 (1 robots) | - | - | 8.8 |
| dc | 43 | 0 | 52.54 | +0.00 (1 robots) | - | - | 8.9 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.
A/A: aa - c +4.67 pts over 1 robots; 1% band ±1.82 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 167 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.5 a battle over the last 24 (first 24: 10.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 217 battles unrun (about 25 min); every battle already fought is kept and a rerun resumes from it.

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
