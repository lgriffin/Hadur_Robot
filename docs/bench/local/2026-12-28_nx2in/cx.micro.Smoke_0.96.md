# cx.micro.Smoke 0.96 (learner) vs frst.Incognito 1.1

35 rounds x 8 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 92.6% | 100.0% | 35.5% | 35 / 35 | - | - | 1 | - | 1.17 / 17.0 |
| 2 | 90.2% | 100.0% | 27.9% | 35 / 35 | - | - | 2 | - | 1.07 / 15.9 |
| 3 | 95.2% | 100.0% | 42.3% | 35 / 35 | - | - | 3 | - | 1.14 / 13.4 |
| 4 | 87.4% | 100.0% | 24.3% | 35 / 35 | - | - | 1 | - | 0.99 / 18.4 |
| 5 | 92.0% | 100.0% | 34.7% | 35 / 35 | - | - | 2 | - | 1.09 / 19.1 |
| 6 | 93.9% | 100.0% | 40.2% | 35 / 35 | - | - | 2 | - | 1.11 / 15.0 |
| 7 | 77.9% | 94.3% | 59.9% | 33 / 35 | - | - | 3 | - | 1.27 / 11.1 |
| 8 | 93.8% | 100.0% | 36.0% | 35 / 35 | - | - | 1 | - | 1.16 / 7.8 |

Mean score share 90.4% ± 4.7.

## Full report

35 rounds x 8 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Shares are the robot's fraction of the two robots' total, mean ± 95% interval over battles. It is a reference build, not Hadur: it writes no R records, so the columns that come from them show "-" and the battle's trust rests on the engine's skipped turns alone.

Skipped turns: 15 over 8 battles (1.9 per battle, most in one battle 3). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| cx.micro.Smoke 0.96 | learner | 90.4% ± 4.7 | 99.3% ± 1.7 | 37.6% ± 9.0 | 278 / 280 | - | - | 15 | - | 1.27 / 19.1 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| cx.micro.Smoke 0.96 | 8 | 289 | 4.3% | 93.9% | 0.0% | 1.8% | 829 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| cx.micro.Smoke 0.96 | 8 | 8 | n/a | 0 | 0.05 | 0 | 0 | 0 |

8 of 8 battles trusted.
