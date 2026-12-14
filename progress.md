# Queue pc-aps-check4: progress

Updated 2026-12-14 16:17:41 PC time (16:17 UTC), runner pid 148820.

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

**79 of 7272 battles** (1%), 0 failed. Running 4 min, 1112 battles/h, about 6.5 h left (ends ~22:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 36.6 overall, first 79 36.6, last 79 36.6; engine disables 26.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 94.80 | - | - | - | 33.7 |
| aa | 29 | 0 | 94.67 | +0.37 (21 robots) | ±1.85 | -2.46 .. +3.20 | 36.5 |
| m | 26 | 0 | 94.92 | -0.21 (16 robots) | ±0.63 | -1.17 .. +0.75 | 39.4 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.37 pts over 21 robots; 1% band ±2.55 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 79 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | waiting | 53 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 1%) |

Stopping now would leave 7193 battles unrun (about 6.5 h); every battle already fought is kept and a rerun resumes from it.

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
