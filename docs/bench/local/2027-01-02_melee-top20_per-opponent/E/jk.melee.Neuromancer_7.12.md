# jk.melee.Neuromancer 7.12 in melee (E): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx1500M.

## Battles

| Seed | Hadur place | Hadur score | jk.melee.Neuromancer 7.12 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 9185 | 13018 | 41.4% | 68 | 0 | 0 | 47.2% | -5.9 |
| 2 | 2 | 10483 | 10261 | 50.5% | 67 | 1 | 0 | 55.0% | -4.4 |
| 3 | 3 | 11314 | 12395 | 47.7% | 86 | 1 | 0 | 48.4% | -0.7 |
| 4 | 3 | 10786 | 9928 | 52.1% | 93 | 2 | 0 | 42.4% | +9.7 |

Battles used against jk.melee.Neuromancer 7.12: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 47.9% ± 7.5, baseline 48.3% ± 8.2, paired diff -0.3 ± 11.2.

Skipped turns: 314 over 4 battles (78.5 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

