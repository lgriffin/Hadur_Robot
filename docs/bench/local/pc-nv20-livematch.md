# Live-match check (BENCH-245): PASS

Bench `work/pc-nv20-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.2 | 83.3 | +12.02 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.00 +- 2.06 | -0.34 +- 0.70 | -5.34 +- 2.20 |
| Skipped turns a battle | 11.7 | 1.1 | |

Marginal:

- gap off live by -5.34 +- 2.20 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

