# Queue pc-ghost: progress

Updated 2026-12-11 11:24:11 PC time (11:24 UTC), runner pid 15156.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `bb` done, exit 0 in 27 min
- `three` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 881 battles/h, about 0 min left (ends ~10:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.3 overall, first 100 6.3, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.06 | - | - | - | 12.1 |
| bb | 62 | 0 | 83.73 | +0.32 (31 robots) | ±0.07 | +0.22 .. +0.42 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 617 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 604 h before this step started: check it is not stale

### bb

**144 of 144 battles** (100%), 0 failed. Running 27 min, 318 battles/h, about 0 min left (ends ~11:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.9 overall, first 100 10.2, last 100 9.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 42.90 | - | - | - | 9.9 |
| aa | 48 | 0 | 42.11 | -0.78 (1 robots) | - | - | 9.6 |
| g1 | 48 | 0 | 72.11 | +29.60 (1 robots) | - | - | 10.1 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.78 pts over 1 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 40 arms c` | halt | ok | 9.7 a battle over the last 40 (first 40: 9.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### three

**95 of 108 battles** (88%), 0 failed. Running 7 min, 794 battles/h, about 1 min left (ends ~11:25 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 95 5.8, last 95 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 31 | 0 | 37.92 | - | - | - | 8.1 |
| aa | 32 | 0 | 37.05 | -0.86 (3 robots) | ±2.08 | -4.05 .. +2.33 | 8.2 |
| g1t | 32 | 0 | 3.79 | -33.67 (3 robots) | ±5.84 | -42.60 .. -24.73 | 1.1 |

APS = mean difference over the robots read x 3 panel robots / 3 pairings.
A/A: aa - c -0.86 pts over 3 robots; 1% band ±2.08 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 95 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 13 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:38:48 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:38:48 start prep
10:38:51 progress pushed to origin claude/pc-ghost-progress (every 15 min)
10:41:21 prep exit=0 in 152 s
10:41:21 start livematch
10:41:21 watching livematch: 3 stop rule(s)
10:41:50 progress livematch: 15/124 (12%) battles, 1852/h, ETA 4 min, 0 failed, skips 6.3/battle (last 100), bb +0.12
10:49:48 livematch exit=0 in 506 s
10:49:48 start bb
10:49:48 watching bb: 4 stop rule(s)
11:12:05 progress bb: 117/144 (81%) battles, 315/h, ETA 5 min, 0 failed, skips 9.8/battle (last 100), aa -0.84, g1 +29.29
11:17:00 bb exit=0 in 1632 s
11:17:00 start three
11:17:00 watching three: 3 stop rule(s)
```
