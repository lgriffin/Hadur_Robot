# Queue pc-pair3: progress

Updated 2026-12-19 08:45:14 PC time (08:45 UTC), runner pid 176580.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1086 battles/h, about 0 min left (ends ~08:30 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.9, last 100 6.0; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.41 | - | - | - | 11.8 |
| bb | 124 | 0 | 84.19 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 807 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 794 h before this step started: check it is not stale

### scan

**892 of 2592 battles** (34%), 0 failed. Running 15 min, 3611 battles/h, about 28 min left (ends ~09:13 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.0 overall, first 100 19.8, last 100 19.8; engine disables 21.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 297 | 0 | 91.31 | - | - | - | 15.4 |
| aa | 296 | 0 | 91.36 | +0.05 (36 robots) | ±0.42 | -0.60 .. +0.70 | 14.9 |
| pa | 299 | 0 | 93.54 | +2.20 (36 robots) | ±0.59 | +1.29 .. +3.11 | 26.6 |

APS = mean difference over the robots read x 36 panel robots / 36 pairings.
A/A: aa - c +0.05 pts over 36 robots; 1% band ±0.68 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 892 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 25.8 a battle over the last 24 (first 24: 24.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1700 battles unrun (about 28 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:14:53 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:14:53 start prep
08:14:56 progress pushed to origin claude/pc-pair3-progress (every 15 min)
08:16:42 prep exit=0 in 109 s
08:16:42 start livematch
08:16:42 watching livematch: 3 stop rule(s)
08:16:54 progress livematch: 0/248 (0%) battles, 0 failed
08:30:24 livematch exit=0 in 821 s
08:30:24 start scan
08:30:24 watching scan: 4 stop rule(s)
```
