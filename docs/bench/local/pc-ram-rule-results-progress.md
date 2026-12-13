# Queue pc-ram-rule: progress

Updated 2026-12-13 14:30:50 PC time (14:30 UTC), runner pid 17680.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 4 min
- `read` running
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1053 battles/h, about 0 min left (ends ~14:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.8, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.74 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.78 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.42 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 668 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 655 h before this step started: check it is not stale

### scan

**648 of 648 battles** (100%), 0 failed. Running 4 min, 9064 battles/h, about 0 min left (ends ~14:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 16.7, last 100 14.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 216 | 0 | 82.04 | - | - | - | 15.6 |
| aa | 216 | 0 | 81.89 | -0.14 (9 robots) | ±0.32 | -0.63 .. +0.35 | 15.8 |
| rb | 216 | 0 | 83.19 | +1.22 (9 robots) | ±0.60 | +0.30 .. +2.14 | 15.4 |

APS = mean difference over the robots read x 9 panel robots / 9 pairings.
A/A: aa - c -0.14 pts over 9 robots; 1% band ±0.79 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 648 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.6 a battle over the last 24 (first 24: 20.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:09:40 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:09:40 start prep
14:09:42 progress pushed to origin claude/pc-ram-rule-progress (every 15 min)
14:11:34 prep exit=0 in 114 s
14:11:34 start livematch
14:11:34 watching livematch: 3 stop rule(s)
14:11:41 progress livematch: 0/248 (0%) battles, 0 failed
14:25:42 livematch exit=0 in 847 s
14:25:42 start scan
14:25:42 watching scan: 4 stop rule(s)
14:29:59 scan exit=0 in 257 s
14:29:59 start read
```
