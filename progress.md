# Queue pc-aps-check10: progress

Updated 2027-01-01 09:14:54 PC time (09:14 UTC), runner pid 32164.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 7 min
- `census` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 7 min, 1041 battles/h, about 0 min left (ends ~08:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.7, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.59 | - | - | - | 12.3 |
| bb | 62 | 0 | 84.21 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1119 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1106 h before this step started: check it is not stale

### census

**656 of 7314 battles** (9%), 0 failed. Running 52 min, 760 battles/h, about 8.8 h left (ends ~18:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 44.5 overall, first 100 42.2, last 100 37.4; engine disables 308.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 216 | 0 | 96.34 | - | - | - | 46.7 |
| aa | 221 | 0 | 96.49 | +0.26 (201 robots) | ±0.37 | -0.32 .. +0.83 | 42.6 |
| m | 219 | 0 | 96.84 | +0.30 (200 robots) | ±0.41 | -0.32 .. +0.93 | 44.3 |

APS = mean difference over the robots read x 1219 panel robots / 1219 pairings.
A/A: aa - c +0.26 pts over 201 robots; 1% band ±0.80 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 656 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 200 over 400 arms c aa m` | halt | ok | 44.6 a battle over the last 400 (first 400: 46.1) |
| `skips 80 over 400 rise 2 arms c aa m` | halt | ok | 44.6 a battle over the last 400 (first 400: 46.1), trips at 80+ and 2x the first |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 9%) |

Stopping now would leave 6658 battles unrun (about 8.8 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:14:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
08:14:24 start prep
08:14:27 progress pushed to origin claude/pc-aps-check10-progress (every 15 min)
08:15:18 prep exit=0 in 54 s
08:15:18 start livematch
08:15:18 watching livematch: 3 stop rule(s)
08:15:24 progress livematch: 0/124 (0%) battles, 0 failed
08:22:27 livematch exit=0 in 428 s
08:22:27 start census
08:22:27 watching census: 6 stop rule(s)
08:45:40 progress census: 291/7314 (4%) battles, 752/h, ETA 9.3 h, 0 failed, skips 51.5/battle (last 100), aa +0.49, m +0.65
```
