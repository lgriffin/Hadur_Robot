# Queue pc-wall-rule: progress

Updated 2027-01-01 22:20:45 PC time (22:20 UTC), runner pid 48288.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `ordinary` pending
- `pick` pending
- `doubt` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1081 battles/h, about 0 min left (ends ~22:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.8 overall, first 100 10.8, last 100 8.7; engine disables 8.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.59 | - | - | - | 17.1 |
| bb | 124 | 0 | 83.38 | +0.33 (31 robots) | ±0.06 | +0.23 .. +0.42 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1132 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1119 h before this step started: check it is not stale

### scan

**423 of 3456 battles** (12%), 0 failed. Running 14 min, 1762 battles/h, about 1.7 h left (ends ~00:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 23.1 overall, first 100 24.8, last 100 19.9; engine disables 60.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 140 | 0 | 83.32 | - | - | - | 24.5 |
| aa | 139 | 0 | 82.52 | -0.58 (61 robots) | ±0.74 | -1.72 .. +0.56 | 23.3 |
| wr | 144 | 0 | 83.84 | +0.91 (61 robots) | ±0.62 | -0.04 .. +1.85 | 21.5 |

APS = mean difference over the robots read x 72 panel robots / 72 pairings.
A/A: aa - c -0.58 pts over 61 robots; 1% band ±1.00 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 423 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms wr` | halt | ok | 19.7 a battle over the last 100 (first 100: 22.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 3033 battles unrun (about 1.7 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:50:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:50:29 start prep
21:50:31 progress pushed to origin claude/pc-wall-rule-progress (every 15 min)
21:52:35 prep exit=0 in 125 s
21:52:35 start livematch
21:52:35 watching livematch: 3 stop rule(s)
21:53:30 progress livematch: 26/248 (10%) battles, 1691/h, ETA 8 min, 0 failed, skips 8.2/battle (last 100), bb +0.20
22:06:20 livematch exit=0 in 825 s
22:06:20 start scan
22:06:20 watching scan: 4 stop rule(s)
```
