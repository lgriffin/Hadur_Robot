# Queue pc-cover-b: progress

Updated 2026-12-14 15:57:01 PC time (15:57 UTC), runner pid 81156.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1083 battles/h, about 0 min left (ends ~15:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.6, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.02 | - | - | - | 11.4 |
| bb | 124 | 0 | 83.98 | +0.36 (31 robots) | ±0.05 | +0.27 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 694 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 681 h before this step started: check it is not stale

### scan

**172 of 216 battles** (80%), 0 failed. Running 15 min, 698 battles/h, about 4 min left (ends ~16:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 11.4, last 100 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 60 | 0 | 65.58 | - | - | - | 11.3 |
| aa | 56 | 0 | 65.60 | +0.02 (3 robots) | ±2.28 | -3.47 .. +3.51 | 11.2 |
| cv | 56 | 0 | 68.04 | +2.49 (3 robots) | ±1.84 | -0.32 .. +5.30 | 10.8 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c +0.02 pts over 3 robots; 1% band ±1.53 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 172 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 12.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 44 battles unrun (about 4 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:26:47 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:26:47 start prep
15:26:50 progress pushed to origin claude/pc-cover-b-progress (every 15 min)
15:28:29 prep exit=0 in 101 s
15:28:29 start livematch
15:28:29 watching livematch: 3 stop rule(s)
15:28:48 progress livematch: 5/248 (2%) battles, 942/h, ETA 15 min, 0 failed, skips 0.4/battle (last 100)
15:42:14 livematch exit=0 in 824 s
15:42:14 start scan
15:42:14 watching scan: 4 stop rule(s)
```
