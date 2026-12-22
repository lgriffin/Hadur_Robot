# Melee: crowd attributes in the melee gun (MGUN-31), 3.27

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.3 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 63.6% of 4221 | 9.9% | 53.3 | 89.9% | 37.9 | - |
| bb | +0.12 ± 0.18 | 46 | 368 (0) | 62.9% of 2103 (-0.7) | 9.7% (-0.2) | 53.4 (+0.1) | 90.0% (+0.1) | 38.1 (+1%) | **CLEAN** |
| mc | +0.60 ± 0.17 | 46 | 368 (0) | 67.2% of 2263 (+3.6) | 8.4% (-1.5) | 56.4 (+3.2) | 91.0% (+1.1) | 218.4 (+476%) | **FAIL** |
