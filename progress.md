# Queue pc-melee-open: progress

Updated 2026-11-29 15:17:41 PC time (15:17 UTC), runner pid 100492.

- `moprep` done, exit 0 in 3 min
- `moaa` done, exit 0 in 26 min
- `mobb` done, exit 0 in 26 min
- `moml` done, exit 0 in 26 min
- `mohd` done, exit 0 in 25 min
- `moread` done, exit 0 in 0 min
- `mopr` done, exit 0 in 0 min

### mobb

**276 of 276 battles** (100%), 0 failed. Running 26 min, 648 battles/h, about 0 min left (ends ~14:26 PC time). Last battle 0 min ago.
Skipped turns a battle: 33.5 overall, first 100 37.6, last 100 30.6.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 276 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### moml

**276 of 276 battles** (100%), 0 failed. Running 26 min, 643 battles/h, about 0 min left (ends ~14:52 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.5 overall, first 100 33.9, last 100 32.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 276 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### mohd

**276 of 276 battles** (100%), 0 failed. Running 25 min, 660 battles/h, about 0 min left (ends ~15:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 32.1 overall, first 100 34.8, last 100 30.0.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 20` | halt | ok | 0 failed of 276 |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
14:01:57 progress mobb: 6/276 (2%) battles, 358/h, ETA 45 min, 0 failed, skips 64.7/battle (last 100)
14:26:31 mobb exit=0 in 1533 s
14:26:31 start moml
14:26:31 watching moml: 2 stop rule(s)
14:32:10 progress moml: 48/276 (17%) battles, 509/h, ETA 27 min, 0 failed, skips 30.0/battle (last 100)
14:52:15 moml exit=0 in 1544 s
14:52:15 start mohd
14:52:15 watching mohd: 2 stop rule(s)
15:02:22 progress mohd: 114/276 (41%) battles, 676/h, ETA 14 min, 0 failed, skips 35.0/battle (last 100)
15:17:20 mohd exit=0 in 1505 s
15:17:20 start moread
15:17:33 moread exit=0 in 12 s
15:17:33 start mopr
15:17:41 mopr exit=0 in 8 s
15:17:41 ALLDONE
```
