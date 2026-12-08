# Queue pc-locks57: progress

Updated 2026-12-08 22:01:56 PC time (22:01 UTC), runner pid 144760.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-cx` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 920 battles/h, about 0 min left (ends ~21:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.4 overall, first 100 5.1, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.59 | - | - | - | 10.4 |
| bb | 62 | 0 | 84.56 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 556 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 543 h before this step started: check it is not stale

### lock

**1005 of 1536 battles** (65%), 0 failed. Running 20 min, 2950 battles/h, about 11 min left (ends ~22:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.3 overall, first 100 12.1, last 100 10.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 502 | 0 | 81.71 | - | - | - | 11.4 |
| aa | 503 | 0 | 81.72 | +0.00 (16 robots) | ±0.00 | -0.01 .. +0.01 | 11.2 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.
A/A: aa - c +0.00 pts over 16 robots; 1% band ±0.52 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1005 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.4 a battle over the last 24 (first 24: 13.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 531 battles unrun (about 11 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:31:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:31:36 start prep
21:31:38 progress pushed to origin claude/pc-locks57-progress (every 15 min)
21:33:24 prep exit=0 in 108 s
21:33:24 start livematch
21:33:24 watching livematch: 3 stop rule(s)
21:33:36 progress livematch: 1/124 (1%) battles, 299/h, ETA 25 min, 0 failed, skips 2.0/battle (last 100)
21:41:29 livematch exit=0 in 485 s
21:41:29 start lock
21:41:29 watching lock: 4 stop rule(s)
```
