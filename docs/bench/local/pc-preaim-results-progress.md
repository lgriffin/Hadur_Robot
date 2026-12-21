# Queue pc-preaim: progress

Updated 2026-12-21 09:55:43 PC time (09:55 UTC), runner pid 131632.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1080 battles/h, about 0 min left (ends ~09:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.2, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.48 | - | - | - | 11.9 |
| bb | 124 | 0 | 84.18 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 856 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 843 h before this step started: check it is not stale

### scan

**105 of 144 battles** (73%), 0 failed. Running 2 min, 4158 battles/h, about 1 min left (ends ~09:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.0 overall, first 100 16.1, last 100 15.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 33 | 0 | 94.02 | - | - | - | 16.1 |
| aa | 38 | 0 | 94.21 | +0.19 (2 robots) | ±1.08 | -1.46 .. +1.84 | 15.8 |
| pa | 34 | 0 | 97.58 | +3.46 (2 robots) | ±1.67 | +0.90 .. +6.03 | 16.1 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.19 pts over 2 robots; 1% band ±1.96 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 105 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.0 a battle over the last 24 (first 24: 18.8) |
| `skips 60 over 24 arms pa` | halt | ok | 15.4 a battle over the last 24 (first 24: 16.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 39 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
09:38:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
09:38:33 start prep
09:38:36 progress pushed to origin claude/pc-preaim-progress (every 15 min)
09:40:25 prep exit=0 in 112 s
09:40:25 start livematch
09:40:25 watching livematch: 3 stop rule(s)
09:40:34 progress livematch: 0/248 (0%) battles, 0 failed
09:54:12 livematch exit=0 in 826 s
09:54:12 start scan
09:54:12 watching scan: 5 stop rule(s)
```
