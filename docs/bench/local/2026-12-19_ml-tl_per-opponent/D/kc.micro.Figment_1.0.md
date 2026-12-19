# kc.micro.Figment 1.0 in melee (D): hadur117.Hadur 3.26tl

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3326874. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 8688 | 3370 | 72.1% | 11 | 0 | 0 | 62.9% | +9.1 |
| 2 | 3 | 11314 | 3259 | 77.6% | 5 | 0 | 0 | 70.7% | +7.0 |
| 3 | 2 | 10302 | 4177 | 71.2% | 11 | 1 | 1 | 72.1% | -0.9 |
| 4 | 5 | 9293 | 4044 | 69.7% | 8 | 0 | 0 | 72.1% | -2.4 |
| 5 | 2 | 11515 | 5812 | 66.5% | 13 | 0 | 0 | 74.9% | -8.4 |
| 6 | 4 | 10048 | 4167 | 70.7% | 4 | 0 | 0 | 71.5% | -0.8 |

Battles used against kc.micro.Figment 1.0: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 71.3% ± 3.8, baseline 70.7% ± 4.2, paired diff +0.6 ± 6.8.

Skipped turns: 52 over 6 battles (8.7 per battle, most in one battle 13). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

