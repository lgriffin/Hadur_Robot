# Melee: final-duel gun neighbours (MEND-18) against master, 3.27.1

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.1 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 69.1% of 4672 | 7.7% | 58.7 | 92.0% | 31.4 | - |
| bb | -0.04 ± 0.13 | 46 | 368 (0) | 69.2% of 2343 (+0.2) | 7.7% (-0.0) | 58.7 (-0.0) | 91.8% (-0.1) | 30.7 (-2%) | **CLEAN** |
| wk | -0.07 ± 0.13 | 46 | 368 (0) | 67.3% of 2252 (-1.8) | 7.9% (+0.1) | 58.6 (-0.2) | 91.8% (-0.2) | 34.9 (+11%) | **FAIL** |
| wm | -0.08 ± 0.11 | 46 | 368 (0) | 67.2% of 2322 (-1.9) | 7.4% (-0.3) | 58.9 (+0.1) | 91.7% (-0.2) | 31.1 (-1%) | **FAIL** |
