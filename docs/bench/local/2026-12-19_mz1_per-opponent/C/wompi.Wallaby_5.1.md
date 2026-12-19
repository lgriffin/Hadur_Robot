# wompi.Wallaby 5.1 in melee (C): hadur117.Hadur 3.26mz

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3177607. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | wompi.Wallaby 5.1 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 4 | 11227 | 7763 | 59.1% | 15 | 0 | 0 | 61.7% | -2.6 |
| 2 | 2 | 12616 | 7161 | 63.8% | 11 | 0 | 0 | 57.3% | +6.5 |
| 3 | 3 | 11456 | 7639 | 60.0% | 12 | 1 | 1 | 57.3% | +2.7 |
| 4 | 1 | 12820 | 7843 | 62.0% | 11 | 2 | 1 | 62.0% | +0.1 |
| 5 | 6 | 10222 | 7888 | 56.4% | 7 | 1 | 1 | 60.7% | -4.3 |
| 6 | 1 | 12180 | 7472 | 62.0% | 14 | 2 | 1 | 61.7% | +0.3 |

Battles used against wompi.Wallaby 5.1: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 60.6% ± 2.7, baseline 60.1% ± 2.3, paired diff +0.4 ± 4.0.

Skipped turns: 70 over 6 battles (11.7 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

