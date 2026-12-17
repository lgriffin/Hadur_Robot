# Queue pc-transplant-2: progress

Updated 2026-12-17 12:54:16 PC time (12:54 UTC), runner pid 189084.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `pilot` running
- `scan` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1085 battles/h, about 0 min left (ends ~12:39 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.50 | - | - | - | 11.5 |
| bb | 124 | 0 | 83.97 | +0.34 (31 robots) | ±0.06 | +0.26 .. +0.43 | 1.4 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 763 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 750 h before this step started: check it is not stale

### pilot

**397 of 400 battles** (99%), 0 failed. Running 15 min, 1591 battles/h, about 0 min left (ends ~12:54 PC time). Last battle 1 min ago.
Skipped turns a battle: 13.6 overall, first 100 14.0, last 100 13.7; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 79 | 0 | 84.47 | - | - | - | 14.9 |
| aa | 80 | 0 | 84.42 | -0.05 (40 robots) | ±0.93 | -1.47 .. +1.37 | 15.3 |
| hp | 79 | 0 | 84.68 | +0.22 (40 robots) | ±0.96 | -1.26 .. +1.69 | 17.7 |
| bm | 79 | 0 | 86.41 | +1.95 (40 robots) | ±2.28 | -1.54 .. +5.45 | 19.2 |
| bb | 80 | 0 | 88.03 | +3.57 (40 robots) | ±1.78 | +0.85 .. +6.30 | 1.0 |

APS = mean difference over the robots read x 40 panel robots / 40 pairings.
A/A: aa - c -0.05 pts over 40 robots; 1% band ±1.31 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 397 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 3 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 750 h before this step started: check it is not stale

### Queue log (last lines)

```
04:26:22 alert issue: https://github.com/lgriffin/Hadur_Robot/issues/1971
04:26:22 skip scan (after pilot, which has not finished exit=0)
04:26:22 skip read (after scan, which has not finished exit=0)
04:26:22 skip pr (after read, which has not finished exit=0)
04:26:22 ALLDONE
12:23:57 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
12:23:57 start prep
12:24:00 progress pushed to origin claude/pc-transplant-2-progress (every 15 min)
12:25:34 prep exit=0 in 96 s
12:25:34 start livematch
12:25:34 watching livematch: 3 stop rule(s)
12:25:58 progress livematch: 9/248 (4%) battles, 1337/h, ETA 11 min, 0 failed, skips 8.3/battle (last 100)
12:39:17 livematch exit=0 in 823 s
12:39:17 start pilot
12:39:17 watching pilot: 3 stop rule(s)
```
