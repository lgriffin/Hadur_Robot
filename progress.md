# Queue pc-glide-2: progress

Updated 2027-01-01 05:42:30 PC time (05:42 UTC), runner pid 19708.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1026 battles/h, about 0 min left (ends ~05:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.5, last 100 8.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.41 | - | - | - | 12.6 |
| bb | 124 | 0 | 83.91 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1116 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1103 h before this step started: check it is not stale

### scan

**193 of 648 battles** (30%), 0 failed. Running 14 min, 841 battles/h, about 32 min left (ends ~06:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.4 overall, first 100 14.6, last 100 12.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 64 | 0 | 77.19 | - | - | - | 13.3 |
| aa | 65 | 0 | 77.07 | -0.12 (9 robots) | ±0.77 | -1.30 .. +1.06 | 13.2 |
| gl | 64 | 0 | 85.63 | +8.52 (9 robots) | ±3.55 | +3.08 .. +13.96 | 13.8 |

APS = mean difference over the robots read x 9 panel robots / 9 pairings.
A/A: aa - c -0.12 pts over 9 robots; 1% band ±1.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 193 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms gl` | halt | waiting | 64 of 100 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 455 battles unrun (about 32 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:12:16 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
05:12:16 start prep
05:12:18 progress pushed to origin claude/pc-glide-2-progress (every 15 min)
05:14:14 prep exit=0 in 117 s
05:14:14 start livematch
05:14:14 watching livematch: 3 stop rule(s)
05:14:17 progress livematch: 0/248 (0%) battles, 0 failed
05:28:44 livematch exit=0 in 870 s
05:28:44 start scan
05:28:44 watching scan: 4 stop rule(s)
```
