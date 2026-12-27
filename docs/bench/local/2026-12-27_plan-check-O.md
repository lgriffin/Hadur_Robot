# Bench: hadur117.Hadur 3.27.1 (cold)

35 rounds x 1 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.13.1, 4 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G -Dhadur.bench.truth=false.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 103 over 2 battles (51.5 per battle, most in one battle 97). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | live | 51.7% | 51.4% | 51.8% | 18 / 35 | 0.9% | 6.6% | 97 | 0 | 2.51 / 76.6 |
| fnh.mega.DumDum 1.9 | live | 33.8% | 31.4% | 37.5% | 11 / 35 | 2.9% | 23.3% | 6 | 0 | 2.62 / 36.6 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 1 | 1827 | 46.5% | 40.1% | 0.0% | 13.4% | 5742 |
| fnh.mega.DumDum 1.9 | 1 | 3936 | 30.5% | 54.5% | 0.1% | 14.9% | 2287 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 1 | 0 | 0 | 0 | 2.77 | 0 | 0 | 0 |
| fnh.mega.DumDum 1.9 | 1 | 1 | 0 | 0 | 0.17 | 0 | 0 | 0 |

1 of 2 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 17096 | 3 | 16100 | 15863 (92.8%) | 1233 (7.2%) | 237 (1.5%) | 4977 | 55 | 50 |
| fnh.mega.DumDum 1.9 | 6243 | 5 | 6181 | 5578 (89.3%) | 665 (10.7%) | 603 (9.8%) | 991 | 214 | 7 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| stelo.NeuroVortex 2.1 | 45 | 2092 (4648.9%) | 0 |
| fnh.mega.DumDum 1.9 | 1833 | 590 (32.2%) | 1466 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 650 | 574 | 650 | 5592 | 22.5 / 20.9 | 0 | 323 | 0 |
| fnh.mega.DumDum 1.9 | 650 | 529 | 650 | 2137 | 36.8 / 61.3 | 0 | 602 | 0 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 2.1 | 6.6% | 97 | 134 | 1 | 459.9 | 1943 / 2092 (93%) | 0 | 0 |
| fnh.mega.DumDum 1.9 | 23.3% | 6 | 56 | 1 | 176.5 | 528 / 590 (89%) | 0 | 0 |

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
| stelo.NeuroVortex 2.1 | stelo.NeuroVortex | 1 | 35 | 300 | 7.9% | 6.5% ± 0.8 | 3002.2% | 47.9% / 51.0% | 0.0% | 0 / 0 | T2/M? | 52% |
| fnh.mega.DumDum 1.9 | fnh.mega.DumDum | 1 | 35 | 292 | 23.6% | 16.7% ± 1.2 | 54.2% | - / 20.5% | 6.7% | 0 / 0 | T3/M? | 35% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.

## First rounds against last rounds

Per battle, the first 5 rounds against the last 10, then the paired difference (last minus first) over battles with its 95% interval. Win rate is rounds won over rounds with an R record; damage share is bullet damage dealt over dealt plus taken. Positive means the robot does better late in the battle.

| Opponent | Build | Battles | Win rate, first 5 | Win rate, last 10 | Late minus early (pp) | Damage share, first 5 | Damage share, last 10 | Late minus early (pp) |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.9 | hadur117.Hadur 3.27.1 | 1 | 80.0% | 0.0% | -80.0 | 26.6% | 30.6% | +4.0 |
| stelo.NeuroVortex 2.1 | hadur117.Hadur 3.27.1 | 1 | 20.0% | 40.0% | +20.0 | 57.1% | 48.9% | -8.2 |
