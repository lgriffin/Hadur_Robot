# kc.micro.Figment 1.0 in melee (B): hadur117.Hadur 3.26tl

35 rounds per battle, 6 battles, 1000x1000.

robocode.cpu.constant=3447740. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v3140, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 11635 | 7678 | 60.2% | 7 | 0 | 0 | 59.7% | +0.6 |
| 2 | 4 | 11772 | 6866 | 63.2% | 12 | 0 | 0 | 61.6% | +1.6 |
| 3 | 6 | 11155 | 5550 | 66.8% | 8 | 0 | 0 | 63.9% | +2.9 |
| 4 | 4 | 12686 | 6860 | 64.9% | 8 | 0 | 0 | 58.5% | +6.4 |
| 5 | 5 | 12473 | 5517 | 69.3% | 9 | 0 | 0 | 63.9% | +5.4 |
| 6 | 4 | 12762 | 6081 | 67.7% | 10 | 1 | 1 | 65.9% | +1.8 |

Battles used against kc.micro.Figment 1.0: candidate 6 of 6, baseline 6 of 6, 6 paired seeds.

Mean pairwise share 65.4% ± 3.5, baseline 62.3% ± 2.9, paired diff +3.1 ± 2.4.

Skipped turns: 54 over 6 battles (9.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 6 battles (0.0 per battle, most in one battle 0).

