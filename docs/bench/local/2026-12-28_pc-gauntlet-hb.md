# Bench: hadur117.Hadur 3.27.1 (cold)

35 rounds x 16 seeds (data wiped) per opponent on 800x600. Engine Robocode 1.13.0, security manager on. Java 21.0.10, 48 cores. robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false.

Shares are Hadur's fraction of the two robots' total, mean ± 95% interval over battles.

Skipped turns: 548 over 48 battles (11.4 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

| Opponent | Role | Score share | Survival share | Bullet-damage share | Rounds won | Our hit rate | Their hit rate | Skipped turns | Faults | Turn p95 / max (ms) |
|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | v1.7 | 57.8% ± 2.8 | 81.1% ± 3.1 | 36.9% ± 2.5 | 454 / 560 | 12.5% ± 2.4 | 10.6% ± 0.9 | 185 | 0 | 2.50 / 54.9 |
| fnh.mega.DumDum 1.8 | v1.8 | 58.1% ± 3.8 | 78.4% ± 5.3 | 38.0% ± 3.4 | 439 / 560 | 7.3% ± 2.8 | 8.8% ± 0.7 | 177 | 0 | 2.80 / 73.5 |
| fnh.mega.DumDum 1.9 | live | 61.8% ± 3.6 | 80.4% ± 4.6 | 43.4% ± 3.1 | 450 / 560 | 5.8% ± 3.1 | 9.1% ± 0.8 | 186 | 0 | 2.84 / 81.2 |

## Where their points come from

The opponent's score split by source, pooled over the battles: survival, bullet damage, ram damage, and the bonuses (last survivor, bullet-damage and ram-damage), each as a share of the opponent's total. A robot that scores mostly from survival is outliving us; one that scores from bullet damage is out-shooting us; a share in ram damage means it is ramming. "-" means no battle carried the split (rows from before issue #138). Ticks per round are the engine's own count, for any build.

| Opponent | Battles | Their score | Survival | Bullet damage | Ram damage | Bonuses | Ticks / round |
|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 16 | 1990 | 16.6% | 74.5% | 0.1% | 8.8% | 1321 |
| fnh.mega.DumDum 1.8 | 16 | 1850 | 20.4% | 69.3% | 0.2% | 10.1% | 1804 |
| fnh.mega.DumDum 1.9 | 16 | 1712 | 20.1% | 71.0% | 0.1% | 8.8% | 2177 |

## Trust

A battle is trusted when it finished, spent no ticks in duress, skipped at most 2.0 turns a round on average and delivered an R record for every round. A reference build (not Hadur, issue #138) writes no R records, so it is held to the engine's skipped turns alone, and its duress is "n/a", as it is for battles written before the column existed.

| Opponent | Battles | Trusted | Duress ticks | Engine disables | Skips / round | Rounds without R | Final R missing | Security errors |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 16 | 13 | 0 | 0 | 0.33 | 3 | 3 | 0 |
| fnh.mega.DumDum 1.8 | 16 | 14 | 0 | 0 | 0.32 | 2 | 2 | 0 |
| fnh.mega.DumDum 1.9 | 16 | 15 | 0 | 0 | 0.33 | 1 | 1 | 0 |

42 of 48 battles trusted.

## Wave fidelity

How well Hadur's inferred enemy waves match the bullets the enemy really fired (from the engine's ground truth). A found wave matches a real bullet within 3 ticks and 0.15 power. Real shots leave out the unseen ones: shots fired while either robot was disabled that no wave matched. Hidden shots are ones the ledger found that the raw drop hid (WAVE-1); radar reacquire counts the ticks the radar spent sweeping for a lost enemy (RADAR-1). Ledger phantoms are energy drops the ledger explained away that 1.20 would have read as shots (WAVE-1).

| Opponent | Real shots | Unseen | Waves found | Matched | Missed | False waves | Ledger phantoms | Hidden shots | Radar reacquire ticks |
|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 48125 | 29 | 47416 | 30012 (62.4%) | 18113 (37.6%) | 17404 (36.7%) | 8168 | 879 | 56 |
| fnh.mega.DumDum 1.8 | 72705 | 25 | 71679 | 62596 (86.1%) | 10109 (13.9%) | 9083 (12.7%) | 10193 | 2584 | 48 |
| fnh.mega.DumDum 1.9 | 92048 | 21 | 89434 | 78568 (85.4%) | 13480 (14.6%) | 10866 (12.1%) | 14690 | 2834 | 52 |

## Bullet shielding

How many of Hadur's bullets an enemy bullet destroyed. A share well above a few percent means the enemy shoots our bullets down on purpose (SHIELD-1); jittered shots went out with the anti-shield aim offset (SHIELD-2).

| Opponent | Our shots | Shot down | Jittered shots |
|---|---|---|---|
| fnh.mega.DumDum 1.7 | 35848 | 4528 (12.6%) | 31271 |
| fnh.mega.DumDum 1.8 | 35158 | 7331 (20.9%) | 31516 |
| fnh.mega.DumDum 1.9 | 19249 | 9294 (48.3%) | 18653 |

## Aggression

The opening distance is where the distance controller started in each battle (set by the profile's gun tier; 650 px, 1.20's, for a stranger). The fighting distance is the mean scan distance over rounds, and the final target is the controller's target when the last round ended (DIST-1). Damage per round is bullet damage dealt and taken. Full-power shots were fired at 3.0 (POW-1, POW-2); finish and ram ticks were spent closing on a weak enemy (END-1) and ramming a disabled one (END-2).

| Opponent | Opening distance | Fighting distance | Final target | Round length (ticks) | Damage per round (dealt / taken) | Full-power shots | Finish ticks | Ram ticks |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 650 | 473 | 447 | 1167 | 24.8 / 42.4 | 0 | 24444 | 38 |
| fnh.mega.DumDum 1.8 | 650 | 497 | 558 | 1646 | 22.3 / 36.6 | 0 | 22891 | 1 |
| fnh.mega.DumDum 1.9 | 650 | 502 | 466 | 2023 | 26.7 / 34.7 | 0 | 21834 | 12 |

## Unhittable

Shadowed waves are enemy firing waves one of our bullets crossed, so part of them could not hit (MOVE-1); intercepts in a shadow are the enemy bullets ours destroyed that fell inside a shadow Hadur had computed, a check on the shadow geometry. Slow ticks used more than 70% of the assumed 3 ms allowance and shed a level for the next tick (TIME-1); the highest level is the most any round shed (a skipped turn holds a level for the rest of the round, TIME-2). Flavour changes count the times their hit rate beat the profile's and the movement changed (MOVE-2); the last step is 0 base, 1 flattener, 2 go-to, 3 far.

| Opponent | Their hit rate | Skipped turns | Slow ticks | Highest level | Shadowed waves per round | Intercepts in a shadow | Flavour changes | Last step |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 10.6% | 185 | 261 | 1 | 83.8 | 2835 / 4528 (63%) | 0 | 0 |
| fnh.mega.DumDum 1.8 | 8.8% | 177 | 219 | 1 | 126.9 | 6380 / 7331 (87%) | 0 | 0 |
| fnh.mega.DumDum 1.9 | 9.1% | 186 | 152 | 1 | 159.1 | 8001 / 9294 (86%) | 0 | 0 |

## Opponent memory

"Started warm" counts battles whose first scan loaded a stored profile (MEM-1). Memory failures are profiles that failed to load, fold or save (MEM-4, MEM-3); seed evictions are profiles whose seeds were dropped for room (MEM-5). Tiers are what the profile said at each battle's first scan, and the opening is the gun the opening book chose from them (ADAPT-1; "live" leaves it to the virtual guns, as 1.20 did). Seeds are the gun and surf samples replayed at the start of the last battle (ADAPT-3); seed decays count the waves on which the live data disagreed with the profile and a seed lost weight (RES-4), over all battles.

| Opponent | Started warm | Memory failures | Seed evictions | Tiers by battle | Opening by battle | Seeds (last battle) | Seed decays |
|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.8 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |
| fnh.mega.DumDum 1.9 | 0 / 16 | 0 | 0 | T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M?, T?/M? | live, live, live, live, live, live, live, live, live, live, live, live, live, live, live, live | 0 / 0 | 0 |

### Stored profiles

Decoded from Hadur's data directory after the opponent's last battle. Hit rates are over all remembered shots; ratings are the virtual guns' weighted hits per wave; the normalised rate weights each of their hits by how small Hadur looked from where they fired, which is what the gun tier reads. Seeds are gun / surf samples. The last column is the estimated score share the profile recorded for each battle, oldest first.

| Opponent | Key | Battles | Rounds | Bytes | Their hit rate | Their normalised rate | Our hit rate | Main / anti-surfer rating | Stopped | Seeds | Tiers | Recorded score share |
|---|---|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | fnh.mega.DumDum | 1 | 35 | 292 | 11.9% | 3.5% ± 0.8 | 14.8% | - / 23.6% | 6.7% | 0 / 0 | T1/M? | 57% |
| fnh.mega.DumDum 1.8 | fnh.mega.DumDum | 1 | 35 | 292 | 8.7% | 5.9% ± 0.8 | - | - / - | 5.2% | 0 / 0 | T2/M? | 62% |
| fnh.mega.DumDum 1.9 | fnh.mega.DumDum | 1 | 35 | 292 | 9.6% | 5.0% ± 0.9 | - | - / - | 5.1% | 0 / 0 | T2/M? | 61% |

Turn times are wall-clock per engine turn (both robots plus the engine), measured by the harness. Skipped turns are counted from the engine's messages in Hadur's console. Hit rates and faults come from Hadur's own R and FAULT records (RES-5); hit rates are per-round means, and "-" means the robot wrote no R records.

## First rounds against last rounds

Per battle, the first 5 rounds against the last 10, then the paired difference (last minus first) over battles with its 95% interval. Win rate is rounds won over rounds with an R record; damage share is bullet damage dealt over dealt plus taken. Positive means the robot does better late in the battle.

| Opponent | Build | Battles | Win rate, first 5 | Win rate, last 10 | Late minus early (pp) | Damage share, first 5 | Damage share, last 10 | Late minus early (pp) |
|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum 1.7 | hadur117.Hadur 3.27.1 | 16 | 53.8% ± 13.3 | 87.8% ± 4.1 | +34.1 ± 15.8 | 34.8% ± 4.1 | 36.5% ± 2.8 | +1.8 ± 4.1 |
| fnh.mega.DumDum 1.8 | hadur117.Hadur 3.27.1 | 16 | 88.8% ± 6.7 | 76.5% ± 9.0 | -12.3 ± 9.7 | 33.2% ± 3.1 | 41.1% ± 5.0 | +7.9 ± 5.0 |
| fnh.mega.DumDum 1.9 | hadur117.Hadur 3.27.1 | 16 | 91.3% ± 6.7 | 82.3% ± 10.5 | -9.0 ± 13.4 | 33.4% ± 3.8 | 45.0% ± 4.2 | +11.6 ± 5.8 |
