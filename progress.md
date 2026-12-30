# Queue pc-aps-check8: progress

Updated 2026-12-30 01:32:58 PC time (01:32 UTC), runner pid 51468.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 875 battles/h, about 0 min left (ends ~01:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.9, last 100 8.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.64 | - | - | - | 15.4 |
| bb | 62 | 0 | 83.18 | +0.32 (31 robots) | ±0.06 | +0.23 .. +0.41 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1064 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1051 h before this step started: check it is not stale

### census

**62 of 7272 battles** (1%), 0 failed. Running 4 min, 1056 battles/h, about 6.8 h left (ends ~08:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 45.3 overall, first 62 45.3, last 62 45.3; engine disables 32.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 20 | 0 | 96.65 | - | - | - | 50.8 |
| aa | 21 | 0 | 96.69 | +0.24 (15 robots) | ±0.52 | -0.56 .. +1.04 | 49.4 |
| m | 21 | 0 | 95.67 | -1.52 (15 robots) | ±1.12 | -3.24 .. +0.20 | 36.0 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.24 pts over 15 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 62 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | waiting | 41 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 1%) |

Stopping now would leave 7210 battles unrun (about 6.8 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:17:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
01:17:51 start prep
01:17:54 progress pushed to origin claude/pc-aps-check8-progress (every 15 min)
01:20:56 prep exit=0 in 184 s
01:20:56 start livematch
01:20:56 watching livematch: 3 stop rule(s)
01:21:52 progress livematch: 25/124 (20%) battles, 1598/h, ETA 4 min, 0 failed, skips 8.4/battle (last 100), bb +0.32
01:29:26 livematch exit=0 in 510 s
01:29:26 start census
01:29:26 watching census: 5 stop rule(s)
```
