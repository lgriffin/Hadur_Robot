# kc.micro.Figment 1.0 in melee (D): hadur117.Hadur 3.26

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3704028. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those |
|---|---|---|---|---|---|---|---|
| 1 | 3 | 9397 | 5442 | 63.3% | 18 | 0 | 0 |
| 2 | 6 | 8254 | 4248 | 66.0% | 13 | 0 | 0 |
| 3 | 4 | 10225 | 4011 | 71.8% | 13 | 0 | 0 |
| 4 | 3 | 10018 | 3219 | 75.7% | 18 | 0 | 0 |
| 5 | 4 | 10035 | 3700 | 73.1% | 8 | 0 | 0 |
| 6 | 3 | 10018 | 3340 | 75.0% | 19 | 0 | 0 |

Mean pairwise share 70.8% ± 5.3.

Skipped turns: 89 over 6 battles (14.8 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

