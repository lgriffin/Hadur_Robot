# Queue pc-sabreur: progress

Updated 2026-12-15 01:55:14 PC time (01:55 UTC), runner pid 131316.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` running
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1061 battles/h, about 0 min left (ends ~01:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.5 overall, first 100 6.7, last 100 6.3; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 69.96 | - | - | - | 11.7 |
| bb | 124 | 0 | 83.85 | +0.35 (31 robots) | ±0.06 | +0.26 .. +0.44 | 1.3 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 704 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 691 h before this step started: check it is not stale

### scan

**288 of 288 battles** (100%), 0 failed. Running 2 min, 8475 battles/h, about 0 min left (ends ~01:54 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.2 overall, first 100 19.4, last 100 15.6; engine disables 2.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 96 | 0 | 81.72 | - | - | - | 18.1 |
| aa | 96 | 0 | 81.49 | -0.45 (2 robots) | ±0.45 | -1.14 .. +0.23 | 17.1 |
| rs | 96 | 0 | 83.18 | +3.15 (2 robots) | ±0.40 | +2.53 .. +3.76 | 16.3 |

APS = mean difference over the robots read x 2 panel robots / 1 pairings.
A/A: aa - c -0.23 pts over 2 robots; 1% band ±1.19 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 288 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.8 a battle over the last 24 (first 24: 20.6) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:37:04 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
01:37:04 start prep
01:37:06 progress pushed to origin claude/pc-sabreur-progress (every 15 min)
01:38:43 prep exit=0 in 99 s
01:38:43 start livematch
01:38:43 watching livematch: 3 stop rule(s)
01:39:05 progress livematch: 6/248 (2%) battles, 1022/h, ETA 14 min, 0 failed, skips 2.7/battle (last 100)
01:52:45 livematch exit=0 in 841 s
01:52:45 start scan
01:52:45 watching scan: 4 stop rule(s)
01:54:48 scan exit=0 in 122 s
01:54:48 start read
```
