# Queue pc-antiram: progress

Updated 2026-12-04 09:21:48 PC time (09:21 UTC), runner pid 121428.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 8 min
- `screen` running
- `diag` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 923 battles/h, about 0 min left (ends ~09:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.5 overall, first 100 5.1, last 100 5.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.94 | - | - | - | 10.3 |
| bb | 62 | 0 | 84.30 | +0.37 (31 robots) | ±0.06 | +0.27 .. +0.46 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 447 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 434 h before this step started: check it is not stale

### screen

**1116 of 3990 battles** (28%), 0 failed. Running 6 min, 11217 battles/h, about 15 min left (ends ~09:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.9 overall, first 100 2.6, last 100 2.8; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 58 | 0 | 83.61 | - | - | - | 15.0 |
| aa | 60 | 0 | 83.65 | -0.00 (19 robots) | ±0.01 | -0.02 .. +0.02 | 15.2 |
| dg | 58 | 0 | 85.98 | +0.04 (19 robots) | ±0.02 | +0.00 .. +0.07 | 0.0 |
| bb | 56 | 0 | 88.65 | +0.08 (19 robots) | ±0.02 | +0.05 .. +0.12 | 0.9 |
| shd | 62 | 0 | 69.70 | -0.24 (19 robots) | ±0.03 | -0.29 .. -0.19 | 0.0 |
| gil | 60 | 0 | 75.39 | -0.14 (19 robots) | ±0.03 | -0.19 .. -0.10 | 0.0 |
| gaff | 58 | 0 | 71.66 | -0.21 (19 robots) | ±0.03 | -0.26 .. -0.16 | 0.3 |
| phx | 56 | 0 | 73.51 | -0.18 (19 robots) | ±0.03 | -0.22 .. -0.14 | 0.0 |
| tom | 56 | 0 | 73.91 | -0.17 (19 robots) | ±0.03 | -0.21 .. -0.13 | 0.0 |
| knt | 58 | 0 | 80.14 | -0.06 (19 robots) | ±0.02 | -0.10 .. -0.03 | 0.0 |
| wav | 62 | 0 | 69.41 | -0.25 (19 robots) | ±0.04 | -0.31 .. -0.20 | 2.0 |
| dia | 60 | 0 | 59.38 | -0.40 (19 robots) | ±0.06 | -0.48 .. -0.31 | 0.0 |
| rav | 59 | 0 | 79.63 | -0.07 (19 robots) | ±0.02 | -0.11 .. -0.04 | 0.0 |
| gnr | 60 | 0 | 50.43 | -0.57 (19 robots) | ±0.05 | -0.66 .. -0.49 | 0.0 |
| ser | 59 | 0 | 78.05 | -0.10 (19 robots) | ±0.03 | -0.14 .. -0.06 | 0.1 |
| dook | 56 | 0 | 74.17 | -0.16 (19 robots) | ±0.03 | -0.21 .. -0.11 | 1.5 |
| tar | 59 | 0 | 52.45 | -0.53 (19 robots) | ±0.04 | -0.60 .. -0.47 | 0.0 |
| psy | 60 | 0 | 48.33 | -0.62 (19 robots) | ±0.17 | -0.87 .. -0.37 | 0.0 |
| wsp | 59 | 0 | 56.37 | -0.47 (19 robots) | ±0.04 | -0.53 .. -0.42 | 0.0 |

APS = mean difference over the robots read x 21 panel robots / 1217 pairings.
A/A: aa - c -0.09 pts over 19 robots; 1% band ±1.53 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1116 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 0.8 a battle over the last 24 (first 24: 4.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2874 battles unrun (about 15 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm dg's jar opponents/jk.mega.DrussGT_3.1.20.jar was built 254 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 435 h before this step started: check it is not stale

> warning: arm shd's jar opponents/abc.Shadow_3.83c.jar was built 435 h before this step started: check it is not stale

> warning: arm gil's jar opponents/aw.Gilgalad_1.99.5c.jar was built 435 h before this step started: check it is not stale

> warning: arm gaff's jar opponents/darkcanuck.Gaff_1.50.jar was built 346 h before this step started: check it is not stale

> warning: arm phx's jar opponents/davidalves.PhoenixOS_1.1.jar was built 356 h before this step started: check it is not stale

> warning: arm tom's jar opponents/lxx.Tomcat_3.68.jar was built 346 h before this step started: check it is not stale

> warning: arm knt's jar opponents/rsalesc.mega.Knight_0.6.28.jar was built 346 h before this step started: check it is not stale

> warning: arm wav's jar opponents/pc.Wavelet_1.5.jar was built 346 h before this step started: check it is not stale

> warning: arm dia's jar opponents/jab.DiamondStealer_5.jar was built 370 h before this step started: check it is not stale

> warning: arm rav's jar opponents/dsekercioglu.mega.Raven_3.56j8.jar was built 360 h before this step started: check it is not stale

> warning: arm gnr's jar opponents/bts.mega.Gnarly_1.4.jar was built 370 h before this step started: check it is not stale

> warning: arm ser's jar opponents/kc.serpent.WaveSerpent_2.11.jar was built 435 h before this step started: check it is not stale

> warning: arm dook's jar opponents/voidious.Dookious_1.573c.jar was built 346 h before this step started: check it is not stale

> warning: arm tar's jar opponents/spinnercat.mega.Tardis_1.2.jar was built 346 h before this step started: check it is not stale

> warning: arm psy's jar opponents/krillr.mega.Psyche_0.0.3.jar was built 346 h before this step started: check it is not stale

> warning: arm wsp's jar opponents/suh.mega.WaveSurferPG_1.06.jar was built 346 h before this step started: check it is not stale

### Queue log (last lines)

```
09:06:38 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:06:38 start prep
09:06:41 progress pushed to origin claude/pc-antiram-progress (every 15 min)
09:07:45 prep exit=0 in 66 s
09:07:45 start livematch
09:07:45 watching livematch: 3 stop rule(s)
09:08:39 progress livematch: 28/124 (23%) battles, 1857/h, ETA 3 min, 0 failed, skips 5.2/battle (last 100), bb +0.19
09:15:48 livematch exit=0 in 483 s
09:15:48 start screen
09:15:48 watching screen: 4 stop rule(s)
```
