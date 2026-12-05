# Queue pc-lgdodge: progress

Updated 2026-12-04 18:31:45 PC time (18:31 UTC), runner pid 20564.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `study` done, exit 0 in 4 min
- `read` running
- `pr` pending

### study

**648 of 648 battles** (100%), 0 failed, 637 read back from an earlier run. Running 4 min, 151 battles/h, about 0 min left (ends ~18:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.3 overall, first 11 1.3, last 11 1.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 72 | 0 | 93.44 | - | - | - | 25.4 |
| beep | 72 | 0 | 95.33 | +0.04 (24 robots) | ±0.02 | +0.01 .. +0.07 | 0.9 |
| diam | 72 | 0 | 92.99 | -0.01 (24 robots) | ±0.02 | -0.04 .. +0.02 | 0.0 |
| shad | 72 | 0 | 89.32 | -0.08 (24 robots) | ±0.04 | -0.14 .. -0.03 | 0.6 |
| sagu | 72 | 0 | 93.97 | +0.01 (24 robots) | ±0.03 | -0.03 .. +0.05 | 23.8 |
| gilg | 72 | 0 | 91.51 | -0.04 (24 robots) | ±0.02 | -0.07 .. -0.00 | 0.0 |
| wave | 72 | 0 | 92.46 | -0.02 (24 robots) | ±0.02 | -0.05 .. +0.01 | 56.7 |
| dook | 72 | 0 | 91.00 | -0.05 (24 robots) | ±0.04 | -0.12 .. +0.02 | 10.2 |
| drus | 72 | 0 | 95.29 | +0.04 (24 robots) | ±0.02 | +0.01 .. +0.06 | 0.0 |

APS = mean difference over the robots read x 24 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 648 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 11 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm beep's jar opponents/kc.mega.BeepBoop_2.0.jar was built 444 h before this step started: check it is not stale

> warning: arm diam's jar opponents/voidious.Diamond_1.8.22.jar was built 444 h before this step started: check it is not stale

> warning: arm shad's jar opponents/abc.Shadow_3.83c.jar was built 444 h before this step started: check it is not stale

> warning: arm sagu's jar opponents/oog.mega.saguaro.Saguaro_1.1.4.jar was built 319 h before this step started: check it is not stale

> warning: arm gilg's jar opponents/aw.Gilgalad_1.99.5c.jar was built 444 h before this step started: check it is not stale

> warning: arm wave's jar opponents/pc.Wavelet_1.5.jar was built 355 h before this step started: check it is not stale

> warning: arm dook's jar opponents/voidious.Dookious_1.573c.jar was built 355 h before this step started: check it is not stale

> warning: arm drus's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 263 h before this step started: check it is not stale

### Queue log (last lines)

```
16:55:31 start study
16:55:31 watching study: 4 stop rule(s)
17:05:25 STOP study by rule skips 60 over 24: 155.7 a battle over the last 24 (first 24: 9.5); 637 battles fought and kept, 11 battles left unrun (about 0 min)
17:05:26 study exit=75 in 594 s (halted, skips 60 over 24)
17:05:31 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1215
17:05:31 queue halted by a stop rule; fix the cause and rerun to resume (every fought battle is kept)
18:25:43 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
18:25:43 skip prep (already exit=0)
18:25:43 skip livematch (already exit=0)
18:25:43 start study
18:25:43 watching study: 4 stop rule(s), shown only
18:25:45 progress pushed to origin claude/pc-lgdodge-progress (every 15 min)
18:26:43 progress study: 641/648 (99%) battles, 238/h, ETA 2 min, 0 failed, skips 2.2/battle (last 100), beep +0.04, diam -0.01, shad -0.08, sagu +0.01, gilg -0.04, wave -0.02, dook -0.05, drus +0.04
18:30:05 study exit=0 in 262 s
18:30:05 start read
```
