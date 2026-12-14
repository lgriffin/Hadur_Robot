# Queue pc-aps-check4: progress

Updated 2026-12-14 17:03:07 PC time (17:03 UTC), runner pid 148820.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 908 battles/h, about 0 min left (ends ~16:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 6.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.11 | - | - | - | 11.9 |
| bb | 62 | 0 | 84.32 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.47 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 694 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 681 h before this step started: check it is not stale

### census

**914 of 7272 battles** (13%), 0 failed. Running 50 min, 1042 battles/h, about 6.1 h left (ends ~23:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 36.2 overall, first 100 35.5, last 100 37.4; engine disables 323.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 306 | 0 | 93.98 | - | - | - | 35.9 |
| aa | 305 | 0 | 93.97 | -0.03 (282 robots) | ±0.55 | -0.86 .. +0.81 | 36.0 |
| m | 303 | 0 | 94.08 | +0.14 (279 robots) | ±0.34 | -0.37 .. +0.65 | 36.8 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.03 pts over 282 robots; 1% band ±0.67 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 914 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 38.6 a battle over the last 200 (first 200: 35.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 13%) |

Stopping now would leave 6358 battles unrun (about 6.1 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:02:34 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:02:34 start prep
16:02:37 progress pushed to origin claude/pc-aps-check4-progress (every 15 min)
16:05:13 prep exit=0 in 159 s
16:05:13 start livematch
16:05:13 watching livematch: 3 stop rule(s)
16:05:35 progress livematch: 6/124 (5%) battles, 977/h, ETA 7 min, 0 failed, skips 7.2/battle (last 100)
16:13:24 livematch exit=0 in 491 s
16:13:24 start census
16:13:24 watching census: 5 stop rule(s)
16:35:48 progress census: 442/7272 (6%) battles, 1184/h, ETA 5.8 h, 0 failed, skips 34.3/battle (last 100), aa -0.33, m +0.13
```
