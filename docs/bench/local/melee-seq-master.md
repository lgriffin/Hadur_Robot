# Melee: MGUN-31, 32, 34 and 35 against master, 3.27

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.3 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 64.3% of 4195 | 9.8% | 53.4 | 89.9% | 36.3 | - |
| bb | -0.18 ± 0.16 | 46 | 368 (0) | 64.0% of 2090 (-0.3) | 9.8% (+0.0) | 53.2 (-0.2) | 89.7% (-0.2) | 36.0 (-1%) | **CLEAN** |
| mcdwwqsq | +1.50 ± 0.18 | 46 | 368 (0) | 67.6% of 2253 (+3.3) | 7.5% (-2.2) | 58.5 (+5.1) | 91.9% (+2.0) | 68.3 (+88%) | **FAIL** |
