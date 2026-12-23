# Queue pc-lines-x: progress

Updated 2026-12-23 15:49:11 PC time (15:49 UTC), runner pid 181432.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1100 battles/h, about 0 min left (ends ~15:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 6.7, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.65 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.09 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 910 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 897 h before this step started: check it is not stale

### scan

**911 of 936 battles** (97%), 0 failed. Running 11 min, 5009 battles/h, about 0 min left (ends ~15:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.4 overall, first 100 17.3, last 100 15.4; engine disables 20.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 305 | 0 | 96.02 | - | - | - | 16.1 |
| aa | 302 | 0 | 96.00 | -0.02 (13 robots) | ±0.39 | -0.62 .. +0.57 | 16.8 |
| ln | 304 | 0 | 97.32 | +1.31 (13 robots) | ±0.47 | +0.59 .. +2.03 | 19.1 |

APS = mean difference over the robots read x 13 panel robots / 13 pairings.
A/A: aa - c -0.02 pts over 13 robots; 1% band ±0.67 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 911 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 17.6 a battle over the last 24 (first 24: 19.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 25 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:22:59 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
15:22:59 start prep
15:23:02 progress pushed to origin claude/pc-lines-x-progress (every 15 min)
15:24:44 prep exit=0 in 104 s
15:24:44 start livematch
15:24:44 watching livematch: 3 stop rule(s)
15:25:00 progress livematch: 4/248 (2%) battles, 892/h, ETA 16 min, 0 failed, skips 0.2/battle (last 100)
15:38:16 livematch exit=0 in 811 s
15:38:16 start scan
15:38:16 watching scan: 4 stop rule(s)
```
