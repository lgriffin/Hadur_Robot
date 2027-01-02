# aaa.r.ScalarR 0.005g.047 in melee (D): hadur117.Hadur 3.27.4

35 rounds per battle, 4 battles, 1000x1000.

robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx512M.

## Battles

| Seed | Hadur place | Hadur score | aaa.r.ScalarR 0.005g.047 score | Pairwise share | Skipped turns | Rounds as a duel with it | Hadur won those | Baseline share | Paired diff (pp) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 2 | 11189 | 11679 | 48.9% | 56 | 4 | 3 | 41.6% | +7.3 |
| 2 | 5 | 10480 | 12332 | 45.9% | 35 | 3 | 0 | 42.4% | +3.5 |
| 3 | 3 | 10411 | 12702 | 45.0% | 25 | 3 | 0 | 42.0% | +3.0 |
| 4 | 3 | 10752 | 13728 | 43.9% | 50 | 2 | 1 | 47.2% | -3.3 |

Battles used against aaa.r.ScalarR 0.005g.047: candidate 4 of 4, baseline 4 of 4, 4 paired seeds.

Mean pairwise share 46.0% ± 3.4, baseline 43.3% ± 4.1, paired diff +2.7 ± 7.0.

Skipped turns: 166 over 4 battles (41.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 4 battles (0.0 per battle, most in one battle 0).

