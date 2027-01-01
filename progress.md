# Queue pc-glide: progress

Updated 2027-01-01 04:06:47 PC time (04:06 UTC), runner pid 27472.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1106 battles/h, about 0 min left (ends ~03:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.5, last 100 9.8; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.72 | - | - | - | 14.0 |
| bb | 124 | 0 | 83.53 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 3.3 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1114 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1101 h before this step started: check it is not stale

### scan

**1173 of 3528 battles** (33%), 0 failed. Running 30 min, 2349 battles/h, about 1.0 h left (ends ~05:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 15.3, last 100 18.8; engine disables 11.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 389 | 0 | 78.19 | - | - | - | 15.2 |
| aa | 392 | 0 | 78.59 | +0.41 (49 robots) | ±0.71 | -0.68 .. +1.49 | 15.6 |
| gl | 392 | 0 | 89.22 | +10.81 (49 robots) | ±2.21 | +7.44 .. +14.19 | 16.1 |

APS = mean difference over the robots read x 49 panel robots / 49 pairings.
A/A: aa - c +0.41 pts over 49 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1173 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms gl` | halt | ok | 18.2 a battle over the last 100 (first 100: 15.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2355 battles unrun (about 1.0 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
03:21:22 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
03:21:22 start prep
03:21:25 progress pushed to origin claude/pc-glide-progress (every 15 min)
03:23:22 prep exit=0 in 119 s
03:23:22 start livematch
03:23:22 watching livematch: 3 stop rule(s)
03:23:23 progress livematch: 0/248 (0%) battles, 0 failed
03:36:49 livematch exit=0 in 807 s
03:36:49 start scan
03:36:49 watching scan: 4 stop rule(s)
03:53:39 progress scan: 645/3528 (18%) battles, 2300/h, ETA 1.3 h, 0 failed, skips 15.8/battle (last 100), aa +0.49, gl +10.96
```
