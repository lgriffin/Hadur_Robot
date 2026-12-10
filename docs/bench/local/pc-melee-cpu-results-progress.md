# Queue pc-melee-cpu: progress

Updated 2026-12-10 07:01:25 PC time (07:01 UTC), runner pid 130212.

- `mcprep` done, exit 0 in 2 min
- `mcaa` done, exit 0 in 17 min
- `mcbb` done, exit 0 in 18 min
- `mcla` done, exit 0 in 18 min
- `mcha` running
- `mcread` pending
- `mcpr` pending

### mcaa

**184 of 184 battles** (100%), 0 failed. Running 17 min, 639 battles/h, about 0 min left (ends ~06:08 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.2 overall, first 100 33.2, last 100 30.8.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 184 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### mcbb

**184 of 184 battles** (100%), 0 failed. Running 18 min, 627 battles/h, about 0 min left (ends ~06:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.5 overall, first 100 33.9, last 100 30.5.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 184 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### mcla

**184 of 184 battles** (100%), 0 failed. Running 18 min, 627 battles/h, about 0 min left (ends ~06:43 PC time). Last battle 0 min ago.
Skipped turns a battle: 25.8 overall, first 100 23.0, last 100 28.4.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 184 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### mcha

**180 of 184 battles** (98%), 0 failed. Running 17 min, 619 battles/h, about 0 min left (ends ~07:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 55.1 overall, first 100 52.7, last 100 63.3.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 180 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 4 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
05:51:31 mcprep exit=0 in 102 s
05:51:31 start mcaa
05:51:31 watching mcaa: 2 stop rule(s)
05:51:50 progress mcaa: 0/184 (0%) battles, 0 failed
06:08:47 mcaa exit=0 in 1036 s
06:08:47 start mcbb
06:08:47 watching mcbb: 2 stop rule(s)
06:22:05 progress mcbb: 128/184 (70%) battles, 578/h, ETA 6 min, 0 failed, skips 33.0/battle (last 100)
06:26:23 mcbb exit=0 in 1055 s
06:26:23 start mcla
06:26:23 watching mcla: 2 stop rule(s)
06:43:59 mcla exit=0 in 1055 s
06:43:59 start mcha
06:43:59 watching mcha: 2 stop rule(s)
06:52:20 progress mcha: 84/184 (46%) battles, 603/h, ETA 10 min, 0 failed, skips 48.3/battle (last 100)
```
