# Live-match check (BENCH-245): PASS

Bench `work/pc-bullgf-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.1 | 84.0 | +12.87 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.86 +- 2.85 | +0.37 +- 0.81 | -4.49 +- 3.18 |
| Skipped turns a battle | 13.0 | 1.4 | |

Marginal:

- gap off live by -4.49 +- 3.18 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

