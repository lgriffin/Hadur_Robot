# Queue pc-locks74: progress

Updated 2026-12-11 22:47:06 PC time (22:47 UTC), runner pid 129096.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-fq` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 881 battles/h, about 0 min left (ends ~22:42 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.8, last 100 5.9; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.76 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.28 | +0.34 (31 robots) | ±0.07 | +0.24 .. +0.45 | 0.8 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 629 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 616 h before this step started: check it is not stale

### lock

**212 of 1248 battles** (17%), 0 failed. Running 5 min, 2559 battles/h, about 24 min left (ends ~23:11 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.1, last 100 10.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 104 | 0 | 75.04 | - | - | - | 10.9 |
| aa | 108 | 0 | 76.15 | +0.01 (13 robots) | ±0.01 | -0.01 .. +0.03 | 10.7 |

APS = mean difference over the robots read x 13 panel robots / 1217 pairings.
A/A: aa - c +1.11 pts over 13 robots; 1% band ±1.13 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 212 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 11.0 a battle over the last 24 (first 24: 13.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1036 battles unrun (about 24 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
22:31:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
22:31:57 start prep
22:31:59 progress pushed to origin claude/pc-locks74-progress (every 15 min)
22:33:41 prep exit=0 in 103 s
22:33:41 start livematch
22:33:41 watching livematch: 3 stop rule(s)
22:33:58 progress livematch: 1/124 (1%) battles, 209/h, ETA 35 min, 0 failed, skips 0.0/battle (last 100)
22:42:07 livematch exit=0 in 506 s
22:42:08 start lock
22:42:08 watching lock: 4 stop rule(s)
```
