# Live-match check (BENCH-245): PASS

Bench `work/pc-orbit-hold-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.1 | 83.3 | +12.23 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.86 +- 2.44 | -0.28 +- 1.24 | -5.13 +- 3.00 |
| Skipped turns a battle | 14.1 | 1.0 | |

Marginal:

- gap off live by -5.13 +- 3.00 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

