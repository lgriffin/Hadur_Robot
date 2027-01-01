# Queue pc-older-surf: progress

Updated 2027-01-01 07:13:45 PC time (07:13 UTC), runner pid 38768.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1139 battles/h, about 0 min left (ends ~06:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.8 overall, first 100 8.0, last 100 8.2; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.66 | - | - | - | 13.3 |
| bb | 124 | 0 | 83.57 | +0.33 (31 robots) | ±0.06 | +0.23 .. +0.43 | 2.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1117 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1104 h before this step started: check it is not stale

### scan

**729 of 864 battles** (84%), 0 failed. Running 30 min, 1458 battles/h, about 6 min left (ends ~07:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.1 overall, first 100 18.5, last 100 13.7; engine disables 13.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 243 | 0 | 77.63 | - | - | - | 14.6 |
| aa | 240 | 0 | 78.19 | +0.57 (12 robots) | ±0.53 | -0.25 .. +1.38 | 14.8 |
| os | 246 | 0 | 81.14 | +3.23 (12 robots) | ±1.22 | +1.35 .. +5.10 | 16.0 |

APS = mean difference over the robots read x 12 panel robots / 12 pairings.
A/A: aa - c +0.57 pts over 12 robots; 1% band ±0.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 729 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms os` | halt | ok | 14.0 a battle over the last 24 (first 24: 21.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 135 battles unrun (about 6 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:28:23 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
06:28:23 start prep
06:28:26 progress pushed to origin claude/pc-older-surf-progress (every 15 min)
06:30:26 prep exit=0 in 123 s
06:30:26 start livematch
06:30:26 watching livematch: 3 stop rule(s)
06:31:24 progress livematch: 25/248 (10%) battles, 1541/h, ETA 9 min, 0 failed, skips 7.3/battle (last 100), bb +0.40
06:43:30 livematch exit=0 in 783 s
06:43:30 start scan
06:43:30 watching scan: 4 stop rule(s)
07:01:39 progress scan: 454/864 (53%) battles, 1501/h, ETA 16 min, 0 failed, skips 15.3/battle (last 100), aa +0.21, os +3.30
```
