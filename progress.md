# Queue pc-locks62: progress

Updated 2026-12-09 12:42:44 PC time (12:42 UTC), runner pid 49688.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-rv8` pending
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

**524 of 1536 battles** (34%), 0 failed. Running 5 min, 6374 battles/h, about 10 min left (ends ~12:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.3 overall, first 100 16.7, last 100 14.8; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 261 | 0 | 93.27 | - | - | - | 15.1 |
| aa | 263 | 0 | 93.19 | -0.00 (16 robots) | ±0.00 | -0.01 .. +0.00 | 15.5 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.
A/A: aa - c -0.08 pts over 16 robots; 1% band ±0.72 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 524 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 15.0 a battle over the last 24 (first 24: 19.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1012 battles unrun (about 10 min); every battle already fought is kept and a rerun resumes from it.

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
```
