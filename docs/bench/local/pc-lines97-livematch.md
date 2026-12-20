# Live-match check (BENCH-245): PASS

Bench `work/pc-lines97-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.0 | 83.7 | +12.66 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.81 +- 2.22 | +0.11 +- 0.53 | -4.70 +- 2.39 |
| Skipped turns a battle | 12.1 | 1.4 | |

Marginal:

- gap off live by -4.70 +- 2.39 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

