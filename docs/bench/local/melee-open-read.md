# Melee fire lanes and hit harder on 3.25.1

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.0 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 63.7% of 3163 | 9.7% | 53.2 | 89.7% | 33.9 | - |
| bb | -0.02 ± 0.19 | 46 | 276 (0) | 64.2% of 1555 (+0.5) | 9.4% (-0.3) | 52.9 (-0.2) | 89.6% (-0.0) | 33.5 (-1%) | **CLEAN** |
| ml | +0.07 ± 0.14 | 46 | 276 (0) | 63.0% of 1578 (-0.7) | 9.5% (-0.2) | 54.3 (+1.1) | 90.0% (+0.3) | 32.5 (-4%) | **FAIL** |
| hd | +0.14 ± 0.20 | 46 | 276 (0) | 62.6% of 1573 (-1.1) | 9.9% (+0.2) | 53.2 (-0.0) | 89.6% (-0.1) | 32.1 (-5%) | **FAIL** |
