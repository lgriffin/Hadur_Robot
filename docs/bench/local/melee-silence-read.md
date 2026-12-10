# Melee silence probe on 3.26

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.0 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 51.7% of 3355 | 17.1% | 41.3 | 83.8% | 32.4 | - |
| bb | +0.06 ± 0.31 | 8 | 96 (0) | 52.8% of 1673 (+1.2) | 17.1% (+0.1) | 42.1 (+0.8) | 83.8% (+0.1) | 31.7 (-2%) | **CLEAN** |
| qh | -0.94 ± 0.48 | 8 | 96 (0) | 32.9% of 1640 (-18.8) | 15.9% (-1.2) | 40.6 (-0.8) | 82.2% (-1.6) | 32.6 (+0%) | **FAIL** |
| qr | -0.86 ± 0.51 | 8 | 96 (0) | 29.1% of 1705 (-22.6) | 16.2% (-0.8) | 41.9 (+0.6) | 82.6% (-1.2) | 32.5 (+0%) | **FAIL** |
