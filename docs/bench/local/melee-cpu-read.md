# Melee at the PC constant, 2,660,000 ns and 3,272,413 ns on 3.26

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.0 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 64.0% of 2130 | 10.0% | 53.4 | 90.0% | 32.2 | - |
| bb | +0.07 ± 0.22 | 46 | 184 (0) | 64.4% of 1053 (+0.4) | 9.9% (-0.1) | 53.3 (-0.0) | 90.1% (+0.1) | 32.5 (+1%) | **CLEAN** |
| la | +0.07 ± 0.21 | 46 | 184 (0) | 64.2% of 1097 (+0.2) | 9.4% (-0.5) | 52.4 (-1.0) | 90.3% (+0.3) | 25.8 (-20%) | **FAIL** |
| ha | -0.09 ± 0.19 | 46 | 184 (0) | 65.3% of 1050 (+1.3) | 10.1% (+0.1) | 53.2 (-0.2) | 89.7% (-0.3) | 57.0 (+77%) | **FAIL** |
