# mn.Combat 3.25.0 in melee (D): hadur117.Hadur 3.26mz

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3003585. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | mn.Combat 3.25.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 4 | 9197 | 9354 | 49.6% | 7 | 0 | 0 | 47.5% | +2.1 |
| 2 | 5 | 8953 | 9110 | 49.6% | 2 | 0 | 0 | 48.9% | +0.7 |
| 3 | 3 | 10230 | 7979 | 56.2% | 6 | 3 | 3 | 55.3% | +0.8 |
| 4 | 6 | 9009 | 11380 | 44.2% | 8 | 0 | 0 | 64.3% | -20.1 |
| 5 | 4 | 9639 | 8285 | 53.8% | 12 | 1 | 0 | 55.9% | -2.1 |
| 6 | 3 | 10706 | 8414 | 56.0% | 14 | 1 | 1 | 51.1% | +4.9 |

Battles used against mn.Combat 3.25.0: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 51.5% ± 4.9, baseline 53.8% ± 6.4, paired diff -2.3 ± 9.5.

Skipped turns: 49 over 6 battles (8.2 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

