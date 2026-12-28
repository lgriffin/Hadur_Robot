# cx.Lacrimas 1.36 (learner) vs oog.mega.saguaro.Saguaro 1.1.4

35 rounds x 4 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 36.5% | 42.9% | 33.1% | 15 / 35 | - | - | 9 | - | 0.47 / 9.7 |
| 2 | 38.4% | 45.7% | 34.0% | 16 / 35 | - | - | 5 | - | 0.47 / 15.6 |
| 3 | 26.3% | 28.6% | 26.1% | 10 / 35 | - | - | 2 | - | 0.47 / 40.8 |
| 4 | 24.7% | 25.7% | 25.7% | 9 / 35 | - | - | 8 | - | 0.44 / 12.7 |

Mean score share 31.5% ± 11.1.

## Full report

35 rounds x 4 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G.

Shares are the robot's fraction of the two robots' total, mean ± 95% interval over battles. It is a reference build, not Hadur: it writes no R records, so the columns that come from them show "-" and the battle's trust rests on the engine's skipped turns alone.

Skipped turns: 24 over 4 battles (6.0 per battle, most in one battle 9). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| cx.Lacrimas 1.36 | learner | 31.5% ± 11.1 | 35.7% ± 16.0 | 29.7% ± 7.1 | 50 / 140 | - | - | 24 | - | 0.47 / 40.8 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| cx.Lacrimas 1.36 | 4 | 3846 | 29.3% | 55.8% | 0.0% | 14.9% | 528 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| cx.Lacrimas 1.36 | 4 | 4 | n/a | 0 | 0.17 | 0 | 0 | 0 |

4 of 4 battles trusted.
