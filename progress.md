# Queue pc-stopgo-audit: progress

Updated 2026-12-10 13:05:10 PC time (13:05 UTC), runner pid 158512.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 10 min
- `audit` running
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 10 min, 774 battles/h, about 0 min left (ends ~12:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.7 overall, first 100 2.9, last 100 2.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.61 | - | - | - | 4.8 |
| bb | 62 | 0 | 83.52 | +0.33 (31 robots) | ±0.07 | +0.22 .. +0.44 | 0.7 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 595 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 582 h before this step started: check it is not stale

### audit

**2131 of 4320 battles** (49%), 0 failed. Running 34 min, 3752 battles/h, about 35 min left (ends ~13:40 PC time). Last battle 0 min ago.
Skipped turns a battle: 4.3 overall, first 100 3.4, last 100 6.9; engine disables 7.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 712 | 0 | 94.61 | - | - | - | 4.4 |
| aa | 708 | 0 | 94.77 | +0.01 (90 robots) | ±0.02 | -0.02 .. +0.05 | 4.0 |
| off | 711 | 0 | 86.54 | -0.60 (90 robots) | ±0.13 | -0.79 .. -0.41 | 4.5 |

APS = mean difference over the robots read x 90 panel robots / 1217 pairings.
A/A: aa - c +0.16 pts over 90 robots; 1% band ±0.44 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2131 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 8.1 a battle over the last 24 (first 24: 1.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2189 battles unrun (about 35 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
12:19:43 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:19:43 start prep
12:19:45 progress pushed to origin claude/pc-stopgo-audit-progress (every 15 min)
12:21:51 prep exit=0 in 128 s
12:21:51 start livematch
12:21:51 watching livematch: 3 stop rule(s)
12:22:44 progress livematch: 21/124 (17%) battles, 1444/h, ETA 4 min, 0 failed, skips 2.5/battle (last 100), bb +0.37
12:31:28 livematch exit=0 in 576 s
12:31:28 start audit
12:31:28 watching audit: 4 stop rule(s)
12:53:04 progress audit: 1417/4320 (33%) battles, 3941/h, ETA 44 min, 0 failed, skips 5.5/battle (last 100), aa +0.02, off -0.60
```
