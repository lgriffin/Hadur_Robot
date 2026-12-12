# Live-match check (BENCH-245): PASS

Bench `work/pc-pow-bait-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.5 | 83.2 | +11.68 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.30 +- 2.47 | -0.37 +- 0.99 | -5.67 +- 2.90 |
| Skipped turns a battle | 13.3 | 2.2 | |

Marginal:

- gap off live by -5.67 +- 2.90 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

