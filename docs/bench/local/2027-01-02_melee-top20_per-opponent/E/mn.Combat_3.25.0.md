# mn.Combat 3.25.0 in melee (E): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx1500M.

## Battles

| Seed | Hadur place | Hadur score | mn.Combat 3.25.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 9185 | 8387 | 52.3% | 68 | 0 | 0 | 53.8% | -1.5 |
| 2 | 2 | 10483 | 10148 | 50.8% | 67 | 1 | 1 | 56.6% | -5.8 |
| 3 | 3 | 11314 | 9053 | 55.6% | 86 | 1 | 1 | 53.7% | +1.8 |
| 4 | 3 | 10786 | 10292 | 51.2% | 93 | 2 | 1 | 43.8% | +7.3 |

Battles used against mn.Combat 3.25.0: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 52.5% ± 3.4, baseline 52.0% ± 8.9, paired diff +0.5 ± 8.8.

Skipped turns: 314 over 4 battles (78.5 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

