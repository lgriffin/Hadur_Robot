# Queue pc-locks54: progress

Updated 2026-12-06 18:51:46 PC time (18:51 UTC), runner pid 122188.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ta` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 918 battles/h, about 0 min left (ends ~18:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.0, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.95 | - | - | - | 10.0 |
| bb | 62 | 0 | 84.40 | +0.37 (31 robots) | ±0.07 | +0.26 .. +0.47 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 505 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 492 h before this step started: check it is not stale

### lock

**1508 of 1728 battles** (87%), 0 failed. Running 21 min, 4410 battles/h, about 3 min left (ends ~18:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.5 overall, first 100 15.2, last 100 13.3; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 753 | 0 | 96.80 | - | - | - | 13.3 |
| aa | 755 | 0 | 96.73 | -0.00 (36 robots) | ±0.00 | -0.01 .. +0.00 | 13.7 |

APS = mean difference over the robots read x 36 panel robots / 1217 pairings.
A/A: aa - c -0.07 pts over 36 robots; 1% band ±0.43 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1508 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.9 a battle over the last 24 (first 24: 17.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 220 battles unrun (about 3 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:21:27 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:21:27 start prep
18:21:29 progress pushed to origin claude/pc-locks54-progress (every 15 min)
18:23:08 prep exit=0 in 101 s
18:23:08 start livematch
18:23:08 watching livematch: 3 stop rule(s)
18:23:28 progress livematch: 5/124 (4%) battles, 894/h, ETA 8 min, 0 failed, skips 4.8/battle (last 100), bb +0.07
18:31:14 livematch exit=0 in 486 s
18:31:14 start lock
18:31:14 watching lock: 4 stop rule(s)
```
