# Queue pc-glide-3: progress

Updated 2027-01-02 06:32:07 PC time (06:32 UTC), runner pid 54928.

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

**431 of 432 battles** (100%), 0 failed. Running 37 min, 668 battles/h, about 0 min left (ends ~06:32 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.4 overall, first 100 14.2, last 100 12.9; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 144 | 0 | 80.73 | - | - | - | 13.3 |
| aa | 143 | 0 | 81.38 | +0.66 (6 robots) | ±0.53 | -0.16 .. +1.48 | 13.3 |
| gh | 144 | 0 | 87.95 | +6.90 (6 robots) | ±3.47 | +1.59 .. +12.21 | 13.7 |

APS = mean difference over the robots read x 6 panel robots / 6 pairings.
A/A: aa - c +0.66 pts over 6 robots; 1% band ±0.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 431 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms gh` | halt | ok | 13.4 a battle over the last 100 (first 100: 14.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
06:10:57 progress scan: 202/432 (47%) battles, 750/h, ETA 18 min, 0 failed, skips 13.5/battle (last 100), aa +1.36, gh +6.51
```
