# Queue pc-locks68: progress

Updated 2026-12-11 05:51:23 PC time (05:51 UTC), runner pid 153748.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-kbkz` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 869 battles/h, about 0 min left (ends ~05:46 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.9 overall, first 100 6.0, last 100 6.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.73 | - | - | - | 11.1 |
| bb | 62 | 0 | 84.01 | +0.36 (31 robots) | ±0.07 | +0.26 .. +0.47 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 612 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 599 h before this step started: check it is not stale

### lock

**201 of 1248 battles** (16%), 0 failed. Running 5 min, 2449 battles/h, about 26 min left (ends ~06:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.0 overall, first 100 11.8, last 100 10.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 100 | 0 | 80.54 | - | - | - | 11.1 |
| aa | 101 | 0 | 80.46 | -0.00 (13 robots) | ±0.01 | -0.02 .. +0.02 | 11.0 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.08 pts over 13 robots; 1% band ±1.16 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 201 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.0 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1047 battles unrun (about 26 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:36:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
05:36:15 start prep
05:36:17 progress pushed to origin claude/pc-locks68-progress (every 15 min)
05:37:54 prep exit=0 in 98 s
05:37:54 start livematch
05:37:54 watching livematch: 3 stop rule(s)
05:38:16 progress livematch: 4/124 (3%) battles, 650/h, ETA 11 min, 0 failed, skips 5.8/battle (last 100)
05:46:28 livematch exit=0 in 513 s
05:46:28 start lock
05:46:28 watching lock: 4 stop rule(s)
```
