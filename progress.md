# Queue pc-locks87: progress

Updated 2026-12-16 10:48:10 PC time (10:48 UTC), runner pid 175980.

- `prep` done, exit 0 in 5 min
- `livematch` done, exit 0 in 10 min
- `lock` running
- `stage` pending
- `lock-pw` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 10 min, 763 battles/h, about 0 min left (ends ~10:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.2 overall, first 100 7.0, last 100 10.1; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.86 | - | - | - | 16.5 |
| bb | 62 | 0 | 84.43 | +0.37 (31 robots) | ±0.08 | +0.26 .. +0.49 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 737 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 724 h before this step started: check it is not stale

### lock

**8 of 1248 battles** (1%), 0 failed. Running 0 min, 1427 battles/h, about 52 min left (ends ~11:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 24.5 overall, first 8 24.5, last 8 24.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 4 | 0 | 81.27 | - | - | - | 23.8 |
| aa | 4 | 0 | 83.44 | +0.02 (1 robots) | - | - | 25.2 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +2.17 pts over 1 robots; 1% band ±5.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 8 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 8 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1240 battles unrun (about 52 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:33:00 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:33:00 start prep
10:33:54 progress pushed to origin claude/pc-locks87-progress (every 15 min)
10:38:03 prep exit=0 in 302 s
10:38:04 start livematch
10:38:04 watching livematch: 3 stop rule(s)
10:39:05 progress livematch: 21/124 (17%) battles, 1250/h, ETA 5 min, 0 failed, skips 6.0/battle (last 100), bb +0.29
10:47:49 livematch exit=0 in 585 s
10:47:49 start lock
10:47:49 watching lock: 4 stop rule(s)
```
