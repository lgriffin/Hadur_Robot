# Queue pc-locks86: progress

Updated 2026-12-16 08:56:11 PC time (08:56 UTC), runner pid 140892.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-cf` pending
- `lock-ed` pending
- `lock-sfi` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 876 battles/h, about 0 min left (ends ~08:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.7, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.31 | - | - | - | 10.7 |
| bb | 62 | 0 | 83.79 | +0.34 (31 robots) | ±0.06 | +0.24 .. +0.44 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 735 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 722 h before this step started: check it is not stale

### lock

**792 of 1344 battles** (59%), 0 failed. Running 18 min, 2571 battles/h, about 13 min left (ends ~09:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.8, last 100 10.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 399 | 0 | 80.78 | - | - | - | 10.8 |
| aa | 393 | 0 | 80.36 | -0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 10.9 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c -0.41 pts over 14 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 792 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.3 a battle over the last 24 (first 24: 13.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 552 battles unrun (about 13 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:25:52 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:25:52 start prep
08:25:54 progress pushed to origin claude/pc-locks86-progress (every 15 min)
08:29:12 prep exit=0 in 200 s
08:29:12 start livematch
08:29:12 watching livematch: 3 stop rule(s)
08:29:54 progress livematch: 19/124 (15%) battles, 1617/h, ETA 4 min, 0 failed, skips 5.8/battle (last 100), bb +0.21
08:37:41 livematch exit=0 in 509 s
08:37:41 start lock
08:37:41 watching lock: 4 stop rule(s)
```
