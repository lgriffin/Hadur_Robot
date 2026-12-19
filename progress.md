# Queue pc-aps-check5: progress

Updated 2026-12-19 12:31:24 PC time (12:31 UTC), runner pid 173784.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~12:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 5.8, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.28 | - | - | - | 11.2 |
| bb | 62 | 0 | 83.80 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 811 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 798 h before this step started: check it is not stale

### census

**75 of 7272 battles** (1%), 0 failed. Running 4 min, 1154 battles/h, about 6.2 h left (ends ~18:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 37.3 overall, first 75 37.3, last 75 37.3; engine disables 26.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 96.01 | - | - | - | 40.9 |
| aa | 27 | 0 | 97.29 | +1.10 (21 robots) | ±1.15 | -0.66 .. +2.86 | 35.2 |
| m | 24 | 0 | 96.13 | -0.07 (16 robots) | ±1.24 | -1.96 .. +1.82 | 36.0 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +1.10 pts over 21 robots; 1% band ±2.52 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 75 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | waiting | 51 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 1%) |

Stopping now would leave 7197 battles unrun (about 6.2 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:16:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:16:15 start prep
12:16:18 progress pushed to origin claude/pc-aps-check5-progress (every 15 min)
12:19:09 prep exit=0 in 173 s
12:19:09 start livematch
12:19:09 watching livematch: 3 stop rule(s)
12:19:17 progress livematch: 0/124 (0%) battles, 0 failed
12:27:30 livematch exit=0 in 500 s
12:27:30 start census
12:27:30 watching census: 5 stop rule(s)
```
