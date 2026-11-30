# Queue pc-team-family2: progress

Updated 2026-11-30 06:51:35 PC time (06:51 UTC), runner pid 76832.

- `tgprep` done, exit 0 in 3 min
- `tgpf4` done, exit 0 in 16 min
- `tgpilot` done, exit 0 in 0 min
- `tgbb` done, exit 0 in 2.5 h
- `tgfd` done, exit 0 in 2.5 h
- `tgf4` running
- `tggate` pending
- `tgpr` pending

### tgpf4

**128 of 128 battles** (100%), 0 failed. Running 16 min, 477 battles/h, about 0 min left (ends ~01:07 PC time). Last battle 0 min ago.
Skipped turns a battle: 20.4 overall, first 100 22.6, last 100 18.9.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 128 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | waiting | 128 of 200 battles to read |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tgbb

**1080 of 1080 battles** (100%), 0 failed. Running 2.5 h, 436 battles/h, about 0 min left (ends ~03:36 PC time). Last battle 0 min ago.
Skipped turns a battle: 15.5 overall, first 100 33.0, last 100 3.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 1080 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 10.0 a battle over the last 200 (first 200: 27.4) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tgfd

**1080 of 1080 battles** (100%), 0 failed. Running 2.5 h, 439 battles/h, about 0 min left (ends ~06:04 PC time). Last battle 0 min ago.
Skipped turns a battle: 13.8 overall, first 100 27.8, last 100 2.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 1080 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 8.9 a battle over the last 200 (first 200: 23.3) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### tgf4

**297 of 1080 battles** (28%), 0 failed. Running 48 min, 375 battles/h, about 2.1 h left (ends ~08:56 PC time). Last battle 0 min ago.
Skipped turns a battle: 18.9 overall, first 100 24.7, last 100 16.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 297 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 15.9 a battle over the last 200 (first 200: 20.1) |

Stopping now would leave 783 battles unrun (about 2.1 h); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:22:37 progress tgbb: 516/1080 (48%) battles, 413/h, ETA 1.4 h, 0 failed, skips 19.6/battle (last 100)
02:52:49 progress tgbb: 706/1080 (65%) battles, 403/h, ETA 56 min, 0 failed, skips 8.3/battle (last 100)
03:23:02 progress tgbb: 953/1080 (88%) battles, 423/h, ETA 18 min, 0 failed, skips 18.9/battle (last 100)
03:36:25 tgbb exit=0 in 8921 s
03:36:25 start tgfd
03:36:25 watching tgfd: 3 stop rule(s)
03:53:16 progress tgfd: 78/1080 (7%) battles, 278/h, ETA 3.6 h, 0 failed, skips 27.9/battle (last 100)
04:23:32 progress tgfd: 298/1080 (28%) battles, 380/h, ETA 2.1 h, 0 failed, skips 21.3/battle (last 100)
04:53:47 progress tgfd: 551/1080 (51%) battles, 427/h, ETA 1.2 h, 0 failed, skips 14.2/battle (last 100)
05:23:59 progress tgfd: 716/1080 (66%) battles, 399/h, ETA 55 min, 0 failed, skips 7.8/battle (last 100)
05:54:12 progress tgfd: 985/1080 (91%) battles, 429/h, ETA 13 min, 0 failed, skips 14.5/battle (last 100)
06:04:01 tgfd exit=0 in 8856 s
06:04:01 start tgf4
06:04:01 watching tgf4: 3 stop rule(s)
06:24:24 progress tgf4: 97/1080 (9%) battles, 286/h, ETA 3.4 h, 0 failed, skips 25.0/battle (last 100)
```
