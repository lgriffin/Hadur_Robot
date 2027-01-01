# Queue pc-wall-rule: progress

Updated 2027-01-01 23:36:33 PC time (23:36 UTC), runner pid 48288.

- `prep` done, exit 0 in 2 min
- `livematch` done, exit 0 in 14 min
- `scan` running
- `ordinary` pending
- `pick` pending
- `doubt` pending
- `read` pending
- `pr` pending

### livematch

**248 of 248 battles** (100%), 0 failed. Running 14 min, 1081 battles/h, about 0 min left (ends ~22:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 9.8 overall, first 100 10.8, last 100 8.7; engine disables 8.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 124 | 0 | 70.59 | - | - | - | 17.1 |
| bb | 124 | 0 | 83.38 | +0.33 (31 robots) | ±0.06 | +0.23 .. +0.42 | 2.4 |

APS = mean difference over the robots read x 31 panel robots / 1219 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 248 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1132 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1119 h before this step started: check it is not stale

### scan

**2764 of 3456 battles** (80%), 0 failed. Running 1.5 h, 1626 battles/h, about 26 min left (ends ~00:02 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.4 overall, first 100 24.8, last 100 14.3; engine disables 125.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 921 | 0 | 83.31 | - | - | - | 17.2 |
| aa | 923 | 0 | 83.15 | -0.15 (72 robots) | ±0.24 | -0.53 .. +0.22 | 17.9 |
| wr | 920 | 0 | 84.08 | +0.85 (72 robots) | ±0.26 | +0.45 .. +1.25 | 17.1 |

APS = mean difference over the robots read x 72 panel robots / 72 pairings.
A/A: aa - c -0.15 pts over 72 robots; 1% band ±0.38 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 2764 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 100 arms wr` | halt | ok | 14.1 a battle over the last 100 (first 100: 22.3) |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 692 battles unrun (about 26 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
21:50:29 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
21:50:29 start prep
21:50:31 progress pushed to origin claude/pc-wall-rule-progress (every 15 min)
21:52:35 prep exit=0 in 125 s
21:52:35 start livematch
21:52:35 watching livematch: 3 stop rule(s)
21:53:30 progress livematch: 26/248 (10%) battles, 1691/h, ETA 8 min, 0 failed, skips 8.2/battle (last 100), bb +0.20
22:06:20 livematch exit=0 in 825 s
22:06:20 start scan
22:06:20 watching scan: 4 stop rule(s)
22:23:47 progress scan: 509/3456 (15%) battles, 1752/h, ETA 1.7 h, 0 failed, skips 19.3/battle (last 100), aa -0.50, wr +1.01
22:54:05 progress scan: 1547/3456 (45%) battles, 2058/h, ETA 56 min, 0 failed, skips 17.1/battle (last 100), aa -0.27, wr +0.75
23:24:25 progress scan: 2416/3456 (70%) battles, 1716/h, ETA 36 min, 0 failed, skips 13.9/battle (last 100), aa -0.12, wr +0.78
```
