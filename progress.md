# Queue pc-locks47: progress

Updated 2026-12-02 16:18:49 PC time (16:18 UTC), runner pid 15612.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-pmx` pending
- `lock-zl` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 927 battles/h, about 0 min left (ends ~16:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 4.9, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.27 | - | - | - | 10.0 |
| bb | 62 | 0 | 84.17 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.47 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 406 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 393 h before this step started: check it is not stale

### lock

**208 of 1344 battles** (15%), 0 failed. Running 5 min, 2608 battles/h, about 26 min left (ends ~16:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.2 overall, first 100 11.8, last 100 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 106 | 0 | 80.42 | - | - | - | 11.2 |
| aa | 102 | 0 | 80.79 | +0.00 (14 robots) | ±0.01 | -0.02 .. +0.03 | 11.2 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.36 pts over 14 robots; 1% band ±1.15 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 208 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.1 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1136 battles unrun (about 26 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:03:40 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:03:40 start prep
16:03:43 progress pushed to origin claude/pc-locks47-progress (every 15 min)
16:06:00 prep exit=0 in 139 s
16:06:00 start livematch
16:06:00 watching livematch: 3 stop rule(s)
16:06:41 progress livematch: 19/124 (15%) battles, 1656/h, ETA 4 min, 0 failed, skips 5.4/battle (last 100), bb +0.15
16:14:01 livematch exit=0 in 481 s
16:14:01 start lock
16:14:01 watching lock: 4 stop rule(s)
```
