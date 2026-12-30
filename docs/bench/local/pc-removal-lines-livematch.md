# Live-match check (BENCH-245): PASS

Bench `work/pc-removal-lines-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.2 | 83.2 | +11.98 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +4.97 +- 2.03 | -0.41 +- 0.75 | -5.38 +- 2.17 |
| Skipped turns a battle | 14.3 | 2.4 | |

Marginal:

- gap off live by -5.38 +- 2.17 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The gap between the two robots on the bench is within tolerance of the live gap, so a lead over master on this bench is read as a lead over master live.

Level, not checked by the verdict: our own score on the bench is +4.97 +- 2.03 points off live (the whole Student-t 95% interval is off zero), so the bench reads our absolute level above live; trust differences against master on the same host, not the level. If the opponents were chosen for a low live score (the pc-r31 panel was chosen for a live gap), part of the offset is live noise on a few battles, not a lighter bench.

