# Queue pc-locks83: progress

Updated 2026-12-15 18:21:35 PC time (18:21 UTC), runner pid 149864.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-ce` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 870 battles/h, about 0 min left (ends ~18:16 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 6.0, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.78 | - | - | - | 10.6 |
| bb | 62 | 0 | 84.32 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 720 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 707 h before this step started: check it is not stale

### lock

**215 of 1152 battles** (19%), 0 failed. Running 5 min, 2615 battles/h, about 21 min left (ends ~18:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.0 overall, first 100 11.7, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 107 | 0 | 79.05 | - | - | - | 10.7 |
| aa | 108 | 0 | 79.34 | +0.00 (12 robots) | ±0.01 | -0.02 .. +0.02 | 11.2 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.29 pts over 12 robots; 1% band ±1.13 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 215 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 15.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 937 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:06:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:06:27 start prep
18:06:29 progress pushed to origin claude/pc-locks83-progress (every 15 min)
18:08:05 prep exit=0 in 98 s
18:08:05 start livematch
18:08:05 watching livematch: 3 stop rule(s)
18:08:27 progress livematch: 4/124 (3%) battles, 650/h, ETA 11 min, 0 failed, skips 5.2/battle (last 100)
18:16:38 livematch exit=0 in 513 s
18:16:38 start lock
18:16:38 watching lock: 4 stop rule(s)
```
