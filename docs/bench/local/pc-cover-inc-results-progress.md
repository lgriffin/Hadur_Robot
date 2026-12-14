# Queue pc-cover-inc: progress

Updated 2026-12-14 14:40:47 PC time (14:40 UTC), runner pid 57952.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 0 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed, 248 read back from an earlier run. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.63 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.86 | +0.36 (31 robots) | ±0.06 | +0.26 .. +0.46 | 1.2 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun; every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 693 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 680 h before this step started: check it is not stale

### scan

**127 of 144 battles** (88%), 0 failed. Running 6 min, 1226 battles/h, about 1 min left (ends ~14:41 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.9 overall, first 100 8.3, last 100 7.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 44 | 0 | 32.95 | - | - | - | 7.8 |
| aa | 45 | 0 | 34.06 | +0.37 (1 robots) | - | - | 7.8 |
| cp | 38 | 0 | 35.03 | +0.51 (1 robots) | - | - | 8.1 |

APS = mean difference over the robots read x 1 panel robots / 3 pairings.
A/A: aa - c +1.10 pts over 1 robots; 1% band ±1.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 127 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 6.7 a battle over the last 24 (first 24: 9.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 17 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
13:06:19 start read
13:06:21 read exit=0 in 1 s
13:06:21 start pr
13:06:28 pr exit=0 in 6 s
13:06:28 ALLDONE
14:32:43 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
14:32:43 start prep
14:32:46 progress pushed to origin claude/pc-cover-inc-progress (every 15 min)
14:34:26 prep exit=0 in 102 s
14:34:26 start livematch
14:34:26 watching livematch: 3 stop rule(s)
14:34:34 livematch exit=0 in 8 s
14:34:34 start scan
14:34:34 watching scan: 4 stop rule(s)
14:34:44 progress scan: 0/144 (0%) battles, 0 failed
```
