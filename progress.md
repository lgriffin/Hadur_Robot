# Queue pc-starve: progress

Updated 2026-12-08 04:09:57 PC time (04:09 UTC), runner pid 138108.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `pilot` done, exit 0 in 3 min
- `screen` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 924 battles/h, about 0 min left (ends ~03:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.5, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.04 | - | - | - | 10.6 |
| bb | 62 | 0 | 84.07 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.45 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 538 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 525 h before this step started: check it is not stale

### pilot

**64 of 64 battles** (100%), 0 failed. Running 3 min, 1202 battles/h, about 0 min left (ends ~03:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.3 overall, first 64 11.3, last 64 11.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 76.05 | - | - | - | 11.1 |
| aa | 16 | 0 | 74.93 | -1.12 (8 robots) | ±2.23 | -4.53 .. +2.29 | 11.1 |
| sv | 16 | 0 | 79.33 | +3.84 (8 robots) | ±10.17 | -11.72 .. +19.40 | 11.6 |
| svk | 16 | 0 | 84.89 | +9.40 (8 robots) | ±7.48 | -2.05 .. +20.85 | 11.4 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c -1.12 pts over 8 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### screen

**901 of 1590 battles** (57%), 0 failed. Running 17 min, 3248 battles/h, about 13 min left (ends ~04:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.2 overall, first 100 10.7, last 100 9.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 184 | 0 | 84.37 | - | - | - | 12.2 |
| aa | 179 | 0 | 84.49 | +0.12 (52 robots) | ±0.79 | -1.08 .. +1.32 | 12.4 |
| sv | 180 | 0 | 80.62 | -3.80 (52 robots) | ±2.54 | -7.69 .. +0.08 | 13.0 |
| svk | 182 | 0 | 83.73 | -1.09 (51 robots) | ±1.99 | -4.13 .. +1.95 | 13.0 |
| ru | 176 | 0 | 90.24 | +5.42 (51 robots) | ±1.84 | +2.60 .. +8.24 | 0.0 |

APS = mean difference over the robots read x 53 panel robots / 53 pairings.
A/A: aa - c +0.12 pts over 52 robots; 1% band ±0.87 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 901 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 11.9 a battle over the last 100 (first 100: 12.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 689 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm ru's jar opponents/rival.jar was built 62 h before this step started: check it is not stale

### Queue log (last lines)

```
03:39:37 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:39:37 start prep
03:39:40 progress pushed to origin claude/pc-starve-progress (every 15 min)
03:42:03 prep exit=0 in 146 s
03:42:03 start livematch
03:42:03 watching livematch: 3 stop rule(s)
03:42:39 progress livematch: 14/124 (11%) battles, 1430/h, ETA 5 min, 0 failed, skips 5.6/battle (last 100), bb +0.20
03:50:07 livematch exit=0 in 483 s
03:50:07 start pilot
03:50:07 watching pilot: 3 stop rule(s)
03:53:18 pilot exit=0 in 191 s
03:53:18 start screen
03:53:18 watching screen: 4 stop rule(s)
```
