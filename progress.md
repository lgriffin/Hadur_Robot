# Queue pc-pairing: progress

Updated 2026-12-16 16:14:43 PC time (16:14 UTC), runner pid 190300.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 15 min
- `pilot` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 15 min, 966 battles/h, about 0 min left (ends ~16:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.6 overall, first 100 3.6, last 100 6.1; engine disables 16.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.03 | - | - | - | 13.9 |
| bb | 124 | 0 | 83.64 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.47 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 742 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 729 h before this step started: check it is not stale

### pilot

**94 of 96 battles** (98%), 0 failed. Running 13 min, 422 battles/h, about 0 min left (ends ~16:15 PC time). Last battle 0 min ago.
Skipped turns a battle: 27.1 overall, first 94 27.1, last 94 27.1; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 15 | 0 | 77.12 | - | - | - | 21.1 |
| aa | 16 | 0 | 78.65 | +1.53 (8 robots) | ±1.94 | -1.44 .. +4.50 | 15.4 |
| bm | 15 | 0 | 66.45 | -11.39 (8 robots) | ±10.64 | -27.67 .. +4.89 | 29.1 |
| bp | 16 | 0 | 71.96 | -5.88 (8 robots) | ±9.07 | -19.77 .. +8.01 | 27.9 |
| bq | 16 | 0 | 73.54 | -4.30 (8 robots) | ±10.47 | -20.32 .. +11.72 | 50.6 |
| bb | 16 | 0 | 82.33 | +4.49 (8 robots) | ±5.68 | -4.21 .. +13.19 | 18.1 |

APS = mean difference over the robots read x 8 panel robots / 8 pairings.
A/A: aa - c +1.53 pts over 8 robots; 1% band ±2.97 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 94 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 2 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 729 h before this step started: check it is not stale

### Queue log (last lines)

```
15:44:26 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
15:44:26 start prep
15:44:29 progress pushed to origin claude/pc-pairing-progress (every 15 min)
15:45:57 prep exit=0 in 91 s
15:45:57 start livematch
15:45:57 watching livematch: 3 stop rule(s)
15:46:28 progress livematch: 12/248 (5%) battles, 1429/h, ETA 10 min, 0 failed, skips 1.9/battle (last 100), bb +0.20
16:01:21 livematch exit=0 in 923 s
16:01:21 start pilot
16:01:21 watching pilot: 3 stop rule(s)
```
