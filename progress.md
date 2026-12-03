# Queue pc-config2: progress

Updated 2026-12-03 20:26:05 PC time (20:26 UTC), runner pid 57160.

- `prep` done, exit 0 in 6 min
- `livematch` done, exit 0 in 8 min
- `derived` running
- `gun` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 954 battles/h, about 0 min left (ends ~19:23 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 5.0, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.77 | - | - | - | 10.1 |
| bb | 62 | 0 | 84.77 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 434 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 421 h before this step started: check it is not stale

### derived

**3311 of 3360 battles** (99%), 0 failed. Running 1.0 h, 2776 battles/h, about 1 min left (ends ~20:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.2 overall, first 100 12.6, last 100 5.6; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 663 | 0 | 86.88 | - | - | - | 8.2 |
| aa | 660 | 0 | 87.10 | +0.00 (14 robots) | ±0.00 | -0.00 .. +0.01 | 8.1 |
| kdd | 662 | 0 | 87.20 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 8.3 |
| kdp | 664 | 0 | 86.17 | -0.01 (14 robots) | ±0.01 | -0.02 .. +0.00 | 8.2 |
| kdb | 662 | 0 | 86.14 | -0.01 (14 robots) | ±0.02 | -0.03 .. +0.01 | 8.2 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.22 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3311 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 5.1 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 49 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:10:10 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
19:10:10 start prep
19:10:12 progress pushed to origin claude/pc-config2-progress (every 15 min)
19:15:52 prep exit=0 in 342 s
19:15:52 start livematch
19:15:52 watching livematch: 3 stop rule(s)
19:16:12 progress livematch: 4/124 (3%) battles, 713/h, ETA 10 min, 0 failed, skips 3.0/battle (last 100), bb -0.10
19:23:40 livematch exit=0 in 467 s
19:23:40 start derived
19:23:40 watching derived: 4 stop rule(s)
19:46:35 progress derived: 1373/3360 (41%) battles, 3595/h, ETA 33 min, 0 failed, skips 11.5/battle (last 100), aa +0.00, kdd +0.00, kdp -0.00, kdb -0.01
20:17:00 progress derived: 2858/3360 (85%) battles, 2914/h, ETA 10 min, 0 failed, skips 5.8/battle (last 100), aa +0.00, kdd +0.00, kdp -0.01, kdb -0.01
```
