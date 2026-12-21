# Queue pc-squirrel-idle: progress

Updated 2026-12-21 14:13:40 PC time (14:13 UTC), runner pid 165732.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1065 battles/h, about 0 min left (ends ~14:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.3, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.31 | - | - | - | 12.0 |
| bb | 124 | 0 | 83.70 | +0.37 (31 robots) | ±0.07 | +0.27 .. +0.47 | 2.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 860 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 847 h before this step started: check it is not stale

### scan

**64 of 72 battles** (89%), 0 failed. Running 1 min, 2719 battles/h, about 0 min left (ends ~14:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.0 overall, first 64 17.0, last 64 17.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 20 | 0 | 95.22 | - | - | - | 17.6 |
| aa | 22 | 0 | 95.02 | -0.21 (1 robots) | - | - | 16.3 |
| si | 22 | 0 | 98.39 | +3.28 (1 robots) | - | - | 17.2 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.21 pts over 1 robots; 1% band ±2.55 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.7 a battle over the last 24 (first 24: 21.1) |
| `skips 60 over 24 arms si` | halt | waiting | 22 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:56:31 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:56:31 start prep
13:56:34 progress pushed to origin claude/pc-squirrel-idle-progress (every 15 min)
13:58:17 prep exit=0 in 105 s
13:58:17 start livematch
13:58:17 watching livematch: 3 stop rule(s)
13:58:32 progress livematch: 3/248 (1%) battles, 716/h, ETA 21 min, 0 failed, skips 0.0/battle (last 100)
14:12:15 livematch exit=0 in 838 s
14:12:15 start scan
14:12:15 watching scan: 5 stop rule(s)
```
