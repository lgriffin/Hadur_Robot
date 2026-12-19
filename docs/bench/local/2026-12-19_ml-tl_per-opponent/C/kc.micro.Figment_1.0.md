# kc.micro.Figment 1.0 in melee (C): hadur117.Hadur 3.26tl

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3459813. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 3 | 11298 | 3571 | 76.0% | 7 | 1 | 1 | 66.7% | +9.3 |
| 2 | 4 | 10846 | 4216 | 72.0% | 12 | 1 | 1 | 72.0% | -0.0 |
| 3 | 2 | 12404 | 4446 | 73.6% | 8 | 0 | 0 | 69.1% | +4.5 |
| 4 | 1 | 13532 | 5939 | 69.5% | 10 | 1 | 1 | 65.2% | +4.3 |
| 5 | 3 | 12462 | 4992 | 71.4% | 8 | 0 | 0 | 68.3% | +3.1 |
| 6 | 2 | 12144 | 6134 | 66.4% | 10 | 0 | 0 | 72.1% | -5.7 |

Battles used against kc.micro.Figment 1.0: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 71.5% ± 3.5, baseline 68.9% ± 2.9, paired diff +2.6 ± 5.3.

Skipped turns: 55 over 6 battles (9.2 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

