# Queue pc-sweep47: progress

Updated 2026-12-02 07:29:40 PC time (07:29 UTC), runner pid 117592.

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

**1165 of 9504 battles** (12%), 0 failed. Running 14 min, 5035 battles/h, about 1.7 h left (ends ~09:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.2 overall, first 100 16.5, last 100 15.9; engine disables 5.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 94 | 0 | 96.32 | - | - | - | 16.8 |
| aa | 99 | 0 | 96.16 | -0.01 (63 robots) | ±0.04 | -0.08 .. +0.06 | 16.6 |
| rp | 97 | 0 | 96.91 | +0.05 (63 robots) | ±0.05 | -0.02 .. +0.13 | 15.8 |
| pm | 98 | 0 | 96.38 | +0.03 (63 robots) | ±0.05 | -0.05 .. +0.11 | 16.1 |
| pmx | 99 | 0 | 95.91 | -0.02 (63 robots) | ±0.04 | -0.07 .. +0.04 | 16.1 |
| zl | 97 | 0 | 96.11 | -0.01 (63 robots) | ±0.06 | -0.10 .. +0.09 | 16.6 |
| fq | 101 | 0 | 96.74 | +0.05 (62 robots) | ±0.04 | -0.02 .. +0.12 | 15.9 |
| vj | 96 | 0 | 96.39 | +0.02 (62 robots) | ±0.05 | -0.06 .. +0.10 | 16.1 |
| gl | 94 | 0 | 96.13 | -0.01 (61 robots) | ±0.03 | -0.06 .. +0.04 | 15.8 |
| pk | 99 | 0 | 90.67 | -0.44 (63 robots) | ±0.18 | -0.72 .. -0.16 | 16.4 |
| x0 | 92 | 0 | 96.39 | +0.01 (62 robots) | ±0.05 | -0.06 .. +0.09 | 16.1 |
| sb | 99 | 0 | 94.57 | -0.13 (63 robots) | ±0.21 | -0.45 .. +0.18 | 15.8 |

APS = mean difference over the robots read x 99 panel robots / 1217 pairings.
A/A: aa - c -0.14 pts over 63 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1165 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.0 a battle over the last 24 (first 24: 16.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 8339 battles unrun (about 1.7 h); every battle already fought is kept and a rerun resumes from it.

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
```
