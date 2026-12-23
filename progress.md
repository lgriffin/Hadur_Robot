# Queue pc-grande: progress

Updated 2026-12-23 17:40:56 PC time (17:40 UTC), runner pid 164576.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 857 battles/h, about 0 min left (ends ~17:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 6.0, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.56 | - | - | - | 10.9 |
| bb | 62 | 0 | 83.98 | +0.34 (31 robots) | ±0.08 | +0.22 .. +0.46 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 912 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 899 h before this step started: check it is not stale

### lock

**33 of 192 battles** (17%), 0 failed. Running 4 min, 523 battles/h, about 18 min left (ends ~17:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.2 overall, first 33 19.2, last 33 19.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 5 | 0 | 61.35 | - | - | - | 20.0 |
| aa | 9 | 0 | 61.88 | +0.00 (1 robots) | - | - | 17.0 |
| gp | 10 | 0 | 76.12 | +0.01 (1 robots) | - | - | 19.5 |
| gm | 9 | 0 | 69.10 | +0.01 (1 robots) | - | - | 20.6 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.
A/A: aa - c +0.53 pts over 1 robots; 1% band ±4.60 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 33 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 18.4 a battle over the last 24 (first 24: 19.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 159 battles unrun (about 18 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:25:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
17:25:48 start prep
17:25:50 progress pushed to origin claude/pc-grande-progress (every 15 min)
17:28:28 prep exit=0 in 159 s
17:28:28 start livematch
17:28:28 watching livematch: 3 stop rule(s)
17:28:50 progress livematch: 3/124 (2%) battles, 488/h, ETA 15 min, 0 failed, skips 4.7/battle (last 100)
17:37:08 livematch exit=0 in 520 s
17:37:08 start lock
17:37:08 watching lock: 4 stop rule(s)
```
