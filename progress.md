# Queue pc-locks90: progress

Updated 2026-12-17 22:32:01 PC time (22:32 UTC), runner pid 186964.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-ky` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 877 battles/h, about 0 min left (ends ~22:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.4, last 100 10.1; engine disables 11.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.73 | - | - | - | 20.7 |
| bb | 62 | 0 | 83.87 | +0.33 (31 robots) | ±0.08 | +0.22 .. +0.45 | 1.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 773 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 760 h before this step started: check it is not stale

### lock

**235 of 1248 battles** (19%), 0 failed. Running 5 min, 2833 battles/h, about 21 min left (ends ~22:53 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.9 overall, first 100 18.1, last 100 19.9; engine disables 34.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 118 | 0 | 80.18 | - | - | - | 17.8 |
| aa | 117 | 0 | 80.13 | -0.00 (13 robots) | ±0.01 | -0.02 .. +0.02 | 20.0 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c -0.05 pts over 13 robots; 1% band ±1.08 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 235 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 16.5 a battle over the last 24 (first 24: 20.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1013 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:16:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:16:51 start prep
22:16:56 progress pushed to origin claude/pc-locks90-progress (every 15 min)
22:18:33 prep exit=0 in 101 s
22:18:33 start livematch
22:18:33 watching livematch: 3 stop rule(s)
22:18:52 progress livematch: 2/124 (2%) battles, 375/h, ETA 20 min, 0 failed, skips 0.5/battle (last 100)
22:27:02 livematch exit=0 in 508 s
22:27:02 start lock
22:27:02 watching lock: 4 stop rule(s)
```
