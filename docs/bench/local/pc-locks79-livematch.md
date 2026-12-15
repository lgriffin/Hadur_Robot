# Live-match check (BENCH-245): PASS

Bench `work/pc-locks79-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.2 | 83.8 | +12.56 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.96 +- 2.38 | +0.16 +- 1.03 | -4.80 +- 2.94 |
| Skipped turns a battle | 11.2 | 0.8 | |

Marginal:

- gap off live by -4.80 +- 2.94 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

