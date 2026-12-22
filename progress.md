# Queue pc-skips-pack: progress

Updated 2026-12-22 08:42:13 PC time (08:42 UTC), runner pid 198684.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1063 battles/h, about 0 min left (ends ~08:12 PC time). Last battle 0 min ago.
Skipped turns a battle: 7.2 overall, first 100 7.2, last 100 7.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.70 | - | - | - | 12.2 |
| bb | 124 | 0 | 83.93 | +0.36 (31 robots) | ±0.05 | +0.28 .. +0.45 | 2.1 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 878 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 865 h before this step started: check it is not stale

### scan

**195 of 336 battles** (58%), 0 failed. Running 29 min, 398 battles/h, about 21 min left (ends ~09:03 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.5 overall, first 100 15.0, last 100 18.1; engine disables 1.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 64 | 0 | 79.51 | - | - | - | 14.2 |
| aa | 65 | 0 | 79.47 | -0.04 (14 robots) | ±1.32 | -2.06 .. +1.98 | 14.4 |
| pf | 66 | 0 | 79.27 | -0.20 (14 robots) | ±0.74 | -1.33 .. +0.92 | 20.8 |

APS = mean difference over the robots read x 14 panel robots / 14 pairings.
A/A: aa - c -0.04 pts over 14 robots; 1% band ±1.45 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 195 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 300 over 24` | halt | ok | 19.1 a battle over the last 24 (first 24: 15.9) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 141 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
07:56:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
07:56:51 start prep
07:56:54 progress pushed to origin claude/pc-skips-pack-progress (every 15 min)
07:58:49 prep exit=0 in 118 s
07:58:49 start livematch
07:58:49 watching livematch: 3 stop rule(s)
07:58:51 progress livematch: 0/248 (0%) battles, 0 failed
08:12:49 livematch exit=0 in 839 s
08:12:49 start scan
08:12:49 watching scan: 4 stop rule(s)
08:29:07 progress scan: 126/336 (38%) battles, 464/h, ETA 27 min, 0 failed, skips 15.8/battle (last 100), aa +0.33, pf -0.46
```
