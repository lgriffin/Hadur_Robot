# Queue pc-shield-fire: progress

Updated 2026-12-09 16:24:34 PC time (16:24 UTC), runner pid 140736.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~16:20 PC time). Last battle 0 min ago.
Skipped turns a battle: 1.8 overall, first 100 1.6, last 100 1.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 71.88 | - | - | - | 3.5 |
| bb | 62 | 0 | 84.72 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.43 | 0.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 574 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 562 h before this step started: check it is not stale

### scan

**239 of 240 battles** (100%), 0 failed. Running 4 min, 3596 battles/h, about 0 min left (ends ~16:24 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.7 overall, first 100 13.3, last 100 11.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 60 | 0 | 92.92 | - | - | - | 12.6 |
| aa | 59 | 0 | 93.43 | +0.51 (5 robots) | ±0.87 | -0.82 .. +1.84 | 12.5 |
| cp2 | 60 | 0 | 88.86 | -4.31 (5 robots) | ±8.03 | -16.61 .. +7.99 | 12.9 |
| cp5 | 60 | 0 | 90.96 | -2.21 (5 robots) | ±3.40 | -7.41 .. +2.99 | 12.8 |

APS = mean difference over the robots read x 5 panel robots / 5 pairings.
A/A: aa - c +0.51 pts over 5 robots; 1% band ±1.51 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 239 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 40 arms c` | halt | ok | 12.0 a battle over the last 40 (first 40: 13.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
16:09:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:09:24 start prep
16:09:27 progress pushed to origin claude/pc-shield-fire-progress (every 15 min)
16:12:06 prep exit=0 in 161 s
16:12:06 start livematch
16:12:06 watching livematch: 3 stop rule(s)
16:12:26 progress livematch: 2/124 (2%) battles, 356/h, ETA 21 min, 0 failed, skips 0.5/battle (last 100)
16:20:34 livematch exit=0 in 508 s
16:20:34 start scan
16:20:34 watching scan: 4 stop rule(s)
```
