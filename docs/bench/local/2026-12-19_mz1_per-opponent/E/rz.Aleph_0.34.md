# rz.Aleph 0.34 in melee (E): hadur117.Hadur 3.26mz

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3698526. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | rz.Aleph 0.34 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 4 | 10836 | 9195 | 54.1% | 10 | 1 | 1 | 46.3% | +7.8 |
| 2 | 5 | 9643 | 9140 | 51.3% | 10 | 0 | 0 | 52.7% | -1.4 |
| 3 | 2 | 10842 | 7468 | 59.2% | 24 | 0 | 0 | 49.8% | +9.4 |
| 4 | 3 | 11020 | 8600 | 56.2% | 10 | 0 | 0 | 52.7% | +3.5 |
| 5 | 5 | 9491 | 9307 | 50.5% | 10 | 1 | 0 | 56.2% | -5.7 |
| 6 | 7 | 8393 | 9980 | 45.7% | 20 | 1 | 0 | 48.9% | -3.2 |

Battles used against rz.Aleph 0.34: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 52.8% ± 5.0, baseline 51.1% ± 3.7, paired diff +1.7 ± 6.4.

Skipped turns: 84 over 6 battles (14.0 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

