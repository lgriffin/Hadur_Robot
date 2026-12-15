# Queue pc-locks79: progress

Updated 2026-12-15 13:43:44 PC time (13:43 UTC), runner pid 167112.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-ld` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 859 battles/h, about 0 min left (ends ~13:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 5.9, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.20 | - | - | - | 11.2 |
| bb | 62 | 0 | 83.76 | +0.32 (31 robots) | ±0.07 | +0.22 .. +0.42 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 716 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 703 h before this step started: check it is not stale

### lock

**160 of 1152 battles** (14%), 0 failed. Running 5 min, 2073 battles/h, about 29 min left (ends ~14:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 11.3, last 100 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 81 | 0 | 78.55 | - | - | - | 11.1 |
| aa | 79 | 0 | 78.55 | +0.00 (12 robots) | ±0.01 | -0.02 .. +0.02 | 11.3 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.00 pts over 12 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 160 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.8 a battle over the last 24 (first 24: 12.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 992 battles unrun (about 29 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:28:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:28:35 start prep
13:28:37 progress pushed to origin claude/pc-locks79-progress (every 15 min)
13:30:26 prep exit=0 in 111 s
13:30:26 start livematch
13:30:26 watching livematch: 3 stop rule(s)
13:30:36 progress livematch: 0/124 (0%) battles, 0 failed
13:39:06 livematch exit=0 in 519 s
13:39:06 start lock
13:39:06 watching lock: 4 stop rule(s)
```
