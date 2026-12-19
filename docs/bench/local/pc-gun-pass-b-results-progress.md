# Queue pc-gun-pass-b: progress

Updated 2026-12-19 00:10:05 PC time (00:10 UTC), runner pid 169748.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` done, exit 0 in 2 min
- `read` done, exit 0 in 0 min
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1059 battles/h, about 0 min left (ends ~00:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 6.6 overall, first 100 6.7, last 100 6.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.54 | - | - | - | 11.7 |
| bb | 124 | 0 | 84.01 | +0.34 (31 robots) | ±0.05 | +0.27 .. +0.42 | 1.5 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 798 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 785 h before this step started: check it is not stale

### scan

**144 of 144 battles** (100%), 0 failed. Running 2 min, 3621 battles/h, about 0 min left (ends ~00:10 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.2 overall, first 100 19.4, last 100 16.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 48 | 0 | 82.99 | - | - | - | 18.1 |
| aa | 48 | 0 | 83.05 | +0.06 (2 robots) | ±2.26 | -3.40 .. +3.52 | 17.9 |
| gp | 48 | 0 | 86.06 | +3.03 (2 robots) | ±3.62 | -2.51 .. +8.58 | 18.6 |

APS = mean difference over the robots read x 2 panel robots / 2 pairings.
A/A: aa - c +0.06 pts over 2 robots; 1% band ±1.69 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 144 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | ok | 14.2 a battle over the last 24 (first 24: 24.4) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:51:54 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
23:51:54 start prep
23:51:57 progress pushed to origin claude/pc-gun-pass-b-progress (every 15 min)
23:53:37 prep exit=0 in 102 s
23:53:37 start livematch
23:53:37 watching livematch: 3 stop rule(s)
23:53:55 progress livematch: 4/248 (2%) battles, 795/h, ETA 18 min, 0 failed, skips 0.2/battle (last 100)
00:07:40 livematch exit=0 in 842 s
00:07:40 start scan
00:07:40 watching scan: 4 stop rule(s)
00:10:03 scan exit=0 in 143 s
00:10:03 start read
00:10:05 read exit=0 in 1 s
```
