# Queue pc-gap-read: progress

Updated 2026-12-16 03:45:48 PC time (03:45 UTC), runner pid 160744.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 13 min
- `scan` running
- `read` pending
- `pr` pending
- `clean` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 13 min, 1123 battles/h, about 0 min left (ends ~03:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.4 overall, first 100 7.9, last 100 5.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.79 | - | - | - | 11.3 |
| bb | 124 | 0 | 83.48 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.6 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 730 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 717 h before this step started: check it is not stale

### scan

**346 of 2160 battles** (16%), 0 failed. Running 16 min, 1287 battles/h, about 1.4 h left (ends ~05:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.0 overall, first 100 7.4, last 100 6.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 114 | 0 | 70.20 | - | - | - | 10.1 |
| aa | 115 | 0 | 70.20 | -0.00 (20 robots) | ±1.20 | -1.84 .. +1.84 | 10.3 |
| bb | 117 | 0 | 79.69 | +9.49 (20 robots) | ±1.17 | +7.71 .. +11.28 | 0.6 |

APS = mean difference over the robots read x 20 panel robots / 20 pairings.
A/A: aa - c -0.00 pts over 20 robots; 1% band ±1.09 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 346 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c` | halt | waiting | 114 of 200 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1814 battles unrun (about 1.4 h); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 717 h before this step started: check it is not stale

### Queue log (last lines)

```
03:15:33 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
03:15:33 start prep
03:15:35 progress pushed to origin claude/pc-gap-read-progress (every 15 min)
03:16:26 prep exit=0 in 52 s
03:16:26 start livematch
03:16:26 watching livematch: 3 stop rule(s)
03:16:34 progress livematch: 0/248 (0%) battles, 0 failed
03:29:41 livematch exit=0 in 795 s
03:29:41 start scan
03:29:41 watching scan: 4 stop rule(s)
```
