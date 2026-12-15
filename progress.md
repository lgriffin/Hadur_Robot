# Queue pc-locks80: progress

Updated 2026-12-15 16:08:01 PC time (16:08 UTC), runner pid 164776.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-vl` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 831 battles/h, about 0 min left (ends ~15:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.1 overall, first 100 7.1, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.79 | - | - | - | 12.9 |
| bb | 62 | 0 | 84.49 | +0.37 (31 robots) | ±0.07 | +0.26 .. +0.49 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 718 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 705 h before this step started: check it is not stale

### lock

**868 of 1152 battles** (75%), 0 failed. Running 35 min, 1548 battles/h, about 11 min left (ends ~16:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.7 overall, first 100 11.9, last 100 12.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 435 | 0 | 75.91 | - | - | - | 11.7 |
| aa | 433 | 0 | 76.00 | +0.00 (12 robots) | ±0.00 | -0.00 .. +0.01 | 11.6 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.09 pts over 12 robots; 1% band ±0.56 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 868 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.8 a battle over the last 24 (first 24: 12.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 284 battles unrun (about 11 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:22:37 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:22:37 start prep
15:22:40 progress pushed to origin claude/pc-locks80-progress (every 15 min)
15:24:32 prep exit=0 in 115 s
15:24:32 start livematch
15:24:32 watching livematch: 3 stop rule(s)
15:24:38 progress livematch: 0/124 (0%) battles, 0 failed
15:33:30 livematch exit=0 in 537 s
15:33:30 start lock
15:33:30 watching lock: 4 stop rule(s)
15:54:54 progress lock: 528/1152 (46%) battles, 1480/h, ETA 25 min, 0 failed, skips 11.8/battle (last 100), aa +0.00
```
