# kc.micro.Figment 1.0 in melee (B): hadur117.Hadur 3.26mz

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3609528. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 11055 | 6851 | 61.7% | 19 | 0 | 0 | 66.1% | -4.4 |
| 2 | 4 | 12788 | 7764 | 62.2% | 19 | 0 | 0 | 54.3% | +8.0 |
| 3 | 4 | 12022 | 6717 | 64.2% | 2 | 0 | 0 | 62.2% | +1.9 |
| 4 | 5 | 11700 | 6420 | 64.6% | 13 | 1 | 1 | 69.2% | -4.6 |
| 5 | 2 | 13356 | 8801 | 60.3% | 14 | 0 | 0 | 59.6% | +0.7 |
| 6 | 3 | 13963 | 6346 | 68.8% | 15 | 0 | 0 | 64.4% | +4.4 |

Battles used against kc.micro.Figment 1.0: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 63.6% ± 3.1, baseline 62.6% ± 5.5, paired diff +1.0 ± 5.2.

Skipped turns: 82 over 6 battles (13.7 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

