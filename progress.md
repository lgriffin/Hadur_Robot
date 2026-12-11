# Queue pc-ghost: progress

Updated 2026-12-11 10:53:56 PC time (10:53 UTC), runner pid 15156.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `bb` running
- `three` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 881 battles/h, about 0 min left (ends ~10:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.3, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.06 | - | - | - | 12.1 |
| bb | 62 | 0 | 83.73 | +0.32 (31 robots) | ±0.07 | +0.22 .. +0.42 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 617 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 604 h before this step started: check it is not stale

### bb

**6 of 144 battles** (4%), 0 failed. Running 4 min, 87 battles/h, about 1.6 h left (ends ~12:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.3 overall, first 6 11.3, last 6 11.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1 | 0 | 51.03 | - | - | - | 9.0 |
| aa | 1 | 0 | 42.40 | -8.63 (1 robots) | - | - | 7.0 |
| g1 | 4 | 0 | 72.56 | +25.85 (1 robots) | - | - | 13.0 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -8.63 pts over 1 robots; 1% band ±11.68 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 6 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 40 arms c` | halt | waiting | 1 of 40 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 138 battles unrun (about 1.6 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:38:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:38:48 start prep
10:38:51 progress pushed to origin claude/pc-ghost-progress (every 15 min)
10:41:21 prep exit=0 in 152 s
10:41:21 start livematch
10:41:21 watching livematch: 3 stop rule(s)
10:41:50 progress livematch: 15/124 (12%) battles, 1852/h, ETA 4 min, 0 failed, skips 6.3/battle (last 100), bb +0.12
10:49:48 livematch exit=0 in 506 s
10:49:48 start bb
10:49:48 watching bb: 4 stop rule(s)
```
