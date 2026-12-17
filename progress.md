# Queue pc-locks89: progress

Updated 2026-12-17 04:41:46 PC time (04:41 UTC), runner pid 176904.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 9 min
- `lock` running
- `stage` pending
- `lock-le` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 849 battles/h, about 0 min left (ends ~04:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.0, last 100 7.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.09 | - | - | - | 12.9 |
| bb | 62 | 0 | 84.41 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.48 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 755 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 742 h before this step started: check it is not stale

### lock

**203 of 1152 battles** (18%), 0 failed. Running 5 min, 2606 battles/h, about 22 min left (ends ~05:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.3 overall, first 100 13.2, last 100 11.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 103 | 0 | 79.40 | - | - | - | 12.2 |
| aa | 100 | 0 | 79.51 | +0.00 (12 robots) | ±0.01 | -0.01 .. +0.02 | 12.3 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.10 pts over 12 robots; 1% band ±1.16 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 203 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.3 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 949 battles unrun (about 22 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
04:26:35 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
04:26:35 start prep
04:26:38 progress pushed to origin claude/pc-locks89-progress (every 15 min)
04:28:20 prep exit=0 in 104 s
04:28:20 start livematch
04:28:20 watching livematch: 3 stop rule(s)
04:28:37 progress livematch: 1/124 (1%) battles, 210/h, ETA 35 min, 0 failed, skips 0.0/battle (last 100)
04:37:06 livematch exit=0 in 525 s
04:37:06 start lock
04:37:06 watching lock: 4 stop rule(s)
```
