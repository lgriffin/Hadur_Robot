# stelo.NeuroVortex 1.8 (learner) vs hadur117.Hadur 3.27.1

35 rounds x 12 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G.

## Battles

| Seed | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|
| 1 | 39.6% | 31.4% | 53.2% | 11 / 35 | 0.8% | 6.2% | 24 | 0 | 5.35 / 49.4 |
| 2 | 42.1% | 34.3% | 54.3% | 12 / 35 | 0.4% | 5.7% | 13 | 0 | 5.22 / 43.3 |
| 3 | 41.1% | 31.4% | 56.3% | 11 / 35 | 0.1% | 5.3% | 22 | 0 | 5.21 / 32.6 |
| 4 | 33.5% | 22.9% | 50.7% | 8 / 35 | 0.3% | 5.8% | 25 | 0 | 5.09 / 43.3 |
| 5 | 45.9% | 37.1% | 58.0% | 13 / 35 | 0.8% | 6.3% | 29 | 0 | 5.36 / 43.0 |
| 6 | 47.2% | 40.0% | 57.6% | 14 / 35 | 0.3% | 5.6% | 33 | 0 | 5.42 / 53.9 |
| 7 | 36.1% | 28.6% | 48.9% | 10 / 35 | 0.4% | 6.4% | 25 | 0 | 5.25 / 58.3 |
| 8 | 45.0% | 37.1% | 56.3% | 13 / 35 | 0.3% | 5.5% | 21 | 0 | 5.19 / 47.5 |
| 9 | 32.2% | 22.9% | 47.6% | 8 / 35 | 0.4% | 6.7% | 28 | 0 | 5.19 / 46.0 |
| 10 | 36.8% | 25.7% | 54.7% | 9 / 35 | 0.7% | 5.7% | 26 | 0 | 5.34 / 45.7 |
| 11 | 42.0% | 37.1% | 49.5% | 13 / 35 | 0.2% | 5.7% | 17 | 0 | 4.98 / 36.2 |
| 12 | 41.3% | 34.3% | 53.0% | 12 / 35 | 0.1% | 5.5% | 22 | 0 | 5.16 / 43.1 |

Mean score share 40.2% ± 3.0.

## Full report

35 rounds x 12 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 285 over 12 battles (23.8 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | learner | 40.2% ± 3.0 | 31.9% ± 3.7 | 53.3% ± 2.2 | 134 / 420 | 0.4% ± 0.2 | 5.9% ± 0.3 | 285 | 0 | 5.42 / 58.3 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 12 | 2125 | 56.1% | 28.5% | 0.0% | 15.5% | 1537 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 12 | 12 | 0 | 0 | 0.68 | 0 | 0 | 0 |

12 of 12 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 45099 | 498 | 44182 | 43789 (97.1%) | 1310 (2.9%) | 393 (0.9%) | 6717 | 395 | 171 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| stelo.NeuroVortex 1.8 | 505 | 5205 (1030.7%) | 0 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 650 | 567 | 650 | 1387 | 19.8 / 17.3 | 0 | 5758 | 1549 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 5.9% | 285 | 479 | 1 | 105.1 | 4933 / 5205 (95%) | 0 | 0 |

## Opponent memory

"Started warm" counts battles whose first scan loaded a stored profile (MEM-1). Memory failures are profiles that failed to load, fold or save (MEM-4, MEM-3); seed evictions are profiles whose seeds were dropped for room (MEM-5). Tiers are what the profile said at each battle's first scan, and the opening is the gun the opening book chose from them (ADAPT-1; "live" leaves it to the virtual guns, as 1.20 did). Seeds are the gun and surf samples replayed at the start of the last battle (ADAPT-3); seed decays count the waves on which the live data disagreed with the profile and a seed lost weight (RES-4), over all battles.

| Opponent | Started warm | Memory failures | Seed evictions | Tiers by battle | Opening by battle | Seeds (last battle) | Seed decays |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 0 / 12 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |

### Stored profiles

Decoded from Hadur's data directory after the opponent's last battle. Hit rates are over all remembered shots; ratings are the virtual guns' weighted hits per wave; the normalised rate weights each of their hits by how small Hadur looked from where they fired, which is what the gun tier reads. Seeds are gun / surf samples. The last column is the estimated score share the profile recorded for each battle, oldest first.

| Opponent | Key | Battles | Rounds | Bytes | Their hit rate | Their normalised rate | Our hit rate | Main / anti-surfer rating | Stopped | Seeds | Tiers | Recorded score share |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | stelo.NeuroVortex | 1 | 35 | 300 | 6.1% | 5.5% ± 0.8 | 463.0% | 45.1% / 44.5% | 1.3% | 0 / 0 | T2/M? | 41% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.
