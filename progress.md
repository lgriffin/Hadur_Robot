# Queue pc-shield-hold: progress

Updated 2026-12-11 01:39:51 PC time (01:39 UTC), runner pid 153480.

- `prep` done, exit 0 in 0 min
- `livematch` done, exit 0 in 8 min
- `aajar` done, exit 0 in 1 min
- `pin` done, exit 0 in 31 min
- `mid` running
- `tight` skipped
- `read` skipped
- `pr` skipped

### pin

**1800 of 1800 battles** (100%), 0 failed. Running 31 min, 3462 battles/h, about 0 min left (ends ~01:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.7 overall, first 100 23.0, last 100 15.4; engine disables 100.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 900 | 0 | 94.39 | - | - | - | 18.7 |
| aa | 900 | 0 | 94.33 | -0.07 (150 robots) | ±0.25 | -0.45 .. +0.32 | 18.6 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.
A/A: aa - c -0.07 pts over 150 robots; 1% band ±0.39 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 1800 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### mid

**777 of 1800 battles** (43%), 0 failed. Running 13 min, 3538 battles/h, about 17 min left (ends ~01:57 PC time). Last battle 0 min ago.
Skipped turns a battle: 21.2 overall, first 100 21.6, last 100 21.2; engine disables 14.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 388 | 0 | 94.50 | - | - | - | 21.1 |
| aa | 389 | 0 | 94.42 | -0.09 (145 robots) | ±0.55 | -0.92 .. +0.75 | 21.3 |

APS = mean difference over the robots read x 150 panel robots / 150 pairings.
A/A: aa - c -0.09 pts over 145 robots; 1% band ±0.59 (inside).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 777 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 1023 battles unrun (about 17 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
10:52:10 skip pr (after read, which has not finished exit=0)
10:52:10 ALLDONE
00:54:15 host lgriffin_home: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 24 cores / 48 threads, 127.2 GB RAM; workers duel 12 team 12 melee 12 (auto); cpu constant 1544834; work D:\code\Hadur_Robot\hadur-bench\work
00:54:15 skip prep (already exit=0)
00:54:15 skip livematch (already exit=0)
00:54:15 start aajar
00:54:18 progress pushed to origin claude/pc-shield-hold-progress (every 15 min)
00:55:11 aajar exit=0 in 55 s
00:55:11 start pin
00:55:11 watching pin: 3 stop rule(s)
00:55:16 progress pin: 0/1800 (0%) battles, 0 failed
01:25:41 progress pin: 1765/1800 (98%) battles, 3508/h, ETA 1 min, 0 failed, skips 17.0/battle (last 100), aa -0.10
01:26:40 pin exit=0 in 1889 s
01:26:40 start mid
01:26:40 watching mid: 3 stop rule(s)
```
