# kc.micro.Figment 1.0 in melee (D): hadur117.Hadur 3.26mz

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3003585. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 4 | 9197 | 3593 | 71.9% | 7 | 0 | 0 | 71.9% | +0.0 |
| 2 | 5 | 8953 | 3255 | 73.3% | 2 | 0 | 0 | 71.9% | +1.5 |
| 3 | 3 | 10230 | 4396 | 69.9% | 6 | 0 | 0 | 65.4% | +4.5 |
| 4 | 6 | 9009 | 4465 | 66.9% | 8 | 0 | 0 | 68.3% | -1.5 |
| 5 | 4 | 9639 | 3995 | 70.7% | 12 | 0 | 0 | 67.8% | +2.9 |
| 6 | 3 | 10706 | 4048 | 72.6% | 14 | 0 | 0 | 74.7% | -2.2 |

Battles used against kc.micro.Figment 1.0: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 70.9% ± 2.4, baseline 70.0% ± 3.6, paired diff +0.9 ± 2.7.

Skipped turns: 49 over 6 battles (8.2 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

