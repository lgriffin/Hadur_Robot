# Bench suite: melee-silence-8.txt

## Melee bench: F01

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 507 over 12 battles (42.3 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 90.8 | 245 / 420 | 1.83 | 19.5% | 69146 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.0 | 19.5% | 245 |
| voidious.Diamond 1.8.28 | 2.0 | 18.0% | 143 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 11.4% | 8 |
| sgp.JollyNinja 3.53 | 3.8 | 11.2% | 22 |
| lorneswork.Predator 1.0 | 5.1 | 9.9% | 1 |
| mz.MicroGodMelee 1 | 5.8 | 9.6% | 3 |
| adt.Ar2 1.0 | 6.9 | 7.6% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.6% | 1 |
| skm.butterfly 1.0 | 9.0 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 89.8 | 18 / 35 | 5113 |
| 2 | 1 | 70.4 | 89.8 | 20 / 35 | 6065 |
| 3 | 1 | 70.8 | 93.7 | 22 / 35 | 5866 |
| 4 | 1 | 69.9 | 90.2 | 20 / 35 | 5749 |
| 5 | 1 | 70.9 | 92.4 | 27 / 35 | 5543 |
| 6 | 1 | 69.2 | 89.2 | 15 / 35 | 5721 |
| 7 | 1 | 69.9 | 90.2 | 20 / 35 | 5733 |
| 8 | 1 | 70.6 | 91.4 | 22 / 35 | 5718 |
| 9 | 1 | 70.5 | 90.5 | 20 / 35 | 6187 |
| 10 | 1 | 69.3 | 86.7 | 18 / 35 | 5899 |
| 11 | 1 | 69.5 | 90.8 | 19 / 35 | 5443 |
| 12 | 1 | 71.7 | 94.9 | 24 / 35 | 6109 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 247 | 65% |
| sgp.JollyNinja 3.53 | 39 | 82% |
| simonton.nano.WeekendObsession_Melee 1.0 | 23 | 91% |
| mz.MicroGodMelee 1 | 14 | 100% |
| lorneswork.Predator 1.0 | 10 | 100% |
| adt.Ar2 1.0 | 5 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 3 | 67% |

Hadur died in 180 of 420 rounds, at a mean tick of 1287. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 110 | 61% | 280 |
| sgp.JollyNinja 3.53 | 27 | 15% | 47 |
| simonton.nano.WeekendObsession_Melee 1.0 | 15 | 8% | 31 |
| lorneswork.Predator 1.0 | 10 | 6% | 17 |
| adt.Ar2 1.0 | 6 | 3% | 15 |
| mz.MicroGodMelee 1 | 5 | 3% | 22 |
| kawigi.sbf.FloodSonnet 0.9 | 3 | 2% | 5 |
| skm.butterfly 1.0 | 1 | 1% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 398 rounds): 272033 melee ticks, 494924 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (398 rounds): longest scan gap while four or more were alive 74 ticks (398 rounds over 8); rounds whose longest gap at any count was over 8: 398; robots dropped as dead without a death event: 0.

Targeting waves (398 rounds): 85146 sent, 75393 reached their opponent, 14045 virtual hits (18.6% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 12 battles (20.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 87.8 | 122 / 420 | 2.10 | 18.8% | 73865 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 281 |
| hadur117.Hadur 3.26bb | 2.0 | 18.8% | 122 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 15 |
| TNT.TNT 0.99.1 | 4.0 | 11.1% | 5 |
| josago.Jorgito 0.16 | 5.0 | 9.1% | 0 |
| css.Delitioner 0.11 | 6.4 | 7.0% | 2 |
| tj.zombie1n 1.0.1 | 6.6 | 6.4% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.2% | 0 |
| spin.Bugstard 0.012b | 9.3 | 3.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.7 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.0 | 89.2 | 10 / 35 | 5918 |
| 2 | 2 | 68.2 | 84.8 | 7 / 35 | 5644 |
| 3 | 2 | 69.2 | 84.1 | 14 / 35 | 5894 |
| 4 | 2 | 70.2 | 87.3 | 10 / 35 | 6397 |
| 5 | 2 | 69.9 | 86.7 | 8 / 35 | 6243 |
| 6 | 2 | 70.2 | 89.2 | 7 / 35 | 6374 |
| 7 | 2 | 69.4 | 88.3 | 11 / 35 | 5929 |
| 8 | 2 | 70.4 | 88.3 | 13 / 35 | 6327 |
| 9 | 2 | 70.1 | 87.9 | 10 / 35 | 6227 |
| 10 | 2 | 70.3 | 89.8 | 11 / 35 | 6042 |
| 11 | 2 | 70.6 | 89.2 | 12 / 35 | 6451 |
| 12 | 2 | 70.4 | 88.6 | 9 / 35 | 6419 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 290 | 30% |
| apc.LeeroyJenkins2 1.0 | 23 | 70% |
| TNT.TNT 0.99.1 | 19 | 84% |
| css.Delitioner 0.11 | 2 | 50% |
| josago.Jorgito 0.16 | 2 | 100% |

Hadur died in 303 of 420 rounds, at a mean tick of 2092. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 223 | 74% | 310 |
| apc.LeeroyJenkins2 1.0 | 34 | 11% | 50 |
| TNT.TNT 0.99.1 | 22 | 7% | 38 |
| josago.Jorgito 0.16 | 10 | 3% | 12 |
| css.Delitioner 0.11 | 6 | 2% | 6 |
| tj.zombie1n 1.0.1 | 2 | 1% | 2 |
| sp.Nanos.Ember 1.1 | 1 | 0% | 1 |
| rampancy.Durandal 2.1d | 0 | 0% | 1 |
5 death(s) with no robot to name.

Posture (Hadur's M records, 396 rounds): 366163 melee ticks, 567660 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 130 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (396 rounds): longest scan gap while four or more were alive 130 ticks (396 rounds over 8); rounds whose longest gap at any count was over 8: 396; robots dropped as dead without a death event: 0.

Targeting waves (396 rounds): 110165 sent, 100564 reached their opponent, 14403 virtual hits (14.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 345 over 12 battles (28.8 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.2 | 78.9 | 97 / 420 | 2.90 | 15.8% | 50749 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.6 | 17.5% | 191 |
| justin.DemonicRage 3.4 | 1.7 | 17.1% | 100 |
| hadur117.Hadur 3.26bb | 2.8 | 15.8% | 97 |
| wompi.Numbat 2.1 | 4.0 | 12.6% | 26 |
| ms.Ares 0.19 | 5.3 | 9.3% | 2 |
| axeBots.HataMoto 3.09 | 5.7 | 8.9% | 4 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.6 | 5.5% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.0% | 0 |
| GarmBox.Oranges 1.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 65.2 | 78.7 | 9 / 35 | 4336 |
| 2 | 3 | 63.8 | 75.9 | 4 / 35 | 3935 |
| 3 | 2 | 65.9 | 81.6 | 8 / 35 | 4379 |
| 4 | 3 | 63.5 | 75.9 | 7 / 35 | 3594 |
| 5 | 3 | 65.5 | 78.4 | 8 / 35 | 4576 |
| 6 | 3 | 65.1 | 79.4 | 10 / 35 | 4033 |
| 7 | 3 | 64.9 | 78.7 | 4 / 35 | 4349 |
| 8 | 2 | 66.1 | 79.7 | 11 / 35 | 4501 |
| 9 | 2 | 66.7 | 81.6 | 14 / 35 | 4471 |
| 10 | 3 | 65.5 | 78.1 | 9 / 35 | 4447 |
| 11 | 3 | 65.5 | 80.0 | 7 / 35 | 4350 |
| 12 | 3 | 64.4 | 79.4 | 6 / 35 | 3778 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 78 | 62% |
| cb.fire.Firestarter 2.0f | 67 | 31% |
| wompi.Numbat 2.1 | 27 | 74% |
| axeBots.HataMoto 3.09 | 6 | 100% |
| ms.Ares 0.19 | 3 | 67% |

Hadur died in 323 of 420 rounds, at a mean tick of 983. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 107 | 33% | 154 |
| cb.fire.Firestarter 2.0f | 104 | 32% | 126 |
| wompi.Numbat 2.1 | 67 | 21% | 83 |
| ms.Ares 0.19 | 18 | 6% | 22 |
| axeBots.HataMoto 3.09 | 17 | 5% | 24 |
| supersample.SuperBoxBot 1.0 | 5 | 2% | 6 |
| davidalves.net.DuelistMicroMelee 1.4 | 3 | 1% | 3 |
| GarmBox.Oranges 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 404 rounds): 306798 melee ticks, 139982 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (404 rounds): longest scan gap while four or more were alive 43 ticks (404 rounds over 8); rounds whose longest gap at any count was over 8: 404; robots dropped as dead without a death event: 1.

Targeting waves (404 rounds): 92374 sent, 81968 reached their opponent, 12997 virtual hits (15.9% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 378 over 12 battles (31.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 80.0 | 173 / 420 | 2.80 | 16.6% | 47039 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.4 | 17.0% | 159 |
| hadur117.Hadur 3.26bb | 1.7 | 16.6% | 173 |
| kc.micro.Figment 1.0 | 2.9 | 14.1% | 49 |
| yagami.Tidus 0.11 | 4.3 | 11.0% | 3 |
| pedersen.Grishnakh 1.0 | 5.0 | 10.0% | 20 |
| mc2.enemy.Original 0.9 | 5.9 | 8.9% | 12 |
| dft.Calliope 5.6 | 6.9 | 7.5% | 3 |
| step.nanoPri 1.0 | 8.3 | 5.6% | 1 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.8% | 0 |
| rdm.Dueler 0.4x | 9.6 | 4.6% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.3 | 70.8 | 7 / 35 | 3663 |
| 2 | 1 | 69.2 | 90.5 | 22 / 35 | 4387 |
| 3 | 2 | 66.5 | 83.2 | 15 / 35 | 3907 |
| 4 | 2 | 63.2 | 74.6 | 12 / 35 | 3419 |
| 5 | 1 | 67.3 | 82.9 | 17 / 35 | 4306 |
| 6 | 1 | 67.0 | 84.1 | 19 / 35 | 4159 |
| 7 | 2 | 64.5 | 78.7 | 12 / 35 | 3528 |
| 8 | 2 | 63.1 | 73.3 | 10 / 35 | 3670 |
| 9 | 3 | 65.2 | 78.1 | 10 / 35 | 3958 |
| 10 | 1 | 66.3 | 81.3 | 19 / 35 | 3918 |
| 11 | 1 | 68.3 | 87.9 | 18 / 35 | 4431 |
| 12 | 2 | 63.9 | 74.6 | 12 / 35 | 3693 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 113 | 65% |
| kc.micro.Figment 1.0 | 69 | 81% |
| yagami.Tidus 0.11 | 19 | 89% |
| pedersen.Grishnakh 1.0 | 19 | 68% |
| mc2.enemy.Original 0.9 | 8 | 100% |
| dft.Calliope 5.6 | 5 | 100% |
| rdm.Dueler 0.4x | 1 | 100% |

Hadur died in 248 of 420 rounds, at a mean tick of 814. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 86 | 35% | 166 |
| kc.micro.Figment 1.0 | 49 | 20% | 97 |
| yagami.Tidus 0.11 | 31 | 13% | 50 |
| mc2.enemy.Original 0.9 | 31 | 13% | 40 |
| pedersen.Grishnakh 1.0 | 27 | 11% | 31 |
| robar.nano.Assertive_Melee 0.2 | 8 | 3% | 9 |
| dft.Calliope 5.6 | 6 | 2% | 15 |
| step.nanoPri 1.0 | 6 | 2% | 8 |
| rdm.Dueler 0.4x | 3 | 1% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 402 rounds): 295355 melee ticks, 107902 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (402 rounds): longest scan gap while four or more were alive 57 ticks (402 rounds over 8); rounds whose longest gap at any count was over 8: 402; robots dropped as dead without a death event: 0.

Targeting waves (402 rounds): 94299 sent, 84830 reached their opponent, 11730 virtual hits (13.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 464 over 12 battles (38.7 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 83.7 | 168 / 420 | 2.47 | 16.9% | 53794 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26bb | 1.5 | 16.9% | 168 |
| ags.Glacier 0.2.11 | 1.8 | 16.7% | 86 |
| mn.Combat 3.25.0 | 2.7 | 15.8% | 124 |
| shinh.Entangled 0.3 | 4.1 | 12.0% | 28 |
| gh.micro.Gruweltje 0.7 | 4.9 | 11.2% | 12 |
| apc.Colossus2 0.17 | 6.3 | 7.9% | 2 |
| stelo.Wang 1.0 | 6.8 | 6.9% | 1 |
| maribo.FollowFire 1 | 8.3 | 4.8% | 0 |
| ayk.WallHugger 1.0 | 8.7 | 4.7% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.9 | 84.8 | 16 / 35 | 4353 |
| 2 | 1 | 66.8 | 85.4 | 11 / 35 | 4520 |
| 3 | 1 | 67.4 | 85.1 | 17 / 35 | 4876 |
| 4 | 1 | 67.9 | 85.7 | 15 / 35 | 5003 |
| 5 | 1 | 66.4 | 81.9 | 18 / 35 | 4304 |
| 6 | 1 | 67.6 | 86.0 | 21 / 35 | 4369 |
| 7 | 2 | 66.4 | 84.1 | 13 / 35 | 4210 |
| 8 | 2 | 66.0 | 80.0 | 13 / 35 | 4515 |
| 9 | 3 | 66.0 | 81.0 | 11 / 35 | 4574 |
| 10 | 1 | 67.3 | 86.3 | 14 / 35 | 4378 |
| 11 | 1 | 66.9 | 86.0 | 11 / 35 | 4471 |
| 12 | 3 | 64.5 | 77.5 | 8 / 35 | 4221 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 108 | 68% |
| mn.Combat 3.25.0 | 91 | 67% |
| shinh.Entangled 0.3 | 26 | 77% |
| gh.micro.Gruweltje 0.7 | 12 | 75% |
| stelo.Wang 1.0 | 3 | 100% |
| apc.Colossus2 0.17 | 3 | 67% |

Hadur died in 253 of 420 rounds, at a mean tick of 833. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 86 | 34% | 149 |
| mn.Combat 3.25.0 | 68 | 27% | 137 |
| shinh.Entangled 0.3 | 35 | 14% | 60 |
| gh.micro.Gruweltje 0.7 | 35 | 14% | 43 |
| stelo.Wang 1.0 | 16 | 6% | 18 |
| apc.Colossus2 0.17 | 6 | 2% | 6 |
| maribo.FollowFire 1 | 4 | 2% | 5 |
| ayk.WallHugger 1.0 | 1 | 0% | 1 |
| sample.Tracker 1.0 | 1 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 399 rounds): 289072 melee ticks, 116986 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 95 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (399 rounds): longest scan gap while four or more were alive 95 ticks (399 rounds over 8); rounds whose longest gap at any count was over 8: 399; robots dropped as dead without a death event: 0.

Targeting waves (399 rounds): 83057 sent, 72732 reached their opponent, 10914 virtual hits (15.0% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 438 over 12 battles (36.5 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 83.4 | 177 / 420 | 2.50 | 17.2% | 48928 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.5 | 17.3% | 153 |
| hadur117.Hadur 3.26bb | 1.5 | 17.2% | 177 |
| gh.mini.Griezel 0.2 | 3.8 | 12.3% | 56 |
| spinnercat.micro.Tyger 0.1 | 4.0 | 11.0% | 13 |
| d414.nano.Quantum 1.0.0 | 4.3 | 11.4% | 16 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.8% | 4 |
| timmit.nano.TimDog 0.33 | 6.9 | 7.2% | 2 |
| fm.mammillarias 1.3 | 8.7 | 5.3% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 5.2% | 1 |
| tlp.ThreeLeggedPig 1 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.3 | 82.9 | 12 / 35 | 3933 |
| 2 | 2 | 63.8 | 76.5 | 9 / 35 | 3769 |
| 3 | 1 | 67.3 | 85.4 | 17 / 35 | 4072 |
| 4 | 2 | 65.6 | 79.4 | 15 / 35 | 3929 |
| 5 | 2 | 67.8 | 86.0 | 15 / 35 | 4171 |
| 6 | 1 | 65.5 | 81.9 | 14 / 35 | 3930 |
| 7 | 1 | 67.1 | 85.1 | 16 / 35 | 4243 |
| 8 | 2 | 65.1 | 78.7 | 12 / 35 | 4019 |
| 9 | 2 | 66.9 | 84.4 | 16 / 35 | 4040 |
| 10 | 1 | 68.2 | 87.6 | 18 / 35 | 4147 |
| 11 | 1 | 67.4 | 86.3 | 15 / 35 | 4373 |
| 12 | 1 | 67.8 | 86.0 | 18 / 35 | 4302 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 130 | 67% |
| gh.mini.Griezel 0.2 | 59 | 63% |
| d414.nano.Quantum 1.0.0 | 30 | 83% |
| spinnercat.micro.Tyger 0.1 | 21 | 81% |
| gh.nano.Grofvuil 0.2 | 6 | 83% |
| timmit.nano.TimDog 0.33 | 5 | 100% |
| fm.mammillarias 1.3 | 1 | 100% |

Hadur died in 245 of 420 rounds, at a mean tick of 826. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 110 | 45% | 194 |
| gh.mini.Griezel 0.2 | 59 | 24% | 107 |
| d414.nano.Quantum 1.0.0 | 28 | 11% | 43 |
| spinnercat.micro.Tyger 0.1 | 24 | 10% | 38 |
| gh.nano.Grofvuil 0.2 | 11 | 4% | 15 |
| timmit.nano.TimDog 0.33 | 7 | 3% | 13 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 5 |
| fm.mammillarias 1.3 | 1 | 0% | 3 |
| tlp.ThreeLeggedPig 1 | 1 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 398 rounds): 298640 melee ticks, 77911 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (398 rounds): longest scan gap while four or more were alive 40 ticks (398 rounds over 8); rounds whose longest gap at any count was over 8: 398; robots dropped as dead without a death event: 0.

Targeting waves (398 rounds): 94016 sent, 83942 reached their opponent, 13100 virtual hits (15.6% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 343 over 12 battles (28.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 84.3 | 134 / 420 | 2.42 | 16.9% | 49482 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 19.1% | 241 |
| hadur117.Hadur 3.26bb | 2.0 | 16.9% | 134 |
| gh.mini.Gruwel 0.9 | 3.4 | 12.7% | 24 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 11.9% | 16 |
| rz.HawkOnFire 0.1 | 4.5 | 11.4% | 4 |
| wit.Chuliath 1.0 | 6.6 | 6.6% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.5 | 6.0% | 2 |
| myl.nano.KomoriNinja 1.1 | 7.6 | 5.6% | 2 |
| dans.Cinnamon 1.2 | 8.9 | 5.1% | 0 |
| stelo.MyAgileRobot 0.2 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.1 | 83.2 | 10 / 35 | 4027 |
| 2 | 2 | 67.8 | 86.0 | 12 / 35 | 4603 |
| 3 | 2 | 66.3 | 83.8 | 11 / 35 | 4146 |
| 4 | 2 | 67.2 | 87.0 | 16 / 35 | 3792 |
| 5 | 2 | 68.6 | 88.6 | 15 / 35 | 4393 |
| 6 | 2 | 66.8 | 84.1 | 11 / 35 | 4350 |
| 7 | 2 | 65.5 | 81.9 | 10 / 35 | 4092 |
| 8 | 2 | 66.2 | 83.5 | 12 / 35 | 3787 |
| 9 | 2 | 64.6 | 79.7 | 6 / 35 | 3971 |
| 10 | 2 | 66.9 | 86.3 | 11 / 35 | 3987 |
| 11 | 2 | 66.6 | 84.4 | 10 / 35 | 4399 |
| 12 | 2 | 65.6 | 82.5 | 10 / 35 | 3935 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 203 | 43% |
| gh.mini.Gruwel 0.9 | 27 | 74% |
| dmh.robocode.robot.BlackDeath 9.2 | 17 | 71% |
| rz.HawkOnFire 0.1 | 15 | 80% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 67% |
| wit.Chuliath 1.0 | 1 | 0% |

Hadur died in 289 of 420 rounds, at a mean tick of 1085. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 165 | 57% | 248 |
| gh.mini.Gruwel 0.9 | 38 | 13% | 60 |
| dmh.robocode.robot.BlackDeath 9.2 | 35 | 12% | 48 |
| rz.HawkOnFire 0.1 | 29 | 10% | 42 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 10 | 3% | 11 |
| myl.nano.KomoriNinja 1.1 | 4 | 1% | 4 |
| wit.Chuliath 1.0 | 3 | 1% | 3 |
| dans.Cinnamon 1.2 | 2 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 0 | 0% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 398 rounds): 282340 melee ticks, 211385 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (398 rounds): longest scan gap while four or more were alive 27 ticks (398 rounds over 8); rounds whose longest gap at any count was over 8: 398; robots dropped as dead without a death event: 0.

Targeting waves (398 rounds): 86287 sent, 76291 reached their opponent, 11363 virtual hits (14.9% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26bb against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 326 over 12 battles (27.2 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 81.7 | 124 / 420 | 2.64 | 16.9% | 53319 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 20.1% | 251 |
| hadur117.Hadur 3.26bb | 1.9 | 16.9% | 124 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.7% | 32 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.7% | 8 |
| wcsv.melee.EngineerMelee 0.1 | 5.1 | 10.7% | 4 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.5% | 1 |
| jab.DiamondStealer 5 | 7.4 | 7.2% | 0 |
| mz.NanoGod 2.02 | 7.6 | 7.0% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.7% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.9 | 79.7 | 9 / 35 | 4387 |
| 2 | 2 | 65.4 | 77.8 | 6 / 35 | 3924 |
| 3 | 1 | 69.8 | 86.7 | 17 / 35 | 4884 |
| 4 | 2 | 68.2 | 84.8 | 11 / 35 | 4460 |
| 5 | 2 | 67.4 | 81.0 | 13 / 35 | 4368 |
| 6 | 2 | 66.5 | 79.4 | 8 / 35 | 4333 |
| 7 | 2 | 68.9 | 84.4 | 12 / 35 | 4768 |
| 8 | 2 | 67.1 | 81.9 | 7 / 35 | 4560 |
| 9 | 2 | 68.6 | 86.0 | 13 / 35 | 4458 |
| 10 | 2 | 67.5 | 81.3 | 11 / 35 | 4538 |
| 11 | 2 | 64.7 | 74.6 | 5 / 35 | 4143 |
| 12 | 2 | 68.1 | 83.5 | 12 / 35 | 4496 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 174 | 34% |
| brainfade.melee.Dusk 0.44 | 47 | 81% |
| dummy.micro.Sparrow 2.5 | 14 | 100% |
| wcsv.melee.EngineerMelee 0.1 | 7 | 86% |
| Krabb.akim2.Akim2 1.1b | 4 | 100% |
| jab.DiamondStealer 5 | 1 | 100% |
| mz.NanoGod 2.02 | 1 | 100% |

Hadur died in 296 of 420 rounds, at a mean tick of 1506. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 182 | 61% | 247 |
| brainfade.melee.Dusk 0.44 | 40 | 14% | 79 |
| dummy.micro.Sparrow 2.5 | 32 | 11% | 43 |
| wcsv.melee.EngineerMelee 0.1 | 19 | 6% | 24 |
| mz.NanoGod 2.02 | 12 | 4% | 13 |
| Krabb.akim2.Akim2 1.1b | 5 | 2% | 8 |
| jab.DiamondStealer 5 | 5 | 2% | 5 |
| cvt.Firsty 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 402 rounds): 302070 melee ticks, 337796 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 95 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (402 rounds): longest scan gap while four or more were alive 95 ticks (402 rounds over 8); rounds whose longest gap at any count was over 8: 402; robots dropped as dead without a death event: 0.

Targeting waves (402 rounds): 94672 sent, 84590 reached their opponent, 13741 virtual hits (16.2% of those reached).

