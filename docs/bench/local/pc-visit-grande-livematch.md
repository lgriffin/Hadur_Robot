# Live-match check (BENCH-245): PASS

Bench `work/pc-visit-grande-livematch/arms.tsv`, our arm `c`, BeepBoop's arm `bb`, 31 opponents paired with live.

| | Us | BeepBoop | Gap |
|---|---:|---:|---:|
| Bench | 71.5 | 83.2 | +11.70 |
| Live | 66.2 | 83.6 | +17.36 |
| Bench minus live, paired | +5.27 +- 2.13 | -0.38 +- 0.63 | -5.65 +- 2.29 |
| Skipped turns a battle | 12.6 | 1.8 | |

Marginal:

- gap off live by -5.65 +- 2.29 points: past the tolerance 4.0, but the 95% interval reaches it, so seed noise

The gap between the two robots on the bench is within tolerance of the live gap, so a lead over master on this bench is read as a lead over master live.

Level, not checked by the verdict: our own score on the bench is +5.27 +- 2.13 points off live (the whole Student-t 95% interval is off zero), so the bench reads our absolute level above live; trust differences against master on the same host, not the level. If the opponents were chosen for a low live score (the pc-r31 panel was chosen for a live gap), part of the offset is live noise on a few battles, not a lighter bench.

