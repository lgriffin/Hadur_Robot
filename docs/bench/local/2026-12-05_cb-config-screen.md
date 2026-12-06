# Config-line screen, bottom half of the not-screened robots (5 Dec, seeds 430000-432999)

Panel: 35 robots of the bottom half (by APS at stake) that master scores under 94 and where the field ledger shows us hit more than BeepBoop does.

Diagnosis (master vs DrussGT 3.1.20, 3 seeds, truth logs): the panel is level, master 89.29 against DrussGT 88.94 (-0.35 +-1.1). Standing still is not a cause (hit rate 7.6% while still against 6.6% moving). Nine robots where DrussGT leads by 1.6 or more share one cause: a learning gun that reads our path and hits at every range (5-9% beyond 500 px). The cause names the surf's flattener and decay, so only mov.flat-at 2.5 and 8 and mov.decay 3 were screened, on those nine (4 seeds from 431000).

Screen: pooled mov.flat-at=2.5 read +1.65 +-0.84 against c (A/A +0.73 +-2.50). Per-robot leads over both controls: MannyPacquiao +2.9 and OthoMicro +2.2.
Cloud lock (12 seeds from 432000, vs c and aa): MannyPacquiao -1.38 +-3.49 vs c, -0.99 +-1.56 vs aa; OthoMicro +0.83 +-3.82 vs c, -0.71 +-2.25 vs aa. Both fail. No line.

## Second slice: 105 more robots of the bottom half (2 seeds from 433000, master vs DrussGT 3.1.20, truth logs)
Master 96.16, DrussGT 94.76 (-1.40 +-0.67): master leads. DrussGT is ahead by 3 or more on 3 robots (AngularMirrorC +5.3, Minerva +4.7, Constitution +3.6) and behind by 3 or more on 17. AngularMirrorC is a charger (31% hit inside 150 px, charger knobs flat in the chargers screen); Constitution's gun hits 1% and its aim is plain hot; Minerva reads our path at long range (7.3% hit against 5.5%), the flattener cause, with 2 seeds. No screen was started on this slice because no robot has a measured gap bigger than the 2-seed noise.

## Third slice: the last 307 bottom-half robots (2 seeds from 436000, master vs DrussGT 3.1.20)
Master 97.3-98.4 against DrussGT 93.3-97.1 over the three batches; pooled DrussGT -2.2 behind. DrussGT is ahead by 3 or more on 5 robots, master on 70.
Minerva and AngularMirrorC (12 seeds from 434000): flat-at 2.5 +1.2 on Minerva against c (A/A +0.8), flee-start 250 and 350 cost AngularMirrorC 8 and 10 points; the DrussGT recheck on 6 seeds put DrussGT only 1.7 ahead on AngularMirrorC.
Quest: the 2-seed read had DrussGT 13 points ahead; on 12 seeds master is 89.9 and DrussGT 90.5, so it was noise. A shield-list add held +0.23 +-1.36 against c and +1.47 +-2.41 against the A/A copy: no line.
Every bottom-half robot now has a read against DrussGT, and none holds a lever.

## DrussGT 3.1.20 and BeepBoop 2.0 (master 3.25.1 vs both, truth logs, 8 seeds from 480000; knob screen 8 seeds from 481000)
Causes: DrussGT: our energy lead falls to -5 by tick 500 and holds, we win 34% of rounds; its hit rate on us is 9-10% whatever the cut (84% of its shots are under 0.15 power; standing still, lateral speed, wall distance, recent reversal move it by under 3 points). BeepBoop: lead level (+1), rounds won 61%, bullet damage share 2.3%; its hit rate is 12.5% everywhere, 94% of its shots from 500-700 px.
Screen (change against c, points; A/A in the first column): mov.decay=1 -4.5/-3.5, =3 -3.1/-4.4, =4.5 -0.4/-3.0, gun.k=200 +0.1/+0.4, gun.k=50 -1.1/-0.1, gun.k-div=5 -2.6/-2.1, =20 -4.8/-5.3, mov.wall-stick=200 -3.8/-6.9 (DrussGT/BeepBoop). Nothing leads both controls; the tuner stopped at stage 1.
