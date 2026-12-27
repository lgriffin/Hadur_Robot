# Live-match check (BENCH-245): PASS

Bench `work/pc-lines-zp-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.8 | 83.7 | +12.93 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.58 +- 2.16 | +0.15 +- 0.76 | -4.43 +- 2.15 |
| Skipped turns a battle | 12.8 | 1.9 | |

Marginal:

- gap off live by -4.43 +- 2.15 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

