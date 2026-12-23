# Queue dry-dd16: progress

Updated 2026-12-23 00:09:50 PC time (00:09 UTC), runner pid 29428.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 126 in 0 min
- `lock` skipped
- `gate` skipped
- `pr` skipped

### livematch

**0 of 4 battles** (0%), 0 failed. Running 0 min. Last battle 0 min ago.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 0 | 0 | - | - | - | - | - |
| bb | 0 | 0 | - | - | - | - | - |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 0 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun; every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:07:57 host vm: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 cores / 4 threads, 15.7 GB RAM; workers duel 1 team 1 melee 1 (auto); cpu constant calibrated; work /home/user/Hadur_Robot/hadur-bench/work
00:07:57 start prep
00:07:59 progress pushed to origin claude/dry-dd16-progress (every 15 min)
00:09:50 prep exit=0 in 112 s
00:09:50 start livematch
00:09:50 watching livematch: 3 stop rule(s)
00:09:50 livematch exit=126 in 0 s
00:09:50   livematch: /usr/bin/bash: line 1: ./bench-top20.sh: Permission denied
00:09:50 alert FAILED (gh exit 1): HTTP 403: GitHub GraphQL is not available from Claude Code sessions; use the REST API (gh api repos/{owner}/{repo}/...). To open a pull request, where this session may: push the branch, then gh api re
00:09:50 skip lock (after livematch, which has not finished exit=0)
00:09:50 skip gate (after lock, which has not finished exit=0)
00:09:50 skip pr (after gate, which has not finished exit=0)
00:09:50 ALLDONE
```
