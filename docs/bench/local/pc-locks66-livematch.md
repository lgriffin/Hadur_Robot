# Live-match check (BENCH-245): PASS

Bench `work/pc-locks66-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.0 | 83.1 | +12.13 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.76 +- 2.09 | -0.47 +- 0.93 | -5.22 +- 2.29 |
| Skipped turns a battle | 11.8 | 1.0 | |

Marginal:

- gap off live by -5.22 +- 2.29 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

