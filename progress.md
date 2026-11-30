# Queue pc-tiny44: progress

Updated 2026-11-30 10:58:13 PC time (10:58 UTC), runner pid 37168.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ty` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 945 battles/h, about 0 min left (ends ~10:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.0, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 68.69 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.70 | +0.41 (31 robots) | ±0.07 | +0.31 .. +0.51 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 353 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 340 h before this step started: check it is not stale

### lock

**367 of 1872 battles** (20%), 0 failed. Running 6 min, 3858 battles/h, about 23 min left (ends ~11:21 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 100 13.8, last 100 12.8; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 181 | 0 | 96.70 | - | - | - | 13.4 |
| aa | 186 | 0 | 96.51 | -0.02 (70 robots) | ±0.04 | -0.07 .. +0.04 | 13.8 |

APS = mean difference over the robots read x 78 panel robots / 1217 pairings.
A/A: aa - c -0.23 pts over 70 robots; 1% band ±0.86 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 367 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.8 a battle over the last 24 (first 24: 17.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1505 battles unrun (about 23 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:43:05 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:43:05 start prep
10:43:07 progress pushed to origin claude/pc-tiny44-progress (every 15 min)
10:44:38 prep exit=0 in 93 s
10:44:38 start livematch
10:44:38 watching livematch: 3 stop rule(s)
10:45:05 progress livematch: 11/124 (9%) battles, 1458/h, ETA 5 min, 0 failed, skips 6.3/battle (last 100), bb +0.20
10:52:30 livematch exit=0 in 472 s
10:52:30 start lock
10:52:30 watching lock: 4 stop rule(s)
```
