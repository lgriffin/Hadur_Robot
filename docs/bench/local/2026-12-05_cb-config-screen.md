# Config-line screen, bottom half of the not-screened robots (5 Dec, seeds 430000-432999)

Panel: 35 robots of the bottom half (by APS at stake) that master scores under 94 and where the field ledger shows us hit more than BeepBoop does.

Diagnosis (master vs DrussGT 3.1.20, 3 seeds, truth logs): the panel is level, master 89.29 against DrussGT 88.94 (-0.35 +-1.1). Standing still is not a cause (hit rate 7.6% while still against 6.6% moving). Nine robots where DrussGT leads by 1.6 or more share one cause: a learning gun that reads our path and hits at every range (5-9% beyond 500 px). The cause names the surf's flattener and decay, so only mov.flat-at 2.5 and 8 and mov.decay 3 were screened, on those nine (4 seeds from 431000).

Screen: pooled mov.flat-at=2.5 read +1.65 +-0.84 against c (A/A +0.73 +-2.50). Per-robot leads over both controls: MannyPacquiao +2.9 and OthoMicro +2.2.
Cloud lock (12 seeds from 432000, vs c and aa): MannyPacquiao -1.38 +-3.49 vs c, -0.99 +-1.56 vs aa; OthoMicro +0.83 +-3.82 vs c, -0.71 +-2.25 vs aa. Both fail. No line.

## Second slice: 105 more robots of the bottom half (2 seeds from 433000, master vs DrussGT 3.1.20, truth logs)
Master 96.16, DrussGT 94.76 (-1.40 +-0.67): master leads. DrussGT is ahead by 3 or more on 3 robots (AngularMirrorC +5.3, Minerva +4.7, Constitution +3.6) and behind by 3 or more on 17. AngularMirrorC is a charger (31% hit inside 150 px, charger knobs flat in the chargers screen); Constitution's gun hits 1% and its aim is plain hot; Minerva reads our path at long range (7.3% hit against 5.5%), the flattener cause, with 2 seeds. No screen was started on this slice because no robot has a measured gap bigger than the 2-seed noise.
