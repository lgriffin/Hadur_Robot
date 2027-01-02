# cb.fire.Firestarter 2.0f in melee (C): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | cb.fire.Firestarter 2.0f score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12560 | 11069 | 53.2% | 26 | 2 | 0 | 51.6% | +1.5 |
| 2 | 1 | 14258 | 12326 | 53.6% | 40 | 6 | 2 | 53.8% | -0.2 |
| 3 | 5 | 10896 | 12119 | 47.3% | 22 | 0 | 0 | 47.8% | -0.5 |
| 4 | 4 | 11926 | 13705 | 46.5% | 17 | 3 | 0 | 44.2% | +2.3 |

Battles used against cb.fire.Firestarter 2.0f: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 50.2% ± 6.0, baseline 49.4% ± 6.8, paired diff +0.8 ± 2.2.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

