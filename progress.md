# Queue pc-team-moves: progress

Updated 2026-12-01 17:06:42 PC time (17:06 UTC), runner pid 102592.

- `tvprep` done, exit 0 in 3 min
- `tvpmv` done, exit 0 in 16 min
- `tvpmr` done, exit 0 in 17 min
- `tvpilot` done, exit 0 in 0 min
- `tvbb` done, exit 0 in 2.7 h
- `tvmv` running
- `tvmr` pending
- `tvgate` pending
- `tvpr` pending

### tvpmv

**128 of 128 battles** (100%), 0 failed. Running 16 min, 481 battles/h, about 0 min left (ends ~11:38 PC time). Last battle 0 min ago.
Skipped turns a battle: 17.3 overall, first 100 19.3, last 100 15.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tvpmr

**128 of 128 battles** (100%), 0 failed. Running 17 min, 451 battles/h, about 0 min left (ends ~11:55 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.1 overall, first 100 23.9, last 100 20.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tvbb

**1080 of 1080 battles** (100%), 0 failed. Running 2.7 h, 402 battles/h, about 0 min left (ends ~14:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 12.2 overall, first 100 23.4, last 100 0.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 1080 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 6.5 a battle over the last 200 (first 200: 20.3) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tvmv

**948 of 1080 battles** (88%), 0 failed. Running 2.5 h, 378 battles/h, about 21 min left (ends ~17:27 PC time). Last battle 0 min ago.
Skipped turns a battle: 4.3 overall, first 100 0.4, last 100 11.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 948 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 9.1 a battle over the last 200 (first 200: 2.9) |

Stopping now would leave 132 battles unrun (about 21 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
11:55:12 start tvbb
11:55:12 watching tvbb: 3 stop rule(s)
12:23:40 progress tvbb: 148/1080 (14%) battles, 312/h, ETA 3.0 h, 0 failed, skips 18.5/battle (last 100)
12:53:53 progress tvbb: 366/1080 (34%) battles, 374/h, ETA 1.9 h, 0 failed, skips 11.3/battle (last 100)
13:24:06 progress tvbb: 605/1080 (56%) battles, 408/h, ETA 1.2 h, 0 failed, skips 8.7/battle (last 100)
13:54:17 progress tvbb: 746/1080 (69%) battles, 376/h, ETA 53 min, 0 failed, skips 6.8/battle (last 100)
14:24:30 progress tvbb: 980/1080 (91%) battles, 394/h, ETA 15 min, 0 failed, skips 13.0/battle (last 100)
14:36:15 tvbb exit=0 in 9663 s
14:36:15 start tvmv
14:36:15 watching tvmv: 3 stop rule(s)
14:54:43 progress tvmv: 68/1080 (6%) battles, 221/h, ETA 4.6 h, 0 failed, skips 0.1/battle (last 100)
15:24:57 progress tvmv: 260/1080 (24%) battles, 320/h, ETA 2.6 h, 0 failed, skips 5.2/battle (last 100)
15:55:10 progress tvmv: 485/1080 (45%) battles, 369/h, ETA 1.6 h, 0 failed, skips 0.0/battle (last 100)
16:25:24 progress tvmv: 686/1080 (64%) battles, 377/h, ETA 1.0 h, 0 failed, skips 5.5/battle (last 100)
16:55:37 progress tvmv: 861/1080 (80%) battles, 371/h, ETA 35 min, 0 failed, skips 5.9/battle (last 100)
```
