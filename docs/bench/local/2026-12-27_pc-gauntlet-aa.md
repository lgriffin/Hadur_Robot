# Bench: hadur117.Hadur 3.27.1 (cold)

35 rounds x 16 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.10, 48 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 1392 over 112 battles (12.4 per battle, most in one battle 23). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | v1.8 | 34.2% ± 1.9 | 21.8% ± 2.5 | 54.3% ± 1.6 | 122 / 560 | 0.6% ± 0.2 | 5.8% ± 0.3 | 244 | 0 | 3.75 / 47.8 |
| stelo.NeuroVortex 1.9 | v1.9 | 34.3% ± 2.7 | 22.2% ± 3.2 | 53.6% ± 1.8 | 125 / 560 | 0.5% ± 0.2 | 5.7% ± 0.2 | 242 | 0 | 3.92 / 67.8 |
| stelo.NeuroVortex 2.0 | v2.0 | 37.5% ± 2.1 | 26.6% ± 2.8 | 54.4% ± 1.6 | 149 / 560 | 0.6% ± 0.2 | 5.8% ± 0.2 | 254 | 0 | 3.71 / 50.4 |
| stelo.NeuroVortex 2.1 | live | 37.9% ± 2.7 | 27.0% ± 3.8 | 54.8% ± 1.3 | 151 / 560 | 0.6% ± 0.2 | 5.9% ± 0.2 | 259 | 0 | 2.50 / 48.8 |
| fnh.mega.DumDum 1.7 | v1.7 | 53.7% ± 3.2 | 75.0% ± 5.9 | 34.1% ± 1.8 | 420 / 560 | 12.9% ± 1.0 | 8.8% ± 0.5 | 131 | 0 | 1.97 / 85.4 |
| fnh.mega.DumDum 1.8 | v1.8 | 50.8% ± 3.5 | 69.2% ± 6.0 | 33.8% ± 1.2 | 388 / 560 | 12.3% ± 0.4 | 8.8% ± 0.4 | 140 | 0 | 2.06 / 62.1 |
| fnh.mega.DumDum 1.9 | live | 48.1% ± 3.3 | 63.7% ± 6.4 | 34.4% ± 1.3 | 357 / 560 | 12.2% ± 0.3 | 8.9% ± 0.5 | 122 | 0 | 2.03 / 72.2 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 16 | 2351 | 58.2% | 25.9% | 0.0% | 15.9% | 1653 |
| stelo.NeuroVortex 1.9 | 16 | 2351 | 57.8% | 26.2% | 0.0% | 15.9% | 1668 |
| stelo.NeuroVortex 2.0 | 16 | 2263 | 56.7% | 27.5% | 0.0% | 15.7% | 1697 |
| stelo.NeuroVortex 2.1 | 16 | 2239 | 57.1% | 27.2% | 0.0% | 15.7% | 1657 |
| fnh.mega.DumDum 1.7 | 16 | 2084 | 21.0% | 68.1% | 0.2% | 10.7% | 1589 |
| fnh.mega.DumDum 1.8 | 16 | 2220 | 24.2% | 63.9% | 0.2% | 11.7% | 1937 |
| fnh.mega.DumDum 1.9 | 16 | 2351 | 27.0% | 60.3% | 0.2% | 12.5% | 2115 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 16 | 16 | 0 | 0 | 0.44 | 0 | 0 | 0 |
| stelo.NeuroVortex 1.9 | 16 | 14 | 0 | 0 | 0.43 | 2 | 2 | 0 |
| stelo.NeuroVortex 2.0 | 16 | 14 | 0 | 0 | 0.45 | 2 | 2 | 0 |
| stelo.NeuroVortex 2.1 | 16 | 10 | 0 | 0 | 0.46 | 6 | 6 | 0 |
| fnh.mega.DumDum 1.7 | 16 | 9 | 0 | 0 | 0.23 | 7 | 7 | 0 |
| fnh.mega.DumDum 1.8 | 16 | 9 | 0 | 0 | 0.25 | 7 | 6 | 0 |
| fnh.mega.DumDum 1.9 | 16 | 8 | 0 | 0 | 0.22 | 9 | 8 | 0 |

80 of 112 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 67680 | 714 | 66220 | 65739 (97.1%) | 1941 (2.9%) | 481 (0.7%) | 9037 | 516 | 132 |
| stelo.NeuroVortex 1.9 | 68237 | 757 | 66507 | 66035 (96.8%) | 2202 (3.2%) | 472 (0.7%) | 9212 | 607 | 123 |
| stelo.NeuroVortex 2.0 | 69450 | 704 | 67588 | 67059 (96.6%) | 2391 (3.4%) | 529 (0.8%) | 9865 | 556 | 117 |
| stelo.NeuroVortex 2.1 | 67095 | 389 | 65462 | 65097 (97.0%) | 1998 (3.0%) | 365 (0.6%) | 8156 | 514 | 115 |
| fnh.mega.DumDum 1.7 | 62371 | 21 | 62336 | 56146 (90.0%) | 6225 (10.0%) | 6190 (9.9%) | 8275 | 794 | 39 |
| fnh.mega.DumDum 1.8 | 80006 | 18 | 79982 | 74514 (93.1%) | 5492 (6.9%) | 5468 (6.8%) | 9700 | 2475 | 45 |
| fnh.mega.DumDum 1.9 | 89569 | 16 | 89557 | 85932 (95.9%) | 3637 (4.1%) | 3625 (4.0%) | 10532 | 2536 | 28 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| stelo.NeuroVortex 1.8 | 686 | 8006 (1167.1%) | 0 |
| stelo.NeuroVortex 1.9 | 671 | 8078 (1203.9%) | 0 |
| stelo.NeuroVortex 2.0 | 676 | 8052 (1191.1%) | 0 |
| stelo.NeuroVortex 2.1 | 673 | 7514 (1116.5%) | 0 |
| fnh.mega.DumDum 1.7 | 66075 | 5686 (8.6%) | 60396 |
| fnh.mega.DumDum 1.8 | 83188 | 7824 (9.4%) | 76211 |
| fnh.mega.DumDum 1.9 | 91090 | 8919 (9.8%) | 81627 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 650 | 564 | 650 | 1503 | 20.7 / 17.4 | 0 | 5603 | 249 |
| stelo.NeuroVortex 1.9 | 650 | 564 | 650 | 1519 | 20.4 / 17.6 | 0 | 4611 | 46 |
| stelo.NeuroVortex 2.0 | 650 | 565 | 650 | 1538 | 21.3 / 17.8 | 0 | 6502 | 55 |
| stelo.NeuroVortex 2.1 | 650 | 561 | 650 | 1515 | 21.2 / 17.4 | 0 | 5845 | 4 |
| fnh.mega.DumDum 1.7 | 650 | 468 | 597 | 1427 | 21.0 / 40.6 | 0 | 23811 | 1 |
| fnh.mega.DumDum 1.8 | 650 | 478 | 650 | 1774 | 20.7 / 40.5 | 0 | 20631 | 1 |
| fnh.mega.DumDum 1.9 | 650 | 467 | 634 | 1947 | 21.3 / 40.5 | 0 | 19284 | 3 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 5.8% | 244 | 77 | 1 | 118.2 | 7569 / 8006 (95%) | 0 | 0 |
| stelo.NeuroVortex 1.9 | 5.7% | 242 | 86 | 1 | 118.4 | 7549 / 8078 (93%) | 0 | 0 |
| stelo.NeuroVortex 2.0 | 5.8% | 254 | 74 | 1 | 119.4 | 7582 / 8052 (94%) | 0 | 0 |
| stelo.NeuroVortex 2.1 | 5.9% | 259 | 91 | 1 | 116.2 | 7071 / 7514 (94%) | 0 | 0 |
| fnh.mega.DumDum 1.7 | 8.8% | 131 | 299 | 1 | 108.6 | 5139 / 5686 (90%) | 0 | 0 |
| fnh.mega.DumDum 1.8 | 8.8% | 140 | 380 | 1 | 139.6 | 7319 / 7824 (94%) | 0 | 0 |
| fnh.mega.DumDum 1.9 | 8.9% | 122 | 359 | 1 | 155.4 | 8598 / 8919 (96%) | 0 | 0 |

## Opponent memory

"Started warm" counts battles whose first scan loaded a stored profile (MEM-1). Memory failures are profiles that failed to load, fold or save (MEM-4, MEM-3); seed evictions are profiles whose seeds were dropped for room (MEM-5). Tiers are what the profile said at each battle's first scan, and the opening is the gun the opening book chose from them (ADAPT-1; "live" leaves it to the virtual guns, as 1.20 did). Seeds are the gun and surf samples replayed at the start of the last battle (ADAPT-3); seed decays count the waves on which the live data disagreed with the profile and a seed lost weight (RES-4), over all battles.

| Opponent | Started warm | Memory failures | Seed evictions | Tiers by battle | Opening by battle | Seeds (last battle) | Seed decays |
|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| stelo.NeuroVortex 1.9 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| stelo.NeuroVortex 2.0 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| stelo.NeuroVortex 2.1 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.7 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.8 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.9 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |

### Stored profiles

Decoded from Hadur's data directory after the opponent's last battle. Hit rates are over all remembered shots; ratings are the virtual guns' weighted hits per wave; the normalised rate weights each of their hits by how small Hadur looked from where they fired, which is what the gun tier reads. Seeds are gun / surf samples. The last column is the estimated score share the profile recorded for each battle, oldest first.

| Opponent | Key | Battles | Rounds | Bytes | Their hit rate | Their normalised rate | Our hit rate | Main / anti-surfer rating | Stopped | Seeds | Tiers | Recorded score share |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| stelo.NeuroVortex 1.8 | stelo.NeuroVortex | 1 | 35 | 300 | 6.4% | 5.4% ± 0.7 | 613.3% | 49.7% / 49.1% | 0.6% | 0 / 0 | T2/M? | 40% |
| stelo.NeuroVortex 1.9 | stelo.NeuroVortex | 1 | 35 | 300 | 6.4% | 5.3% ± 0.7 | 553.3% | 48.5% / 50.8% | 0.6% | 0 / 0 | T2/M? | 31% |
| stelo.NeuroVortex 2.0 | stelo.NeuroVortex | 1 | 35 | 300 | 6.0% | 5.3% ± 0.7 | 588.9% | 48.5% / 50.9% | 0.6% | 0 / 0 | T2/M? | 43% |
| stelo.NeuroVortex 2.1 | stelo.NeuroVortex | 1 | 35 | 300 | 6.8% | 5.9% ± 0.7 | 631.1% | 49.6% / 49.1% | 0.7% | 0 / 0 | T2/M? | 40% |
| fnh.mega.DumDum 1.7 | fnh.mega.DumDum | 1 | 35 | 292 | 11.7% | 6.8% ± 0.9 | 12.4% | - / 20.5% | 6.1% | 0 / 0 | T2/M? | 46% |
| fnh.mega.DumDum 1.8 | fnh.mega.DumDum | 1 | 35 | 292 | 12.2% | 7.2% ± 1.0 | 13.1% | - / 19.0% | 4.6% | 0 / 0 | T3/M? | 40% |
| fnh.mega.DumDum 1.9 | fnh.mega.DumDum | 1 | 35 | 292 | 9.4% | 6.1% ± 0.9 | 11.9% | - / 20.1% | 5.3% | 0 / 0 | T2/M? | 58% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.

## First rounds against last rounds

Per battle, the first 5 rounds against the last 10, then the paired difference (last minus first) over battles with its 95% interval. Win rate is rounds won over rounds with an R record; damage share is bullet damage dealt over dealt plus taken. Positive means the robot does better late in the battle.

| Opponent | Build | Battles | Win rate, first 5 | Win rate, last 10 | Late minus early (pp) | Damage share, first 5 | Damage share, last 10 | Late minus early (pp) |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | hadur117.Hadur 3.27.1 | 16 | 82.5% ± 7.7 | 72.5% ± 9.4 | -10.0 ± 12.9 | 36.5% ± 2.5 | 34.0% ± 1.9 | -2.5 ± 2.5 |
| fnh.mega.DumDum 1.8 | hadur117.Hadur 3.27.1 | 16 | 97.5% ± 3.6 | 63.8% ± 9.4 | -33.8 ± 9.4 | 35.4% ± 2.9 | 34.4% ± 1.9 | -0.9 ± 3.8 |
| fnh.mega.DumDum 1.9 | hadur117.Hadur 3.27.1 | 16 | 96.3% ± 4.3 | 50.0% ± 10.7 | -46.2 ± 11.7 | 35.8% ± 4.0 | 34.8% ± 2.3 | -1.0 ± 5.5 |
| stelo.NeuroVortex 1.8 | hadur117.Hadur 3.27.1 | 16 | 31.3% ± 7.8 | 20.0% ± 3.4 | -11.3 ± 8.9 | 59.7% ± 5.7 | 52.0% ± 2.7 | -7.7 ± 7.2 |
| stelo.NeuroVortex 1.9 | hadur117.Hadur 3.27.1 | 16 | 30.0% ± 8.7 | 29.2% ± 8.7 | -0.8 ± 11.8 | 58.1% ± 5.9 | 55.5% ± 4.3 | -2.5 ± 6.7 |
| stelo.NeuroVortex 2.0 | hadur117.Hadur 3.27.1 | 16 | 45.0% ± 11.3 | 26.0% ± 7.7 | -19.0 ± 11.1 | 55.7% ± 4.8 | 57.4% ± 2.7 | +1.7 ± 4.2 |
| stelo.NeuroVortex 2.1 | hadur117.Hadur 3.27.1 | 16 | 37.5% ± 8.6 | 31.5% ± 8.1 | -6.0 ± 14.2 | 57.8% ± 4.0 | 54.6% ± 3.8 | -3.2 ± 6.1 |
