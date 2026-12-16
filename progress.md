# Queue pc-transplant-2: progress

Updated 2026-12-16 20:51:33 PC time (20:51 UTC), runner pid 192484.

- `prep` done, exit 0 in 13 min
- `livematch` done, exit 0 in 21 min
- `pilot` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed, 124 read back from an earlier run. Running 21 min, 354 battles/h, about 0 min left (ends ~20:40 PC time). Last battle 1 min ago.
Skipped turns a battle: 22.4 overall, first 100 18.1, last 100 26.9; engine disables 17.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.45 | - | - | - | 26.5 |
| bb | 124 | 0 | 83.96 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 747 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 734 h before this step started: check it is not stale

### pilot

**752 of 400 battles** (188%), 0 failed, 432 read back from an earlier run. Running 11 min, 1733 battles/h, about -12 min left (ends ~20:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.2 overall, first 100 36.5, last 100 37.9; engine disables 25.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 133 | 0 | 79.92 | - | - | - | 23.7 |
| aa | 135 | 0 | 79.44 | -0.14 (72 robots) | ±0.79 | -1.36 .. +1.07 | 24.7 |
| hp | 136 | 0 | 79.56 | +0.19 (72 robots) | ±0.81 | -1.05 .. +1.43 | 27.6 |
| bm | 135 | 1 | 76.93 | -2.56 (72 robots) | ±2.61 | -6.55 .. +1.43 | 34.2 |
| bb | 133 | 0 | 84.37 | +4.83 (72 robots) | ±1.76 | +2.14 .. +7.52 | 5.3 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c -0.14 pts over 72 robots; 1% band ±1.01 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 752 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave -352 battles unrun (about -12 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 734 h before this step started: check it is not stale

### Queue log (last lines)

```
20:06:04 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
20:06:04 start prep
20:06:48 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
20:19:26 prep exit=0 in 802 s
20:19:26 start livematch
20:19:26 watching livematch: 3 stop rule(s)
20:20:40 progress livematch: 124/248 (50%) battles, 0 failed, bb +0.34
20:40:26 livematch exit=0 in 1259 s
20:40:26 start pilot
20:40:26 watching pilot: 3 stop rule(s)
20:50:30 progress pilot: 733/400 (183%) battles, 1794/h, ETA -11 min, 0 failed, skips 38.8/battle (last 100), aa -0.26, hp +0.23, bm -2.22, bb +5.09
```
