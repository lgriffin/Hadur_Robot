# Queue pc-sweep47: progress

Updated 2026-12-02 07:59:46 PC time (07:59 UTC), runner pid 117592.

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

**3501 of 9504 battles** (37%), 0 failed. Running 44 min, 4654 battles/h, about 1.3 h left (ends ~09:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.7 overall, first 100 16.5, last 100 14.8; engine disables 11.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 292 | 0 | 96.41 | - | - | - | 15.8 |
| aa | 290 | 0 | 96.19 | -0.02 (98 robots) | ±0.02 | -0.05 .. +0.02 | 15.6 |
| rp | 291 | 0 | 96.58 | +0.02 (98 robots) | ±0.02 | -0.01 .. +0.06 | 15.6 |
| pm | 289 | 0 | 96.26 | -0.00 (98 robots) | ±0.02 | -0.04 .. +0.03 | 15.7 |
| pmx | 292 | 0 | 96.25 | -0.00 (98 robots) | ±0.02 | -0.03 .. +0.03 | 15.9 |
| zl | 293 | 0 | 96.19 | -0.01 (98 robots) | ±0.03 | -0.06 .. +0.04 | 15.8 |
| fq | 292 | 0 | 96.46 | +0.01 (98 robots) | ±0.02 | -0.02 .. +0.04 | 15.9 |
| vj | 294 | 0 | 96.28 | -0.00 (98 robots) | ±0.04 | -0.06 .. +0.06 | 15.8 |
| gl | 291 | 0 | 96.09 | -0.02 (98 robots) | ±0.02 | -0.05 .. +0.01 | 15.7 |
| pk | 292 | 0 | 89.05 | -0.59 (98 robots) | ±0.18 | -0.86 .. -0.32 | 15.8 |
| x0 | 292 | 0 | 96.36 | +0.00 (98 robots) | ±0.02 | -0.03 .. +0.03 | 15.5 |
| sb | 293 | 0 | 95.21 | -0.09 (98 robots) | ±0.12 | -0.28 .. +0.10 | 15.3 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.22 pts over 98 robots; 1% band ±0.68 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3501 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.4 a battle over the last 24 (first 24: 16.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 6003 battles unrun (about 1.3 h); every battle already fought is kept and a rerun resumes from it.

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
```
