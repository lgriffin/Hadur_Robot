# kc.micro.Figment 1.0 in melee (C): hadur117.Hadur 3.26

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3747372. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those |
|---|---|---|---|---|---|---|---|
| 1 | 4 | 10688 | 6402 | 62.5% | 18 | 0 | 0 |
| 2 | 4 | 10994 | 4532 | 70.8% | 18 | 0 | 0 |
| 3 | 3 | 11886 | 4688 | 71.7% | 18 | 0 | 0 |
| 4 | 3 | 12193 | 4841 | 71.6% | 8 | 0 | 0 |
| 5 | 1 | 12101 | 7188 | 62.7% | 23 | 0 | 0 |
| 6 | 6 | 9924 | 7323 | 57.5% | 17 | 0 | 0 |

Mean pairwise share 66.2% ± 6.3.

Skipped turns: 102 over 6 battles (17.0 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

