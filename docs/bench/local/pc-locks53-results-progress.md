# Queue pc-locks53: progress

Updated 2026-12-06 17:37:14 PC time (17:37 UTC), runner pid 19952.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 11 min
- `stage` done, exit 0 in 0 min
- `lock-ta` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 955 battles/h, about 0 min left (ends ~17:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 100 4.8, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.95 | - | - | - | 9.5 |
| bb | 62 | 0 | 83.84 | +0.33 (31 robots) | ±0.07 | +0.23 .. +0.43 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 504 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 491 h before this step started: check it is not stale

### lock

**912 of 912 battles** (100%), 0 failed. Running 11 min, 4885 battles/h, about 0 min left (ends ~17:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.0 overall, first 100 14.0, last 100 12.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 456 | 0 | 97.58 | - | - | - | 13.1 |
| aa | 456 | 0 | 97.62 | +0.00 (19 robots) | ±0.00 | -0.01 .. +0.01 | 12.9 |

APS = mean difference over the robots read x 19 panel robots / 1217 pairings.
A/A: aa - c +0.03 pts over 19 robots; 1% band ±0.55 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 912 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.1 a battle over the last 24 (first 24: 18.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-ta

**898 of 912 battles** (98%), 0 failed, 456 read back from an earlier run. Running 5 min, 4900 battles/h, about 0 min left (ends ~17:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.1 overall, first 100 13.9, last 100 13.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 456 | 0 | 97.58 | - | - | - | 13.1 |
| ta | 442 | 0 | 97.99 | +0.01 (19 robots) | ±0.00 | -0.00 .. +0.01 | 13.1 |

APS = mean difference over the robots read x 19 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 898 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.1 a battle over the last 24 (first 24: 17.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 14 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
17:10:56 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
17:10:56 start prep
17:10:59 progress pushed to origin claude/pc-locks53-progress (every 15 min)
17:12:42 prep exit=0 in 106 s
17:12:42 start livematch
17:12:43 watching livematch: 3 stop rule(s)
17:12:58 progress livematch: 2/124 (2%) battles, 477/h, ETA 15 min, 0 failed, skips 1.0/battle (last 100)
17:20:30 livematch exit=0 in 467 s
17:20:30 start lock
17:20:30 watching lock: 4 stop rule(s)
17:31:42 lock exit=0 in 672 s
17:31:42 start stage
17:31:48 stage exit=0 in 6 s
17:31:48 start lock-ta
17:31:48 watching lock-ta: 4 stop rule(s)
```
