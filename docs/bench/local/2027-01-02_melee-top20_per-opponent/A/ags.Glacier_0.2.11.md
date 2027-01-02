# ags.Glacier 0.2.11 in melee (A): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | ags.Glacier 0.2.11 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12658 | 8646 | 59.4% | 24 | 2 | 1 | 58.0% | +1.4 |
| 2 | 3 | 12020 | 10254 | 54.0% | 36 | 2 | 2 | 52.4% | +1.6 |
| 3 | 3 | 11658 | 9336 | 55.5% | 37 | 1 | 1 | 53.8% | +1.7 |
| 4 | 3 | 13474 | 8731 | 60.7% | 53 | 1 | 1 | 59.8% | +0.9 |

Battles used against ags.Glacier 0.2.11: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 57.4% ± 5.0, baseline 56.0% ± 5.6, paired diff +1.4 ± 0.6.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

