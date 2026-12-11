# Queue pc-locks69: progress

Updated 2026-12-11 06:50:28 PC time (06:50 UTC), runner pid 50464.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-kbkz` pending
- `lock-pv` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 892 battles/h, about 0 min left (ends ~06:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.8, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.17 | - | - | - | 10.7 |
| bb | 62 | 0 | 83.78 | +0.35 (31 robots) | ±0.08 | +0.23 .. +0.46 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 613 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 600 h before this step started: check it is not stale

### lock

**888 of 1248 battles** (71%), 0 failed. Running 20 min, 2715 battles/h, about 8 min left (ends ~06:58 PC time). Last battle -0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.1, last 100 11.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 444 | 0 | 79.36 | - | - | - | 10.9 |
| aa | 444 | 0 | 79.58 | +0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 11.0 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +0.21 pts over 13 robots; 1% band ±0.55 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 888 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.0 a battle over the last 24 (first 24: 12.7) |
| `stall 30m` | halt | ok | last battle -0 min ago |

Stopping now would leave 360 battles unrun (about 8 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:20:08 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
06:20:08 start prep
06:20:10 progress pushed to origin claude/pc-locks69-progress (every 15 min)
06:22:29 prep exit=0 in 141 s
06:22:29 start livematch
06:22:29 watching livematch: 3 stop rule(s)
06:23:10 progress livematch: 15/124 (12%) battles, 1339/h, ETA 5 min, 0 failed, skips 6.9/battle (last 100), bb +0.22
06:30:50 livematch exit=0 in 500 s
06:30:50 start lock
06:30:50 watching lock: 4 stop rule(s)
```
