# Queue dry-grande: progress

Updated 2026-12-23 02:51:42 PC time (02:51 UTC), runner pid 15134.

- `prep` done, exit 0 in 2 min
- `livematch` failed, exit 3 in 5 min
- `lock` pending
- `gate` pending
- `pr` pending

### livematch

**4 of 4 battles** (100%), 0 failed. Running 5 min, 50 battles/h, about 0 min left (ends ~02:51 PC time). Last battle 0 min ago.
Skipped turns a battle: 66.5 overall, first 4 66.5, last 4 66.5; engine disables 0.

| arm | battles | failed | share | vs control (APS) | 95% | stop-rule bound (z 3) | skips |
|---|---:|---:|---:|---:|---:|---:|---:|
| c | 2 | 0 | 55.69 | - | - | - | 4.5 |
| bb | 2 | 0 | 82.12 | +0.04 (2 robots) | ±0.01 | +0.03 .. +0.06 | 128.5 |

APS = mean difference over the robots read x 2 panel robots / 1217 pairings.

| stop rule | on trip | state | now |
|---|---|---|---|
| `fails 30` | halt | ok | 0 failed of 4 |
| `dead 8` | halt | ok | every arm scoring |
| `stall 30m` | halt | ok | last battle 0 min ago |

Stopping now would leave 0 battles unrun (about 0 min); every battle already fought is kept and a rerun resumes from it.

### Queue log (last lines)

```
02:46:55 watching livematch: 3 stop rule(s)
02:47:01 progress livematch: 0/4 (0%) battles, 0 failed
02:51:42 livematch exit=3 in 286 s
02:51:42   livematch: | Skipped turns a battle | 4.5 | 128.5 | |
02:51:42   livematch: 
02:51:42   livematch: Why it fails:
02:51:42   livematch: 
02:51:42   livematch: - 29 panel robots have no seed both arms finished, or no live score: abc.Shadow, aw.Gilgalad, cb.fire.Firestarter, sheldor.mini.Foilist, mue.Ascendant, axeBots.Musashi, nat.Samekh, kc.serpent.WaveSerpent ...
02:51:42   livematch: - BeepBoop skips 128 turns a battle (at most 100.0)
02:51:42   livematch: 
02:51:42   livematch: Marginal:
02:51:42   livematch: 
02:51:42   livematch: - gap off live by +4.08 +- 16.70 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise
02:51:42   livematch: - BeepBoop off its live level by +3.62 +- 4.47 points: past the tolerance 3.0, but the 95% interval reaches it, so seed noise
02:51:42   livematch: 
```
