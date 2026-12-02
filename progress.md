# Queue pc-sweep47: progress

Updated 2026-12-02 07:44:42 PC time (07:44 UTC), runner pid 117592.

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

**2350 of 9504 battles** (25%), 0 failed. Running 29 min, 4875 battles/h, about 1.5 h left (ends ~09:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.9 overall, first 100 16.5, last 100 14.4; engine disables 8.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 195 | 0 | 96.42 | - | - | - | 16.2 |
| aa | 195 | 0 | 96.10 | -0.02 (91 robots) | ±0.03 | -0.07 .. +0.03 | 15.8 |
| rp | 197 | 0 | 96.66 | +0.03 (91 robots) | ±0.03 | -0.01 .. +0.07 | 15.6 |
| pm | 194 | 0 | 96.24 | +0.00 (91 robots) | ±0.03 | -0.04 .. +0.05 | 15.8 |
| pmx | 195 | 0 | 96.09 | -0.02 (91 robots) | ±0.03 | -0.05 .. +0.02 | 16.1 |
| zl | 197 | 0 | 96.10 | -0.02 (91 robots) | ±0.04 | -0.08 .. +0.05 | 16.2 |
| fq | 195 | 0 | 96.58 | +0.03 (91 robots) | ±0.02 | -0.01 .. +0.06 | 16.0 |
| vj | 195 | 0 | 96.36 | +0.01 (91 robots) | ±0.04 | -0.06 .. +0.07 | 15.7 |
| gl | 196 | 0 | 96.07 | -0.01 (91 robots) | ±0.02 | -0.04 .. +0.02 | 15.9 |
| pk | 198 | 0 | 89.66 | -0.53 (91 robots) | ±0.17 | -0.79 .. -0.27 | 15.9 |
| x0 | 196 | 0 | 96.35 | +0.00 (91 robots) | ±0.03 | -0.04 .. +0.05 | 15.8 |
| sb | 197 | 0 | 95.15 | -0.09 (91 robots) | ±0.14 | -0.30 .. +0.12 | 15.5 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.28 pts over 91 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2350 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.9 a battle over the last 24 (first 24: 16.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 7154 battles unrun (about 1.5 h); every battle already fought is kept and a rerun resumes from it.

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
