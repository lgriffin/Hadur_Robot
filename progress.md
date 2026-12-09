# Queue pc-locks64: progress

Updated 2026-12-09 18:25:47 PC time (18:25 UTC), runner pid 144300.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-rv8` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 917 battles/h, about 0 min left (ends ~18:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.5, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 68.88 | - | - | - | 10.9 |
| bb | 62 | 0 | 84.48 | +0.40 (31 robots) | ±0.07 | +0.29 .. +0.50 | 0.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 576 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 564 h before this step started: check it is not stale

### lock

**233 of 1152 battles** (20%), 0 failed. Running 5 min, 2672 battles/h, about 21 min left (ends ~18:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.9 overall, first 100 12.7, last 100 11.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 117 | 0 | 79.44 | - | - | - | 12.0 |
| aa | 116 | 0 | 79.94 | +0.00 (12 robots) | ±0.01 | -0.01 .. +0.02 | 11.8 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.50 pts over 12 robots; 1% band ±1.08 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 233 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.8 a battle over the last 24 (first 24: 16.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 919 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:10:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:10:36 start prep
18:10:39 progress pushed to origin claude/pc-locks64-progress (every 15 min)
18:12:26 prep exit=0 in 109 s
18:12:26 start livematch
18:12:26 watching livematch: 3 stop rule(s)
18:12:38 progress livematch: 1/124 (1%) battles, 297/h, ETA 25 min, 0 failed, skips 2.0/battle (last 100)
18:20:33 livematch exit=0 in 487 s
18:20:33 start lock
18:20:33 watching lock: 4 stop rule(s)
```
