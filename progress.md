# Queue pc-team-calib: progress

Updated 2026-12-26 02:31:13 PC time (02:31 UTC), runner pid 179604.

- `tcprep` done, exit 0 in 2 min
- `tcca` done, exit 0 in 1.4 h
- `tcaa` done, exit 0 in 1.4 h
- `tcgate` done, exit 0 in 0 min
- `tcpr` done, exit 0 in 0 min

### tcca

**576 of 576 battles** (100%), 0 failed. Running 1.4 h, 405 battles/h, about 0 min left (ends ~01:06 PC time). Last battle 0 min ago.
Skipped turns a battle: 3.1 overall, first 100 2.8, last 100 2.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 576 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 3.1 a battle over the last 200 (first 200: 3.1) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tcaa

**576 of 576 battles** (100%), 0 failed. Running 1.4 h, 410 battles/h, about 0 min left (ends ~02:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 3.0 overall, first 100 2.8, last 100 2.7.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 576 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 3.0 a battle over the last 200 (first 200: 3.1) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
23:41:56 progress tcca: 0/576 (0%) battles, 0 failed
00:12:15 progress tcca: 170/576 (30%) battles, 330/h, ETA 1.2 h, 0 failed, skips 3.1/battle (last 100)
00:42:34 progress tcca: 413/576 (72%) battles, 405/h, ETA 24 min, 0 failed, skips 3.1/battle (last 100)
01:06:43 tcca exit=0 in 5124 s
01:06:43 start tcaa
01:06:44 watching tcaa: 3 stop rule(s)
01:12:53 progress tcaa: 36/576 (6%) battles, 350/h, ETA 1.5 h, 0 failed, skips 2.9/battle (last 100)
01:43:13 progress tcaa: 206/576 (36%) battles, 339/h, ETA 1.1 h, 0 failed, skips 3.5/battle (last 100)
02:13:32 progress tcaa: 464/576 (81%) battles, 417/h, ETA 16 min, 0 failed, skips 3.2/battle (last 100)
02:31:03 tcaa exit=0 in 5059 s
02:31:03 start tcgate
02:31:05 tcgate exit=0 in 1 s
02:31:05 start tcpr
02:31:13 tcpr exit=0 in 8 s
02:31:13 ALLDONE
```
