# Queue pc-hadak-3: progress

Updated 2027-01-02 07:02:56 PC time (07:02 UTC), runner pid 61416.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 13 min
- `read` running
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1077 battles/h, about 0 min left (ends ~06:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.7 overall, first 100 7.2, last 100 7.2; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.94 | - | - | - | 13.3 |
| bb | 124 | 0 | 84.07 | +0.33 (31 robots) | ±0.06 | +0.25 .. +0.42 | 2.2 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1141 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1128 h before this step started: check it is not stale

### scan

**1080 of 1080 battles** (100%), 0 failed. Running 13 min, 4812 battles/h, about 0 min left (ends ~07:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.5 overall, first 100 35.7, last 100 18.7; engine disables 68.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 360 | 0 | 92.94 | - | - | - | 22.3 |
| aa | 360 | 0 | 93.17 | +0.22 (30 robots) | ±0.31 | -0.26 .. +0.70 | 20.2 |
| hk | 360 | 0 | 93.39 | +0.33 (30 robots) | ±0.35 | -0.20 .. +0.86 | 22.1 |

APS = mean difference over the robots read x 30 panel robots / 30 pairings.
A/A: aa - c +0.22 pts over 30 robots; 1% band ±0.62 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1080 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:32:39 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
06:32:39 start prep
06:32:42 progress pushed to origin claude/pc-hadak-3-progress (every 15 min)
06:35:33 prep exit=0 in 173 s
06:35:33 start livematch
06:35:33 watching livematch: 3 stop rule(s)
06:35:41 progress livematch: 0/248 (0%) battles, 0 failed
06:49:22 livematch exit=0 in 829 s
06:49:22 start scan
06:49:22 watching scan: 3 stop rule(s)
07:02:50 scan exit=0 in 807 s
07:02:50 start read
```
