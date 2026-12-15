# Queue pc-locks77: progress

Updated 2026-12-15 01:21:33 PC time (01:21 UTC), runner pid 147760.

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

**745 of 1248 battles** (60%), 0 failed. Running 20 min, 2231 battles/h, about 14 min left (ends ~01:35 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.1, last 100 10.7; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 372 | 0 | 76.00 | - | - | - | 10.8 |
| aa | 373 | 0 | 76.27 | +0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 10.9 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.27 pts over 13 robots; 1% band ±0.60 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 745 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.7 a battle over the last 24 (first 24: 13.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 503 battles unrun (about 14 min); every battle already fought is kept and a rerun resumes from it.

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
