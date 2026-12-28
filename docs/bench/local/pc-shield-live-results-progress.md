# Queue pc-shield-live: progress

Updated 2026-12-28 01:26:21 PC time (01:26 UTC), runner pid 16428.

- `prep` done, exit 0 in 1 min
- `livematch` done, exit 0 in 16 min
- `scanlive` done, exit 0 in 13 min
- `scantight` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 16 min, 935 battles/h, about 0 min left (ends ~01:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.9 overall, first 100 7.5, last 100 6.5; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.13 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.09 | +0.36 (31 robots) | ±0.07 | +0.25 .. +0.46 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1015 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1002 h before this step started: check it is not stale

### scanlive

**480 of 480 battles** (100%), 0 failed. Running 13 min, 2276 battles/h, about 0 min left (ends ~01:19 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.1 overall, first 100 13.4, last 100 13.1; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 240 | 0 | 96.00 | - | - | - | 12.9 |
| aa | 240 | 0 | 95.93 | -0.07 (24 robots) | ±0.35 | -0.61 .. +0.48 | 13.3 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.07 pts over 24 robots; 1% band ±0.75 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 480 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### scantight

**276 of 288 battles** (96%), 0 failed. Running 7 min, 2449 battles/h, about 0 min left (ends ~01:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 30.3 overall, first 100 29.9, last 100 30.2; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 139 | 0 | 93.78 | - | - | - | 30.3 |
| aa | 137 | 0 | 93.36 | -0.42 (24 robots) | ±0.86 | -1.74 .. +0.90 | 30.4 |

APS = mean difference over the robots read x 24 panel robots / 24 pairings.
A/A: aa - c -0.42 pts over 24 robots; 1% band ±0.99 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 276 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 45m` | halt | ok | last battle 0 min ago |

Stopping now would leave 12 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:50:01 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
00:50:01 start prep
00:50:04 progress pushed to origin claude/pc-shield-live-progress (every 15 min)
00:51:01 prep exit=0 in 59 s
00:51:01 start livematch
00:51:01 watching livematch: 3 stop rule(s)
00:51:02 progress livematch: 0/248 (0%) battles, 0 failed
01:06:55 livematch exit=0 in 954 s
01:06:55 start scanlive
01:06:55 watching scanlive: 3 stop rule(s)
01:19:35 scanlive exit=0 in 759 s
01:19:35 start scantight
01:19:35 watching scantight: 3 stop rule(s)
01:21:18 progress scantight: 62/288 (22%) battles, 2173/h, ETA 6 min, 0 failed, skips 30.0/battle (last 100), aa -0.23
```
