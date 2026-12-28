# Queue pc-new-form: progress

Updated 2026-12-28 22:03:29 PC time (22:03 UTC), runner pid 41840.

- `prep` done, exit 0 in 4 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 11 min
- `read` done, exit 0 in 0 min
- `scancs` running
- `readcs` pending
- `scanx` pending
- `readx` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1113 battles/h, about 0 min left (ends ~21:50 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.3 overall, first 100 6.8, last 100 6.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.34 | - | - | - | 12.1 |
| bb | 124 | 0 | 83.96 | +0.35 (31 robots) | ±0.07 | +0.24 .. +0.45 | 2.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1036 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1023 h before this step started: check it is not stale

### scan

**576 of 576 battles** (100%), 0 failed. Running 11 min, 3095 battles/h, about 0 min left (ends ~22:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.2 overall, first 100 15.2, last 100 14.5; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 192 | 0 | 90.23 | - | - | - | 15.4 |
| aa | 192 | 0 | 90.32 | +0.08 (4 robots) | ±0.41 | -0.54 .. +0.71 | 15.1 |
| nf | 192 | 0 | 95.37 | +5.09 (4 robots) | ±3.43 | -0.15 .. +10.34 | 15.1 |

APS = mean difference over the robots read x 4 panel robots / 4 pairings.
A/A: aa - c +0.08 pts over 4 robots; 1% band ±0.84 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 576 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms nf` | halt | ok | 13.5 a battle over the last 24 (first 24: 14.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scancs

**137 of 288 battles** (48%), 0 failed. Running 2 min, 3879 battles/h, about 2 min left (ends ~22:05 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.3 overall, first 100 15.3, last 100 15.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 93.42 | - | - | - | 15.2 |
| aa | 43 | 0 | 93.26 | -0.15 (2 robots) | ±1.00 | -1.69 .. +1.38 | 15.2 |
| cs | 46 | 0 | 96.83 | +3.49 (2 robots) | ±0.90 | +2.11 .. +4.88 | 15.5 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c -0.15 pts over 2 robots; 1% band ±1.73 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 137 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms cs` | halt | ok | 15.3 a battle over the last 24 (first 24: 15.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 151 battles unrun (about 2 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:33:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:33:13 start prep
21:33:16 progress pushed to origin claude/pc-new-form-progress (every 15 min)
21:36:49 prep exit=0 in 216 s
21:36:49 start livematch
21:36:49 watching livematch: 3 stop rule(s)
21:37:14 progress livematch: 7/248 (3%) battles, 1001/h, ETA 14 min, 0 failed, skips 2.7/battle (last 100), bb +0.22
21:50:11 livematch exit=0 in 801 s
21:50:11 start scan
21:50:11 watching scan: 4 stop rule(s)
22:01:21 scan exit=0 in 669 s
22:01:21 start read
22:01:22 read exit=0 in 0 s
22:01:22 start scancs
22:01:22 watching scancs: 4 stop rule(s)
```
