# Queue pc-locks42: progress

Updated 2026-11-29 16:18:18 PC time (16:18 UTC), runner pid 103528.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-hp` pending
- `lock-zl` pending
- `lock-td` pending
- `lock-stp` pending
- `lock-hfl` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 933 battles/h, about 0 min left (ends ~15:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.78 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.60 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.48 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 334 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 321 h before this step started: check it is not stale

### lock

**689 of 1248 battles** (55%), 0 failed. Running 48 min, 790 battles/h, about 42 min left (ends ~17:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 13.5, last 100 10.4; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 345 | 0 | 68.59 | - | - | - | 10.6 |
| aa | 344 | 0 | 68.59 | -0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 10.7 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.00 pts over 13 robots; 1% band ±0.63 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 689 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.0 a battle over the last 24 (first 24: 21.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 559 battles unrun (about 42 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:17:47 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:17:47 start prep
15:17:50 progress pushed to origin claude/pc-locks42-progress (every 15 min)
15:22:02 prep exit=0 in 254 s
15:22:02 start livematch
15:22:02 watching livematch: 3 stop rule(s)
15:22:50 progress livematch: 24/124 (19%) battles, 1825/h, ETA 3 min, 0 failed, skips 5.3/battle (last 100), bb +0.23
15:30:00 livematch exit=0 in 478 s
15:30:00 start lock
15:30:00 watching lock: 4 stop rule(s)
15:53:05 progress lock: 368/1248 (29%) battles, 957/h, ETA 55 min, 0 failed, skips 10.4/battle (last 100), aa +0.00
```
