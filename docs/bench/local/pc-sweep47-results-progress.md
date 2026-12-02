# Queue pc-sweep47: progress

Updated 2026-12-02 09:13:33 PC time (09:13 UTC), runner pid 117592.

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

**9503 of 9504 battles** (100%), 0 failed. Running 2.0 h, 4670 battles/h, about 0 min left (ends ~09:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.9 overall, first 100 16.5, last 100 11.6; engine disables 23.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 792 | 0 | 96.40 | - | - | - | 15.9 |
| aa | 791 | 0 | 96.28 | -0.01 (99 robots) | ±0.02 | -0.04 .. +0.02 | 15.9 |
| rp | 792 | 0 | 96.35 | +0.00 (99 robots) | ±0.01 | -0.02 .. +0.02 | 15.8 |
| pm | 792 | 0 | 96.26 | -0.01 (99 robots) | ±0.02 | -0.03 .. +0.02 | 15.9 |
| pmx | 792 | 0 | 96.14 | -0.02 (99 robots) | ±0.01 | -0.03 .. +0.00 | 16.1 |
| zl | 792 | 0 | 96.11 | -0.02 (99 robots) | ±0.02 | -0.06 .. +0.02 | 15.8 |
| fq | 792 | 0 | 96.39 | +0.00 (99 robots) | ±0.01 | -0.02 .. +0.03 | 15.9 |
| vj | 792 | 0 | 96.21 | -0.01 (99 robots) | ±0.03 | -0.06 .. +0.04 | 16.0 |
| gl | 792 | 0 | 96.24 | -0.01 (99 robots) | ±0.01 | -0.03 .. +0.01 | 16.0 |
| pk | 792 | 0 | 88.83 | -0.61 (99 robots) | ±0.16 | -0.86 .. -0.37 | 16.1 |
| x0 | 792 | 0 | 96.24 | -0.01 (99 robots) | ±0.01 | -0.03 .. +0.01 | 15.9 |
| sb | 792 | 0 | 95.18 | -0.09 (99 robots) | ±0.12 | -0.28 .. +0.09 | 15.7 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.12 pts over 99 robots; 1% band ±0.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 9503 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 9.4 a battle over the last 24 (first 24: 16.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
08:39:07 progress screen: 6788/9504 (71%) battles, 5014/h, ETA 33 min, 0 failed, skips 16.0/battle (last 100), aa -0.01, rp +0.01, pm -0.01, pmx -0.02, zl -0.02, fq +0.01, vj -0.01, gl -0.01, pk -0.61, x0 +0.00, sb -0.09
09:09:31 progress screen: 9294/9504 (98%) battles, 4946/h, ETA 3 min, 0 failed, skips 15.8/battle (last 100), aa -0.01, rp +0.00, pm -0.01, pmx -0.01, zl -0.02, fq +0.00, vj -0.01, gl -0.01, pk -0.61, x0 -0.01, sb -0.09
```
