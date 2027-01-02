# rsalesc.melee.Medina 0.4.5 in melee (A): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | rsalesc.melee.Medina 0.4.5 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12658 | 8307 | 60.4% | 24 | 0 | 0 | 71.0% | -10.6 |
| 2 | 3 | 12020 | 11203 | 51.8% | 36 | 2 | 0 | 55.6% | -3.8 |
| 3 | 3 | 11658 | 8920 | 56.7% | 37 | 0 | 0 | 65.6% | -9.0 |
| 4 | 3 | 13474 | 8328 | 61.8% | 53 | 0 | 0 | 49.3% | +12.5 |

Battles used against rsalesc.melee.Medina 0.4.5: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 57.6% ± 7.1, baseline 60.4% ± 15.5, paired diff -2.7 ± 16.8.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

