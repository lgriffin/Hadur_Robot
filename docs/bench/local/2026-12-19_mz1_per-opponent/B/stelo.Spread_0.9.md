# stelo.Spread 0.9 in melee (B): hadur117.Hadur 3.26mz

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3609528. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | stelo.Spread 0.9 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 11055 | 8965 | 55.2% | 19 | 0 | 0 | 69.1% | -13.9 |
| 2 | 4 | 12788 | 5143 | 71.3% | 19 | 0 | 0 | 56.5% | +14.9 |
| 3 | 4 | 12022 | 8547 | 58.4% | 2 | 0 | 0 | 57.6% | +0.8 |
| 4 | 5 | 11700 | 7735 | 60.2% | 13 | 1 | 0 | 61.4% | -1.2 |
| 5 | 2 | 13356 | 7669 | 63.5% | 14 | 0 | 0 | 58.8% | +4.7 |
| 6 | 3 | 13963 | 8118 | 63.2% | 15 | 2 | 1 | 60.3% | +3.0 |

Battles used against stelo.Spread 0.9: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 62.0% ± 5.8, baseline 60.6% ± 4.7, paired diff +1.4 ± 9.8.

Skipped turns: 82 over 6 battles (13.7 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

