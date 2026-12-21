# Queue pc-aps-check6: progress

Updated 2026-12-21 23:05:46 PC time (23:05 UTC), runner pid 184080.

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

**436 of 7272 battles** (6%), 0 failed. Running 19 min, 1375 battles/h, about 5.0 h left (ends ~04:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 39.2 overall, first 100 39.9, last 100 39.0; engine disables 164.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 146 | 0 | 94.35 | - | - | - | 38.5 |
| aa | 144 | 0 | 94.79 | +0.37 (140 robots) | ±0.44 | -0.31 .. +1.04 | 36.0 |
| m | 146 | 0 | 95.86 | +1.33 (137 robots) | ±0.74 | +0.19 .. +2.47 | 43.0 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c +0.37 pts over 140 robots; 1% band ±0.98 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 436 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 36.0 a battle over the last 200 (first 200: 37.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 6%) |

Stopping now would leave 6836 battles unrun (about 5.0 h); every battle already fought is kept and a rerun resumes from it.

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
