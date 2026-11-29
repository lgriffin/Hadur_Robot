# Queue pc-team-family: progress

Updated 2026-11-29 12:28:36 PC time (12:28 UTC), runner pid 84900.

- `tfprep` done, exit 0 in 3 min
- `tfpfn` done, exit 0 in 16 min
- `tfpfd` done, exit 0 in 16 min
- `tfpilot` done, exit 0 in 0 min
- `tfbb` done, exit 0 in 2.4 h
- `tffn` done, exit 0 in 2.4 h
- `tffd` running
- `tfgate` pending
- `tfpr` pending

### tfpfn

**128 of 128 battles** (100%), 0 failed. Running 16 min, 477 battles/h, about 0 min left (ends ~06:29 PC time). Last battle 0 min ago.
Skipped turns a battle: 28.0 overall, first 100 31.2, last 100 25.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tfpfd

**128 of 128 battles** (100%), 0 failed. Running 16 min, 479 battles/h, about 0 min left (ends ~06:45 PC time). Last battle 0 min ago.
Skipped turns a battle: 22.7 overall, first 100 24.8, last 100 20.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tfbb

**1080 of 1080 battles** (100%), 0 failed. Running 2.4 h, 454 battles/h, about 0 min left (ends ~09:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 16.8 overall, first 100 36.2, last 100 3.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 1080 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 10.2 a battle over the last 200 (first 200: 29.7) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tffn

**1080 of 1080 battles** (100%), 0 failed. Running 2.4 h, 443 battles/h, about 0 min left (ends ~11:34 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.6 overall, first 100 31.4, last 100 3.1.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 1080 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 10.4 a battle over the last 200 (first 200: 26.5) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tffd

**355 of 1080 battles** (33%), 0 failed. Running 54 min, 396 battles/h, about 1.8 h left (ends ~14:18 PC time). Last battle 0 min ago.
Skipped turns a battle: 19.9 overall, first 100 26.3, last 100 14.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 355 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 16.8 a battle over the last 200 (first 200: 21.9) |

Stopping now would leave 725 battles unrun (about 1.8 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
08:14:48 progress tfbb: 669/1080 (62%) battles, 452/h, ETA 55 min, 0 failed, skips 9.6/battle (last 100)
08:45:00 progress tfbb: 853/1080 (79%) battles, 430/h, ETA 32 min, 0 failed, skips 12.0/battle (last 100)
09:08:35 tfbb exit=0 in 8557 s
09:08:35 start tffn
09:08:35 watching tffn: 3 stop rule(s)
09:15:13 progress tffn: 24/1080 (2%) battles, 217/h, ETA 4.9 h, 0 failed, skips 29.2/battle (last 100)
09:45:26 progress tffn: 208/1080 (19%) battles, 339/h, ETA 2.6 h, 0 failed, skips 22.4/battle (last 100)
10:15:39 progress tffn: 448/1080 (41%) battles, 401/h, ETA 1.6 h, 0 failed, skips 14.7/battle (last 100)
10:45:52 progress tffn: 684/1080 (63%) battles, 422/h, ETA 56 min, 0 failed, skips 8.4/battle (last 100)
11:16:05 progress tffn: 902/1080 (84%) battles, 424/h, ETA 25 min, 0 failed, skips 11.1/battle (last 100)
11:34:46 tffn exit=0 in 8771 s
11:34:46 start tffd
11:34:46 watching tffd: 3 stop rule(s)
11:46:18 progress tffd: 41/1080 (4%) battles, 213/h, ETA 4.9 h, 0 failed, skips 28.5/battle (last 100)
12:16:31 progress tffd: 251/1080 (23%) battles, 361/h, ETA 2.3 h, 0 failed, skips 18.8/battle (last 100)
```
