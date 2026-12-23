# kc.micro.Figment 1.0 in melee (B): hadur117.Hadur 3.26

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3903042. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those |
|---|---|---|---|---|---|---|---|
| 1 | 6 | 11017 | 7067 | 60.9% | 18 | 0 | 0 |
| 2 | 3 | 13364 | 6935 | 65.8% | 21 | 1 | 1 |
| 3 | 5 | 12493 | 8919 | 58.3% | 13 | 0 | 0 |
| 4 | 5 | 12248 | 7416 | 62.3% | 18 | 0 | 0 |
| 5 | 3 | 13250 | 6779 | 66.2% | 16 | 1 | 1 |
| 6 | 5 | 11909 | 5851 | 67.1% | 15 | 0 | 0 |

Mean pairwise share 63.4% ± 3.6.

Skipped turns: 101 over 6 battles (16.8 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

