# Queue pc-lgdodge: progress

Updated 2026-12-04 17:02:23 PC time (17:02 UTC), runner pid 106256.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `study` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 926 battles/h, about 0 min left (ends ~16:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.3 overall, first 100 5.1, last 100 5.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.82 | - | - | - | 9.9 |
| bb | 62 | 0 | 84.41 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.46 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 455 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 442 h before this step started: check it is not stale

### study

**503 of 648 battles** (78%), 0 failed. Running 7 min, 4395 battles/h, about 2 min left (ends ~17:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.3 overall, first 100 8.5, last 100 9.7; engine disables 27.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 54 | 0 | 93.50 | - | - | - | 28.7 |
| beep | 58 | 0 | 95.39 | +0.04 (23 robots) | ±0.02 | +0.01 .. +0.07 | 0.9 |
| diam | 56 | 0 | 93.09 | -0.01 (23 robots) | ±0.02 | -0.03 .. +0.02 | 0.1 |
| shad | 55 | 0 | 89.38 | -0.08 (23 robots) | ±0.04 | -0.14 .. -0.02 | 0.8 |
| sagu | 58 | 0 | 93.99 | +0.01 (23 robots) | ±0.03 | -0.03 .. +0.06 | 27.3 |
| gilg | 55 | 0 | 91.72 | -0.03 (23 robots) | ±0.02 | -0.06 .. -0.00 | 0.0 |
| wave | 55 | 0 | 92.51 | -0.02 (23 robots) | ±0.02 | -0.05 .. +0.01 | 6.5 |
| dook | 55 | 0 | 91.84 | -0.03 (23 robots) | ±0.03 | -0.07 .. +0.01 | 10.7 |
| drus | 57 | 0 | 95.15 | +0.03 (23 robots) | ±0.02 | +0.01 .. +0.06 | 0.0 |

APS = mean difference over the robots read x 24 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 503 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 13.4 a battle over the last 24 (first 24: 9.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 145 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm beep's jar opponents/kc.mega.BeepBoop_2.0.jar was built 442 h before this step started: check it is not stale

> warning: arm diam's jar opponents/voidious.Diamond_1.8.22.jar was built 442 h before this step started: check it is not stale

> warning: arm shad's jar opponents/abc.Shadow_3.83c.jar was built 442 h before this step started: check it is not stale

> warning: arm sagu's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 318 h before this step started: check it is not stale

> warning: arm gilg's jar opponents/aw.Gilgalad_1.99.5c.jar was built 442 h before this step started: check it is not stale

> warning: arm wave's jar opponents/pc.Wavelet_1.5.jar was built 354 h before this step started: check it is not stale

> warning: arm dook's jar opponents/voidious.Dookious_1.573c.jar was built 354 h before this step started: check it is not stale

> warning: arm drus's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 261 h before this step started: check it is not stale

### Queue log (last lines)

```
16:47:14 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:47:14 start prep
16:47:17 progress pushed to origin claude/pc-lgdodge-progress (every 15 min)
16:47:29 prep exit=0 in 15 s
16:47:29 start livematch
16:47:29 watching livematch: 3 stop rule(s)
16:48:14 progress livematch: 21/124 (17%) battles, 1671/h, ETA 4 min, 0 failed, skips 5.4/battle (last 100), bb +0.23
16:55:31 livematch exit=0 in 481 s
16:55:31 start study
16:55:31 watching study: 4 stop rule(s)
```
