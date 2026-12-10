# Bench suite: melee-silence-8.txt

## Melee bench: F01

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 508 over 12 battles (42.3 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.2 | 225 / 420 | 1.97 | 19.0% | 66692 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.2 | 19.0% | 225 |
| voidious.Diamond 1.8.28 | 1.8 | 18.2% | 145 |
| sgp.JollyNinja 3.53 | 3.7 | 11.6% | 30 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 10.9% | 8 |
| lorneswork.Predator 1.0 | 4.8 | 10.4% | 3 |
| mz.MicroGodMelee 1 | 5.7 | 9.6% | 10 |
| adt.Ar2 1.0 | 7.0 | 7.7% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.5% | 1 |
| skm.butterfly 1.0 | 8.9 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 89.5 | 19 / 35 | 5556 |
| 2 | 1 | 68.8 | 88.3 | 17 / 35 | 5123 |
| 3 | 1 | 72.0 | 95.2 | 27 / 35 | 5809 |
| 4 | 1 | 69.9 | 90.5 | 17 / 35 | 5888 |
| 5 | 1 | 70.0 | 89.8 | 20 / 35 | 5830 |
| 6 | 1 | 69.6 | 88.9 | 18 / 35 | 5706 |
| 7 | 2 | 68.5 | 85.1 | 17 / 35 | 5477 |
| 8 | 1 | 70.9 | 92.7 | 22 / 35 | 5763 |
| 9 | 1 | 69.1 | 88.9 | 18 / 35 | 5316 |
| 10 | 1 | 69.2 | 90.2 | 16 / 35 | 5369 |
| 11 | 1 | 69.2 | 88.6 | 20 / 35 | 5539 |
| 12 | 2 | 67.3 | 82.9 | 14 / 35 | 5316 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 254 | 64% |
| sgp.JollyNinja 3.53 | 34 | 65% |
| mz.MicroGodMelee 1 | 18 | 83% |
| simonton.nano.WeekendObsession_Melee 1.0 | 16 | 81% |
| lorneswork.Predator 1.0 | 9 | 89% |
| adt.Ar2 1.0 | 4 | 75% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 0% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 201 of 420 rounds, at a mean tick of 1360. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 103 | 51% | 268 |
| sgp.JollyNinja 3.53 | 26 | 13% | 48 |
| lorneswork.Predator 1.0 | 26 | 13% | 31 |
| simonton.nano.WeekendObsession_Melee 1.0 | 18 | 9% | 27 |
| mz.MicroGodMelee 1 | 16 | 8% | 30 |
| adt.Ar2 1.0 | 6 | 3% | 10 |
| kawigi.sbf.FloodSonnet 0.9 | 3 | 1% | 4 |
| mym.EdgeStalker 1.0 | 0 | 0% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 397 rounds): 271443 melee ticks, 515936 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (397 rounds): longest scan gap while four or more were alive 80 ticks (397 rounds over 8); rounds whose longest gap at any count was over 8: 397; robots dropped as dead without a death event: 0.

Targeting waves (397 rounds): 85085 sent, 75272 reached their opponent, 14425 virtual hits (19.2% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 260 over 12 battles (21.7 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 87.8 | 125 / 420 | 2.10 | 18.8% | 72854 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.0% | 274 |
| hadur117.Hadur 3.26aa | 2.0 | 18.8% | 125 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 14 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 8 |
| josago.Jorgito 0.16 | 5.0 | 8.9% | 1 |
| css.Delitioner 0.11 | 6.2 | 7.1% | 1 |
| tj.zombie1n 1.0.1 | 7.0 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 7.8 | 5.5% | 0 |
| spin.Bugstard 0.012b | 9.1 | 3.8% | 0 |
| sp.Nanos.Ember 1.1 | 9.9 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.9 | 88.9 | 13 / 35 | 6426 |
| 2 | 2 | 69.5 | 87.3 | 7 / 35 | 6049 |
| 3 | 2 | 70.4 | 89.8 | 12 / 35 | 6166 |
| 4 | 2 | 70.0 | 88.6 | 12 / 35 | 6188 |
| 5 | 2 | 71.0 | 89.8 | 14 / 35 | 6522 |
| 6 | 2 | 70.2 | 89.2 | 12 / 35 | 6124 |
| 7 | 2 | 69.9 | 85.7 | 11 / 35 | 6151 |
| 8 | 2 | 69.8 | 88.6 | 10 / 35 | 5757 |
| 9 | 2 | 70.2 | 89.5 | 11 / 35 | 6032 |
| 10 | 2 | 70.8 | 89.5 | 12 / 35 | 6394 |
| 11 | 2 | 67.1 | 80.3 | 5 / 35 | 5435 |
| 12 | 2 | 68.3 | 86.0 | 6 / 35 | 5610 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 258 | 31% |
| apc.LeeroyJenkins2 1.0 | 29 | 86% |
| TNT.TNT 0.99.1 | 18 | 78% |
| josago.Jorgito 0.16 | 4 | 100% |
| css.Delitioner 0.11 | 3 | 67% |

Hadur died in 298 of 420 rounds, at a mean tick of 2073. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 216 | 72% | 299 |
| apc.LeeroyJenkins2 1.0 | 37 | 12% | 61 |
| TNT.TNT 0.99.1 | 22 | 7% | 36 |
| josago.Jorgito 0.16 | 12 | 4% | 14 |
| css.Delitioner 0.11 | 5 | 2% | 7 |
| rampancy.Durandal 2.1d | 3 | 1% | 3 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 398 rounds): 380388 melee ticks, 511499 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 76 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (398 rounds): longest scan gap while four or more were alive 76 ticks (398 rounds over 8); rounds whose longest gap at any count was over 8: 398; robots dropped as dead without a death event: 0.

Targeting waves (398 rounds): 113367 sent, 103529 reached their opponent, 14640 virtual hits (14.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 376 over 12 battles (31.3 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.5 | 77.6 | 69 / 420 | 3.02 | 15.4% | 50469 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.3 | 17.8% | 198 |
| justin.DemonicRage 3.4 | 1.9 | 16.9% | 109 |
| hadur117.Hadur 3.26aa | 2.8 | 15.4% | 69 |
| wompi.Numbat 2.1 | 4.0 | 12.6% | 25 |
| ms.Ares 0.19 | 5.4 | 9.5% | 5 |
| axeBots.HataMoto 3.09 | 5.6 | 9.1% | 14 |
| supersample.SuperBoxBot 1.0 | 7.6 | 5.5% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.6 | 5.5% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.3 | 3.9% | 0 |
| GarmBox.Oranges 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.0 | 82.2 | 9 / 35 | 4225 |
| 2 | 3 | 63.4 | 73.3 | 5 / 35 | 4124 |
| 3 | 3 | 64.8 | 79.7 | 9 / 35 | 3796 |
| 4 | 3 | 62.7 | 73.3 | 2 / 35 | 4066 |
| 5 | 3 | 63.9 | 76.5 | 6 / 35 | 3944 |
| 6 | 3 | 65.4 | 80.0 | 9 / 35 | 4287 |
| 7 | 3 | 64.3 | 75.6 | 5 / 35 | 4212 |
| 8 | 3 | 63.0 | 72.7 | 4 / 35 | 4101 |
| 9 | 2 | 66.1 | 82.5 | 6 / 35 | 4475 |
| 10 | 2 | 65.5 | 79.7 | 5 / 35 | 4686 |
| 11 | 3 | 64.9 | 78.1 | 4 / 35 | 4400 |
| 12 | 3 | 64.1 | 77.5 | 5 / 35 | 4153 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 74 | 22% |
| justin.DemonicRage 3.4 | 74 | 49% |
| wompi.Numbat 2.1 | 25 | 52% |
| axeBots.HataMoto 3.09 | 9 | 44% |

Hadur died in 351 of 420 rounds, at a mean tick of 1006. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 123 | 35% | 142 |
| justin.DemonicRage 3.4 | 110 | 31% | 142 |
| wompi.Numbat 2.1 | 63 | 18% | 74 |
| axeBots.HataMoto 3.09 | 25 | 7% | 30 |
| ms.Ares 0.19 | 17 | 5% | 18 |
| supersample.SuperBoxBot 1.0 | 7 | 2% | 7 |
| davidalves.net.DuelistMicroMelee 1.4 | 4 | 1% | 4 |
| GarmBox.Oranges 1.0 | 1 | 0% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 401 rounds): 305672 melee ticks, 131498 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (401 rounds): longest scan gap while four or more were alive 80 ticks (401 rounds over 8); rounds whose longest gap at any count was over 8: 401; robots dropped as dead without a death event: 0.

Targeting waves (401 rounds): 91006 sent, 81096 reached their opponent, 12655 virtual hits (15.6% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 391 over 12 battles (32.6 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 81.4 | 174 / 420 | 2.68 | 17.0% | 49648 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.4 | 16.9% | 155 |
| hadur117.Hadur 3.26aa | 1.6 | 17.0% | 174 |
| kc.micro.Figment 1.0 | 3.0 | 13.7% | 46 |
| pedersen.Grishnakh 1.0 | 4.4 | 10.8% | 28 |
| yagami.Tidus 0.11 | 4.6 | 10.5% | 3 |
| mc2.enemy.Original 0.9 | 6.2 | 8.6% | 12 |
| dft.Calliope 5.6 | 6.8 | 7.7% | 2 |
| step.nanoPri 1.0 | 8.5 | 5.5% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.7% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.1 | 84.4 | 19 / 35 | 4535 |
| 2 | 2 | 67.0 | 82.2 | 13 / 35 | 4486 |
| 3 | 1 | 66.5 | 82.5 | 18 / 35 | 3838 |
| 4 | 2 | 64.9 | 79.4 | 11 / 35 | 3823 |
| 5 | 2 | 63.3 | 73.7 | 9 / 35 | 3702 |
| 6 | 2 | 64.8 | 75.2 | 12 / 35 | 4070 |
| 7 | 1 | 69.1 | 90.8 | 17 / 35 | 4519 |
| 8 | 2 | 64.5 | 76.8 | 17 / 35 | 3599 |
| 9 | 1 | 66.4 | 81.9 | 16 / 35 | 4247 |
| 10 | 2 | 66.2 | 81.3 | 14 / 35 | 4220 |
| 11 | 1 | 67.5 | 83.8 | 15 / 35 | 4419 |
| 12 | 2 | 67.0 | 84.4 | 13 / 35 | 4190 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 116 | 52% |
| kc.micro.Figment 1.0 | 85 | 84% |
| pedersen.Grishnakh 1.0 | 22 | 68% |
| yagami.Tidus 0.11 | 15 | 87% |
| mc2.enemy.Original 0.9 | 11 | 91% |
| dft.Calliope 5.6 | 4 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 246 of 420 rounds, at a mean tick of 806. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 101 | 41% | 167 |
| kc.micro.Figment 1.0 | 43 | 17% | 103 |
| yagami.Tidus 0.11 | 27 | 11% | 42 |
| pedersen.Grishnakh 1.0 | 24 | 10% | 33 |
| mc2.enemy.Original 0.9 | 23 | 9% | 37 |
| robar.nano.Assertive_Melee 0.2 | 11 | 4% | 12 |
| dft.Calliope 5.6 | 9 | 4% | 16 |
| step.nanoPri 1.0 | 5 | 2% | 6 |
| rdm.Dueler 0.4x | 3 | 1% | 3 |

Posture (Hadur's M records, 402 rounds): 296492 melee ticks, 102699 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (402 rounds): longest scan gap while four or more were alive 45 ticks (402 rounds over 8); rounds whose longest gap at any count was over 8: 402; robots dropped as dead without a death event: 0.

Targeting waves (402 rounds): 94212 sent, 84683 reached their opponent, 11719 virtual hits (13.8% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 433 over 12 battles (36.1 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 83.4 | 174 / 420 | 2.49 | 16.9% | 54391 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26aa | 1.5 | 16.9% | 174 |
| mn.Combat 3.25.0 | 2.2 | 16.3% | 135 |
| ags.Glacier 0.2.11 | 2.3 | 16.2% | 68 |
| shinh.Entangled 0.3 | 4.4 | 12.1% | 30 |
| gh.micro.Gruweltje 0.7 | 4.6 | 11.4% | 11 |
| apc.Colossus2 0.17 | 6.0 | 8.0% | 0 |
| stelo.Wang 1.0 | 7.0 | 6.7% | 3 |
| ayk.WallHugger 1.0 | 8.6 | 4.7% | 0 |
| maribo.FollowFire 1 | 8.6 | 4.7% | 0 |
| sample.Tracker 1.0 | 9.8 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.9 | 80.0 | 13 / 35 | 4594 |
| 2 | 1 | 67.6 | 87.6 | 16 / 35 | 4267 |
| 3 | 2 | 66.5 | 83.2 | 13 / 35 | 4620 |
| 4 | 1 | 66.6 | 81.6 | 16 / 35 | 4537 |
| 5 | 2 | 66.5 | 82.9 | 11 / 35 | 4720 |
| 6 | 1 | 65.7 | 79.0 | 13 / 35 | 4630 |
| 7 | 1 | 67.8 | 86.3 | 19 / 35 | 4485 |
| 8 | 1 | 67.5 | 87.6 | 14 / 35 | 4311 |
| 9 | 3 | 64.9 | 77.1 | 11 / 35 | 4350 |
| 10 | 2 | 67.4 | 83.5 | 15 / 35 | 4684 |
| 11 | 1 | 68.2 | 87.9 | 17 / 35 | 4663 |
| 12 | 1 | 67.1 | 84.1 | 16 / 35 | 4530 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 111 | 67% |
| ags.Glacier 0.2.11 | 88 | 72% |
| shinh.Entangled 0.3 | 30 | 77% |
| gh.micro.Gruweltje 0.7 | 10 | 80% |
| stelo.Wang 1.0 | 7 | 86% |

Hadur died in 247 of 420 rounds, at a mean tick of 809. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 89 | 36% | 169 |
| ags.Glacier 0.2.11 | 74 | 30% | 127 |
| shinh.Entangled 0.3 | 36 | 15% | 61 |
| gh.micro.Gruweltje 0.7 | 24 | 10% | 34 |
| apc.Colossus2 0.17 | 11 | 4% | 12 |
| maribo.FollowFire 1 | 7 | 3% | 7 |
| stelo.Wang 1.0 | 4 | 2% | 7 |
| ayk.WallHugger 1.0 | 1 | 0% | 1 |
| sample.Tracker 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 401 rounds): 290121 melee ticks, 123896 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 104 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (401 rounds): longest scan gap while four or more were alive 104 ticks (401 rounds over 8); rounds whose longest gap at any count was over 8: 401; robots dropped as dead without a death event: 0.

Targeting waves (401 rounds): 83188 sent, 72827 reached their opponent, 11229 virtual hits (15.4% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 429 over 12 battles (35.8 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 84.3 | 171 / 420 | 2.42 | 17.3% | 48954 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.4 | 17.8% | 165 |
| hadur117.Hadur 3.26aa | 1.6 | 17.3% | 171 |
| gh.mini.Griezel 0.2 | 3.2 | 13.0% | 63 |
| spinnercat.micro.Tyger 0.1 | 4.3 | 10.7% | 9 |
| d414.nano.Quantum 1.0.0 | 4.5 | 11.1% | 7 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.2% | 1 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.7% | 2 |
| fm.mammillarias 1.3 | 8.8 | 5.2% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 5.0% | 0 |
| tlp.ThreeLeggedPig 1 | 9.2 | 4.8% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 87.6 | 20 / 35 | 4191 |
| 2 | 1 | 67.9 | 88.3 | 16 / 35 | 4129 |
| 3 | 2 | 66.6 | 83.5 | 13 / 35 | 3949 |
| 4 | 2 | 66.1 | 81.3 | 11 / 35 | 4218 |
| 5 | 2 | 65.0 | 79.0 | 10 / 35 | 3854 |
| 6 | 1 | 67.9 | 86.3 | 19 / 35 | 4184 |
| 7 | 1 | 68.5 | 87.3 | 16 / 35 | 4406 |
| 8 | 2 | 66.9 | 83.8 | 15 / 35 | 4020 |
| 9 | 2 | 66.1 | 84.4 | 14 / 35 | 3863 |
| 10 | 2 | 65.0 | 80.6 | 10 / 35 | 3802 |
| 11 | 2 | 65.8 | 81.9 | 12 / 35 | 3967 |
| 12 | 1 | 67.9 | 87.0 | 15 / 35 | 4371 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 138 | 57% |
| gh.mini.Griezel 0.2 | 81 | 69% |
| d414.nano.Quantum 1.0.0 | 16 | 94% |
| spinnercat.micro.Tyger 0.1 | 11 | 91% |
| gh.nano.Grofvuil 0.2 | 5 | 100% |
| timmit.nano.TimDog 0.33 | 4 | 100% |
| tlp.ThreeLeggedPig 1 | 3 | 67% |
| Gecko.ultimateGeckoBot 1.0 | 1 | 100% |

Hadur died in 250 of 420 rounds, at a mean tick of 868. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 114 | 46% | 190 |
| gh.mini.Griezel 0.2 | 71 | 28% | 129 |
| spinnercat.micro.Tyger 0.1 | 20 | 8% | 24 |
| d414.nano.Quantum 1.0.0 | 11 | 4% | 27 |
| gh.nano.Grofvuil 0.2 | 10 | 4% | 16 |
| timmit.nano.TimDog 0.33 | 9 | 4% | 15 |
| Gecko.ultimateGeckoBot 1.0 | 7 | 3% | 10 |
| fm.mammillarias 1.3 | 7 | 3% | 7 |
| tlp.ThreeLeggedPig 1 | 1 | 0% | 2 |

Posture (Hadur's M records, 402 rounds): 313161 melee ticks, 93795 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (402 rounds): longest scan gap while four or more were alive 42 ticks (402 rounds over 8); rounds whose longest gap at any count was over 8: 402; robots dropped as dead without a death event: 1.

Targeting waves (402 rounds): 97542 sent, 87746 reached their opponent, 13304 virtual hits (15.2% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 360 over 12 battles (30.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 84.6 | 142 / 420 | 2.39 | 17.0% | 48946 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 19.1% | 241 |
| hadur117.Hadur 3.26aa | 2.0 | 17.0% | 142 |
| gh.mini.Gruwel 0.9 | 3.5 | 12.2% | 20 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 11.6% | 14 |
| rz.HawkOnFire 0.1 | 4.4 | 11.4% | 4 |
| wit.Chuliath 1.0 | 6.5 | 7.0% | 1 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.6 | 6.1% | 1 |
| myl.nano.KomoriNinja 1.1 | 7.8 | 5.6% | 0 |
| dans.Cinnamon 1.2 | 8.9 | 5.1% | 0 |
| stelo.MyAgileRobot 0.2 | 9.3 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 85.1 | 16 / 35 | 4379 |
| 2 | 2 | 67.1 | 86.0 | 16 / 35 | 3943 |
| 3 | 2 | 66.9 | 86.0 | 14 / 35 | 4205 |
| 4 | 2 | 66.5 | 86.0 | 11 / 35 | 3831 |
| 5 | 2 | 65.2 | 81.0 | 8 / 35 | 4083 |
| 6 | 2 | 67.2 | 87.3 | 12 / 35 | 4212 |
| 7 | 2 | 65.8 | 82.2 | 11 / 35 | 3821 |
| 8 | 2 | 66.6 | 85.4 | 10 / 35 | 4172 |
| 9 | 2 | 65.5 | 81.9 | 9 / 35 | 3922 |
| 10 | 2 | 66.3 | 81.9 | 13 / 35 | 4067 |
| 11 | 2 | 67.0 | 86.3 | 10 / 35 | 4253 |
| 12 | 2 | 66.7 | 85.4 | 12 / 35 | 4058 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 192 | 38% |
| gh.mini.Gruwel 0.9 | 34 | 74% |
| rz.HawkOnFire 0.1 | 29 | 100% |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 72% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 3 | 67% |
| stelo.MyAgileRobot 0.2 | 1 | 100% |

Hadur died in 280 of 420 rounds, at a mean tick of 1096. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 166 | 59% | 241 |
| dmh.robocode.robot.BlackDeath 9.2 | 40 | 14% | 51 |
| gh.mini.Gruwel 0.9 | 38 | 14% | 68 |
| rz.HawkOnFire 0.1 | 20 | 7% | 36 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7 | 3% | 9 |
| wit.Chuliath 1.0 | 2 | 1% | 6 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 3 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 0% | 4 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 401 rounds): 289330 melee ticks, 201666 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (401 rounds): longest scan gap while four or more were alive 33 ticks (401 rounds over 8); rounds whose longest gap at any count was over 8: 401; robots dropped as dead without a death event: 0.

Targeting waves (401 rounds): 87212 sent, 77280 reached their opponent, 11226 virtual hits (14.5% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26aa against 9 opponents at once, 35 rounds per battle, 12 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 12. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 358 over 12 battles (29.8 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 12 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 81.4 | 114 / 420 | 2.68 | 16.7% | 53511 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.2% | 255 |
| hadur117.Hadur 3.26aa | 2.0 | 16.7% | 114 |
| brainfade.melee.Dusk 0.44 | 3.2 | 12.7% | 45 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.5% | 4 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.4% | 3 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.8% | 3 |
| mz.NanoGod 2.02 | 7.3 | 7.4% | 0 |
| jab.DiamondStealer 5 | 7.6 | 7.4% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 1 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.3 | 80.0 | 9 / 35 | 4115 |
| 2 | 2 | 67.8 | 83.2 | 12 / 35 | 4535 |
| 3 | 2 | 68.3 | 83.2 | 11 / 35 | 4775 |
| 4 | 2 | 67.4 | 81.9 | 9 / 35 | 4521 |
| 5 | 2 | 67.6 | 82.5 | 10 / 35 | 4471 |
| 6 | 2 | 67.9 | 84.4 | 12 / 35 | 4484 |
| 7 | 2 | 66.4 | 78.4 | 6 / 35 | 4508 |
| 8 | 2 | 66.3 | 80.3 | 6 / 35 | 4251 |
| 9 | 2 | 67.2 | 82.9 | 9 / 35 | 4422 |
| 10 | 2 | 67.8 | 81.6 | 11 / 35 | 4623 |
| 11 | 2 | 66.9 | 79.7 | 10 / 35 | 4506 |
| 12 | 2 | 66.4 | 78.4 | 9 / 35 | 4300 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 168 | 33% |
| brainfade.melee.Dusk 0.44 | 40 | 75% |
| dummy.micro.Sparrow 2.5 | 13 | 92% |
| Krabb.akim2.Akim2 1.1b | 11 | 82% |
| wcsv.melee.EngineerMelee 0.1 | 8 | 100% |

Hadur died in 310 of 420 rounds, at a mean tick of 1329. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 182 | 59% | 242 |
| brainfade.melee.Dusk 0.44 | 48 | 15% | 78 |
| dummy.micro.Sparrow 2.5 | 25 | 8% | 37 |
| wcsv.melee.EngineerMelee 0.1 | 19 | 6% | 24 |
| Krabb.akim2.Akim2 1.1b | 12 | 4% | 17 |
| mz.NanoGod 2.02 | 11 | 4% | 13 |
| jab.DiamondStealer 5 | 9 | 3% | 9 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 398 rounds): 299300 melee ticks, 282189 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (398 rounds): longest scan gap while four or more were alive 33 ticks (398 rounds over 8); rounds whose longest gap at any count was over 8: 398; robots dropped as dead without a death event: 0.

Targeting waves (398 rounds): 93137 sent, 82979 reached their opponent, 13033 virtual hits (15.7% of those reached).

