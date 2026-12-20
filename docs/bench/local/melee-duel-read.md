# Melee: the last duel's prize, 150 v 80, 3.26

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.3 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 63.4% of 4123 | 10.0% | 53.4 | 89.7% | 30.7 | - |
| bb | -0.07 ± 0.15 | 46 | 368 (0) | 63.5% of 2017 (+0.2) | 10.0% (+0.0) | 53.2 (-0.2) | 89.7% (-0.1) | 31.4 (+2%) | **CLEAN** |
| mz | +0.01 ± 0.14 | 46 | 368 (0) | 64.2% of 2189 (+0.8) | 10.0% (+0.0) | 53.1 (-0.2) | 89.7% (+0.0) | 30.6 (-0%) | **FAIL** |
| mtg | -0.07 ± 0.14 | 46 | 368 (0) | 63.1% of 2053 (-0.3) | 9.9% (-0.0) | 53.1 (-0.2) | 89.5% (-0.3) | 30.2 (-2%) | **FAIL** |
| smp | -0.07 ± 0.13 | 46 | 368 (0) | 61.3% of 1989 (-2.1) | 11.5% (+1.5) | 52.3 (-1.1) | 88.7% (-1.0) | 30.4 (-1%) | **FAIL** |
| tk | +0.00 ± 0.13 | 46 | 368 (0) | 63.5% of 2151 (+0.2) | 9.5% (-0.5) | 53.8 (+0.4) | 89.7% (-0.0) | 36.4 (+19%) | **FAIL** |
| tj | +0.02 ± 0.13 | 46 | 368 (0) | 61.3% of 2121 (-2.1) | 9.8% (-0.2) | 52.5 (-0.9) | 89.9% (+0.1) | 36.5 (+19%) | **FAIL** |
