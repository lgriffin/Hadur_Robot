# Queue pc-lgdodge: progress

Updated 2026-12-04 17:05:31 PC time (17:05 UTC), runner pid 106256.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `study` halted, exit 75 in 10 min, HALTED by skips 60 over 24: 155.7 a battle over the last 24 (first 24: 9.5)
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

**637 of 648 battles** (98%), 0 failed. Running 10 min, 3855 battles/h, about 0 min left (ends ~17:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.3 overall, first 100 8.5, last 100 40.9; engine disables 29.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 71 | 0 | 93.46 | - | - | - | 25.6 |
| beep | 71 | 0 | 95.32 | +0.04 (24 robots) | ±0.02 | +0.01 .. +0.07 | 0.9 |
| diam | 70 | 0 | 93.07 | -0.01 (24 robots) | ±0.02 | -0.03 .. +0.02 | 0.0 |
| shad | 71 | 0 | 89.35 | -0.08 (24 robots) | ±0.04 | -0.14 .. -0.03 | 0.6 |
| sagu | 71 | 0 | 93.95 | +0.01 (24 robots) | ±0.03 | -0.04 .. +0.05 | 24.1 |
| gilg | 70 | 0 | 91.56 | -0.04 (24 robots) | ±0.02 | -0.07 .. -0.00 | 0.0 |
| wave | 72 | 0 | 92.46 | -0.02 (24 robots) | ±0.02 | -0.05 .. +0.01 | 56.7 |
| dook | 70 | 0 | 90.99 | -0.05 (24 robots) | ±0.05 | -0.12 .. +0.02 | 10.5 |
| drus | 71 | 0 | 95.30 | +0.04 (24 robots) | ±0.02 | +0.01 .. +0.06 | 0.0 |

APS = mean difference over the robots read x 24 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 637 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | TRIPPED | 155.7 a battle over the last 24 (first 24: 9.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 11 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
17:05:25 STOP study by rule skips 60 over 24: 155.7 a battle over the last 24 (first 24: 9.5); 637 battles fought and kept, 11 battles left unrun (about 0 min)
17:05:26 study exit=75 in 594 s (halted, skips 60 over 24)
17:05:31 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1215
17:05:31 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
```
