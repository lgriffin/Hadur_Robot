# Queue pc-ramrod: progress

Updated 2026-12-14 08:26:46 PC time (08:26 UTC), runner pid 138604.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1058 battles/h, about 0 min left (ends ~08:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.7 overall, first 100 7.5, last 100 6.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.58 | - | - | - | 11.9 |
| bb | 124 | 0 | 83.88 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 686 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 674 h before this step started: check it is not stale

### scan

**32 of 144 battles** (22%), 0 failed. Running 0 min, 5192 battles/h, about 1 min left (ends ~08:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.2 overall, first 32 19.2, last 32 19.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 7 | 0 | 78.69 | - | - | - | 16.6 |
| aa | 10 | 0 | 79.18 | +0.49 (1 robots) | - | - | 20.9 |
| rb | 15 | 0 | 80.91 | +1.93 (1 robots) | - | - | 19.4 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.49 pts over 1 robots; 1% band ±4.07 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 32 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 19.2 a battle over the last 24 (first 24: 19.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 112 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:10:37 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:10:37 start prep
08:10:40 progress pushed to origin claude/pc-ramrod-progress (every 15 min)
08:12:20 prep exit=0 in 102 s
08:12:20 start livematch
08:12:20 watching livematch: 3 stop rule(s)
08:12:38 progress livematch: 4/248 (2%) battles, 792/h, ETA 18 min, 0 failed, skips 0.2/battle (last 100)
08:26:23 livematch exit=0 in 843 s
08:26:23 start scan
08:26:23 watching scan: 4 stop rule(s)
```
