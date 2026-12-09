# Queue pc-locks60: progress

Updated 2026-12-09 03:26:57 PC time (03:26 UTC), runner pid 93412.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-cv` pending
- `lock-kd54` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 904 battles/h, about 0 min left (ends ~03:22 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.06 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.63 | +0.40 (31 robots) | ±0.07 | +0.30 .. +0.50 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 562 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 549 h before this step started: check it is not stale

### lock

**210 of 1248 battles** (17%), 0 failed. Running 5 min, 2771 battles/h, about 22 min left (ends ~03:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.5 overall, first 100 12.0, last 100 10.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 103 | 0 | 80.76 | - | - | - | 11.3 |
| aa | 107 | 0 | 80.64 | -0.00 (13 robots) | ±0.01 | -0.01 .. +0.01 | 11.7 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.12 pts over 13 robots; 1% band ±1.14 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 210 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.6 a battle over the last 24 (first 24: 13.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1038 battles unrun (about 22 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:11:49 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:11:49 start prep
03:11:51 progress pushed to origin claude/pc-locks60-progress (every 15 min)
03:14:10 prep exit=0 in 141 s
03:14:10 start livematch
03:14:10 watching livematch: 3 stop rule(s)
03:14:50 progress livematch: 18/124 (15%) battles, 1611/h, ETA 4 min, 0 failed, skips 4.7/battle (last 100), bb +0.26
03:22:24 livematch exit=0 in 493 s
03:22:24 start lock
03:22:24 watching lock: 4 stop rule(s)
```
