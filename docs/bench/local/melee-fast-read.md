# Melee: speed sequence and wall drop with the flat neighbour search (MGUN-35 + MGUN-34 + MGUN-40), against master, 3.27.1

Each arm but bb paired with the mean of the aa and bb baselines battle for battle (same field, same seed). Paired APS is the mean over
fields of the per-field mean difference, with its 95% interval. Pass: +0.3 or more, low end above 0, and
1-30 endgame wins no more than 3 points below the baseline's, and the share of others outlived no more than 1 point lower, and skipped turns a battle no more than 20%
over aa's. The bb copy is clean within ±0.25.

| Arm | Paired APS | Fields | Battles (missing) | 1-30 endgame wins | Deaths with two opponents left | Energy entering the endgame | Others outlived | Skips a battle | Verdict |
|---|---|---|---|---|---|---|---|---|---|
| aa and bb (baseline) | - | - | - | 67.5% of 4578 | 8.0% | 57.0 | 91.3% | 41.9 | - |
| bb | +0.07 ± 0.10 | 46 | 368 (0) | 66.7% of 2309 (-0.7) | 8.2% (+0.2) | 57.3 (+0.3) | 91.4% (+0.1) | 42.3 (+1%) | **CLEAN** |
| wqsqfx | +0.32 ± 0.14 | 46 | 368 (0) | 69.2% of 2297 (+1.7) | 7.6% (-0.4) | 59.3 (+2.3) | 92.0% (+0.7) | 32.3 (-23%) | **PASS** |
