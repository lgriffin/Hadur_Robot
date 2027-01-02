# jk.melee.Neuromancer 7.12 in melee (B): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | jk.melee.Neuromancer 7.12 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 13672 | 14215 | 49.0% | 46 | 5 | 3 | 45.5% | +3.5 |
| 2 | 1 | 14986 | 14436 | 50.9% | 38 | 2 | 0 | 49.1% | +1.8 |
| 3 | 1 | 16349 | 14516 | 53.0% | 27 | 2 | 1 | 47.3% | +5.7 |
| 4 | 2 | 14602 | 15099 | 49.2% | 29 | 2 | 1 | 46.0% | +3.1 |

Battles used against jk.melee.Neuromancer 7.12: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 50.5% ± 2.9, baseline 47.0% ± 2.6, paired diff +3.5 ± 2.6.

Skipped turns: 140 over 4 battles (35.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

