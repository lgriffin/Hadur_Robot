# Queue pc-locks62: progress

Updated 2026-12-09 12:57:51 PC time (12:57 UTC), runner pid 49688.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` done, exit 0 in 15 min
- `stage` done, exit 0 in 0 min
- `lock-rv8` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 893 battles/h, about 0 min left (ends ~12:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.1 overall, first 100 5.7, last 100 6.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.02 | - | - | - | 11.1 |
| bb | 62 | 0 | 84.50 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 571 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 558 h before this step started: check it is not stale

### lock

**1536 of 1536 battles** (100%), 0 failed. Running 15 min, 6291 battles/h, about 0 min left (ends ~12:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.1 overall, first 100 16.7, last 100 14.5; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 768 | 0 | 93.19 | - | - | - | 15.0 |
| aa | 768 | 0 | 93.19 | -0.00 (16 robots) | ±0.00 | -0.00 .. +0.00 | 15.3 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.
A/A: aa - c -0.00 pts over 16 robots; 1% band ±0.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1536 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.4 a battle over the last 24 (first 24: 19.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### lock-rv8

**1344 of 1536 battles** (88%), 0 failed, 768 read back from an earlier run. Running 5 min, 6590 battles/h, about 2 min left (ends ~12:59 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.9 overall, first 100 16.7, last 100 15.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 768 | 0 | 93.19 | - | - | - | 15.0 |
| rv8 | 576 | 0 | 96.27 | +0.04 (16 robots) | ±0.01 | +0.02 .. +0.06 | 15.9 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1344 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.2 a battle over the last 24 (first 24: 19.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 192 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:27:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:27:36 start prep
12:27:38 progress pushed to origin claude/pc-locks62-progress (every 15 min)
12:29:28 prep exit=0 in 111 s
12:29:28 start livematch
12:29:28 watching livematch: 3 stop rule(s)
12:29:37 progress livematch: 0/124 (0%) battles, 0 failed
12:37:48 livematch exit=0 in 499 s
12:37:48 start lock
12:37:48 watching lock: 4 stop rule(s)
12:52:27 lock exit=0 in 879 s
12:52:27 start stage
12:52:36 stage exit=0 in 8 s
12:52:36 start lock-rv8
12:52:36 watching lock-rv8: 4 stop rule(s)
```
