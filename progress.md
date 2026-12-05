# Queue pc-locks50: progress

Updated 2026-12-05 14:05:22 PC time (14:05 UTC), runner pid 102916.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-kst` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 945 battles/h, about 0 min left (ends ~13:44 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.1 overall, first 100 5.0, last 100 5.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.28 | - | - | - | 9.7 |
| bb | 62 | 0 | 84.51 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.46 | 0.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 476 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 463 h before this step started: check it is not stale

### lock

**932 of 1248 battles** (75%), 0 failed. Running 21 min, 2683 battles/h, about 7 min left (ends ~14:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.7 overall, first 100 12.1, last 100 11.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 464 | 0 | 79.73 | - | - | - | 10.8 |
| aa | 468 | 0 | 79.64 | -0.00 (13 robots) | ±0.00 | -0.01 .. +0.01 | 10.7 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.09 pts over 13 robots; 1% band ±0.54 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 932 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.8 a battle over the last 24 (first 24: 16.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 316 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:35:02 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
13:35:02 start prep
13:35:04 progress pushed to origin claude/pc-locks50-progress (every 15 min)
13:36:39 prep exit=0 in 96 s
13:36:39 start livematch
13:36:39 watching livematch: 3 stop rule(s)
13:37:03 progress livematch: 7/124 (6%) battles, 1043/h, ETA 7 min, 0 failed, skips 5.7/battle (last 100), bb +0.16
13:44:31 livematch exit=0 in 472 s
13:44:31 start lock
13:44:31 watching lock: 4 stop rule(s)
```
