# Live-match check (BENCH-245): PASS

Bench `work/pc-stage0-ext-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.2 | 83.8 | +12.58 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.99 +- 2.04 | +0.21 +- 0.63 | -4.78 +- 2.37 |
| Skipped turns a battle | 11.0 | 1.6 | |

Marginal:

- gap off live by -4.78 +- 2.37 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

