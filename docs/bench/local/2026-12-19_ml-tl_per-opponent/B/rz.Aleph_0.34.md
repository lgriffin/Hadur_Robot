# rz.Aleph 0.34 in melee (B): hadur117.Hadur 3.26tl

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3447740. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | rz.Aleph 0.34 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 11635 | 13068 | 47.1% | 7 | 0 | 0 | 49.8% | -2.7 |
| 2 | 4 | 11772 | 11209 | 51.2% | 12 | 0 | 0 | 45.8% | +5.5 |
| 3 | 6 | 11155 | 13011 | 46.2% | 8 | 1 | 0 | 48.5% | -2.3 |
| 4 | 4 | 12686 | 10781 | 54.1% | 8 | 0 | 0 | 49.3% | +4.8 |
| 5 | 5 | 12473 | 11478 | 52.1% | 9 | 0 | 0 | 52.7% | -0.7 |
| 6 | 4 | 12762 | 10720 | 54.3% | 10 | 0 | 0 | 50.0% | +4.3 |

Battles used against rz.Aleph 0.34: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 50.8% ± 3.6, baseline 49.4% ± 2.4, paired diff +1.5 ± 4.0.

Skipped turns: 54 over 6 battles (9.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

