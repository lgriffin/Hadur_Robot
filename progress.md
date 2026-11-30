# Queue pc-team-family2: progress

Updated 2026-11-30 08:31:28 PC time (08:31 UTC), runner pid 76832.

- `tgprep` done, exit 0 in 3 min
- `tgpf4` done, exit 0 in 16 min
- `tgpilot` done, exit 0 in 0 min
- `tgbb` done, exit 0 in 2.5 h
- `tgfd` done, exit 0 in 2.5 h
- `tgf4` done, exit 0 in 2.5 h
- `tggate` done, exit 0 in 0 min
- `tgpr` done, exit 0 in 0 min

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

**1080 of 1080 battles** (100%), 0 failed. Running 2.5 h, 440 battles/h, about 0 min left (ends ~08:31 PC time). Last battle 0 min ago.
Skipped turns a battle: 11.8 overall, first 100 24.7, last 100 2.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 10` | halt | ok | 0 failed of 1080 |
| `stall 30m` | halt | ok | last battle 0 min ago |
| `skips 60 over 200` | halt | ok | 7.4 a battle over the last 200 (first 200: 20.1) |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:54:12 progress tgfd: 985/1080 (91%) battles, 429/h, ETA 13 min, 0 failed, skips 14.5/battle (last 100)
06:04:01 tgfd exit=0 in 8856 s
06:04:01 start tgf4
06:04:01 watching tgf4: 3 stop rule(s)
06:24:24 progress tgf4: 97/1080 (9%) battles, 286/h, ETA 3.4 h, 0 failed, skips 25.0/battle (last 100)
06:54:36 progress tgf4: 326/1080 (30%) battles, 387/h, ETA 1.9 h, 0 failed, skips 13.4/battle (last 100)
07:24:49 progress tgf4: 585/1080 (54%) battles, 434/h, ETA 1.1 h, 0 failed, skips 9.2/battle (last 100)
07:55:01 progress tgf4: 753/1080 (70%) battles, 407/h, ETA 48 min, 0 failed, skips 6.2/battle (last 100)
08:25:14 progress tgf4: 1017/1080 (94%) battles, 432/h, ETA 9 min, 0 failed, skips 9.5/battle (last 100)
08:31:19 tgf4 exit=0 in 8837 s
08:31:19 start tggate
08:31:20 tggate exit=0 in 0 s
08:31:20 start tgpr
08:31:28 tgpr exit=0 in 8 s
08:31:28 ALLDONE
```
