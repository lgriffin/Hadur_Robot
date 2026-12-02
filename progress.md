# Queue pc-locks47: progress

Updated 2026-12-02 19:00:29 PC time (19:00 UTC), runner pid 113464.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-pmx` pending
- `lock-zl` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 914 battles/h, about 0 min left (ends ~18:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.2, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.30 | - | - | - | 10.2 |
| bb | 62 | 0 | 84.56 | +0.39 (31 robots) | ±0.07 | +0.29 .. +0.49 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 409 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 396 h before this step started: check it is not stale

### lock

**225 of 1344 battles** (17%), 0 failed. Running 5 min, 2901 battles/h, about 23 min left (ends ~19:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.1 overall, first 100 11.9, last 100 10.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 113 | 0 | 80.92 | - | - | - | 11.1 |
| aa | 112 | 0 | 80.25 | -0.01 (14 robots) | ±0.02 | -0.03 .. +0.02 | 11.1 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c -0.67 pts over 14 robots; 1% band ±1.10 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 225 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1119 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:45:55 lock-zl exit=0 in 55 s
16:45:55 start gate
16:45:56 gate exit=1 in 1 s
16:45:56 skip pr (after gate, which has not finished exit=0)
16:45:56 ALLDONE
18:45:20 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:45:20 start prep
18:45:23 progress pushed to origin claude/pc-locks47-progress (every 15 min)
18:47:41 prep exit=0 in 140 s
18:47:41 start livematch
18:47:41 watching livematch: 3 stop rule(s)
18:48:21 progress livematch: 19/124 (15%) battles, 1697/h, ETA 4 min, 0 failed, skips 5.0/battle (last 100), bb +0.17
18:55:49 livematch exit=0 in 488 s
18:55:49 start lock
18:55:49 watching lock: 4 stop rule(s)
```
