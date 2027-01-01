# Queue pc-hadak: progress

Updated 2027-01-01 20:38:52 PC time (20:38 UTC), runner pid 50684.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 15 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 1000 battles/h, about 0 min left (ends ~19:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.2 overall, first 100 7.3, last 100 10.0; engine disables 3.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.03 | - | - | - | 15.5 |
| bb | 124 | 0 | 84.08 | +0.36 (31 robots) | ±0.06 | +0.27 .. +0.44 | 2.9 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1130 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1117 h before this step started: check it is not stale

### scan

**1076 of 1080 battles** (100%), 0 failed. Running 58 min, 1078 battles/h, about 0 min left (ends ~20:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.0 overall, first 100 31.4, last 100 13.6; engine disables 81.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 359 | 0 | 83.30 | - | - | - | 18.5 |
| aa | 359 | 0 | 83.39 | +0.09 (30 robots) | ±0.43 | -0.57 .. +0.75 | 17.9 |
| hk | 358 | 0 | 83.35 | +0.01 (30 robots) | ±0.28 | -0.42 .. +0.44 | 20.7 |

APS = mean difference over the robots read x 30 panel robots / 30 pairings.
A/A: aa - c +0.09 pts over 30 robots; 1% band ±0.62 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1076 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
19:23:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
19:23:15 start prep
19:23:17 progress pushed to origin claude/pc-hadak-progress (every 15 min)
19:26:27 prep exit=0 in 192 s
19:26:27 start livematch
19:26:27 watching livematch: 3 stop rule(s)
19:27:16 progress livematch: 26/248 (10%) battles, 1898/h, ETA 7 min, 0 failed, skips 8.1/battle (last 100), bb +0.21
19:41:20 livematch exit=0 in 892 s
19:41:20 start scan
19:41:20 watching scan: 3 stop rule(s)
19:57:31 progress scan: 348/1080 (32%) battles, 1290/h, ETA 34 min, 0 failed, skips 17.9/battle (last 100), aa +0.35, hk +0.91
20:27:47 progress scan: 931/1080 (86%) battles, 1154/h, ETA 8 min, 0 failed, skips 15.4/battle (last 100), aa +0.14, hk +0.05
```
