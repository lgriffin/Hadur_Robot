# ags.Glacier 0.2.11 in melee (C): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | ags.Glacier 0.2.11 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12560 | 8246 | 60.4% | 26 | 2 | 2 | 61.0% | -0.6 |
| 2 | 1 | 14258 | 11192 | 56.0% | 40 | 2 | 2 | 55.7% | +0.4 |
| 3 | 5 | 10896 | 11613 | 48.4% | 22 | 1 | 0 | 53.4% | -5.0 |
| 4 | 4 | 11926 | 9078 | 56.8% | 17 | 0 | 0 | 53.0% | +3.8 |

Battles used against ags.Glacier 0.2.11: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 55.4% ± 8.0, baseline 55.8% ± 5.8, paired diff -0.4 ± 5.8.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

