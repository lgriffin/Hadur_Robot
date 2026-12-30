# Melee: MGUN-31 and MGUN-32 with the neighbour cache, against master, 3.27

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.3 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 64.3% of 4195 | 9.8% | 53.4 | 89.9% | 36.3 | - |
| bb | -0.18 ± 0.16 | 46 | 368 (0) | 64.0% of 2090 (-0.3) | 9.8% (+0.0) | 53.2 (-0.2) | 89.7% (-0.2) | 36.0 (-1%) | **CLEAN** |
| mcdw | +1.20 ± 0.19 | 46 | 368 (0) | 68.6% of 2276 (+4.3) | 8.2% (-1.6) | 57.4 (+4.0) | 91.1% (+1.2) | 45.2 (+25%) | **FAIL** |
