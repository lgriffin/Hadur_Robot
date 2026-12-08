# Queue pc-locks55: progress

Updated 2026-12-08 08:36:34 PC time (08:36 UTC), runner pid 136260.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-mtky` pending
- `lock-pl` pending
- `lock-cx` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 923 battles/h, about 0 min left (ends ~08:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.7 overall, first 100 5.6, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.61 | - | - | - | 10.5 |
| bb | 62 | 0 | 84.42 | +0.38 (31 robots) | ±0.07 | +0.27 .. +0.48 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 542 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 529 h before this step started: check it is not stale

### lock

**1023 of 1632 battles** (63%), 0 failed. Running 19 min, 3206 battles/h, about 11 min left (ends ~08:47 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.6 overall, first 100 12.7, last 100 11.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 511 | 0 | 82.30 | - | - | - | 11.6 |
| aa | 512 | 0 | 82.31 | +0.00 (17 robots) | ±0.01 | -0.01 .. +0.01 | 11.7 |

APS = mean difference over the robots read x 17 panel robots / 1217 pairings.
A/A: aa - c +0.00 pts over 17 robots; 1% band ±0.52 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1023 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.9 a battle over the last 24 (first 24: 15.0) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 609 battles unrun (about 11 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:06:13 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
08:06:13 start prep
08:06:16 progress pushed to origin claude/pc-locks55-progress (every 15 min)
08:09:21 prep exit=0 in 187 s
08:09:21 start livematch
08:09:21 watching livematch: 3 stop rule(s)
08:10:15 progress livematch: 26/124 (21%) battles, 1722/h, ETA 3 min, 0 failed, skips 5.8/battle (last 100), bb +0.20
08:17:24 livematch exit=0 in 483 s
08:17:24 start lock
08:17:24 watching lock: 4 stop rule(s)
```
