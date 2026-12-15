# Queue pc-locks85: progress

Updated 2026-12-15 21:54:34 PC time (21:54 UTC), runner pid 90720.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-sfi` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 889 battles/h, about 0 min left (ends ~21:49 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.8 overall, first 100 5.9, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.18 | - | - | - | 11.0 |
| bb | 62 | 0 | 83.75 | +0.35 (31 robots) | ±0.09 | +0.21 .. +0.48 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 724 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 711 h before this step started: check it is not stale

### lock

**231 of 1152 battles** (20%), 0 failed. Running 5 min, 2764 battles/h, about 20 min left (ends ~22:14 PC time). Last battle 0 min ago.
Skipped turns a battle: 10.9 overall, first 100 11.6, last 100 10.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 116 | 0 | 78.92 | - | - | - | 11.0 |
| aa | 115 | 0 | 79.15 | +0.00 (12 robots) | ±0.01 | -0.01 .. +0.01 | 10.8 |

APS = mean difference over the robots read x 12 panel robots / 1217 pairings.
A/A: aa - c +0.23 pts over 12 robots; 1% band ±1.09 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 231 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.3 a battle over the last 24 (first 24: 14.5) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 921 battles unrun (about 20 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:39:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
21:39:26 start prep
21:39:29 progress pushed to origin claude/pc-locks85-progress (every 15 min)
21:41:11 prep exit=0 in 104 s
21:41:11 start livematch
21:41:11 watching livematch: 3 stop rule(s)
21:41:28 progress livematch: 1/124 (1%) battles, 210/h, ETA 35 min, 0 failed, skips 0.0/battle (last 100)
21:49:33 livematch exit=0 in 502 s
21:49:33 start lock
21:49:33 watching lock: 4 stop rule(s)
```
