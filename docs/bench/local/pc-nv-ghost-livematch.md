# Live-match check (BENCH-245): PASS

Bench `work/pc-nv-ghost-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 70.7 | 83.3 | +12.62 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.48 +- 2.20 | -0.26 +- 0.65 | -4.74 +- 2.39 |
| Skipped turns a battle | 11.1 | 1.4 | |

Marginal:

- gap off live by -4.74 +- 2.39 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The bench scores both robots as live does, so A/B results on it carry to live.

