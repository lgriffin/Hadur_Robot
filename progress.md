# Queue pc-aps-check4: progress

Updated 2026-12-14 16:32:49 PC time (16:32 UTC), runner pid 148820.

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

**383 of 7272 battles** (5%), 0 failed. Running 19 min, 1186 battles/h, about 5.8 h left (ends ~22:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 36.5 overall, first 100 35.5, last 100 38.1; engine disables 136.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 127 | 0 | 93.97 | - | - | - | 34.6 |
| aa | 128 | 0 | 93.50 | -0.25 (121 robots) | ±1.13 | -1.98 .. +1.47 | 36.6 |
| m | 128 | 0 | 94.01 | +0.30 (120 robots) | ±0.45 | -0.39 .. +0.99 | 38.4 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.26 pts over 121 robots; 1% band ±1.05 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 383 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 35.3 a battle over the last 200 (first 200: 35.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 5%) |

Stopping now would leave 6889 battles unrun (about 5.8 h); every battle already fought is kept and a rerun resumes from it.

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
```
