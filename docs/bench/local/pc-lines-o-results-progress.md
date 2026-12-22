# Queue pc-lines-o: progress

Updated 2026-12-22 18:42:37 PC time (18:42 UTC), runner pid 174884.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 16 min
- `scan` done, exit 0 in 4 min
- `read` done, exit 0 in 0 min
- `pr` running

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 919 battles/h, about 0 min left (ends ~18:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.0 overall, first 100 8.6, last 100 11.5; engine disables 10.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.34 | - | - | - | 16.8 |
| bb | 124 | 0 | 84.12 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 3.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 889 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 876 h before this step started: check it is not stale

### scan

**72 of 72 battles** (100%), 0 failed. Running 4 min, 1069 battles/h, about 0 min left (ends ~18:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 27.4 overall, first 72 27.4, last 72 27.4; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 24 | 0 | 87.08 | - | - | - | 28.8 |
| aa | 24 | 0 | 88.37 | +1.29 (1 robots) | - | - | 26.8 |
| ln | 24 | 0 | 89.24 | +1.52 (1 robots) | - | - | 26.6 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +1.29 pts over 1 robots; 1% band ±2.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 72 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24 arms ln` | halt | ok | 26.6 a battle over the last 24 (first 24: 26.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
18:20:24 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
18:20:24 start prep
18:20:26 progress pushed to origin claude/pc-lines-o-progress (every 15 min)
18:22:18 prep exit=0 in 114 s
18:22:18 start livematch
18:22:18 watching livematch: 3 stop rule(s)
18:22:24 progress livematch: 0/248 (0%) battles, 0 failed
18:38:29 livematch exit=0 in 971 s
18:38:29 start scan
18:38:29 watching scan: 4 stop rule(s)
18:42:32 scan exit=0 in 242 s
18:42:32 start read
18:42:35 read exit=0 in 3 s
18:42:35 start pr
```
