# Queue pc-cover-rob: progress

Updated 2026-12-16 07:23:53 PC time (07:23 UTC), runner pid 108584.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1099 battles/h, about 0 min left (ends ~07:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.0 overall, first 100 6.4, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.86 | - | - | - | 10.9 |
| bb | 124 | 0 | 84.00 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.45 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 733 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 720 h before this step started: check it is not stale

### scan

**64 of 96 battles** (67%), 0 failed. Running 14 min, 265 battles/h, about 7 min left (ends ~07:31 PC time). Last battle 1 min ago.
Skipped turns a battle: 11.6 overall, first 64 11.6, last 64 11.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 16 | 0 | 77.11 | - | - | - | 10.1 |
| aa | 16 | 0 | 77.66 | +0.55 (1 robots) | - | - | 13.3 |
| cp | 16 | 0 | 78.70 | +1.31 (1 robots) | - | - | 11.1 |
| pk | 16 | 0 | 78.97 | +1.58 (1 robots) | - | - | 11.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +0.55 pts over 1 robots; 1% band ±2.92 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 64 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.1 a battle over the last 24 (first 24: 15.3) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 32 battles unrun (about 7 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:53:40 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
06:53:40 start prep
06:53:42 progress pushed to origin claude/pc-cover-rob-progress (every 15 min)
06:55:52 prep exit=0 in 132 s
06:55:52 start livematch
06:55:52 watching livematch: 3 stop rule(s)
06:56:42 progress livematch: 31/248 (12%) battles, 2262/h, ETA 6 min, 0 failed, skips 5.8/battle (last 100), bb +0.32
07:09:25 livematch exit=0 in 812 s
07:09:25 start scan
07:09:25 watching scan: 4 stop rule(s)
```
