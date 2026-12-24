# Melee: oldest-scan radar with four or more opponents (MRADAR-4), 3.27

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.3 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 67.4% of 4552 | 8.2% | 56.7 | 91.2% | 43.4 | - |
| bb | +0.07 ± 0.14 | 46 | 368 (0) | 66.9% of 2299 (-0.5) | 7.8% (-0.4) | 56.7 (+0.1) | 91.3% (+0.1) | 43.9 (+1%) | **CLEAN** |
| rsw | +0.16 ± 0.10 | 46 | 368 (0) | 67.4% of 2233 (-0.0) | 8.1% (-0.1) | 57.8 (+1.1) | 91.5% (+0.3) | 64.9 (+50%) | **FAIL** |
