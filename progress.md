# Queue dry-dd16: progress

Updated 2026-12-23 00:17:52 PC time (00:17 UTC), runner pid 31383.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 3 in 6 min
- `lock` skipped
- `gate` skipped
- `pr` skipped

### livematch

**4 of 4 battles** (100%), 0 failed. Running 6 min, 43 battles/h, about 0 min left (ends ~00:17 PC time). Last battle 0 min ago.
Skipped turns a battle: 137.8 overall, first 4 137.8, last 4 137.8; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2 | 0 | 60.84 | - | - | - | 8.0 |
| bb | 2 | 0 | 80.98 | +0.03 (2 robots) | ±0.01 | +0.02 .. +0.05 | 267.5 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
00:17:52   livematch: |---|---:|---:|---:|
00:17:52   livematch: | Bench | 60.8 | 81.0 | +20.14 |
00:17:52   livematch: | Live | 56.1 | 78.5 | +22.35 |
00:17:52   livematch: | Bench minus live, paired | +4.69 +- 13.27 | +2.48 +- 7.36 | -2.21 +- 5.91 |
00:17:52   livematch: | Skipped turns a battle | 8.0 | 267.5 | |
00:17:52   livematch: 
00:17:52   livematch: Why it fails:
00:17:52   livematch: 
00:17:52   livematch: - 29 panel robots have no seed both arms finished, or no live score: abc.Shadow, aw.Gilgalad, cb.fire.Firestarter, sheldor.mini.Foilist, mue.Ascendant, axeBots.Musashi, nat.Samekh, kc.serpent.WaveSerpent ...
00:17:52   livematch: - BeepBoop skips 268 turns a battle (at most 100.0)
00:17:52   livematch: 
00:17:52 skip lock (after livematch, which has not finished exit=0)
00:17:52 skip gate (after lock, which has not finished exit=0)
00:17:52 skip pr (after gate, which has not finished exit=0)
00:17:52 ALLDONE
```
