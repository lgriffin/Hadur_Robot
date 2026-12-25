# Queue pc-lines-zg: progress

Updated 2026-12-25 19:32:33 PC time (19:32 UTC), runner pid 209924.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1060 battles/h, about 0 min left (ends ~19:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.5 overall, first 100 6.8, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.90 | - | - | - | 12.3 |
| bb | 124 | 0 | 84.37 | +0.37 (31 robots) | ±0.05 | +0.29 .. +0.45 | 2.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 961 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 948 h before this step started: check it is not stale

### scan

**131 of 144 battles** (91%), 0 failed. Running 29 min, 267 battles/h, about 3 min left (ends ~19:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.2 overall, first 100 13.4, last 100 13.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 45 | 0 | 94.49 | - | - | - | 13.4 |
| aa | 43 | 0 | 94.87 | +0.37 (2 robots) | ±0.94 | -1.07 .. +1.81 | 12.3 |
| ln | 43 | 0 | 95.94 | +1.27 (2 robots) | ±1.55 | -1.09 .. +3.64 | 13.8 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.37 pts over 2 robots; 1% band ±1.76 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 131 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 13.0 a battle over the last 24 (first 24: 14.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 13 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:47:03 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:47:03 start prep
18:47:06 progress pushed to origin claude/pc-lines-zg-progress (every 15 min)
18:49:03 prep exit=0 in 119 s
18:49:03 start livematch
18:49:03 watching livematch: 3 stop rule(s)
18:49:04 progress livematch: 0/248 (0%) battles, 0 failed
19:03:06 livematch exit=0 in 842 s
19:03:06 start scan
19:03:06 watching scan: 4 stop rule(s)
19:19:24 progress scan: 59/144 (41%) battles, 217/h, ETA 23 min, 0 failed, skips 13.9/battle (last 100), aa +0.55, ln +1.25
```
