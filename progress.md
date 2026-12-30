# Queue pc-aps-check8: progress

Updated 2026-12-30 02:18:23 PC time (02:18 UTC), runner pid 51468.

- `prep` done, exit 0 in 3 min
- `livematch` done, exit 0 in 8 min
- `census` running
- `read` pending
- `pr` pending

### livematch

**124 of 124 battles** (100%), 0 failed. Running 9 min, 875 battles/h, about 0 min left (ends ~01:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 8.6 overall, first 100 7.9, last 100 8.6; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 62 | 0 | 70.64 | - | - | - | 15.4 |
| bb | 62 | 0 | 83.18 | +0.32 (31 robots) | ±0.06 | +0.23 .. +0.41 | 1.9 |

APS = mean difference over the robots read x 31 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 124 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

> warning: arm c's jar bisect/live/hadur117.Hadur_3.22.jar was built 1064 h before this step started: check it is not stale

> warning: arm bb's jar opponents/kc.mega.BeepBoop_2.0.jar was built 1051 h before this step started: check it is not stale

### census

**783 of 7272 battles** (11%), 0 failed. Running 49 min, 926 battles/h, about 7.0 h left (ends ~09:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 51.4 overall, first 100 58.2, last 100 48.9; engine disables 443.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 262 | 0 | 96.18 | - | - | - | 53.1 |
| aa | 261 | 0 | 96.06 | -0.21 (243 robots) | ±0.29 | -0.65 .. +0.23 | 54.7 |
| m | 260 | 0 | 95.25 | -0.76 (240 robots) | ±0.37 | -1.33 .. -0.19 | 46.3 |

APS = mean difference over the robots read x 1212 panel robots / 1217 pairings.
A/A: aa - c -0.21 pts over 243 robots; 1% band ±0.73 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 783 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 200 arms c aa` | halt | ok | 53.4 a battle over the last 200 (first 200: 58.8) |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `aa after 20%` | halt | waiting | checks from 20% of the battles (now 11%) |

Stopping now would leave 6489 battles unrun (about 7.0 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
01:17:51 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1756609; work D:\code\Hadur_Robot\hadur-bench\work
01:17:51 start prep
01:17:54 progress pushed to origin claude/pc-aps-check8-progress (every 15 min)
01:20:56 prep exit=0 in 184 s
01:20:56 start livematch
01:20:56 watching livematch: 3 stop rule(s)
01:21:52 progress livematch: 25/124 (20%) battles, 1598/h, ETA 4 min, 0 failed, skips 8.4/battle (last 100), bb +0.32
01:29:26 livematch exit=0 in 510 s
01:29:26 start census
01:29:26 watching census: 5 stop rule(s)
01:52:08 progress census: 380/7272 (5%) battles, 1005/h, ETA 6.9 h, 0 failed, skips 44.8/battle (last 100), aa -0.05, m -0.58
```
