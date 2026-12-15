# Queue pc-locks78: progress

Updated 2026-12-15 11:18:31 PC time (11:18 UTC), runner pid 144924.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ah1` pending
- `lock-ah2` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 938 battles/h, about 0 min left (ends ~10:58 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.5, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.98 | - | - | - | 11.7 |
| bb | 62 | 0 | 84.03 | +0.33 (31 robots) | ±0.06 | +0.24 .. +0.43 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 713 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 700 h before this step started: check it is not stale

### lock

**795 of 1152 battles** (69%), 0 failed. Running 20 min, 2393 battles/h, about 9 min left (ends ~11:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.3 overall, first 100 11.7, last 100 11.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 398 | 0 | 78.98 | - | - | - | 11.5 |
| aa | 397 | 0 | 78.77 | -0.00 (12 robots) | ±0.00 | -0.01 .. +0.00 | 11.2 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c -0.21 pts over 12 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 795 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.4 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 357 battles unrun (about 9 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:48:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:48:14 start prep
10:48:16 progress pushed to origin claude/pc-locks78-progress (every 15 min)
10:50:39 prep exit=0 in 145 s
10:50:39 start livematch
10:50:39 watching livematch: 3 stop rule(s)
10:51:15 progress livematch: 15/124 (12%) battles, 1530/h, ETA 4 min, 0 failed, skips 6.9/battle (last 100), bb +0.04
10:58:35 livematch exit=0 in 475 s
10:58:35 start lock
10:58:35 watching lock: 4 stop rule(s)
```
