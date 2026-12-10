# Queue pc-melee-cpu: progress

Updated 2026-12-10 07:01:54 PC time (07:01 UTC), runner pid 130212.

- `mcprep` done, exit 0 in 2 min
- `mcaa` done, exit 0 in 17 min
- `mcbb` done, exit 0 in 18 min
- `mcla` done, exit 0 in 18 min
- `mcha` done, exit 0 in 18 min
- `mcread` done, exit 0 in 0 min
- `mcpr` done, exit 0 in 0 min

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

**184 of 184 battles** (100%), 0 failed. Running 18 min, 624 battles/h, about 0 min left (ends ~07:01 PC time). Last battle 0 min ago.
Skipped turns a battle: 57.0 overall, first 100 52.7, last 100 64.2.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 184 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
06:08:47 watching mcbb: 2 stop rule(s)
06:22:05 progress mcbb: 128/184 (70%) battles, 578/h, ETA 6 min, 0 failed, skips 33.0/battle (last 100)
06:26:23 mcbb exit=0 in 1055 s
06:26:23 start mcla
06:26:23 watching mcla: 2 stop rule(s)
06:43:59 mcla exit=0 in 1055 s
06:43:59 start mcha
06:43:59 watching mcha: 2 stop rule(s)
06:52:20 progress mcha: 84/184 (46%) battles, 603/h, ETA 10 min, 0 failed, skips 48.3/battle (last 100)
07:01:41 mcha exit=0 in 1061 s
07:01:41 start mcread
07:01:46 mcread exit=0 in 4 s
07:01:46 start mcpr
07:01:54 mcpr exit=0 in 8 s
07:01:54 ALLDONE
```
