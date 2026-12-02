# Queue pc-sweep47: progress

Updated 2026-12-02 08:14:52 PC time (08:14 UTC), runner pid 117592.

- `prep` done, exit 0 in 8 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 947 battles/h, about 0 min left (ends ~07:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.0, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.14 | - | - | - | 10.2 |
| bb | 62 | 0 | 84.61 | +0.37 (31 robots) | ±0.07 | +0.26 .. +0.48 | 0.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 397 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 384 h before this step started: check it is not stale

### screen

**4752 of 9504 battles** (50%), 0 failed. Running 59 min, 4784 battles/h, about 60 min left (ends ~09:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.8 overall, first 100 16.5, last 100 15.0; engine disables 15.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 396 | 0 | 96.41 | - | - | - | 15.8 |
| aa | 398 | 0 | 96.22 | -0.02 (99 robots) | ±0.02 | -0.05 .. +0.02 | 15.7 |
| rp | 395 | 0 | 96.52 | +0.02 (99 robots) | ±0.02 | -0.02 .. +0.05 | 15.7 |
| pm | 397 | 0 | 96.30 | -0.00 (99 robots) | ±0.02 | -0.03 .. +0.03 | 15.9 |
| pmx | 396 | 0 | 96.22 | -0.01 (99 robots) | ±0.02 | -0.03 .. +0.02 | 16.1 |
| zl | 396 | 0 | 96.16 | -0.01 (99 robots) | ±0.03 | -0.06 .. +0.03 | 15.7 |
| fq | 396 | 0 | 96.55 | +0.02 (99 robots) | ±0.02 | -0.01 .. +0.05 | 15.9 |
| vj | 395 | 0 | 96.23 | -0.01 (99 robots) | ±0.03 | -0.06 .. +0.05 | 15.9 |
| gl | 398 | 0 | 96.25 | -0.01 (99 robots) | ±0.02 | -0.03 .. +0.02 | 15.9 |
| pk | 393 | 0 | 89.04 | -0.59 (99 robots) | ±0.17 | -0.85 .. -0.33 | 15.8 |
| x0 | 397 | 0 | 96.38 | +0.00 (99 robots) | ±0.02 | -0.02 .. +0.03 | 15.7 |
| sb | 395 | 0 | 95.18 | -0.09 (99 robots) | ±0.12 | -0.28 .. +0.10 | 15.5 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.19 pts over 99 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4752 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.8 a battle over the last 24 (first 24: 16.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4752 battles unrun (about 60 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:59:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
06:59:29 start prep
06:59:32 progress pushed to origin claude/pc-sweep47-progress (every 15 min)
07:07:54 prep exit=0 in 505 s
07:07:54 start livematch
07:07:54 watching livematch: 3 stop rule(s)
07:08:33 progress livematch: 16/124 (13%) battles, 1506/h, ETA 4 min, 0 failed, skips 5.2/battle (last 100), bb +0.22
07:15:46 livematch exit=0 in 471 s
07:15:46 start screen
07:15:46 watching screen: 4 stop rule(s)
07:38:41 progress screen: 1870/9504 (20%) battles, 4899/h, ETA 1.6 h, 0 failed, skips 16.4/battle (last 100), aa -0.02, rp +0.04, pm +0.01, pmx -0.00, zl -0.00, fq +0.05, vj +0.01, gl -0.01, pk -0.49, x0 +0.02, sb -0.11
08:08:49 progress screen: 4254/9504 (45%) battles, 4746/h, ETA 1.1 h, 0 failed, skips 16.2/battle (last 100), aa -0.02, rp +0.01, pm -0.01, pmx -0.01, zl -0.01, fq +0.02, vj -0.01, gl -0.01, pk -0.59, x0 +0.00, sb -0.09
```
