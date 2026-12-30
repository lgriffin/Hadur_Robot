# DumDum 1.6: lever screen and lock (22 Dec 2026, cloud)

Live 3.27 shows `fnh.mega.DumDum 1.6` at 49.40 (CI 9.96) on 2 battles (62.0, then about 37), which costs PWIN 100.
The PC read of 22 Dec has DumDum 1.0.1 only (76.2). Lines are matched by name without the version, so master played the
1.0.1 gun-stack line, the 1.2.1 race-power line and the 1.0.1 reference-pair line against 1.6.

Setup: DumDum 1.6 jar from the rumble participants list, Robocode 1.13.0, live constant 3272413, 35 rounds, two battles at a
time, master 3.27 (c), its A/A copy (aa), twelve one-robot lever arms, and `td` (the three shipped DumDum lines dropped).

| Arm | Screen share, 6 seeds from 2900000 | Lock share, 12 seeds from 2910000 |
|---|---:|---:|
| c master | 44.1 | 48.9 |
| aa | 54.9 | 51.4 |
| mt shield list | 56.9 | 53.7 |
| hf hard fire | 52.1 | 53.7 |
| x5 race-power cap | 52.4 | 41.5 |
| mq | 52.1 | |
| qw | 44.4 | |
| fq | 43.1 | |
| or | 42.6 | |
| mv | 41.1 | |
| fp | 40.0 | |
| vj | 36.4 | |
| td lines dropped | 35.7 | |
| p5 | 23.0 | |
| pk | 19.5 | |

Pooled 18 seeds (share points, low end of the 95% interval in brackets): mt +7.2 (-2.2) v c, +2.2 (-7.6) v aa; hf +6.5 (-1.8) v c,
+0.6 (-6.3) v aa; x5 -1.2 v c, -7.4 v aa. aa v c is +6.3 (-3.0): the A/A copy alone moves six points, so no arm clears.

Truth numbers (screen, mean per battle of 35 rounds): c takes 1,508 bullet damage for 1,306 dealt and wins 14 rounds; aa 1,183
taken, 1,308 dealt, 19 rounds; mt 1,168 taken, 1,065 dealt, 23 rounds; td 718 taken, 1,094 dealt, 5 rounds. Skipped turns: c 34,
aa 51, mt 56, td 9.

Reading: the pairing is about 50 on the bench, consistent with the live 49.4. The shipped lines are worth 8 to 14 points here.
No existing lever beats master and its A/A copy; the 0.2 and 0.5 power caps harm. Ledger C6 has the row.

## Head-on exposure and the pair line (later the same night)

Truth logs on master: 64% of the damage taken is heavy shots fired head-on. Master is hit on 19.0% of DumDum 1.6's heavy shots
(aa 16.4%) and 45% of them arrive at our lateral speed under 2.5. With the reference-pair line dropped (arm dp) the heavy-shot hit
rate is 6.0% and the low-lateral share 23%, round wins rise from 17 to 21 of 35, and bullet damage dealt falls from 1,383 to 986
(the reference aim goes with the line).

Share points v c / v aa (95% low end): dp +2.5 (-5.7) / +5.3 (-5.5) on 12 seeds from 2920000; +4.1 (-2.5) / +6.8 (-4.2) on 12 from 2940000;
pooled 23 +3.28 (-1.93) / +4.31 (-3.56). Own-gun levers on top of dp, second 12 seeds: peak-k 5 -0.7 / -1.2, peak-k 7 +1.8 / +1.1,
cover +2.9 / +2.0. None clears; PC card `hadur-bench/plans/pc-dd16.queue` runs c, aa, dp and dp plus cover on 96 seeds.
