# Queue pc-peak-k-pulsar: progress

Updated 2026-12-13 11:11:48 PC time (11:11 UTC), runner pid 140124.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 13 min
- `scan` done, exit 0 in 2 min
- `read` failed, exit 1 in 0 min
- `pr` skipped

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1128 battles/h, about 0 min left (ends ~11:09 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.1 overall, first 100 5.8, last 100 5.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.24 | - | - | - | 10.9 |
| bb | 124 | 0 | 83.67 | +0.34 (31 robots) | ±0.06 | +0.25 .. +0.44 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 665 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 652 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 2 min, 3865 battles/h, about 0 min left (ends ~11:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.2 overall, first 100 14.1, last 100 12.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 66.89 | - | - | - | 13.3 |
| aa | 48 | 0 | 69.86 | +2.97 (1 robots) | - | - | 13.4 |
| pk5 | 48 | 0 | 76.54 | +8.17 (1 robots) | - | - | 12.9 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c +2.97 pts over 1 robots; 1% band ±1.69 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.3 a battle over the last 24 (first 24: 15.7) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:54:39 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
10:54:39 start prep
10:54:42 progress pushed to origin claude/pc-peak-k-pulsar-progress (every 15 min)
10:56:20 prep exit=0 in 101 s
10:56:20 start livematch
10:56:20 watching livematch: 3 stop rule(s)
10:56:41 progress livematch: 4/248 (2%) battles, 715/h, ETA 20 min, 0 failed, skips 4.0/battle (last 100), bb +0.12
11:09:32 livematch exit=0 in 791 s
11:09:32 start scan
11:09:32 watching scan: 4 stop rule(s)
11:11:47 scan exit=0 in 134 s
11:11:47 start read
11:11:48 read exit=1 in 1 s
11:11:48 skip pr (after read, which has not finished exit=0)
11:11:48 ALLDONE
```
