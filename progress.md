# Queue pc-locks41: progress

Updated 2026-11-29 04:36:32 PC time (04:36 UTC), runner pid 15140.

- `prep` done, exit 0 in 7 min
- `livematch` done, exit 0 in 8 min
- `lock` running
- `stage` pending
- `lock-fgp` pending
- `lock-rbx4` pending
- `lock-dn` pending
- `lock-pm` pending
- `lock-pmx` pending
- `lock-x0` pending
- `lock-cpl` pending
- `lock-pb` pending
- `lock-mt` pending
- `gate` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 8 min, 913 battles/h, about 0 min left (ends ~03:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 5.6 overall, first 100 5.2, last 100 5.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 69.86 | - | - | - | 10.2 |
| bb | 62 | 0 | 84.22 | +0.37 (31 robots) | ±0.06 | +0.28 .. +0.45 | 1.0 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 321 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 308 h before this step started: check it is not stale

### lock

**1529 of 1536 battles** (100%), 0 failed. Running 1.5 h, 1084 battles/h, about 0 min left (ends ~04:36 PC time). Last battle 1 min ago.
Skipped turns a battle: 10.8 overall, first 100 11.5, last 100 11.2; engine disables 4.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 764 | 0 | 74.00 | - | - | - | 10.8 |
| aa | 765 | 0 | 73.76 | -0.00 (16 robots) | ±0.00 | -0.01 .. +0.00 | 10.9 |

APS = mean difference over the robots read x 16 panel robots / 1217 pairings.
A/A: aa - c -0.24 pts over 16 robots; 1% band ±0.42 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1529 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 10.1 a battle over the last 24 (first 24: 13.0) |
| `stall 30m` | halt | ok | last battle 1 min ago |

Stopping now would leave 7 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:50:36 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
02:50:36 start prep
02:50:39 progress pushed to origin claude/pc-locks41-progress (every 15 min)
02:57:57 prep exit=0 in 440 s
02:57:57 start livematch
02:57:57 watching livematch: 3 stop rule(s)
02:58:39 progress livematch: 19/124 (15%) battles, 1618/h, ETA 4 min, 0 failed, skips 4.9/battle (last 100), bb +0.25
03:06:06 livematch exit=0 in 488 s
03:06:06 start lock
03:06:06 watching lock: 4 stop rule(s)
03:28:55 progress lock: 364/1536 (24%) battles, 958/h, ETA 1.2 h, 0 failed, skips 10.5/battle (last 100), aa -0.01
03:59:11 progress lock: 849/1536 (55%) battles, 964/h, ETA 43 min, 0 failed, skips 10.4/battle (last 100), aa -0.01
04:29:28 progress lock: 1395/1536 (91%) battles, 1072/h, ETA 8 min, 0 failed, skips 11.9/battle (last 100), aa -0.00
```
