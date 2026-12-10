# Queue pc-four-read: progress

Updated 2026-12-10 16:35:30 PC time (16:35 UTC), runner pid 130248.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 9 min
- `read` running
- `incbb` pending
- `dginc` pending
- `ledger` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 808 battles/h, about 0 min left (ends ~16:00 PC time). Last battle 0 min ago.
Skipped turns a battle: 2.1 overall, first 100 2.4, last 100 2.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.13 | - | - | - | 3.8 |
| bb | 62 | 0 | 84.14 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 0.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 598 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 585 h before this step started: check it is not stale

### read

**327 of 336 battles** (97%), 0 failed. Running 35 min, 550 battles/h, about 1 min left (ends ~16:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 2.2, last 100 8.4; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 164 | 0 | 46.94 | - | - | - | 6.5 |
| aa | 163 | 0 | 46.91 | -0.03 (7 robots) | ±1.77 | -2.73 .. +2.68 | 6.5 |

APS = mean difference over the robots read x 7 panel robots / 7 pairings.
A/A: aa - c -0.03 pts over 7 robots; 1% band ±0.91 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 327 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms c` | halt | ok | 8.4 a battle over the last 100 (first 100: 5.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 9 battles unrun (about 1 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
15:50:05 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:50:05 start prep
15:50:08 progress pushed to origin claude/pc-four-read-progress (every 15 min)
15:51:20 prep exit=0 in 74 s
15:51:20 start livematch
15:51:20 watching livematch: 3 stop rule(s)
15:52:07 progress livematch: 19/124 (15%) battles, 1447/h, ETA 4 min, 0 failed, skips 0.9/battle (last 100), bb +0.35
16:00:32 livematch exit=0 in 552 s
16:00:32 start read
16:00:32 watching read: 4 stop rule(s)
16:22:23 progress read: 197/336 (59%) battles, 541/h, ETA 15 min, 0 failed, skips 8.0/battle (last 100), aa -0.36
```
