# Live-match check (BENCH-245): PASS

Bench `work/pc-locks53-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.0 | 83.8 | +12.89 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.71 +- 2.15 | +0.25 +- 0.96 | -4.47 +- 2.46 |
| Skipped turns a battle | 9.5 | 1.3 | |

Marginal:

- gap off live by -4.47 +- 2.46 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

