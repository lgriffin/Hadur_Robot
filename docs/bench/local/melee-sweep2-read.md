# Melee: oldest-scan radar with four or more opponents (MRADAR-4), 3.27.1

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.1 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 68.2% of 4578 | 7.2% | 59.0 | 91.8% | 33.8 | - |
| bb | -0.04 ± 0.18 | 46 | 368 (0) | 67.2% of 2262 (-0.9) | 7.2% (-0.0) | 59.0 (+0.0) | 91.7% (-0.1) | 33.5 (-1%) | **CLEAN** |
| rsw | +0.22 ± 0.14 | 46 | 368 (0) | 68.8% of 2308 (+0.6) | 7.2% (-0.0) | 59.1 (+0.2) | 92.3% (+0.5) | 33.7 (-0%) | **PASS** |
