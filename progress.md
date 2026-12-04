# Queue pc-antiram: progress

Updated 2026-12-04 09:36:55 PC time (09:36 UTC), runner pid 121428.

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

**3958 of 3990 battles** (99%), 0 failed. Running 21 min, 11261 battles/h, about 0 min left (ends ~09:37 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.8 overall, first 100 2.6, last 100 1.0; engine disables 11.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 207 | 0 | 84.21 | - | - | - | 14.7 |
| aa | 208 | 0 | 84.22 | +0.00 (21 robots) | ±0.00 | -0.01 .. +0.01 | 15.0 |
| dg | 209 | 0 | 85.87 | +0.03 (21 robots) | ±0.02 | -0.00 .. +0.06 | 0.0 |
| bb | 208 | 0 | 88.70 | +0.08 (21 robots) | ±0.02 | +0.05 .. +0.11 | 0.7 |
| shd | 210 | 0 | 69.90 | -0.25 (21 robots) | ±0.03 | -0.29 .. -0.20 | 0.0 |
| gil | 210 | 0 | 74.99 | -0.16 (21 robots) | ±0.03 | -0.20 .. -0.12 | 0.0 |
| gaff | 208 | 0 | 72.10 | -0.21 (21 robots) | ±0.03 | -0.26 .. -0.16 | 0.3 |
| phx | 208 | 0 | 73.48 | -0.19 (21 robots) | ±0.03 | -0.23 .. -0.14 | 0.0 |
| tom | 207 | 0 | 74.02 | -0.18 (21 robots) | ±0.02 | -0.21 .. -0.14 | 0.0 |
| knt | 209 | 0 | 80.40 | -0.07 (21 robots) | ±0.02 | -0.10 .. -0.04 | 0.0 |
| wav | 208 | 0 | 69.74 | -0.25 (21 robots) | ±0.03 | -0.29 .. -0.21 | 2.0 |
| dia | 206 | 0 | 60.19 | -0.41 (21 robots) | ±0.05 | -0.49 .. -0.34 | 0.0 |
| rav | 209 | 0 | 80.11 | -0.07 (21 robots) | ±0.02 | -0.10 .. -0.04 | 0.0 |
| gnr | 209 | 0 | 50.34 | -0.58 (21 robots) | ±0.04 | -0.65 .. -0.52 | 0.0 |
| ser | 209 | 0 | 77.93 | -0.11 (21 robots) | ±0.03 | -0.15 .. -0.07 | 0.3 |
| dook | 208 | 0 | 74.09 | -0.17 (21 robots) | ±0.03 | -0.22 .. -0.13 | 1.5 |
| tar | 208 | 0 | 52.65 | -0.54 (21 robots) | ±0.04 | -0.60 .. -0.49 | 0.0 |
| psy | 209 | 0 | 46.60 | -0.65 (21 robots) | ±0.16 | -0.89 .. -0.41 | 0.0 |
| wsp | 208 | 0 | 56.66 | -0.48 (21 robots) | ±0.04 | -0.53 .. -0.42 | 0.0 |

APS = mean difference over the robots read x 21 panel robots / 1217 pairings.
A/A: aa - c +0.02 pts over 21 robots; 1% band ±0.81 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3958 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 1.3 a battle over the last 24 (first 24: 4.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 32 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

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
