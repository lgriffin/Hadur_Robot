# Queue pc-range-read: progress

Updated 2026-12-13 23:00:47 PC time (23:00 UTC), runner pid 105476.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending
- `clean` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 966 battles/h, about 0 min left (ends ~22:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.4 overall, first 100 2.6, last 100 2.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.12 | - | - | - | 4.5 |
| bb | 124 | 0 | 83.21 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.43 | 0.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 677 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 664 h before this step started: check it is not stale

### scan

**373 of 6912 battles** (5%), 0 failed. Running 13 min, 1715 battles/h, about 3.8 h left (ends ~02:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.3 overall, first 100 1.3, last 100 0.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 82.86 | - | - | - | 2.1 |
| aa | 124 | 0 | 83.13 | +0.08 (85 robots) | ±0.77 | -1.10 .. +1.25 | 2.0 |
| bb | 125 | 0 | 86.41 | +3.01 (84 robots) | ±1.15 | +1.25 .. +4.77 | 0.0 |

APS = mean difference over the robots read x 192 panel robots / 192 pairings.
A/A: aa - c +0.08 pts over 85 robots; 1% band ±1.06 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 373 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 124 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6539 battles unrun (about 3.8 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 664 h before this step started: check it is not stale

### Queue log (last lines)

```
22:30:30 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:30:30 start prep
22:30:32 progress pushed to origin claude/pc-range-read-progress (every 15 min)
22:32:20 prep exit=0 in 110 s
22:32:20 start livematch
22:32:20 watching livematch: 3 stop rule(s)
22:32:31 progress livematch: 0/248 (0%) battles, 0 failed
22:47:44 livematch exit=0 in 924 s
22:47:44 start scan
22:47:44 watching scan: 4 stop rule(s)
```
