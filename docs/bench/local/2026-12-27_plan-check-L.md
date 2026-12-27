# Bench: hadur117.Hadur 3.27.1 (cold)

35 rounds x 1 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G -Dhadur.bench.truth=false.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 347 over 2 battles (173.5 per battle, most in one battle 233). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | live | 61.8% | 68.6% | 51.5% | 24 / 35 | 1.8% | 7.5% | 233 | 0 | 2.89 / 121.7 |
| fnh.mega.DumDum 1.9 | live | 66.3% | 85.7% | 44.9% | 30 / 35 | 0.0% | 7.4% | 114 | 0 | 3.76 / 116.2 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 1 | 1427 | 38.5% | 50.2% | 0.0% | 11.3% | 7021 |
| fnh.mega.DumDum 1.9 | 1 | 1444 | 17.3% | 75.3% | 0.1% | 7.3% | 2521 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 1 | 0 | 0 | 0 | 6.66 | 0 | 0 | 0 |
| fnh.mega.DumDum 1.9 | 1 | 0 | 0 | 0 | 3.26 | 0 | 0 | 0 |

0 of 2 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 21018 | 2 | 19671 | 19375 (92.2%) | 1643 (7.8%) | 296 (1.5%) | 6117 | 79 | 181 |
| fnh.mega.DumDum 1.9 | 6804 | 1 | 6653 | 6407 (94.2%) | 397 (5.8%) | 246 (3.7%) | 967 | 162 | 83 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| stelo.NeuroVortex 2.1 | 46 | 2565 (5576.1%) | 0 |
| fnh.mega.DumDum 1.9 | 0 | - | 0 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 650 | 574 | 650 | 6871 | 21.7 / 20.5 | 0 | 434 | 0 |
| fnh.mega.DumDum 1.9 | 650 | 509 | 650 | 2371 | 25.3 / 31.1 | 0 | 1125 | 0 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 7.5% | 233 | 276 | 1 | 562.0 | 2345 / 2565 (91%) | 0 | 0 |
| fnh.mega.DumDum 1.9 | 7.4% | 114 | 144 | 1 | 190.1 | 646 / 694 (93%) | 0 | 0 |

## Opponent memory

"Started warm" counts battles whose first scan loaded a stored profile (MEM-1). Memory failures are profiles that failed to load, fold or save (MEM-4, MEM-3); seed evictions are profiles whose seeds were dropped for room (MEM-5). Tiers are what the profile said at each battle's first scan, and the opening is the gun the opening book chose from them (ADAPT-1; "live" leaves it to the virtual guns, as 1.20 did). Seeds are the gun and surf samples replayed at the start of the last battle (ADAPT-3); seed decays count the waves on which the live data disagreed with the profile and a seed lost weight (RES-4), over all battles.

| Opponent | Started warm | Memory failures | Seed evictions | Tiers by battle | Opening by battle | Seeds (last battle) | Seed decays |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 0 / 1 | 0 | 0 | T?/M? | live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.9 | 0 / 1 | 0 | 0 | T?/M? | live | 0 / 0 | 0 |

### Stored profiles

Decoded from Hadur's data directory after the opponent's last battle. Hit rates are over all remembered shots; ratings are the virtual guns' weighted hits per wave; the normalised rate weights each of their hits by how small Hadur looked from where they fired, which is what the gun tier reads. Seeds are gun / surf samples. The last column is the estimated score share the profile recorded for each battle, oldest first.

| Opponent | Key | Battles | Rounds | Bytes | Their hit rate | Their normalised rate | Our hit rate | Main / anti-surfer rating | Stopped | Seeds | Tiers | Recorded score share |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | stelo.NeuroVortex | 1 | 35 | 300 | 8.2% | 6.9% ± 1.1 | 3608.7% | 52.5% / 51.0% | 0.0% | 0 / 0 | T2/M? | 61% |
| fnh.mega.DumDum 1.9 | fnh.mega.DumDum | 1 | 35 | 292 | 9.2% | 5.7% ± 0.7 | - | - / - | 5.0% | 0 / 0 | T2/M? | 66% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.

## First rounds against last rounds

Per battle, the first 5 rounds against the last 10, then the paired difference (last minus first) over battles with its 95% interval. Win rate is rounds won over rounds with an R record; damage share is bullet damage dealt over dealt plus taken. Positive means the robot does better late in the battle.

| Opponent | Build | Battles | Win rate, first 5 | Win rate, last 10 | Late minus early (pp) | Damage share, first 5 | Damage share, last 10 | Late minus early (pp) |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.9 | hadur117.Hadur 3.27.1 | 1 | 100.0% | 80.0% | -20.0 | 38.0% | 48.8% | +10.8 |
| stelo.NeuroVortex 2.1 | hadur117.Hadur 3.27.1 | 1 | 60.0% | 50.0% | -10.0 | 58.1% | 49.9% | -8.2 |
