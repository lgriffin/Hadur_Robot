# cx.micro.Smoke 0.96 (learner) vs frst.Incognito 1.1

35 rounds x 4 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 92.6% | 100.0% | 32.0% | 35 / 35 | - | - | 1 | - | 1.03 / 10.3 |
| 2 | 97.9% | 100.0% | 62.8% | 35 / 35 | - | - | 3 | - | 1.05 / 33.2 |
| 3 | 95.8% | 100.0% | 43.2% | 35 / 35 | - | - | 1 | - | 1.07 / 20.4 |
| 4 | 95.1% | 100.0% | 38.5% | 35 / 35 | - | - | 4 | - | 1.10 / 10.0 |

Mean score share 95.3% ± 3.5.

## Full report

35 rounds x 4 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false.

Shares are the robot's fraction of the two robots' total, mean ± 95% interval over battles. It is a reference build, not Hadur: it writes no R records, so the columns that come from them show "-" and the battle's trust rests on the engine's skipped turns alone.

Skipped turns: 9 over 4 battles (2.3 per battle, most in one battle 4). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| cx.micro.Smoke 0.96 | learner | 95.3% ± 3.5 | 100.0% ± 0.0 | 44.1% ± 21.1 | 140 / 140 | - | - | 9 | - | 1.10 / 33.2 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| cx.micro.Smoke 0.96 | 4 | 108 | 0.0% | 100.0% | 0.0% | 0.0% | 852 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| cx.micro.Smoke 0.96 | 4 | 4 | n/a | 0 | 0.06 | 0 | 0 | 0 |

4 of 4 battles trusted.
