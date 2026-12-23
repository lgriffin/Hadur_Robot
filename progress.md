# Queue dry-dd16: progress

Updated 2026-12-23 00:28:21 PC time (00:28 UTC), runner pid 384.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 3 in 6 min
- `lock` done, exit 0 in 9 min
- `gate` done, exit 0 in 0 min
- `pr` done, exit 0 in 0 min

### lock

**4 of 4 battles** (100%), 0 failed. Running 9 min, 27 battles/h, about 0 min left (ends ~00:28 PC time). Last battle 0 min ago.
Skipped turns a battle: 53.2 overall, first 4 53.2, last 4 53.2; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 1 | 0 | 68.93 | - | - | - | 171.0 |
| aa | 1 | 0 | 32.92 | -0.03 (1 robots) | - | - | 20.0 |
| dp | 1 | 0 | 45.23 | -0.00 (1 robots) | - | - | 17.0 |
| dc | 1 | 0 | 56.55 | +0.00 (1 robots) | - | - | 5.0 |

APS = mean difference over the robots read x 1 panel robots / 1217 pairings.
A/A: aa - c -36.01 pts over 1 robots; 1% band ±11.68 (OUTSIDE: comparisons void).

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4 |
| `dead 8` | halt | ok | every arm scoring |
| `skips 60 over 24` | halt | waiting | 4 of 24 battles to read |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:17:52 skip lock (after livematch, which has not finished exit=0)
00:17:52 skip gate (after lock, which has not finished exit=0)
00:17:52 skip pr (after gate, which has not finished exit=0)
00:17:52 ALLDONE
00:19:21 host vm: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 cores / 4 threads, 15.7 GB RAM; workers duel 1 team 1 melee 1 (auto); cpu constant calibrated; work /home/user/Hadur_Robot/hadur-bench/work
00:19:21 start lock
00:19:21 watching lock: 4 stop rule(s)
00:19:24 progress pushed to origin claude/dry-dd16-progress (every 15 min)
00:20:21 progress lock: 0/4 (0%) battles, 0 failed
00:28:21 lock exit=0 in 539 s
00:28:21 start gate
00:28:21 gate exit=0 in 0 s
00:28:21 start pr
00:28:21 pr exit=0 in 0 s
00:28:21 ALLDONE
```
