# Queue pc-glide: progress

Updated 2027-01-01 05:07:29 PC time (05:07 UTC), runner pid 27472.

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

**3493 of 3528 battles** (99%), 0 failed. Running 1.5 h, 2316 battles/h, about 1 min left (ends ~05:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 100 15.3, last 100 16.8; engine disables 85.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1166 | 0 | 78.25 | - | - | - | 17.1 |
| aa | 1161 | 0 | 78.25 | -0.01 (49 robots) | ±0.32 | -0.50 .. +0.48 | 17.2 |
| gl | 1166 | 0 | 89.12 | +10.87 (49 robots) | ±2.22 | +7.48 .. +14.26 | 17.6 |

APS = mean difference over the robots read x 49 panel robots / 49 pairings.
A/A: aa - c -0.01 pts over 49 robots; 1% band ±0.34 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 3493 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms gl` | halt | ok | 17.0 a battle over the last 100 (first 100: 15.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 35 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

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
04:23:59 progress scan: 1882/3528 (53%) battles, 2456/h, ETA 40 min, 0 failed, skips 16.3/battle (last 100), aa +0.22, gl +10.70
04:54:20 progress scan: 2980/3528 (84%) battles, 2166/h, ETA 15 min, 0 failed, skips 15.6/battle (last 100), aa -0.00, gl +10.90
```
