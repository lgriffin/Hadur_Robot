# Queue pc-glide-3: progress

Updated 2027-01-02 06:08:56 PC time (06:08 UTC), runner pid 54928.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1050 battles/h, about 0 min left (ends ~05:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 7.2, last 100 8.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.61 | - | - | - | 13.1 |
| bb | 124 | 0 | 83.91 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.43 | 2.8 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1140 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1127 h before this step started: check it is not stale

### scan

**176 of 432 battles** (41%), 0 failed. Running 14 min, 746 battles/h, about 21 min left (ends ~06:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.9 overall, first 100 14.2, last 100 13.4; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 55 | 0 | 80.21 | - | - | - | 14.3 |
| aa | 62 | 0 | 81.68 | +1.47 (6 robots) | ±1.01 | -0.07 .. +3.01 | 13.5 |
| gh | 59 | 0 | 87.29 | +6.24 (6 robots) | ±2.88 | +1.84 .. +10.65 | 14.0 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c +1.47 pts over 6 robots; 1% band ±1.53 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 176 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms gh` | halt | waiting | 59 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 256 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:38:42 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
05:38:42 start prep
05:38:44 progress pushed to origin claude/pc-glide-3-progress (every 15 min)
05:40:37 prep exit=0 in 115 s
05:40:37 start livematch
05:40:37 watching livematch: 3 stop rule(s)
05:40:43 progress livematch: 0/248 (0%) battles, 0 failed
05:54:47 livematch exit=0 in 850 s
05:54:47 start scan
05:54:47 watching scan: 4 stop rule(s)
```
