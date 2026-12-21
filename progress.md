# Queue pc-aps-check6: progress

Updated 2026-12-21 22:50:36 PC time (22:50 UTC), runner pid 184080.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 890 battles/h, about 0 min left (ends ~22:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 6.5, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.16 | - | - | - | 12.2 |
| bb | 62 | 0 | 83.10 | +0.33 (31 robots) | ±0.07 | +0.23 .. +0.43 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 869 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 856 h before this step started: check it is not stale

### census

**78 of 7272 battles** (1%), 0 failed. Running 4 min, 1209 battles/h, about 5.9 h left (ends ~04:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 42.4 overall, first 78 42.4, last 78 42.4; engine disables 33.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 28 | 0 | 95.56 | - | - | - | 32.1 |
| aa | 24 | 0 | 95.73 | -0.17 (22 robots) | ±0.74 | -1.31 .. +0.97 | 43.5 |
| m | 26 | 0 | 95.77 | +2.07 (16 robots) | ±2.20 | -1.29 .. +5.43 | 52.4 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.17 pts over 22 robots; 1% band ±2.49 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 78 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | waiting | 52 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 1%) |

Stopping now would leave 7194 battles unrun (about 5.9 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:35:28 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:35:28 start prep
22:35:31 progress pushed to origin claude/pc-aps-check6-progress (every 15 min)
22:38:22 prep exit=0 in 173 s
22:38:22 start livematch
22:38:22 watching livematch: 3 stop rule(s)
22:38:30 progress livematch: 0/124 (0%) battles, 0 failed
22:46:44 livematch exit=0 in 501 s
22:46:44 start census
22:46:44 watching census: 5 stop rule(s)
```
