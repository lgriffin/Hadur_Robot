# kc.micro.Figment 1.0 in melee (C): hadur117.Hadur 3.26mz

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3177607. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 4 | 11227 | 6156 | 64.6% | 15 | 0 | 0 | 71.7% | -7.1 |
| 2 | 2 | 12616 | 5758 | 68.7% | 11 | 0 | 0 | 61.7% | +7.0 |
| 3 | 3 | 11456 | 7260 | 61.2% | 12 | 1 | 1 | 68.6% | -7.4 |
| 4 | 1 | 12820 | 4658 | 73.3% | 11 | 1 | 1 | 68.5% | +4.9 |
| 5 | 6 | 10222 | 5488 | 65.1% | 7 | 0 | 0 | 71.2% | -6.1 |
| 6 | 1 | 12180 | 5476 | 69.0% | 14 | 0 | 0 | 63.9% | +5.1 |

Battles used against kc.micro.Figment 1.0: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 67.0% ± 4.5, baseline 67.6% ± 4.2, paired diff -0.6 ± 7.2.

Skipped turns: 70 over 6 battles (11.7 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

