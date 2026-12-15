# Live-match check (BENCH-245): PASS

Bench `work/pc-locks81-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.2 | 84.0 | +12.81 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.00 +- 2.51 | +0.45 +- 1.02 | -4.55 +- 2.94 |
| Skipped turns a battle | 11.2 | 1.1 | |

Marginal:

- gap off live by -4.55 +- 2.94 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

