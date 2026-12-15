# Queue pc-locks81: progress

Updated 2026-12-15 16:51:34 PC time (16:51 UTC), runner pid 1428.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ce` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 878 battles/h, about 0 min left (ends ~16:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.1 overall, first 100 5.9, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.24 | - | - | - | 11.2 |
| bb | 62 | 0 | 84.04 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.43 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 719 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 706 h before this step started: check it is not stale

### lock

**159 of 1152 battles** (14%), 0 failed. Running 5 min, 1963 battles/h, about 30 min left (ends ~17:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.3, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 77 | 0 | 79.41 | - | - | - | 10.8 |
| aa | 82 | 0 | 78.52 | -0.01 (12 robots) | ±0.02 | -0.05 .. +0.03 | 11.0 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.88 pts over 12 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 159 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.2 a battle over the last 24 (first 24: 13.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 993 battles unrun (about 30 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:36:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:36:27 start prep
16:36:30 progress pushed to origin claude/pc-locks81-progress (every 15 min)
16:38:13 prep exit=0 in 106 s
16:38:13 start livematch
16:38:13 watching livematch: 3 stop rule(s)
16:38:28 progress livematch: 1/124 (1%) battles, 255/h, ETA 29 min, 0 failed, skips 0.0/battle (last 100)
16:46:42 livematch exit=0 in 508 s
16:46:42 start lock
16:46:42 watching lock: 4 stop rule(s)
```
