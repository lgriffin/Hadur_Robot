# Queue pc-config2: progress

Updated 2026-12-03 20:41:16 PC time (20:41 UTC), runner pid 57160.

- `prep` done, exit 0 in 6 min
- `livematch` done, exit 0 in 8 min
- `derived` done, exit 0 in 1.1 h
- `gun` running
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

**3360 of 3360 battles** (100%), 0 failed. Running 1.1 h, 2544 battles/h, about 0 min left (ends ~20:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.2 overall, first 100 12.6, last 100 5.3; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 672 | 0 | 86.88 | - | - | - | 8.1 |
| aa | 672 | 0 | 87.07 | +0.00 (14 robots) | ±0.00 | -0.00 .. +0.01 | 8.1 |
| kdd | 672 | 0 | 87.18 | +0.00 (14 robots) | ±0.01 | -0.01 .. +0.01 | 8.2 |
| kdp | 672 | 0 | 86.16 | -0.01 (14 robots) | ±0.01 | -0.02 .. +0.00 | 8.1 |
| kdb | 672 | 0 | 86.16 | -0.01 (14 robots) | ±0.02 | -0.03 .. +0.01 | 8.2 |

APS = mean difference over the robots read x 14 panel robots / 1217 pairings.
A/A: aa - c +0.19 pts over 14 robots; 1% band ±0.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3360 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 5.0 a battle over the last 24 (first 24: 14.1) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### gun

**518 of 24000 battles** (2%), 0 failed. Running 12 min, 2649 battles/h, about 8.9 h left (ends ~05:33 PC time). Last battle 0 min ago.
Skipped turns a battle: 3.3 overall, first 100 2.6, last 100 3.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 103 | 0 | 87.27 | - | - | - | 3.2 |
| aa | 105 | 0 | 86.82 | -0.04 (64 robots) | ±0.08 | -0.16 .. +0.08 | 3.4 |
| kgk4 | 101 | 0 | 87.18 | -0.00 (61 robots) | ±0.07 | -0.11 .. +0.10 | 3.3 |
| kgk2 | 105 | 0 | 86.56 | -0.04 (62 robots) | ±0.05 | -0.12 .. +0.05 | 3.5 |
| kgdm | 104 | 0 | 87.09 | +0.01 (62 robots) | ±0.06 | -0.08 .. +0.10 | 3.2 |

APS = mean difference over the robots read x 100 panel robots / 1217 pairings.
A/A: aa - c -0.48 pts over 64 robots; 1% band ±1.15 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 518 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 4.5 a battle over the last 24 (first 24: 3.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 23482 battles unrun (about 8.9 h); every battle already fought is kept and a rerun resumes from it.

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
20:29:31 derived exit=0 in 3951 s
20:29:31 start gun
20:29:31 watching gun: 4 stop rule(s)
```
