# Queue pc-peak-k-pulsar: progress

Updated 2026-12-13 17:04:23 PC time (17:04 UTC), runner pid 134488.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed, 248 read back from an earlier run. Running 0 min. Last battle 0 min ago.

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

Stopping now would leave 0 battles unrun; every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 671 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 658 h before this step started: check it is not stale

### scan

**428 of 432 battles** (99%), 0 failed. Running 6 min, 4130 battles/h, about 0 min left (ends ~17:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.6 overall, first 100 15.3, last 100 13.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 143 | 0 | 73.07 | - | - | - | 13.2 |
| aa | 142 | 0 | 72.29 | -0.78 (1 robots) | - | - | 13.6 |
| pk5 | 143 | 0 | 76.63 | +3.95 (1 robots) | - | - | 14.0 |

APS = mean difference over the robots read x 1 panel robots / 1 pairings.
A/A: aa - c -0.78 pts over 1 robots; 1% band ±0.98 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 428 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 12.5 a battle over the last 24 (first 24: 15.2) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:11:47 scan exit=0 in 134 s
11:11:47 start read
11:11:48 read exit=1 in 1 s
11:11:48 skip pr (after read, which has not finished exit=0)
11:11:48 ALLDONE
16:56:17 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
16:56:17 start prep
16:56:19 progress pushed to origin claude/pc-peak-k-pulsar-progress (every 15 min)
16:57:59 prep exit=0 in 102 s
16:57:59 start livematch
16:57:59 watching livematch: 3 stop rule(s)
16:58:09 livematch exit=0 in 10 s
16:58:09 start scan
16:58:09 watching scan: 4 stop rule(s)
16:58:17 progress scan: 0/432 (0%) battles, 0 failed
```
