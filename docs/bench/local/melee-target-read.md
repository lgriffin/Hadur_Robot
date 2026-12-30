# Melee: target weight over crowd attributes (MGUN-32 v MGUN-31), 3.27

Each arm paired with the aa baseline battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.3 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa (baseline) | - | - | - | 67.2% of 2263 | 8.4% | 56.4 | 91.0% | 218.4 | - |
| mcdw | +0.63 ± 0.13 | 46 | 368 (0) | 68.3% of 2278 (+1.1) | 7.9% (-0.5) | 56.6 (+0.2) | 91.3% (+0.4) | 217.4 (-0%) | **PASS** |
