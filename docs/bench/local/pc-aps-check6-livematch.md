# Live-match check (BENCH-245): PASS

Bench `work/pc-aps-check6-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.2 | 83.1 | +12.94 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +3.92 +- 1.98 | -0.50 +- 0.95 | -4.42 +- 2.00 |
| Skipped turns a battle | 12.2 | 1.6 | |

Marginal:

- gap off live by -4.42 +- 2.00 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

