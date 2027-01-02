# kc.micro.Figment 1.0 in melee (C): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | kc.micro.Figment 1.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12560 | 5424 | 69.8% | 26 | 0 | 0 | 73.7% | -3.8 |
| 2 | 1 | 14258 | 5709 | 71.4% | 40 | 0 | 0 | 66.2% | +5.2 |
| 3 | 5 | 10896 | 5490 | 66.5% | 22 | 0 | 0 | 71.0% | -4.6 |
| 4 | 4 | 11926 | 3636 | 76.6% | 17 | 0 | 0 | 69.6% | +7.1 |

Battles used against kc.micro.Figment 1.0: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 71.1% ± 6.7, baseline 70.1% ± 5.0, paired diff +1.0 ± 9.6.

Skipped turns: 105 over 4 battles (26.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

