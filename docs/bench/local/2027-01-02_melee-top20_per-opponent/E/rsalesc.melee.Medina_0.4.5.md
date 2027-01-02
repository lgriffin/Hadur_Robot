# rsalesc.melee.Medina 0.4.5 in melee (E): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx1500M.

## Battles

| Seed | Hadur place | Hadur score | rsalesc.melee.Medina 0.4.5 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 6 | 9185 | 6134 | 60.0% | 68 | 0 | 0 | 65.9% | -5.9 |
| 2 | 2 | 10483 | 7846 | 57.2% | 67 | 0 | 0 | 59.5% | -2.3 |
| 3 | 3 | 11314 | 8464 | 57.2% | 86 | 2 | 1 | 53.7% | +3.5 |
| 4 | 3 | 10786 | 6155 | 63.7% | 93 | 0 | 0 | 53.0% | +10.7 |

Battles used against rsalesc.melee.Medina 0.4.5: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 59.5% ± 4.9, baseline 58.0% ± 9.6, paired diff +1.5 ± 11.5.

Skipped turns: 314 over 4 battles (78.5 per battle, most in one battle 93). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

