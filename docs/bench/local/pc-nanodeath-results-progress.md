# Queue pc-nanodeath: progress

Updated 2026-12-14 11:02:50 PC time (11:02 UTC), runner pid 136248.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1054 battles/h, about 0 min left (ends ~11:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.7, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.98 | - | - | - | 11.3 |
| bb | 124 | 0 | 84.10 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 689 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 676 h before this step started: check it is not stale

### scan

**32 of 144 battles** (22%), 0 failed. Running 0 min, 6027 battles/h, about 1 min left (ends ~11:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.0 overall, first 32 18.0, last 32 18.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 12 | 0 | 84.27 | - | - | - | 17.3 |
| aa | 11 | 0 | 84.79 | +0.52 (1 robots) | - | - | 18.3 |
| rn | 9 | 0 | 86.38 | +1.86 (1 robots) | - | - | 18.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.52 pts over 1 robots; 1% band ±3.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 32 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 17.5 a battle over the last 24 (first 24: 18.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 112 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:46:41 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:46:41 start prep
10:46:43 progress pushed to origin claude/pc-nanodeath-progress (every 15 min)
10:48:23 prep exit=0 in 102 s
10:48:23 start livematch
10:48:23 watching livematch: 3 stop rule(s)
10:48:42 progress livematch: 4/248 (2%) battles, 753/h, ETA 19 min, 0 failed, skips 0.2/battle (last 100)
11:02:30 livematch exit=0 in 847 s
11:02:30 start scan
11:02:30 watching scan: 4 stop rule(s)
```
