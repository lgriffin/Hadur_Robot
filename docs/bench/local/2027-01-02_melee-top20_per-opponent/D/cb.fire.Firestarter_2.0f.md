# cb.fire.Firestarter 2.0f in melee (D): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | cb.fire.Firestarter 2.0f score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 11189 | 10299 | 52.1% | 56 | 1 | 1 | 42.6% | +9.4 |
| 2 | 5 | 10480 | 11184 | 48.4% | 35 | 2 | 1 | 44.6% | +3.8 |
| 3 | 3 | 10411 | 11155 | 48.3% | 25 | 3 | 0 | 49.6% | -1.4 |
| 4 | 3 | 10752 | 12587 | 46.1% | 50 | 4 | 2 | 55.6% | -9.6 |

Battles used against cb.fire.Firestarter 2.0f: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 48.7% ± 4.0, baseline 48.1% ± 9.3, paired diff +0.6 ± 12.8.

Skipped turns: 166 over 4 battles (41.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

