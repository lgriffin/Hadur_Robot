# Queue pc-aps-check3: progress

Updated 2026-12-09 04:52:30 PC time (04:52 UTC), runner pid 124988.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 927 battles/h, about 0 min left (ends ~04:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.3, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.88 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.33 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.44 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 562 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 549 h before this step started: check it is not stale

### census

**1132 of 7272 battles** (16%), 0 failed. Running 51 min, 1294 battles/h, about 4.7 h left (ends ~09:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 35.5 overall, first 100 35.1, last 100 33.9; engine disables 329.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 377 | 0 | 93.88 | - | - | - | 33.7 |
| aa | 378 | 0 | 93.85 | -0.05 (340 robots) | ±0.34 | -0.58 .. +0.48 | 36.9 |
| m | 377 | 0 | 94.46 | +0.59 (339 robots) | ±0.35 | +0.06 .. +1.12 | 35.9 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.05 pts over 340 robots; 1% band ±0.60 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1132 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 32.5 a battle over the last 200 (first 200: 36.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 16%) |

Stopping now would leave 6140 battles unrun (about 4.7 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:51:53 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:51:53 start prep
03:51:56 progress pushed to origin claude/pc-aps-check3-progress (every 15 min)
03:53:40 prep exit=0 in 106 s
03:53:40 start livematch
03:53:40 watching livematch: 3 stop rule(s)
03:53:55 progress livematch: 2/124 (2%) battles, 475/h, ETA 15 min, 0 failed, skips 1.0/battle (last 100)
04:01:41 livematch exit=0 in 481 s
04:01:41 start census
04:01:41 watching census: 5 stop rule(s)
04:24:15 progress census: 529/7272 (7%) battles, 1409/h, ETA 4.8 h, 0 failed, skips 30.2/battle (last 100), aa +0.28, m +0.67
```
