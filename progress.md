# Queue pc-locks65: progress

Updated 2026-12-10 11:27:29 PC time (11:27 UTC), runner pid 59888.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-sg0` pending
- `lock-sy2k` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 976 battles/h, about 0 min left (ends ~11:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 5.9, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.86 | - | - | - | 11.5 |
| bb | 62 | 0 | 84.15 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.47 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 593 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 580 h before this step started: check it is not stale

### lock

**941 of 1248 battles** (75%), 0 failed. Running 20 min, 2780 battles/h, about 7 min left (ends ~11:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.8, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 470 | 0 | 80.75 | - | - | - | 10.8 |
| aa | 471 | 0 | 80.13 | -0.01 (13 robots) | ±0.01 | -0.02 .. +0.00 | 10.9 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.62 pts over 13 robots; 1% band ±0.54 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 941 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.3 a battle over the last 24 (first 24: 14.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 307 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:57:05 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:57:05 start prep
10:57:08 progress pushed to origin claude/pc-locks65-progress (every 15 min)
10:59:33 prep exit=0 in 147 s
10:59:33 start livematch
10:59:33 watching livematch: 3 stop rule(s)
11:00:07 progress livematch: 13/124 (10%) battles, 1361/h, ETA 5 min, 0 failed, skips 4.6/battle (last 100), bb +0.07
11:07:10 livematch exit=0 in 457 s
11:07:10 start lock
11:07:10 watching lock: 4 stop rule(s)
```
