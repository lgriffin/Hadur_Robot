# Queue pc-locks77: progress

Updated 2026-12-15 01:06:22 PC time (01:06 UTC), runner pid 147760.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-fq` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 883 battles/h, about 0 min left (ends ~01:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.1, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.09 | - | - | - | 11.1 |
| bb | 62 | 0 | 84.65 | +0.37 (31 robots) | ±0.08 | +0.26 .. +0.49 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 703 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 690 h before this step started: check it is not stale

### lock

**159 of 1248 battles** (13%), 0 failed. Running 5 min, 1962 battles/h, about 33 min left (ends ~01:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 11.1, last 100 10.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 79 | 0 | 76.33 | - | - | - | 10.8 |
| aa | 80 | 0 | 76.89 | +0.01 (13 robots) | ±0.01 | -0.02 .. +0.03 | 10.6 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.56 pts over 13 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 159 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.9 a battle over the last 24 (first 24: 13.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1089 battles unrun (about 33 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:51:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:51:14 start prep
00:51:16 progress pushed to origin claude/pc-locks77-progress (every 15 min)
00:53:05 prep exit=0 in 110 s
00:53:05 start livematch
00:53:05 watching livematch: 3 stop rule(s)
00:53:15 progress livematch: 0/124 (0%) battles, 0 failed
01:01:30 livematch exit=0 in 505 s
01:01:30 start lock
01:01:30 watching lock: 4 stop rule(s)
```
