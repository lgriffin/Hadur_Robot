# Queue pc-peak-k-learners: progress

Updated 2026-12-13 08:25:49 PC time (08:25 UTC), runner pid 36096.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1072 battles/h, about 0 min left (ends ~07:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 6.3, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.18 | - | - | - | 11.4 |
| bb | 124 | 0 | 83.86 | +0.35 (31 robots) | ±0.05 | +0.27 .. +0.42 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 662 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 649 h before this step started: check it is not stale

### scan

**226 of 360 battles** (63%), 0 failed. Running 30 min, 455 battles/h, about 18 min left (ends ~08:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.2 overall, first 100 10.7, last 100 9.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 74 | 0 | 63.21 | - | - | - | 10.2 |
| aa | 75 | 0 | 63.47 | +0.26 (5 robots) | ±0.75 | -0.89 .. +1.42 | 10.5 |
| pk5 | 77 | 0 | 64.05 | +0.71 (5 robots) | ±1.00 | -0.82 .. +2.25 | 9.9 |

APS = mean difference over the robots read x 5 panel robots / 5 pairings.
A/A: aa - c +0.26 pts over 5 robots; 1% band ±1.35 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 226 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 8.5 a battle over the last 24 (first 24: 11.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 134 battles unrun (about 18 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:40:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:40:26 start prep
07:40:28 progress pushed to origin claude/pc-peak-k-learners-progress (every 15 min)
07:42:07 prep exit=0 in 101 s
07:42:07 start livematch
07:42:07 watching livematch: 3 stop rule(s)
07:42:27 progress livematch: 5/248 (2%) battles, 940/h, ETA 16 min, 0 failed, skips 3.0/battle (last 100)
07:56:00 livematch exit=0 in 832 s
07:56:00 start scan
07:56:00 watching scan: 4 stop rule(s)
08:12:43 progress scan: 129/360 (36%) battles, 463/h, ETA 30 min, 0 failed, skips 10.5/battle (last 100), aa -0.88, pk5 +1.13
```
