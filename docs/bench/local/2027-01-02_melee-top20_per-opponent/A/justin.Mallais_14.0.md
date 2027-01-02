# justin.Mallais 14.0 in melee (A): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | justin.Mallais 14.0 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 12658 | 10259 | 55.2% | 24 | 1 | 0 | 54.5% | +0.7 |
| 2 | 3 | 12020 | 8412 | 58.8% | 36 | 1 | 1 | 54.6% | +4.2 |
| 3 | 3 | 11658 | 11090 | 51.2% | 37 | 2 | 2 | 63.9% | -12.6 |
| 4 | 3 | 13474 | 9266 | 59.3% | 53 | 1 | 1 | 51.2% | +8.1 |

Battles used against justin.Mallais 14.0: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 56.1% ± 5.9, baseline 56.1% ± 8.7, paired diff +0.1 ± 14.3.

Skipped turns: 150 over 4 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

