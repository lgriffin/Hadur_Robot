# Queue pc-locks76: progress

Updated 2026-12-13 10:28:30 PC time (10:28 UTC), runner pid 131468.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ho` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 883 battles/h, about 0 min left (ends ~10:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.1, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.04 | - | - | - | 11.1 |
| bb | 62 | 0 | 83.88 | +0.35 (31 robots) | ±0.08 | +0.24 .. +0.47 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 665 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 652 h before this step started: check it is not stale

### lock

**216 of 1248 battles** (17%), 0 failed. Running 5 min, 2627 battles/h, about 24 min left (ends ~10:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 12.3, last 100 10.8; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 107 | 0 | 78.05 | - | - | - | 11.4 |
| aa | 109 | 0 | 78.41 | +0.00 (13 robots) | ±0.01 | -0.01 .. +0.02 | 11.7 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.36 pts over 13 robots; 1% band ±1.12 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 216 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.5 a battle over the last 24 (first 24: 14.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1032 battles unrun (about 24 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:13:23 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:13:23 start prep
10:13:25 progress pushed to origin claude/pc-locks76-progress (every 15 min)
10:15:08 prep exit=0 in 105 s
10:15:08 start livematch
10:15:08 watching livematch: 3 stop rule(s)
10:15:23 progress livematch: 1/124 (1%) battles, 239/h, ETA 31 min, 0 failed, skips 0.0/battle (last 100)
10:23:34 livematch exit=0 in 505 s
10:23:34 start lock
10:23:34 watching lock: 4 stop rule(s)
```
