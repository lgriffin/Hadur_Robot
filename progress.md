# Queue pc-aps-check7: progress

Updated 2026-12-24 10:13:56 PC time (10:13 UTC), runner pid 164412.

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

**415 of 7272 battles** (6%), 0 failed. Running 19 min, 1332 battles/h, about 5.1 h left (ends ~15:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 42.2 overall, first 100 40.7, last 100 41.0; engine disables 179.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 137 | 0 | 95.86 | - | - | - | 40.1 |
| aa | 138 | 0 | 96.09 | +0.22 (127 robots) | ±0.44 | -0.45 .. +0.89 | 48.0 |
| m | 140 | 0 | 96.20 | +0.22 (127 robots) | ±0.35 | -0.31 .. +0.75 | 38.6 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.22 pts over 127 robots; 1% band ±1.00 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 415 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 43.9 a battle over the last 200 (first 200: 45.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 6%) |

Stopping now would leave 6857 battles unrun (about 5.1 h); every battle already fought is kept and a rerun resumes from it.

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
