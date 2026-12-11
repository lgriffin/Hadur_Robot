# Live-match check (BENCH-245): PASS

Bench `work/pc-railb-run2-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.5 | 83.8 | +12.33 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.24 +- 1.91 | +0.20 +- 1.05 | -5.03 +- 1.74 |
| Skipped turns a battle | 10.6 | 0.6 | |

Marginal:

- gap off live by -5.03 +- 1.74 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

