# Queue pc-aps-check7: progress

Updated 2026-12-24 09:58:48 PC time (09:58 UTC), runner pid 164412.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 883 battles/h, about 0 min left (ends ~09:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 6.8, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.56 | - | - | - | 12.5 |
| bb | 62 | 0 | 83.44 | +0.33 (31 robots) | ±0.06 | +0.23 .. +0.42 | 1.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 928 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 915 h before this step started: check it is not stale

### census

**72 of 7272 battles** (1%), 0 failed. Running 4 min, 1218 battles/h, about 5.9 h left (ends ~15:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 41.7 overall, first 72 41.7, last 72 41.7; engine disables 33.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 23 | 0 | 95.78 | - | - | - | 40.5 |
| aa | 24 | 0 | 95.69 | +0.02 (17 robots) | ±0.95 | -1.43 .. +1.47 | 50.3 |
| m | 25 | 0 | 96.17 | +0.81 (16 robots) | ±1.13 | -0.92 .. +2.54 | 34.5 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.02 pts over 17 robots; 1% band ±2.79 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | waiting | 47 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 1%) |

Stopping now would leave 7200 battles unrun (about 5.9 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:43:39 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
09:43:39 start prep
09:43:41 progress pushed to origin claude/pc-aps-check7-progress (every 15 min)
09:46:48 prep exit=0 in 189 s
09:46:48 start livematch
09:46:48 watching livematch: 3 stop rule(s)
09:47:41 progress livematch: 23/124 (19%) battles, 1578/h, ETA 4 min, 0 failed, skips 9.2/battle (last 100), bb +0.38
09:55:14 livematch exit=0 in 505 s
09:55:14 start census
09:55:14 watching census: 5 stop rule(s)
```
