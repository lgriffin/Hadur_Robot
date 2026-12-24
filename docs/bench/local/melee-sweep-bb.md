# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 369 over 8 battles (46.1 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.7 | 165 / 280 | 1.84 | 20.0% | 50357 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.0% | 165 |
| voidious.Diamond 1.8.28 | 2.0 | 17.9% | 85 |
| sgp.JollyNinja 3.53 | 3.8 | 11.4% | 21 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 11.2% | 3 |
| lorneswork.Predator 1.0 | 5.1 | 9.6% | 2 |
| mz.MicroGodMelee 1 | 5.3 | 9.9% | 5 |
| adt.Ar2 1.0 | 7.0 | 7.5% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.4 | 5.1% | 0 |
| skm.butterfly 1.0 | 8.6 | 4.7% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.2 | 18 / 35 | 6366 |
| 2 | 1 | 71.7 | 92.1 | 22 / 35 | 6543 |
| 3 | 1 | 70.3 | 89.5 | 19 / 35 | 6244 |
| 4 | 1 | 72.1 | 94.3 | 24 / 35 | 6675 |
| 5 | 1 | 69.3 | 88.3 | 20 / 35 | 5663 |
| 6 | 1 | 71.5 | 94.3 | 22 / 35 | 6420 |
| 7 | 1 | 71.5 | 93.0 | 24 / 35 | 6377 |
| 8 | 1 | 68.8 | 83.8 | 16 / 35 | 6069 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 175 | 67% |
| sgp.JollyNinja 3.53 | 29 | 69% |
| simonton.nano.WeekendObsession_Melee 1.0 | 15 | 100% |
| mz.MicroGodMelee 1 | 7 | 86% |
| lorneswork.Predator 1.0 | 5 | 100% |
| adt.Ar2 1.0 | 2 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 1168. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 68 | 59% | 191 |
| sgp.JollyNinja 3.53 | 22 | 19% | 32 |
| lorneswork.Predator 1.0 | 9 | 8% | 15 |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 5% | 14 |
| mz.MicroGodMelee 1 | 5 | 4% | 18 |
| skm.butterfly 1.0 | 2 | 2% | 3 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 4 |
| adt.Ar2 1.0 | 1 | 1% | 2 |
| mym.EdgeStalker 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 176340 melee ticks, 316560 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54907 sent, 48553 reached their opponent, 9371 virtual hits (19.3% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 477 over 8 battles (59.6 per battle, most in one battle 123). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 90.5 | 186 / 280 | 1.85 | 20.8% | 50005 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.8% | 186 |
| pulsar.PulsarMax 0.8.9 | 2.4 | 13.9% | 42 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.9 | 13.0% | 21 |
| lrem.micro.SpikeSoldier 0.4 | 3.8 | 11.6% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.1 | 9.7% | 6 |
| Noran.BitchingElk 0.054 | 6.8 | 7.8% | 12 |
| fnc.bandit.Bandit 5.2.0 | 6.8 | 7.9% | 3 |
| sch.Simone 0.3d | 7.4 | 7.3% | 6 |
| stelo.PatternRobot 1.0 | 9.0 | 4.7% | 2 |
| fullsail.SweetTea 1.1 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 94.0 | 28 / 35 | 5808 |
| 2 | 1 | 72.6 | 92.7 | 24 / 35 | 6784 |
| 3 | 1 | 71.9 | 90.5 | 25 / 35 | 6379 |
| 4 | 1 | 70.4 | 87.3 | 20 / 35 | 6230 |
| 5 | 1 | 70.6 | 87.6 | 20 / 35 | 6326 |
| 6 | 1 | 71.6 | 92.4 | 24 / 35 | 6369 |
| 7 | 1 | 69.6 | 85.1 | 20 / 35 | 5930 |
| 8 | 1 | 71.9 | 94.6 | 25 / 35 | 6179 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 72 | 79% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 65 | 83% |
| com.cohesiva.robocode.ManOwaR 1.0 | 37 | 95% |
| Noran.BitchingElk 0.054 | 16 | 69% |
| lrem.micro.SpikeSoldier 0.4 | 13 | 92% |
| sch.Simone 0.3d | 12 | 100% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |
| fullsail.SweetTea 1.1 | 2 | 100% |
| stelo.PatternRobot 1.0 | 1 | 0% |

Hadur died in 94 of 280 rounds, at a mean tick of 934. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 36 | 38% | 87 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 18 | 19% | 71 |
| lrem.micro.SpikeSoldier 0.4 | 18 | 19% | 31 |
| Noran.BitchingElk 0.054 | 7 | 7% | 22 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5 | 5% | 36 |
| stelo.PatternRobot 1.0 | 5 | 5% | 5 |
| sch.Simone 0.3d | 3 | 3% | 19 |
| fnc.bandit.Bandit 5.2.0 | 2 | 2% | 7 |
| fullsail.SweetTea 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 217085 melee ticks, 65244 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 66 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 73085 sent, 67075 reached their opponent, 11410 virtual hits (17.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 309 over 8 battles (38.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 96.0 | 248 / 280 | 1.36 | 22.7% | 62089 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.7% | 248 |
| radnor.DoctorBob 1.42 | 2.4 | 13.9% | 10 |
| kawigi.nano.Lib 1.0 | 3.3 | 12.9% | 10 |
| vuen.Cake 2.51 | 3.4 | 12.5% | 11 |
| urdos.URDOS 1.3 | 5.1 | 8.1% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.5% | 0 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.7% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 5.9% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.1 | 5.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 91.1 | 29 / 35 | 7678 |
| 2 | 1 | 73.1 | 95.9 | 30 / 35 | 7519 |
| 3 | 1 | 74.0 | 98.4 | 32 / 35 | 8112 |
| 4 | 1 | 73.6 | 95.6 | 31 / 35 | 8041 |
| 5 | 1 | 73.6 | 97.5 | 31 / 35 | 7841 |
| 6 | 1 | 73.5 | 96.8 | 32 / 35 | 7613 |
| 7 | 1 | 73.6 | 98.4 | 33 / 35 | 7550 |
| 8 | 1 | 72.9 | 94.0 | 30 / 35 | 7735 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 117 | 96% |
| radnor.DoctorBob 1.42 | 91 | 98% |
| kawigi.nano.Lib 1.0 | 43 | 93% |
| oa.weak.FlyMk1 0.1 | 5 | 100% |
| adt.Ar1 2.1 | 1 | 100% |

Hadur died in 32 of 280 rounds, at a mean tick of 742. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.nano.Lib 1.0 | 10 | 31% | 52 |
| radnor.DoctorBob 1.42 | 9 | 28% | 87 |
| vuen.Cake 2.51 | 6 | 19% | 109 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 9% | 3 |
| oa.weak.FlyMk1 0.1 | 2 | 6% | 10 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 3% | 6 |
| urdos.URDOS 1.3 | 1 | 3% | 5 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 3 |
| adt.Ar1 2.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 163735 melee ticks, 53470 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47447 sent, 41244 reached their opponent, 11576 virtual hits (28.1% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 288 over 8 battles (36.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 90.7 | 112 / 280 | 1.84 | 20.2% | 56006 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.4 | 21.1% | 158 |
| hadur117.Hadur 3.27bb | 1.6 | 20.2% | 112 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.4% | 9 |
| TNT.TNT 0.99.1 | 4.0 | 10.6% | 3 |
| josago.Jorgito 0.16 | 5.1 | 8.7% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.3% | 0 |
| tj.zombie1n 1.0.1 | 7.3 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.7% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.4% | 0 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.5 | 87.9 | 13 / 35 | 6761 |
| 2 | 1 | 71.6 | 90.2 | 15 / 35 | 7232 |
| 3 | 1 | 72.7 | 93.7 | 17 / 35 | 7354 |
| 4 | 2 | 72.4 | 92.4 | 17 / 35 | 7136 |
| 5 | 1 | 71.5 | 90.5 | 15 / 35 | 7120 |
| 6 | 2 | 72.0 | 91.7 | 14 / 35 | 6901 |
| 7 | 2 | 71.1 | 88.9 | 13 / 35 | 6755 |
| 8 | 2 | 70.7 | 90.2 | 8 / 35 | 6747 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 200 | 41% |
| apc.LeeroyJenkins2 1.0 | 25 | 80% |
| TNT.TNT 0.99.1 | 12 | 75% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 170 of 280 rounds, at a mean tick of 2529. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 132 | 78% | 215 |
| apc.LeeroyJenkins2 1.0 | 22 | 13% | 40 |
| TNT.TNT 0.99.1 | 8 | 5% | 17 |
| josago.Jorgito 0.16 | 3 | 2% | 3 |
| css.Delitioner 0.11 | 2 | 1% | 3 |
| rampancy.Durandal 2.1d | 1 | 1% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 237564 melee ticks, 440370 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70129 sent, 63955 reached their opponent, 9744 virtual hits (15.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 277 over 8 battles (34.6 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 80.1 | 83 / 280 | 2.79 | 16.8% | 40307 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.6 | 17.5% | 120 |
| hadur117.Hadur 3.27bb | 2.0 | 16.8% | 83 |
| justin.DemonicRage 3.4 | 2.4 | 16.3% | 54 |
| wompi.Numbat 2.1 | 4.0 | 12.7% | 15 |
| ms.Ares 0.19 | 5.3 | 9.1% | 0 |
| axeBots.HataMoto 3.09 | 5.8 | 9.1% | 8 |
| supersample.SuperBoxBot 1.0 | 7.4 | 5.5% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.8 | 5.1% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.9 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.9 | 75.2 | 11 / 35 | 4549 |
| 2 | 1 | 68.2 | 84.1 | 13 / 35 | 5401 |
| 3 | 2 | 66.3 | 79.0 | 10 / 35 | 5057 |
| 4 | 3 | 64.9 | 74.9 | 9 / 35 | 4653 |
| 5 | 2 | 67.3 | 80.6 | 11 / 35 | 5183 |
| 6 | 1 | 68.0 | 84.4 | 10 / 35 | 5056 |
| 7 | 1 | 69.4 | 86.3 | 14 / 35 | 5904 |
| 8 | 3 | 64.5 | 76.2 | 5 / 35 | 4504 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 58 | 67% |
| cb.fire.Firestarter 2.0f | 57 | 35% |
| wompi.Numbat 2.1 | 24 | 75% |
| axeBots.HataMoto 3.09 | 5 | 80% |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 100% |
| ms.Ares 0.19 | 1 | 100% |

Hadur died in 197 of 280 rounds, at a mean tick of 932. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 70 | 36% | 95 |
| justin.DemonicRage 3.4 | 64 | 32% | 99 |
| wompi.Numbat 2.1 | 36 | 18% | 48 |
| axeBots.HataMoto 3.09 | 13 | 7% | 18 |
| ms.Ares 0.19 | 7 | 4% | 12 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 2 | 1% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 2 | 1% | 2 |
| supersample.SuperBoxBot 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 193160 melee ticks, 90863 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 78 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 78 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57641 sent, 51206 reached their opponent, 8571 virtual hits (16.7% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 362 over 8 battles (45.3 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 95.1 | 225 / 280 | 1.44 | 22.3% | 54285 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.3% | 225 |
| origin.SleepSiphon 1.7b | 2.5 | 13.6% | 28 |
| jekl.StoneGhost 0.7 | 2.5 | 13.9% | 19 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.4 | 11.2% | 3 |
| mld.Wisdom 1.0 | 4.6 | 10.9% | 2 |
| gg.Wolverine 2.0 | 6.0 | 8.4% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.7% | 2 |
| DBall.NUKE 0.1 | 8.4 | 5.4% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.1% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 93.7 | 25 / 35 | 6599 |
| 2 | 1 | 73.7 | 97.1 | 31 / 35 | 6764 |
| 3 | 1 | 73.0 | 94.3 | 25 / 35 | 6707 |
| 4 | 1 | 73.3 | 96.5 | 30 / 35 | 6682 |
| 5 | 1 | 73.1 | 94.9 | 27 / 35 | 6795 |
| 6 | 1 | 72.1 | 92.1 | 23 / 35 | 6651 |
| 7 | 1 | 74.1 | 98.4 | 33 / 35 | 6919 |
| 8 | 1 | 73.7 | 94.0 | 31 / 35 | 7168 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 103 | 91% |
| origin.SleepSiphon 1.7b | 92 | 92% |
| pe.minimelee.SandboxMiniMelee 1.1 | 13 | 100% |
| mld.Wisdom 1.0 | 12 | 100% |
| gg.Wolverine 2.0 | 12 | 92% |
| ers.nano.hawk.HawkLA 3.0m | 9 | 100% |

Hadur died in 55 of 280 rounds, at a mean tick of 856. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 22 | 40% | 105 |
| jekl.StoneGhost 0.7 | 18 | 33% | 92 |
| mld.Wisdom 1.0 | 6 | 11% | 27 |
| gg.Wolverine 2.0 | 5 | 9% | 9 |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 4% | 26 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 4% | 17 |
| sample.Fire 1.0 | 0 | 0% | 1 |
| DBall.NUKE 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 186962 melee ticks, 66424 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55872 sent, 49685 reached their opponent, 11091 virtual hits (22.3% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 278 over 8 battles (34.8 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 94.8 | 202 / 280 | 1.47 | 22.4% | 60204 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.4% | 202 |
| rtk.Tachikoma 1.0 | 2.4 | 16.5% | 37 |
| rsalesc.melee.Monk 0.3.6c | 2.6 | 16.2% | 28 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.4% | 5 |
| franzor.Lizt 1.3.1 | 5.0 | 10.1% | 9 |
| lrem.micro.MoggFanatic 0.2 | 6.1 | 7.9% | 0 |
| exauge.GateKeeper 1.1.121g | 6.9 | 7.3% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.1% | 0 |
| sample.Target 1.0 | 9.1 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.9 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 95.9 | 28 / 35 | 7740 |
| 2 | 1 | 74.0 | 93.3 | 24 / 35 | 7459 |
| 3 | 1 | 74.8 | 96.5 | 26 / 35 | 7922 |
| 4 | 1 | 73.5 | 94.0 | 23 / 35 | 7298 |
| 5 | 1 | 74.3 | 94.0 | 27 / 35 | 7505 |
| 6 | 1 | 74.0 | 94.3 | 24 / 35 | 7491 |
| 7 | 1 | 74.3 | 96.2 | 25 / 35 | 7329 |
| 8 | 1 | 74.1 | 94.0 | 25 / 35 | 7460 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 140 | 83% |
| rsalesc.melee.Monk 0.3.6c | 69 | 71% |
| oog.melee.CapuletDroid 1.1 | 23 | 87% |
| franzor.Lizt 1.3.1 | 18 | 78% |
| exauge.GateKeeper 1.1.121g | 3 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 1382. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 35 | 45% | 136 |
| rsalesc.melee.Monk 0.3.6c | 26 | 33% | 95 |
| oog.melee.CapuletDroid 1.1 | 10 | 13% | 37 |
| franzor.Lizt 1.3.1 | 5 | 6% | 5 |
| exauge.GateKeeper 1.1.121g | 1 | 1% | 4 |
| lrem.micro.MoggFanatic 0.2 | 1 | 1% | 1 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 230813 melee ticks, 139803 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66833 sent, 60712 reached their opponent, 11932 virtual hits (19.7% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 518 over 8 battles (64.8 per battle, most in one battle 73). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 96.0 | 232 / 280 | 1.36 | 22.5% | 53703 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.5% | 232 |
| shrub.Vapour v159 | 2.6 | 12.6% | 13 |
| tm.Yuugao 1.0 | 2.8 | 12.2% | 21 |
| Krabb.sliNk.Garm 0.9u | 4.1 | 10.7% | 4 |
| com.spp.robocode.MostlyHarmless 010 | 4.9 | 9.6% | 8 |
| jwst.DAD.DarkAndDarker 1.1 | 6.0 | 8.2% | 2 |
| m3thos.Eva00 1.1 | 6.6 | 8.0% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.7% | 0 |
| SHAM.WOW 1.4 | 9.4 | 4.9% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 99.0 | 32 / 35 | 6806 |
| 2 | 1 | 73.0 | 95.9 | 29 / 35 | 6909 |
| 3 | 1 | 74.2 | 98.1 | 32 / 35 | 7126 |
| 4 | 1 | 72.0 | 94.6 | 27 / 35 | 6485 |
| 5 | 1 | 72.1 | 95.6 | 26 / 35 | 6465 |
| 6 | 1 | 72.4 | 94.0 | 28 / 35 | 6674 |
| 7 | 1 | 73.9 | 99.0 | 33 / 35 | 6747 |
| 8 | 1 | 71.7 | 91.4 | 25 / 35 | 6491 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| shrub.Vapour v159 | 75 | 87% |
| tm.Yuugao 1.0 | 59 | 90% |
| Krabb.sliNk.Garm 0.9u | 57 | 93% |
| com.spp.robocode.MostlyHarmless 010 | 32 | 91% |
| m3thos.Eva00 1.1 | 12 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 11 | 82% |
| qualidafial.MajorDick 1.0.1 | 9 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 936. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 14 | 28% | 69 |
| tm.Yuugao 1.0 | 13 | 26% | 85 |
| Krabb.sliNk.Garm 0.9u | 10 | 20% | 48 |
| com.spp.robocode.MostlyHarmless 010 | 5 | 10% | 31 |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 10% | 22 |
| m3thos.Eva00 1.1 | 1 | 2% | 12 |
| qualidafial.MajorDick 1.0.1 | 1 | 2% | 6 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 3 |
| SHAM.WOW 1.4 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 189925 melee ticks, 66127 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58897 sent, 52730 reached their opponent, 10482 virtual hits (19.9% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 348 over 8 battles (43.5 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 83.0 | 129 / 280 | 2.53 | 17.9% | 37923 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.3 | 17.9% | 129 |
| positive.Portia 1.26e | 1.9 | 17.1% | 102 |
| kc.micro.Figment 1.0 | 3.0 | 14.1% | 25 |
| pedersen.Grishnakh 1.0 | 4.6 | 10.1% | 13 |
| yagami.Tidus 0.11 | 5.0 | 10.3% | 3 |
| mc2.enemy.Original 0.9 | 5.4 | 9.2% | 6 |
| dft.Calliope 5.6 | 7.0 | 6.9% | 2 |
| step.nanoPri 1.0 | 7.9 | 5.9% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.2% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.6 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.7 | 73.7 | 11 / 35 | 4138 |
| 2 | 1 | 69.2 | 89.5 | 18 / 35 | 4789 |
| 3 | 1 | 66.3 | 79.0 | 13 / 35 | 4700 |
| 4 | 1 | 66.6 | 80.0 | 14 / 35 | 4644 |
| 5 | 1 | 68.9 | 85.1 | 20 / 35 | 5045 |
| 6 | 1 | 68.1 | 85.1 | 17 / 35 | 4544 |
| 7 | 1 | 68.6 | 82.9 | 17 / 35 | 4900 |
| 8 | 1 | 69.8 | 88.9 | 19 / 35 | 5163 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 91 | 60% |
| kc.micro.Figment 1.0 | 51 | 88% |
| pedersen.Grishnakh 1.0 | 13 | 62% |
| mc2.enemy.Original 0.9 | 12 | 100% |
| yagami.Tidus 0.11 | 8 | 88% |
| dft.Calliope 5.6 | 3 | 33% |

Hadur died in 151 of 280 rounds, at a mean tick of 839. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 66 | 44% | 125 |
| kc.micro.Figment 1.0 | 26 | 17% | 69 |
| yagami.Tidus 0.11 | 18 | 12% | 27 |
| mc2.enemy.Original 0.9 | 16 | 11% | 30 |
| pedersen.Grishnakh 1.0 | 12 | 8% | 14 |
| robar.nano.Assertive_Melee 0.2 | 6 | 4% | 6 |
| dft.Calliope 5.6 | 4 | 3% | 6 |
| step.nanoPri 1.0 | 2 | 1% | 2 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 194754 melee ticks, 87025 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 264 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 60654 sent, 54827 reached their opponent, 8713 virtual hits (15.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 485 over 8 battles (60.6 per battle, most in one battle 68). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 97.3 | 245 / 280 | 1.24 | 22.3% | 55654 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.3% | 245 |
| DTF.Kludgy 1.2b | 2.6 | 13.2% | 15 |
| ne.Chimera 1.2 | 3.1 | 12.6% | 10 |
| ejb.Polaris 1.0.1 | 3.3 | 12.6% | 8 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.5% | 1 |
| vStar.RAFzilla 2.15 | 5.5 | 9.8% | 2 |
| kurios.DOSexe .9b | 7.1 | 5.8% | 0 |
| sam.Samspin 1.0 | 8.3 | 5.2% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.9 | 4.6% | 0 |
| donjezza.Muncho 1.0 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 97.8 | 29 / 35 | 6628 |
| 2 | 1 | 73.9 | 99.7 | 34 / 35 | 7357 |
| 3 | 1 | 72.6 | 96.5 | 30 / 35 | 6848 |
| 4 | 1 | 72.4 | 94.6 | 30 / 35 | 6797 |
| 5 | 1 | 73.6 | 98.7 | 32 / 35 | 7095 |
| 6 | 1 | 72.7 | 96.2 | 27 / 35 | 6847 |
| 7 | 1 | 73.1 | 96.8 | 30 / 35 | 6972 |
| 8 | 1 | 73.5 | 98.4 | 33 / 35 | 7110 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 82 | 89% |
| ejb.Polaris 1.0.1 | 71 | 97% |
| ne.Chimera 1.2 | 60 | 87% |
| vStar.RAFzilla 2.15 | 24 | 96% |
| tvv.micro.Antares 1.1.1 | 13 | 100% |
| kurios.DOSexe .9b | 8 | 100% |
| donjezza.Muncho 1.0 | 7 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 940. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 17 | 46% | 89 |
| ne.Chimera 1.2 | 13 | 35% | 62 |
| ejb.Polaris 1.0.1 | 3 | 8% | 68 |
| vStar.RAFzilla 2.15 | 2 | 5% | 26 |
| tvv.micro.Antares 1.1.1 | 2 | 5% | 13 |
| kurios.DOSexe .9b | 0 | 0% | 9 |
| donjezza.Muncho 1.0 | 0 | 0% | 5 |
| sam.Samspin 1.0 | 0 | 0% | 4 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 179830 melee ticks, 78711 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 72 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56522 sent, 50397 reached their opponent, 9728 virtual hits (19.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 381 over 8 battles (47.6 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 85.3 | 148 / 280 | 2.33 | 18.4% | 39060 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 18.4% | 148 |
| rz.Aleph 0.34 | 2.0 | 16.1% | 68 |
| cx.mini.Nimrod 0.55 | 3.3 | 11.6% | 18 |
| djc.DynaBot 0.1.1 | 3.8 | 11.0% | 18 |
| br2.MobyDickBot 1.6 | 5.5 | 9.1% | 11 |
| rdt199.Warlord 0.73 | 6.0 | 8.9% | 12 |
| uji.YellohFellah 1.0 | 7.3 | 7.4% | 6 |
| KiraNL.Chupacabra 0.4 | 7.4 | 7.4% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.3% | 0 |
| stelo.MirrorNano 1.3 | 9.6 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 87.9 | 19 / 35 | 4979 |
| 2 | 1 | 67.8 | 83.8 | 20 / 35 | 5085 |
| 3 | 1 | 68.8 | 86.7 | 21 / 35 | 5163 |
| 4 | 1 | 66.5 | 82.5 | 14 / 35 | 4548 |
| 5 | 1 | 69.6 | 90.5 | 24 / 35 | 5016 |
| 6 | 1 | 67.6 | 82.9 | 18 / 35 | 4979 |
| 7 | 1 | 67.3 | 83.5 | 16 / 35 | 4799 |
| 8 | 1 | 67.0 | 84.4 | 16 / 35 | 4491 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 98 | 80% |
| cx.mini.Nimrod 0.55 | 29 | 72% |
| djc.DynaBot 0.1.1 | 20 | 85% |
| rdt199.Warlord 0.73 | 16 | 75% |
| br2.MobyDickBot 1.6 | 12 | 92% |
| uji.YellohFellah 1.0 | 8 | 88% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |

Hadur died in 133 of 280 rounds, at a mean tick of 810. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 48 | 36% | 121 |
| cx.mini.Nimrod 0.55 | 27 | 20% | 36 |
| djc.DynaBot 0.1.1 | 17 | 13% | 36 |
| rdt199.Warlord 0.73 | 16 | 12% | 33 |
| br2.MobyDickBot 1.6 | 7 | 5% | 20 |
| KiraNL.Chupacabra 0.4 | 7 | 5% | 10 |
| uji.YellohFellah 1.0 | 5 | 4% | 16 |
| jeremyreeder.Vincent 2011.12.09 | 3 | 2% | 4 |
| stelo.MirrorNano 1.3 | 2 | 2% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 196040 melee ticks, 62922 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 514 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 478 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 62309 sent, 55989 reached their opponent, 7936 virtual hits (14.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 378 over 8 battles (47.3 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 87.3 | 182 / 280 | 2.14 | 19.1% | 38504 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.1% | 182 |
| bts.wiki.RipCurl 0.9b | 2.4 | 13.7% | 37 |
| nat.PallasHawk 1.0 | 3.3 | 12.7% | 35 |
| darkcanuck.Leon 1.01 | 3.4 | 12.3% | 11 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.3% | 10 |
| jrm.Test0 1.0 | 6.0 | 8.6% | 2 |
| cs.sheldor.Talon 1.1 | 7.3 | 7.0% | 2 |
| jp.Perpy 16.0 | 8.6 | 5.9% | 0 |
| stuff.Vlad 0.1 | 8.9 | 5.4% | 0 |
| jaybot.bots.Oddball 4.0 | 9.3 | 5.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.4 | 81.3 | 19 / 35 | 4228 |
| 2 | 1 | 68.3 | 84.4 | 23 / 35 | 4751 |
| 3 | 1 | 70.7 | 92.7 | 27 / 35 | 5034 |
| 4 | 1 | 67.8 | 83.5 | 21 / 35 | 4726 |
| 5 | 1 | 70.0 | 89.8 | 22 / 35 | 5507 |
| 6 | 1 | 68.1 | 85.1 | 22 / 35 | 4686 |
| 7 | 1 | 70.5 | 93.7 | 26 / 35 | 4809 |
| 8 | 1 | 68.9 | 87.9 | 22 / 35 | 4763 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 63 | 86% |
| nat.PallasHawk 1.0 | 58 | 74% |
| darkcanuck.Leon 1.01 | 54 | 94% |
| brainfade.melee.Genghis 0.36 | 23 | 96% |
| cs.sheldor.Talon 1.1 | 8 | 75% |
| jrm.Test0 1.0 | 4 | 100% |
| jaybot.bots.Oddball 4.0 | 1 | 100% |

Hadur died in 99 of 280 rounds, at a mean tick of 622. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 28 | 28% | 61 |
| nat.PallasHawk 1.0 | 19 | 19% | 61 |
| darkcanuck.Leon 1.01 | 16 | 16% | 77 |
| brainfade.melee.Genghis 0.36 | 11 | 11% | 30 |
| jrm.Test0 1.0 | 9 | 9% | 18 |
| cs.sheldor.Talon 1.1 | 5 | 5% | 13 |
| stuff.Vlad 0.1 | 5 | 5% | 9 |
| jaybot.bots.Oddball 4.0 | 5 | 5% | 7 |
| jp.Perpy 16.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 161339 melee ticks, 48354 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 50 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53774 sent, 47367 reached their opponent, 8407 virtual hits (17.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 323 over 8 battles (40.4 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 83.6 | 133 / 280 | 2.48 | 17.4% | 39123 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.5 | 17.4% | 133 |
| mn.Combat 3.25.0 | 2.1 | 15.8% | 74 |
| ags.Glacier 0.2.11 | 2.4 | 15.9% | 45 |
| shinh.Entangled 0.3 | 4.3 | 12.3% | 23 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.4% | 5 |
| apc.Colossus2 0.17 | 6.1 | 7.7% | 0 |
| stelo.Wang 1.0 | 6.9 | 6.9% | 0 |
| maribo.FollowFire 1 | 8.3 | 4.8% | 0 |
| ayk.WallHugger 1.0 | 8.8 | 4.6% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 84.8 | 17 / 35 | 4965 |
| 2 | 1 | 68.1 | 83.5 | 19 / 35 | 5075 |
| 3 | 3 | 64.6 | 74.3 | 15 / 35 | 4595 |
| 4 | 1 | 68.4 | 88.9 | 18 / 35 | 4912 |
| 5 | 2 | 65.5 | 77.5 | 15 / 35 | 4728 |
| 6 | 1 | 69.2 | 89.2 | 16 / 35 | 5470 |
| 7 | 1 | 69.5 | 90.2 | 21 / 35 | 5119 |
| 8 | 2 | 65.5 | 80.6 | 12 / 35 | 4259 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 74 | 70% |
| ags.Glacier 0.2.11 | 65 | 78% |
| shinh.Entangled 0.3 | 26 | 77% |
| gh.micro.Gruweltje 0.7 | 12 | 75% |
| stelo.Wang 1.0 | 1 | 100% |

Hadur died in 147 of 280 rounds, at a mean tick of 766. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 42 | 29% | 94 |
| ags.Glacier 0.2.11 | 42 | 29% | 89 |
| shinh.Entangled 0.3 | 25 | 17% | 46 |
| gh.micro.Gruweltje 0.7 | 15 | 10% | 26 |
| maribo.FollowFire 1 | 11 | 7% | 11 |
| stelo.Wang 1.0 | 9 | 6% | 10 |
| apc.Colossus2 0.17 | 3 | 2% | 4 |

Posture (Hadur's M records, 267 rounds): 185727 melee ticks, 80345 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 119 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 99 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 52429 sent, 45956 reached their opponent, 7438 virtual hits (16.2% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 300 over 8 battles (37.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 97.8 | 258 / 280 | 1.18 | 25.7% | 58929 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 25.7% | 258 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.2% | 10 |
| sanyi.mikrobi.Roberto 1.0 | 4.0 | 11.3% | 6 |
| Lo_Ian.Gandalf_V4 4.0 | 4.4 | 10.5% | 1 |
| co.edu.usb.rc.LidisTron 1.0 | 4.9 | 9.8% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.6 | 9.3% | 3 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.1 | 9.0% | 1 |
| pa.Improved 1.0 | 8.0 | 6.6% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 95.4 | 30 / 35 | 7045 |
| 2 | 1 | 74.0 | 96.8 | 32 / 35 | 7094 |
| 3 | 1 | 74.9 | 97.5 | 33 / 35 | 7734 |
| 4 | 1 | 74.9 | 98.6 | 33 / 35 | 7501 |
| 5 | 1 | 75.0 | 98.9 | 32 / 35 | 7629 |
| 6 | 1 | 75.2 | 99.3 | 34 / 35 | 7707 |
| 7 | 1 | 73.1 | 96.8 | 31 / 35 | 6715 |
| 8 | 1 | 75.1 | 98.9 | 33 / 35 | 7504 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 147 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 58 | 95% |
| sheldor.micro.PointInLineRRAL 1.0 | 33 | 97% |
| co.edu.usb.rc.LidisTron 1.0 | 12 | 100% |
| pa.Improved 1.0 | 8 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 6 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 100% |

Hadur died in 22 of 280 rounds, at a mean tick of 752. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 12 | 55% | 136 |
| sanyi.mikrobi.Roberto 1.0 | 4 | 18% | 63 |
| sheldor.micro.PointInLineRRAL 1.0 | 2 | 9% | 32 |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 9% | 15 |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 9% | 5 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 18 |
| pa.Improved 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 159702 melee ticks, 68641 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 45344 sent, 39966 reached their opponent, 10607 virtual hits (26.5% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 464 over 8 battles (58.0 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 91.3 | 197 / 280 | 1.79 | 21.2% | 51643 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.2% | 197 |
| kawigi.micro.Shiz 1.1 | 2.1 | 13.9% | 21 |
| mld.DustBunny 3.8 | 3.5 | 12.7% | 9 |
| emp.Yngwie 1.11 | 3.6 | 12.4% | 34 |
| cb.nano.Insomnia 1.0 | 5.0 | 9.7% | 6 |
| kawigi.robot.Girl 1.2 | 5.9 | 8.8% | 12 |
| lambdaxy.TBot 0.1 | 7.5 | 6.4% | 0 |
| Grystrion.TrackerWO 1.0 | 7.8 | 6.3% | 1 |
| divineomega.TrialBot 0.003 | 9.0 | 4.8% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.6 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 88.3 | 22 / 35 | 6307 |
| 2 | 1 | 69.5 | 82.5 | 20 / 35 | 6298 |
| 3 | 1 | 72.8 | 94.9 | 28 / 35 | 6729 |
| 4 | 1 | 72.3 | 94.6 | 28 / 35 | 6359 |
| 5 | 1 | 72.4 | 94.3 | 26 / 35 | 6648 |
| 6 | 1 | 72.0 | 91.4 | 25 / 35 | 6588 |
| 7 | 1 | 71.8 | 91.4 | 24 / 35 | 6465 |
| 8 | 1 | 71.7 | 92.7 | 24 / 35 | 6249 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 72 | 85% |
| kawigi.micro.Shiz 1.1 | 59 | 92% |
| mld.DustBunny 3.8 | 48 | 96% |
| kawigi.robot.Girl 1.2 | 26 | 88% |
| cb.nano.Insomnia 1.0 | 8 | 88% |
| divineomega.TrialBot 0.003 | 4 | 75% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |
| lambdaxy.TBot 0.1 | 1 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 937. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 23 | 28% | 97 |
| mld.DustBunny 3.8 | 16 | 19% | 61 |
| kawigi.micro.Shiz 1.1 | 15 | 18% | 52 |
| kawigi.robot.Girl 1.2 | 13 | 16% | 23 |
| cb.nano.Insomnia 1.0 | 9 | 11% | 18 |
| divineomega.TrialBot 0.003 | 5 | 6% | 19 |
| lambdaxy.TBot 0.1 | 1 | 1% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 1 |
| Grystrion.TrackerWO 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 267 rounds): 211751 melee ticks, 64891 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 62 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 66542 sent, 60369 reached their opponent, 10665 virtual hits (17.7% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 371 over 8 battles (46.4 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 94.3 | 219 / 280 | 1.51 | 22.5% | 57810 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.5% | 219 |
| gh.Griezel 0.5.2 | 2.1 | 15.0% | 34 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 14.0% | 6 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 9.8% | 18 |
| bvh.fnr.Fenrir 0.36l | 4.6 | 9.5% | 3 |
| tvv.nano.Polaris 1.2 | 6.3 | 8.0% | 0 |
| stelo.IntrinsicVolatility 1.4 | 6.8 | 7.1% | 0 |
| asd.Cthulhu 1.3 | 8.4 | 5.1% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.1 | 4.5% | 0 |
| repositorio.NanoStep 1.0 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 97.8 | 31 / 35 | 7616 |
| 2 | 1 | 73.3 | 94.3 | 26 / 35 | 7277 |
| 3 | 1 | 72.6 | 93.7 | 29 / 35 | 6476 |
| 4 | 1 | 73.3 | 94.0 | 25 / 35 | 7327 |
| 5 | 1 | 73.4 | 93.7 | 29 / 35 | 7266 |
| 6 | 1 | 73.0 | 93.3 | 27 / 35 | 7050 |
| 7 | 1 | 73.4 | 94.6 | 26 / 35 | 7404 |
| 8 | 1 | 73.1 | 93.0 | 26 / 35 | 7394 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 125 | 86% |
| techdude.forest.FlamingForest 1.1 | 48 | 85% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 41 | 98% |
| bvh.fnr.Fenrir 0.36l | 23 | 96% |
| tvv.nano.Polaris 1.2 | 4 | 100% |
| stelo.IntrinsicVolatility 1.4 | 4 | 100% |
| divineomega.DivineBot 1.9.4.5 | 1 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 1000. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 28 | 46% | 132 |
| bvh.fnr.Fenrir 0.36l | 11 | 18% | 21 |
| techdude.forest.FlamingForest 1.1 | 10 | 16% | 51 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 6 | 10% | 41 |
| stelo.IntrinsicVolatility 1.4 | 3 | 5% | 15 |
| asd.Cthulhu 1.3 | 2 | 3% | 6 |
| tvv.nano.Polaris 1.2 | 1 | 2% | 3 |
| divineomega.DivineBot 1.9.4.5 | 0 | 0% | 6 |
| repositorio.NanoStep 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 222370 melee ticks, 91532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 69924 sent, 63958 reached their opponent, 11499 virtual hits (18.0% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 404 over 8 battles (50.5 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 90.0 | 198 / 280 | 1.90 | 21.4% | 55701 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.4% | 198 |
| et.Predator 1.8 | 2.3 | 13.2% | 15 |
| oog.melee.Mercutio 1.0 | 2.9 | 12.9% | 35 |
| cx.BlestPain 1.41 | 3.9 | 11.9% | 25 |
| ahf.NanoAndrew .4 | 5.6 | 9.8% | 4 |
| nic.Nicator 2.4 | 5.9 | 8.7% | 3 |
| maribo.melee.BMV 0.1 | 6.5 | 8.5% | 0 |
| tex.Longbot 0.4 | 8.4 | 5.6% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.6 | 5.6% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 94.6 | 27 / 35 | 7435 |
| 2 | 1 | 72.0 | 91.7 | 22 / 35 | 6907 |
| 3 | 1 | 71.6 | 88.3 | 23 / 35 | 6978 |
| 4 | 1 | 70.2 | 86.0 | 23 / 35 | 6190 |
| 5 | 1 | 71.1 | 84.8 | 23 / 35 | 6936 |
| 6 | 1 | 72.3 | 89.2 | 27 / 35 | 7122 |
| 7 | 1 | 72.8 | 92.7 | 28 / 35 | 7132 |
| 8 | 1 | 72.6 | 93.0 | 25 / 35 | 7001 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 85 | 93% |
| oog.melee.Mercutio 1.0 | 64 | 83% |
| cx.BlestPain 1.41 | 42 | 83% |
| ahf.NanoAndrew .4 | 20 | 95% |
| maribo.melee.BMV 0.1 | 7 | 100% |
| nic.Nicator 2.4 | 4 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 1 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 946. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 23 | 28% | 76 |
| et.Predator 1.8 | 22 | 27% | 83 |
| cx.BlestPain 1.41 | 19 | 23% | 56 |
| maribo.melee.BMV 0.1 | 6 | 7% | 13 |
| ahf.NanoAndrew .4 | 5 | 6% | 26 |
| nic.Nicator 2.4 | 4 | 5% | 14 |
| tex.Longbot 0.4 | 3 | 4% | 4 |
| goblin.Bender 2.4 | 1 | 1% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 7 |

Posture (Hadur's M records, 266 rounds): 205405 melee ticks, 110586 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 32 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64578 sent, 58561 reached their opponent, 11984 virtual hits (20.5% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 449 over 8 battles (56.1 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.3 | 236 / 280 | 1.46 | 24.1% | 47295 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 24.1% | 236 |
| agd.Mooserwirt2 2.7 | 2.3 | 13.8% | 15 |
| uji.DBH 1.1 | 2.8 | 13.1% | 9 |
| sigterm.Sigterm 1.0 | 4.6 | 10.2% | 10 |
| spinnercat.Robovirus 2.718 | 5.6 | 8.9% | 0 |
| ratosh.Nobo 0.21 | 5.8 | 9.1% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.3 | 8.5% | 4 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.3 | 6.1% | 1 |
| stelo.WangRobot 1.0 | 8.5 | 6.1% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.3 | 30 / 35 | 6272 |
| 2 | 1 | 72.4 | 93.6 | 30 / 35 | 5885 |
| 3 | 1 | 71.8 | 92.1 | 28 / 35 | 5856 |
| 4 | 1 | 71.4 | 91.8 | 28 / 35 | 5685 |
| 5 | 1 | 71.0 | 91.4 | 27 / 35 | 5567 |
| 6 | 1 | 72.4 | 94.3 | 28 / 35 | 6255 |
| 7 | 1 | 73.3 | 98.9 | 33 / 35 | 5771 |
| 8 | 1 | 73.0 | 97.9 | 32 / 35 | 6004 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 79 | 95% |
| agd.Mooserwirt2 2.7 | 79 | 92% |
| sigterm.Sigterm 1.0 | 44 | 91% |
| kawigi.mini.Fhqwhgads 1.1 | 15 | 100% |
| stelo.WangRobot 1.0 | 14 | 93% |
| spinnercat.Robovirus 2.718 | 11 | 100% |
| ratosh.Nobo 0.21 | 7 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 100% |

Hadur died in 44 of 280 rounds, at a mean tick of 729. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 12 | 27% | 83 |
| uji.DBH 1.1 | 9 | 20% | 55 |
| sigterm.Sigterm 1.0 | 6 | 14% | 43 |
| kawigi.mini.Fhqwhgads 1.1 | 6 | 14% | 33 |
| spinnercat.Robovirus 2.718 | 4 | 9% | 16 |
| stelo.WangRobot 1.0 | 3 | 7% | 15 |
| ratosh.Nobo 0.21 | 2 | 5% | 20 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 5% | 10 |

Posture (Hadur's M records, 265 rounds): 170526 melee ticks, 69199 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 63 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 2.

Targeting waves (265 rounds): 50742 sent, 45329 reached their opponent, 9836 virtual hits (21.7% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 426 over 8 battles (53.3 per battle, most in one battle 74). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 98.6 | 268 / 280 | 1.13 | 23.4% | 57017 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 23.4% | 268 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.6% | 4 |
| mld.Infinity 2.2 | 3.3 | 12.0% | 5 |
| krillr.mini.JointStrike 2.0.0 | 4.3 | 11.2% | 2 |
| erdnis.Rover 0.3 | 4.5 | 10.3% | 0 |
| patson.PatsonTestBot 1.0 | 6.1 | 8.5% | 1 |
| mbh.Mbh 0.1 | 7.0 | 7.4% | 0 |
| pac.ABC 2.1 | 8.0 | 6.2% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.4% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 98.7 | 33 / 35 | 7440 |
| 2 | 1 | 73.9 | 96.8 | 32 / 35 | 7121 |
| 3 | 1 | 74.8 | 100.0 | 35 / 35 | 7031 |
| 4 | 1 | 74.7 | 99.0 | 33 / 35 | 7314 |
| 5 | 1 | 74.2 | 98.4 | 34 / 35 | 7028 |
| 6 | 1 | 73.9 | 96.2 | 32 / 35 | 7034 |
| 7 | 1 | 74.9 | 100.0 | 35 / 35 | 7074 |
| 8 | 1 | 74.2 | 99.7 | 34 / 35 | 6975 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 179 | 99% |
| krillr.mini.JointStrike 2.0.0 | 36 | 97% |
| mld.Infinity 2.2 | 18 | 100% |
| erdnis.Rover 0.3 | 16 | 100% |
| patson.PatsonTestBot 1.0 | 12 | 92% |
| pac.ABC 2.1 | 6 | 100% |
| pbg.R2D2 1.0 | 3 | 100% |
| mbh.Mbh 0.1 | 1 | 100% |

Hadur died in 12 of 280 rounds, at a mean tick of 775. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| krillr.mini.JointStrike 2.0.0 | 4 | 33% | 53 |
| davidalves.net.DuelistMiniMelee 1.2 | 3 | 25% | 79 |
| mld.Infinity 2.2 | 3 | 25% | 42 |
| erdnis.Rover 0.3 | 1 | 8% | 33 |
| patson.PatsonTestBot 1.0 | 1 | 8% | 29 |
| mbh.Mbh 0.1 | 0 | 0% | 15 |
| pbg.R2D2 1.0 | 0 | 0% | 11 |
| pac.ABC 2.1 | 0 | 0% | 10 |

Posture (Hadur's M records, 264 rounds): 160722 melee ticks, 48217 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52293 sent, 46328 reached their opponent, 10377 virtual hits (22.4% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 334 over 8 battles (41.8 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 95.1 | 224 / 280 | 1.44 | 23.1% | 60746 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 23.1% | 224 |
| trm.Wrekt 1.1.6.f | 2.0 | 14.8% | 24 |
| fwb.Nine 1.0.1 | 3.6 | 11.2% | 11 |
| catcat20.Rabbit 0.001 | 4.1 | 10.8% | 17 |
| nz.jdc.nano.GridFu 1.0 | 4.3 | 10.6% | 3 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.6% | 1 |
| bayen.nut.Squirrel 1.615 | 7.0 | 6.4% | 1 |
| ntc.ControlledChaos 1.1.4 | 8.1 | 5.7% | 0 |
| djdjdj.NanoSkunk10 1.0 | 9.1 | 4.8% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 93.7 | 27 / 35 | 7260 |
| 2 | 1 | 73.1 | 93.3 | 25 / 35 | 7444 |
| 3 | 1 | 73.3 | 95.2 | 25 / 35 | 7422 |
| 4 | 1 | 73.2 | 93.0 | 27 / 35 | 7459 |
| 5 | 1 | 74.4 | 95.2 | 29 / 35 | 7881 |
| 6 | 1 | 74.5 | 96.8 | 32 / 35 | 7847 |
| 7 | 1 | 74.4 | 96.8 | 28 / 35 | 7612 |
| 8 | 1 | 74.5 | 96.5 | 31 / 35 | 7821 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 125 | 90% |
| catcat20.Rabbit 0.001 | 51 | 90% |
| fwb.Nine 1.0.1 | 49 | 92% |
| m3thos.mini.Eva01 0.5.5 | 10 | 100% |
| nz.jdc.nano.GridFu 1.0 | 7 | 100% |
| bayen.nut.Squirrel 1.615 | 3 | 67% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 1042. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 29 | 51% | 123 |
| catcat20.Rabbit 0.001 | 12 | 21% | 66 |
| fwb.Nine 1.0.1 | 11 | 19% | 28 |
| ntc.ControlledChaos 1.1.4 | 2 | 4% | 3 |
| nz.jdc.nano.GridFu 1.0 | 1 | 2% | 21 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 10 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 24 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 209153 melee ticks, 77188 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62491 sent, 56551 reached their opponent, 12304 virtual hits (21.8% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 95.5 | 228 / 280 | 1.41 | 22.4% | 54752 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.4% | 228 |
| eem.EvBot v4.6.16 | 2.0 | 16.0% | 42 |
| dummy.mini.Scimitar 1.01 | 3.1 | 13.6% | 2 |
| cf.RiO.RiOx 4.2.1 | 3.9 | 11.4% | 2 |
| eld.Hmm 1.0 | 5.1 | 8.4% | 6 |
| oa.weak.BotherBot 0.1 | 5.9 | 7.3% | 0 |
| fire219.CatBot 1.0 | 7.6 | 6.0% | 0 |
| PSW.Relentless 0.1 | 8.0 | 5.7% | 0 |
| el.JumpShoot 0.2 | 8.4 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 98.7 | 31 / 35 | 6986 |
| 2 | 1 | 72.4 | 93.7 | 24 / 35 | 6509 |
| 3 | 1 | 74.1 | 96.5 | 29 / 35 | 7151 |
| 4 | 1 | 72.4 | 95.6 | 28 / 35 | 6211 |
| 5 | 1 | 74.0 | 98.1 | 32 / 35 | 7013 |
| 6 | 1 | 74.1 | 96.2 | 30 / 35 | 7130 |
| 7 | 1 | 72.3 | 90.8 | 26 / 35 | 6915 |
| 8 | 1 | 73.2 | 94.3 | 28 / 35 | 6837 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 166 | 89% |
| dummy.mini.Scimitar 1.01 | 39 | 95% |
| cf.RiO.RiOx 4.2.1 | 32 | 97% |
| eld.Hmm 1.0 | 14 | 79% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 1039. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 26 | 50% | 139 |
| dummy.mini.Scimitar 1.01 | 10 | 19% | 66 |
| cf.RiO.RiOx 4.2.1 | 8 | 15% | 35 |
| eld.Hmm 1.0 | 4 | 8% | 30 |
| PSW.Relentless 0.1 | 2 | 4% | 3 |
| fire219.CatBot 1.0 | 2 | 4% | 2 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 3 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 230420 melee ticks, 110772 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 64251 sent, 58289 reached their opponent, 10395 virtual hits (17.8% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 363 over 8 battles (45.4 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 91.5 | 176 / 280 | 1.68 | 22.2% | 43279 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.2% | 176 |
| pe.SandboxDT 2.71m | 2.1 | 16.7% | 62 |
| kvk.HebusLeTroll 0.35 | 3.0 | 15.3% | 22 |
| jlm.javaDisturbance 0.59 | 3.9 | 13.2% | 14 |
| bigpete.Stewie 1.0 | 5.0 | 10.0% | 5 |
| yk.JahRoslav 1.1 | 6.5 | 6.9% | 1 |
| gg.Squaraus 0.6 | 7.1 | 5.7% | 0 |
| tad.Dalek98 0.98 | 7.4 | 5.9% | 1 |
| pbg.NinjaX 1.2 | 9.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 87.9 | 19 / 35 | 5243 |
| 2 | 1 | 71.1 | 91.8 | 20 / 35 | 5481 |
| 3 | 1 | 72.0 | 93.6 | 26 / 35 | 5687 |
| 4 | 1 | 69.9 | 88.9 | 17 / 35 | 4994 |
| 5 | 1 | 70.7 | 91.1 | 22 / 35 | 5326 |
| 6 | 1 | 71.0 | 91.8 | 23 / 35 | 5510 |
| 7 | 1 | 71.7 | 93.9 | 25 / 35 | 5580 |
| 8 | 1 | 71.2 | 92.9 | 24 / 35 | 5458 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 71 | 62% |
| kvk.HebusLeTroll 0.35 | 69 | 87% |
| jlm.javaDisturbance 0.59 | 62 | 90% |
| bigpete.Stewie 1.0 | 11 | 91% |
| pbg.NinjaX 1.2 | 4 | 100% |
| tad.Dalek98 0.98 | 1 | 0% |
| yk.JahRoslav 1.1 | 1 | 100% |

Hadur died in 105 of 280 rounds, at a mean tick of 972. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 43 | 41% | 99 |
| kvk.HebusLeTroll 0.35 | 33 | 31% | 76 |
| jlm.javaDisturbance 0.59 | 21 | 20% | 69 |
| bigpete.Stewie 1.0 | 4 | 4% | 18 |
| tad.Dalek98 0.98 | 3 | 3% | 5 |
| pbg.NinjaX 1.2 | 1 | 1% | 2 |
| yk.JahRoslav 1.1 | 0 | 0% | 8 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 203581 melee ticks, 67156 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 57658 sent, 52442 reached their opponent, 7211 virtual hits (13.8% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 290 over 8 battles (36.3 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.5 | 97.7 | 258 / 280 | 1.21 | 24.1% | 61954 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 24.1% | 258 |
| pe.SandboxLump 1.52 | 2.0 | 15.3% | 12 |
| cre.Karolos 0.32 | 3.0 | 13.5% | 10 |
| stelo.AreaTargetingBot 1.1 | 4.3 | 10.2% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.4 | 8.9% | 0 |
| stelo.RamTrackSurfer 1.2 | 6.0 | 8.9% | 0 |
| cw.megas.Blade 0.8 | 6.4 | 8.6% | 0 |
| sample.Walls 1.0 | 8.0 | 7.1% | 0 |
| cli.WasteOfAmmo 1.0 | 9.0 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.9 | 99.4 | 34 / 35 | 7892 |
| 2 | 1 | 76.1 | 99.7 | 34 / 35 | 7947 |
| 3 | 1 | 75.9 | 98.4 | 33 / 35 | 8030 |
| 4 | 1 | 74.9 | 94.3 | 30 / 35 | 7604 |
| 5 | 1 | 76.1 | 99.4 | 34 / 35 | 7864 |
| 6 | 1 | 75.3 | 98.1 | 32 / 35 | 7405 |
| 7 | 1 | 75.3 | 96.5 | 31 / 35 | 7742 |
| 8 | 1 | 74.7 | 95.9 | 30 / 35 | 7470 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 117 | 97% |
| cre.Karolos 0.32 | 92 | 98% |
| stelo.RamTrackSurfer 1.2 | 21 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 15 | 100% |
| stelo.AreaTargetingBot 1.1 | 11 | 100% |
| sample.Walls 1.0 | 4 | 100% |
| cw.megas.Blade 0.8 | 4 | 100% |

Hadur died in 22 of 280 rounds, at a mean tick of 714. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 11 | 50% | 120 |
| cre.Karolos 0.32 | 9 | 41% | 71 |
| stelo.RamTrackSurfer 1.2 | 1 | 5% | 28 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 5% | 21 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 15 |
| cw.megas.Blade 0.8 | 0 | 0% | 11 |
| sample.Walls 1.0 | 0 | 0% | 7 |

Posture (Hadur's M records, 265 rounds): 152066 melee ticks, 55522 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 45294 sent, 39232 reached their opponent, 12290 virtual hits (31.3% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 354 over 8 battles (44.3 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 88.2 | 158 / 280 | 2.06 | 19.3% | 42228 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.3% | 158 |
| florent.XSeries.X2 0.12 | 2.8 | 13.5% | 26 |
| rz.GlowBlowMelee 1.4 | 3.0 | 13.4% | 42 |
| davidalves.Phoenix 0.54 | 3.8 | 12.5% | 39 |
| pedersen.Ugluk 1.1.1 | 4.5 | 11.6% | 14 |
| oog.melee.Corsair 1.0 | 6.0 | 9.7% | 3 |
| lunchie.Lunchbox 0.93 | 7.9 | 5.5% | 0 |
| stelo.SoJNanoMelee 1.1 | 8.0 | 5.3% | 1 |
| as.FrankTheTank 1.3 | 8.4 | 5.2% | 0 |
| evd.X1 0.01 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 90.5 | 21 / 35 | 5260 |
| 2 | 1 | 68.6 | 85.1 | 17 / 35 | 5382 |
| 3 | 1 | 70.7 | 90.2 | 24 / 35 | 5513 |
| 4 | 1 | 68.2 | 84.1 | 15 / 35 | 5122 |
| 5 | 1 | 69.4 | 87.9 | 20 / 35 | 5179 |
| 6 | 1 | 69.0 | 88.3 | 19 / 35 | 5309 |
| 7 | 1 | 69.4 | 88.9 | 18 / 35 | 5202 |
| 8 | 1 | 70.3 | 90.8 | 24 / 35 | 5261 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 58 | 69% |
| florent.XSeries.X2 0.12 | 46 | 78% |
| davidalves.Phoenix 0.54 | 45 | 78% |
| pedersen.Ugluk 1.1.1 | 35 | 89% |
| oog.melee.Corsair 1.0 | 15 | 93% |
| as.FrankTheTank 1.3 | 1 | 100% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |

Hadur died in 124 of 280 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 32 | 26% | 78 |
| florent.XSeries.X2 0.12 | 29 | 23% | 74 |
| davidalves.Phoenix 0.54 | 29 | 23% | 58 |
| pedersen.Ugluk 1.1.1 | 18 | 15% | 28 |
| oog.melee.Corsair 1.0 | 9 | 7% | 26 |
| lunchie.Lunchbox 0.93 | 3 | 2% | 7 |
| stelo.SoJNanoMelee 1.1 | 1 | 1% | 4 |
| evd.X1 0.01 | 1 | 1% | 2 |
| as.FrankTheTank 1.3 | 0 | 0% | 2 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 185097 melee ticks, 72173 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 71 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 2.

Targeting waves (266 rounds): 57826 sent, 51627 reached their opponent, 9150 virtual hits (17.7% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 346 over 8 battles (43.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 88.0 | 193 / 280 | 2.08 | 19.7% | 40241 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 19.7% | 193 |
| voidious.mini.BrokenSword 2.0.3 | 2.3 | 13.3% | 21 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 12.5% | 11 |
| jdw.Hurricane 1.4 | 3.9 | 12.0% | 29 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.1% | 12 |
| ds.Oo 2.2 | 6.0 | 8.8% | 8 |
| awesomeness.Elite 1.0 | 6.9 | 7.5% | 3 |
| adt.Ar2 1.1 | 7.6 | 7.0% | 3 |
| gjr.Cephalosporin 0.1 | 9.1 | 5.8% | 2 |
| amk.ChumbaMini 0.2 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 90.5 | 25 / 35 | 5055 |
| 2 | 1 | 70.3 | 87.6 | 27 / 35 | 5414 |
| 3 | 1 | 69.7 | 90.5 | 22 / 35 | 4803 |
| 4 | 1 | 70.4 | 90.2 | 25 / 35 | 5014 |
| 5 | 1 | 67.2 | 79.4 | 20 / 35 | 5018 |
| 6 | 1 | 70.6 | 91.7 | 25 / 35 | 5169 |
| 7 | 1 | 67.4 | 82.2 | 21 / 35 | 4490 |
| 8 | 1 | 71.1 | 92.1 | 28 / 35 | 5278 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 62 | 89% |
| jdw.Hurricane 1.4 | 55 | 85% |
| voidious.micro.BlitzBat 1.05 | 48 | 96% |
| ds.Oo 2.2 | 16 | 88% |
| awesomeness.Elite 1.0 | 14 | 86% |
| gre.svman4.Morfeas 1.4.1 | 14 | 86% |
| adt.Ar2 1.1 | 6 | 100% |
| gjr.Cephalosporin 0.1 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 619. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 23 | 26% | 54 |
| voidious.mini.BrokenSword 2.0.3 | 15 | 17% | 65 |
| awesomeness.Elite 1.0 | 14 | 16% | 30 |
| ds.Oo 2.2 | 10 | 11% | 25 |
| voidious.micro.BlitzBat 1.05 | 9 | 10% | 55 |
| gre.svman4.Morfeas 1.4.1 | 8 | 9% | 21 |
| adt.Ar2 1.1 | 8 | 9% | 18 |
| amk.ChumbaMini 0.2 | 1 | 1% | 3 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 9 |

Posture (Hadur's M records, 268 rounds): 159360 melee ticks, 36653 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 34 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 54832 sent, 48816 reached their opponent, 8228 virtual hits (16.9% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 364 over 8 battles (45.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.5 | 95.7 | 230 / 280 | 1.39 | 23.2% | 63649 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 23.2% | 230 |
| ak.Fermat 2.0 | 2.0 | 14.8% | 27 |
| shu.nitro.LENIN .T34 | 3.5 | 11.9% | 10 |
| lrem.Spectre 0.4.4 | 3.8 | 12.0% | 6 |
| js.PinBall 1.6 | 4.8 | 10.3% | 4 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.3% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.4 | 7.0% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.6 | 7.0% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.5% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 0.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 95.6 | 29 / 35 | 8162 |
| 2 | 1 | 74.2 | 95.2 | 27 / 35 | 7975 |
| 3 | 1 | 74.2 | 95.2 | 28 / 35 | 7773 |
| 4 | 1 | 74.5 | 94.0 | 30 / 35 | 7918 |
| 5 | 1 | 74.7 | 95.2 | 29 / 35 | 8210 |
| 6 | 1 | 74.7 | 97.1 | 29 / 35 | 7798 |
| 7 | 1 | 74.0 | 95.9 | 28 / 35 | 7840 |
| 8 | 1 | 74.9 | 97.5 | 30 / 35 | 7973 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 110 | 89% |
| shu.nitro.LENIN .T34 | 56 | 98% |
| lrem.Spectre 0.4.4 | 56 | 96% |
| js.PinBall 1.6 | 12 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 7 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 22 | 44% | 92 |
| shu.nitro.LENIN .T34 | 11 | 22% | 83 |
| lrem.Spectre 0.4.4 | 7 | 14% | 54 |
| jaybot.adv.bots.JayBot 2.0 | 7 | 14% | 23 |
| js.PinBall 1.6 | 3 | 6% | 18 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 7 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 2 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 202122 melee ticks, 62940 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 25 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62256 sent, 56082 reached their opponent, 13237 virtual hits (23.6% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 86.7 | 206 / 280 | 2.19 | 20.1% | 47017 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 20.1% | 206 |
| mk.Alpha 0.2.1 | 1.9 | 14.6% | 47 |
| EH.Eagle 1.0.6 | 3.0 | 11.4% | 11 |
| techdude.kombat.FlamingKombat 1.5 | 5.4 | 9.2% | 2 |
| sheldor.melee.nano.TestMelee 0.1 | 5.6 | 9.1% | 6 |
| wee.Gem 1.8.4 | 6.4 | 8.6% | 8 |
| joe.ADinosaur 1.0 | 6.6 | 8.2% | 0 |
| throxbot.ThroxBot 0.1 | 7.3 | 7.4% | 0 |
| caimano.Furia_Ceca 0.22 | 7.9 | 7.4% | 0 |
| cs.Grudge 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.8 | 61.3 | 17 / 35 | 5700 |
| 2 | 1 | 72.0 | 95.2 | 29 / 35 | 5898 |
| 3 | 1 | 72.2 | 97.1 | 32 / 35 | 5748 |
| 4 | 1 | 70.3 | 88.9 | 25 / 35 | 5774 |
| 5 | 1 | 71.3 | 93.0 | 29 / 35 | 5918 |
| 6 | 1 | 71.7 | 94.6 | 29 / 35 | 5826 |
| 7 | 1 | 66.9 | 71.4 | 18 / 35 | 6144 |
| 8 | 1 | 71.5 | 92.4 | 27 / 35 | 6009 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 134 | 94% |
| EH.Eagle 1.0.6 | 36 | 97% |
| throxbot.ThroxBot 0.1 | 15 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 9 | 100% |
| caimano.Furia_Ceca 0.22 | 9 | 100% |
| wee.Gem 1.8.4 | 5 | 80% |
| sheldor.melee.nano.TestMelee 0.1 | 4 | 100% |
| joe.ADinosaur 1.0 | 3 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 536. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 20 | 27% | 110 |
| cs.Grudge 1.0 | 15 | 20% | 16 |
| EH.Eagle 1.0.6 | 11 | 15% | 62 |
| joe.ADinosaur 1.0 | 9 | 12% | 12 |
| throxbot.ThroxBot 0.1 | 5 | 7% | 15 |
| techdude.kombat.FlamingKombat 1.5 | 4 | 5% | 23 |
| sheldor.melee.nano.TestMelee 0.1 | 4 | 5% | 21 |
| caimano.Furia_Ceca 0.22 | 3 | 4% | 11 |
| wee.Gem 1.8.4 | 3 | 4% | 9 |

Posture (Hadur's M records, 267 rounds): 163394 melee ticks, 43165 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 47 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 51879 sent, 45749 reached their opponent, 10080 virtual hits (22.0% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 332 over 8 battles (41.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 91.7 | 210 / 280 | 1.74 | 20.3% | 42007 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.3% | 210 |
| kid.test.NightFox .2 | 2.0 | 14.5% | 26 |
| uji.Antique 1.0 | 3.0 | 11.7% | 25 |
| pfvicm.Sobieski 7.2.3b | 4.3 | 10.3% | 3 |
| qohnil.blot.BlotBot 3.61 | 4.9 | 9.6% | 4 |
| ahr.ice.Ice 1.0.2 | 6.4 | 8.4% | 4 |
| amk.ChumbaWumba 0.3 | 6.5 | 8.1% | 6 |
| matt.advanced.Katana 1.0 | 8.1 | 6.5% | 2 |
| stelo.PianistNano 1.2 | 9.4 | 5.3% | 0 |
| stelo.Lifestealer 1.0 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.1 | 86.3 | 24 / 35 | 5120 |
| 2 | 1 | 70.3 | 93.7 | 26 / 35 | 4973 |
| 3 | 1 | 70.4 | 92.4 | 25 / 35 | 5301 |
| 4 | 1 | 70.7 | 92.7 | 27 / 35 | 5259 |
| 5 | 1 | 69.9 | 88.9 | 28 / 35 | 5009 |
| 6 | 1 | 70.8 | 91.4 | 24 / 35 | 5598 |
| 7 | 1 | 71.8 | 96.5 | 29 / 35 | 5496 |
| 8 | 1 | 70.2 | 92.1 | 27 / 35 | 5251 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 118 | 92% |
| uji.Antique 1.0 | 58 | 90% |
| pfvicm.Sobieski 7.2.3b | 16 | 88% |
| qohnil.blot.BlotBot 3.61 | 15 | 93% |
| ahr.ice.Ice 1.0.2 | 9 | 78% |
| amk.ChumbaWumba 0.3 | 9 | 78% |
| matt.advanced.Katana 1.0 | 5 | 100% |
| stelo.PianistNano 1.2 | 2 | 100% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 675. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 18 | 25% | 66 |
| pfvicm.Sobieski 7.2.3b | 18 | 25% | 34 |
| uji.Antique 1.0 | 12 | 17% | 82 |
| amk.ChumbaWumba 0.3 | 7 | 10% | 19 |
| qohnil.blot.BlotBot 3.61 | 6 | 8% | 34 |
| ahr.ice.Ice 1.0.2 | 6 | 8% | 23 |
| matt.advanced.Katana 1.0 | 2 | 3% | 9 |
| stelo.Lifestealer 1.0 | 2 | 3% | 6 |
| stelo.PianistNano 1.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 163780 melee ticks, 50941 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 37 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 53567 sent, 47542 reached their opponent, 7529 virtual hits (15.8% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 314 over 8 battles (39.3 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 90.4 | 187 / 280 | 1.86 | 20.9% | 46991 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.9% | 187 |
| deewiant.Anomaly 0.2 | 2.6 | 14.6% | 39 |
| zyx.mega.YersiniaPestis 3.1 | 2.6 | 14.8% | 43 |
| myl.micro.Troodon 1.10 | 4.1 | 12.1% | 5 |
| jok.PheonixM 0.1.2 | 4.6 | 10.6% | 4 |
| ph.melee.ArcherME 0.3 | 6.0 | 7.8% | 1 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 5.8% | 0 |
| DBall.Anarchy 0.1 | 7.9 | 5.4% | 1 |
| ap.Frederick 1.1 | 9.1 | 4.4% | 0 |
| jangs.ns51 1.0 | 9.8 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 89.8 | 23 / 35 | 5674 |
| 2 | 1 | 70.6 | 86.7 | 23 / 35 | 5263 |
| 3 | 1 | 72.0 | 90.2 | 23 / 35 | 6243 |
| 4 | 1 | 71.5 | 90.2 | 22 / 35 | 5780 |
| 5 | 1 | 72.0 | 91.4 | 25 / 35 | 5885 |
| 6 | 1 | 73.7 | 95.9 | 30 / 35 | 6434 |
| 7 | 1 | 70.1 | 85.7 | 19 / 35 | 5565 |
| 8 | 1 | 72.4 | 93.3 | 22 / 35 | 6147 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 91 | 86% |
| zyx.mega.YersiniaPestis 3.1 | 76 | 83% |
| myl.micro.Troodon 1.10 | 27 | 96% |
| jok.PheonixM 0.1.2 | 20 | 95% |
| ap.Frederick 1.1 | 1 | 100% |
| DBall.Anarchy 0.1 | 1 | 0% |

Hadur died in 94 of 280 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 41 | 44% | 111 |
| zyx.mega.YersiniaPestis 3.1 | 26 | 28% | 89 |
| myl.micro.Troodon 1.10 | 13 | 14% | 38 |
| jok.PheonixM 0.1.2 | 5 | 5% | 20 |
| ph.melee.ArcherME 0.3 | 3 | 3% | 10 |
| DBall.Anarchy 0.1 | 3 | 3% | 7 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 2% | 3 |
| jangs.ns51 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 210026 melee ticks, 96825 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 110 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 110 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65067 sent, 59150 reached their opponent, 9397 virtual hits (15.9% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 85.4 | 143 / 280 | 2.16 | 20.7% | 42318 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.7% | 143 |
| darkcanuck.B26354 1.06 | 2.3 | 15.5% | 57 |
| stelo.PastFuture 2.3.2 | 3.4 | 13.9% | 28 |
| oog.melee.Capulet 1.2 | 3.4 | 13.9% | 33 |
| intruder.PrairieWolf 2.61 | 5.1 | 9.6% | 9 |
| tripphippy.Alice 1.1 | 6.8 | 8.1% | 5 |
| ntc.Opposite 1.5 | 6.9 | 7.7% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.3 | 7.5% | 6 |
| GarmBox.Anger 1.0 | 9.0 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 88.6 | 20 / 35 | 5359 |
| 2 | 1 | 66.4 | 78.6 | 14 / 35 | 4914 |
| 3 | 1 | 69.9 | 90.0 | 20 / 35 | 5566 |
| 4 | 1 | 69.9 | 86.8 | 21 / 35 | 5362 |
| 5 | 1 | 69.6 | 88.9 | 17 / 35 | 5599 |
| 6 | 1 | 67.8 | 85.0 | 20 / 35 | 4626 |
| 7 | 1 | 69.3 | 86.1 | 18 / 35 | 5511 |
| 8 | 1 | 67.7 | 79.6 | 13 / 35 | 5381 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 87 | 74% |
| oog.melee.Capulet 1.2 | 42 | 71% |
| stelo.PastFuture 2.3.2 | 36 | 67% |
| intruder.PrairieWolf 2.61 | 11 | 82% |
| tripphippy.Alice 1.1 | 11 | 91% |
| fowl3628800.LightningBolt 2.6.0 | 7 | 86% |

Hadur died in 137 of 280 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 42 | 31% | 102 |
| oog.melee.Capulet 1.2 | 32 | 23% | 66 |
| stelo.PastFuture 2.3.2 | 25 | 18% | 53 |
| intruder.PrairieWolf 2.61 | 17 | 12% | 26 |
| fowl3628800.LightningBolt 2.6.0 | 9 | 7% | 13 |
| tripphippy.Alice 1.1 | 7 | 5% | 13 |
| ntc.Opposite 1.5 | 3 | 2% | 4 |
| GarmBox.Anger 1.0 | 2 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 207326 melee ticks, 74031 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 47 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 57694 sent, 52078 reached their opponent, 9292 virtual hits (17.8% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 341 over 8 battles (42.6 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 82.1 | 108 / 280 | 2.61 | 17.4% | 37234 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.4 | 17.5% | 106 |
| hadur117.Hadur 3.27bb | 1.6 | 17.4% | 108 |
| gh.mini.Griezel 0.2 | 3.3 | 12.8% | 48 |
| spinnercat.micro.Tyger 0.1 | 4.4 | 10.8% | 6 |
| d414.nano.Quantum 1.0.0 | 4.4 | 11.2% | 9 |
| gh.nano.Grofvuil 0.2 | 6.1 | 8.6% | 4 |
| timmit.nano.TimDog 0.33 | 6.9 | 7.0% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 8.8 | 5.1% | 0 |
| fm.mammillarias 1.3 | 8.9 | 5.1% | 0 |
| tlp.ThreeLeggedPig 1 | 9.4 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 84.8 | 12 / 35 | 4869 |
| 2 | 1 | 69.2 | 86.7 | 19 / 35 | 5116 |
| 3 | 1 | 67.7 | 84.8 | 16 / 35 | 4789 |
| 4 | 2 | 66.6 | 81.6 | 13 / 35 | 4429 |
| 5 | 2 | 66.0 | 81.0 | 11 / 35 | 4360 |
| 6 | 2 | 65.7 | 78.4 | 11 / 35 | 4605 |
| 7 | 2 | 65.4 | 78.4 | 9 / 35 | 4529 |
| 8 | 1 | 67.2 | 81.6 | 17 / 35 | 4537 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 104 | 61% |
| gh.mini.Griezel 0.2 | 45 | 60% |
| d414.nano.Quantum 1.0.0 | 15 | 73% |
| spinnercat.micro.Tyger 0.1 | 6 | 67% |
| gh.nano.Grofvuil 0.2 | 2 | 50% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 172 of 280 rounds, at a mean tick of 813. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 77 | 45% | 129 |
| gh.mini.Griezel 0.2 | 40 | 23% | 73 |
| spinnercat.micro.Tyger 0.1 | 19 | 11% | 22 |
| d414.nano.Quantum 1.0.0 | 14 | 8% | 27 |
| timmit.nano.TimDog 0.33 | 7 | 4% | 10 |
| gh.nano.Grofvuil 0.2 | 6 | 3% | 8 |
| fm.mammillarias 1.3 | 4 | 2% | 4 |
| tlp.ThreeLeggedPig 1 | 3 | 2% | 5 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 195246 melee ticks, 50486 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 878 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 327 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 60951 sent, 54709 reached their opponent, 8947 virtual hits (16.4% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 364 over 8 battles (45.5 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 91.5 | 207 / 280 | 1.76 | 20.2% | 44515 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.2% | 207 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.6% | 42 |
| apc.botM 3.0 | 3.1 | 11.6% | 12 |
| lxx.ConceptA 0.8 | 4.4 | 10.0% | 4 |
| vjik.UnViolation 1.1 | 5.0 | 9.4% | 7 |
| bayen.UbaMicro 1.4 | 5.8 | 8.9% | 1 |
| panzer.Panzer 0.2 | 7.8 | 7.3% | 0 |
| yk.JahMicro 1.0 | 7.8 | 6.9% | 5 |
| conscience.Electron 1.3g | 8.4 | 6.5% | 2 |
| donjezza.Jezza 1.0 | 9.9 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 92.1 | 24 / 35 | 5467 |
| 2 | 1 | 70.0 | 90.8 | 28 / 35 | 5380 |
| 3 | 1 | 70.6 | 92.7 | 23 / 35 | 5861 |
| 4 | 1 | 70.0 | 92.7 | 25 / 35 | 5488 |
| 5 | 1 | 70.6 | 91.7 | 28 / 35 | 5647 |
| 6 | 1 | 70.2 | 89.8 | 25 / 35 | 5889 |
| 7 | 1 | 71.1 | 95.2 | 30 / 35 | 5361 |
| 8 | 1 | 68.8 | 87.0 | 24 / 35 | 5422 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 131 | 85% |
| apc.botM 3.0 | 36 | 97% |
| vjik.UnViolation 1.1 | 21 | 86% |
| lxx.ConceptA 0.8 | 20 | 85% |
| yk.JahMicro 1.0 | 11 | 82% |
| bayen.UbaMicro 1.4 | 8 | 100% |
| panzer.Panzer 0.2 | 4 | 100% |
| donjezza.Jezza 1.0 | 2 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 739. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 27 | 36% | 128 |
| apc.botM 3.0 | 11 | 14% | 44 |
| lxx.ConceptA 0.8 | 11 | 14% | 24 |
| vjik.UnViolation 1.1 | 10 | 13% | 38 |
| bayen.UbaMicro 1.4 | 5 | 7% | 14 |
| yk.JahMicro 1.0 | 5 | 7% | 13 |
| panzer.Panzer 0.2 | 4 | 5% | 9 |
| conscience.Electron 1.3g | 3 | 4% | 7 |
| donjezza.Jezza 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 159158 melee ticks, 66545 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 78 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 78 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 51918 sent, 45843 reached their opponent, 8729 virtual hits (19.0% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 408 over 8 battles (51.0 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 91.2 | 197 / 280 | 1.79 | 21.0% | 47724 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.0% | 197 |
| maribo.Quester 0.3 | 2.0 | 15.4% | 38 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.3 | 12.6% | 16 |
| gre.svman4.Leonidas 1.3.2 | 4.1 | 11.1% | 12 |
| labg.Cataclysm 2.05 | 4.6 | 10.5% | 11 |
| baal.nano.N 1.42 | 6.4 | 8.3% | 4 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.6 | 8.1% | 3 |
| zyx.micro.Ant 1.1 | 8.3 | 5.5% | 0 |
| sanja.First 0.1 | 8.8 | 5.1% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 88.3 | 22 / 35 | 5849 |
| 2 | 1 | 71.5 | 90.8 | 25 / 35 | 5859 |
| 3 | 1 | 71.6 | 91.4 | 24 / 35 | 5881 |
| 4 | 1 | 71.5 | 90.2 | 24 / 35 | 6029 |
| 5 | 1 | 72.0 | 92.4 | 23 / 35 | 5998 |
| 6 | 1 | 72.2 | 93.3 | 27 / 35 | 5909 |
| 7 | 1 | 73.5 | 96.2 | 28 / 35 | 6378 |
| 8 | 1 | 70.7 | 87.3 | 24 / 35 | 5821 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 84 | 87% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 52 | 85% |
| gre.svman4.Leonidas 1.3.2 | 40 | 98% |
| labg.Cataclysm 2.05 | 26 | 88% |
| kinsen.melee.Angsaichmophobia 1.8c | 11 | 82% |
| baal.nano.N 1.42 | 3 | 100% |
| zyx.micro.Ant 1.1 | 3 | 100% |
| sanja.First 0.1 | 3 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 930. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 27 | 32% | 92 |
| gre.svman4.Leonidas 1.3.2 | 16 | 19% | 47 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 13 | 15% | 67 |
| labg.Cataclysm 2.05 | 10 | 12% | 38 |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 12% | 14 |
| zyx.micro.Ant 1.1 | 4 | 5% | 7 |
| baal.nano.N 1.42 | 3 | 4% | 8 |
| sanja.First 0.1 | 1 | 1% | 3 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 217559 melee ticks, 76036 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 66954 sent, 60823 reached their opponent, 9451 virtual hits (15.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 306 over 8 battles (38.3 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.0 | 194 / 280 | 1.63 | 21.1% | 51240 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.1% | 194 |
| kid.Gladiator .7.2 | 2.4 | 15.3% | 27 |
| stelo.Spread 0.9 | 2.6 | 15.1% | 43 |
| jcs.Seth 1.8 | 4.3 | 11.1% | 15 |
| tcf.Reach 3 | 4.9 | 10.3% | 2 |
| cli.Dancer 1.1 | 5.9 | 9.1% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.5% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.5% | 0 |
| sample.VelociRobot 1.0 | 9.4 | 3.1% | 0 |
| sample.RamFire 1.0 | 9.6 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 93.7 | 23 / 35 | 6596 |
| 2 | 1 | 71.6 | 91.7 | 21 / 35 | 6185 |
| 3 | 1 | 71.9 | 91.7 | 23 / 35 | 6484 |
| 4 | 1 | 71.7 | 91.4 | 25 / 35 | 6058 |
| 5 | 1 | 73.2 | 97.1 | 29 / 35 | 6537 |
| 6 | 1 | 72.2 | 91.7 | 23 / 35 | 6553 |
| 7 | 1 | 73.3 | 96.2 | 26 / 35 | 6561 |
| 8 | 1 | 71.7 | 90.2 | 24 / 35 | 6266 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 98 | 81% |
| kid.Gladiator .7.2 | 90 | 84% |
| jcs.Seth 1.8 | 31 | 84% |
| tcf.Reach 3 | 9 | 100% |
| cli.Dancer 1.1 | 2 | 100% |
| ratosh.Wesco 1.4 | 1 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 1037. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 35 | 40% | 107 |
| kid.Gladiator .7.2 | 29 | 33% | 90 |
| jcs.Seth 1.8 | 14 | 16% | 44 |
| tcf.Reach 3 | 3 | 3% | 23 |
| ratosh.Wesco 1.4 | 2 | 2% | 5 |
| cli.Dancer 1.1 | 1 | 1% | 8 |
| sample.VelociRobot 1.0 | 1 | 1% | 2 |
| sample.RamFire 1.0 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 214350 melee ticks, 113320 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63525 sent, 57399 reached their opponent, 9822 virtual hits (17.1% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 282 over 8 battles (35.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.2 | 85.2 | 101 / 280 | 2.34 | 17.4% | 35356 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.1 | 18.7% | 155 |
| hadur117.Hadur 3.27bb | 1.9 | 17.4% | 101 |
| gh.mini.Gruwel 0.9 | 3.9 | 12.1% | 16 |
| rz.HawkOnFire 0.1 | 4.0 | 12.0% | 1 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.1 | 11.9% | 9 |
| wit.Chuliath 1.0 | 6.5 | 6.5% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.5 | 5.9% | 0 |
| myl.nano.KomoriNinja 1.1 | 7.6 | 5.9% | 0 |
| stelo.MyAgileRobot 0.2 | 9.0 | 4.9% | 0 |
| dans.Cinnamon 1.2 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.6 | 85.7 | 12 / 35 | 4589 |
| 2 | 2 | 66.2 | 82.2 | 13 / 35 | 4221 |
| 3 | 1 | 68.4 | 89.8 | 16 / 35 | 4384 |
| 4 | 2 | 68.0 | 88.3 | 14 / 35 | 4441 |
| 5 | 2 | 66.9 | 83.2 | 12 / 35 | 4433 |
| 6 | 2 | 66.9 | 83.8 | 12 / 35 | 4516 |
| 7 | 2 | 67.3 | 87.0 | 11 / 35 | 4347 |
| 8 | 2 | 66.1 | 81.3 | 11 / 35 | 4425 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 132 | 42% |
| gh.mini.Gruwel 0.9 | 23 | 70% |
| rz.HawkOnFire 0.1 | 18 | 100% |
| dmh.robocode.robot.BlackDeath 9.2 | 12 | 83% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 180 of 280 rounds, at a mean tick of 1031. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 109 | 61% | 165 |
| gh.mini.Gruwel 0.9 | 30 | 17% | 47 |
| dmh.robocode.robot.BlackDeath 9.2 | 22 | 12% | 35 |
| rz.HawkOnFire 0.1 | 13 | 7% | 26 |
| myl.nano.KomoriNinja 1.1 | 2 | 1% | 3 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 1 |
| wit.Chuliath 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 187894 melee ticks, 120341 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55359 sent, 49004 reached their opponent, 7283 virtual hits (14.9% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 399 over 8 battles (49.9 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.8 | 95.6 | 242 / 280 | 1.39 | 23.0% | 55886 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 23.0% | 242 |
| alpha.RainingFire 1.0 | 2.6 | 12.0% | 15 |
| bzdp.Pansy 2.1 | 3.3 | 11.6% | 6 |
| bvh.micro.Freya 0.3 | 3.9 | 11.3% | 4 |
| mz.Cork 0.1 | 4.9 | 10.9% | 5 |
| m3thos.Eva02 0.7.1 | 5.8 | 9.8% | 3 |
| bvh.mini.Fenrir 0.39 | 6.6 | 9.1% | 3 |
| dl.BetterWalls 1.0 | 8.1 | 4.9% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.1 | 3.9% | 0 |
| sample.MyFirstRobot 1.0 | 9.8 | 3.5% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 97.8 | 33 / 35 | 6858 |
| 2 | 1 | 73.9 | 97.8 | 33 / 35 | 6729 |
| 3 | 1 | 74.4 | 97.8 | 32 / 35 | 7110 |
| 4 | 1 | 74.5 | 96.2 | 32 / 35 | 7365 |
| 5 | 1 | 72.8 | 93.3 | 28 / 35 | 6494 |
| 6 | 1 | 73.5 | 94.0 | 27 / 35 | 7253 |
| 7 | 1 | 73.4 | 93.0 | 29 / 35 | 7163 |
| 8 | 1 | 73.3 | 95.2 | 28 / 35 | 6914 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.micro.Freya 0.3 | 67 | 97% |
| bzdp.Pansy 2.1 | 52 | 98% |
| mz.Cork 0.1 | 48 | 96% |
| alpha.RainingFire 1.0 | 42 | 88% |
| m3thos.Eva02 0.7.1 | 27 | 93% |
| bvh.mini.Fenrir 0.39 | 17 | 100% |
| sample.MyFirstRobot 1.0 | 1 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 783. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 13 | 34% | 53 |
| bvh.mini.Fenrir 0.39 | 8 | 21% | 20 |
| bzdp.Pansy 2.1 | 5 | 13% | 58 |
| mz.Cork 0.1 | 4 | 11% | 53 |
| bvh.micro.Freya 0.3 | 4 | 11% | 47 |
| m3thos.Eva02 0.7.1 | 4 | 11% | 41 |
| dl.BetterWalls 1.0 | 0 | 0% | 5 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 2 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 186695 melee ticks, 62178 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 1.

Targeting waves (266 rounds): 60350 sent, 54260 reached their opponent, 11281 virtual hits (20.8% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 401 over 8 battles (50.1 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 92.7 | 238 / 280 | 1.66 | 20.9% | 51829 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.9% | 238 |
| com.syncleus.robocode.Dreadnaught 0.1 | 2.3 | 11.2% | 7 |
| germ.TheMind .2 | 3.0 | 10.4% | 6 |
| EBBU.Sim2 1.02 | 5.3 | 9.1% | 4 |
| agrach.Dalek 1.0 | 5.5 | 9.3% | 8 |
| lmk.ACPFinal 0.1 | 6.1 | 8.2% | 9 |
| stelo.UntouchableNano 1.3 | 6.5 | 8.5% | 3 |
| mn.nano.perceptual.Impact 1.3.0 | 7.3 | 8.1% | 3 |
| mb.Beast 0.1 | 8.4 | 7.6% | 2 |
| skm.Ryubot 1.0 | 9.8 | 6.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 95.9 | 32 / 35 | 6333 |
| 2 | 1 | 71.5 | 94.0 | 31 / 35 | 7005 |
| 3 | 1 | 70.9 | 94.0 | 31 / 35 | 6303 |
| 4 | 1 | 68.8 | 85.4 | 27 / 35 | 6365 |
| 5 | 1 | 68.1 | 85.7 | 24 / 35 | 5896 |
| 6 | 1 | 72.2 | 98.7 | 32 / 35 | 7003 |
| 7 | 1 | 69.9 | 91.1 | 29 / 35 | 6357 |
| 8 | 1 | 71.4 | 96.5 | 32 / 35 | 6567 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| germ.TheMind .2 | 44 | 98% |
| stelo.UntouchableNano 1.3 | 41 | 98% |
| agrach.Dalek 1.0 | 41 | 98% |
| com.syncleus.robocode.Dreadnaught 0.1 | 36 | 100% |
| lmk.ACPFinal 0.1 | 26 | 96% |
| EBBU.Sim2 1.02 | 24 | 96% |
| mb.Beast 0.1 | 19 | 100% |
| skm.Ryubot 1.0 | 11 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 1 | 100% |

Hadur died in 44 of 280 rounds, at a mean tick of 432. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 11 | 25% | 17 |
| agrach.Dalek 1.0 | 6 | 14% | 60 |
| com.syncleus.robocode.Dreadnaught 0.1 | 6 | 14% | 46 |
| stelo.UntouchableNano 1.3 | 5 | 11% | 39 |
| germ.TheMind .2 | 5 | 11% | 29 |
| lmk.ACPFinal 0.1 | 5 | 11% | 24 |
| mb.Beast 0.1 | 4 | 9% | 20 |
| EBBU.Sim2 1.02 | 1 | 2% | 37 |
| skm.Ryubot 1.0 | 1 | 2% | 5 |

Posture (Hadur's M records, 264 rounds): 126726 melee ticks, 28360 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 40658 sent, 34828 reached their opponent, 9925 virtual hits (28.5% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 347 over 8 battles (43.4 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 91.5 | 197 / 280 | 1.76 | 20.7% | 48111 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.7% | 197 |
| justin.Mallais 14.0 | 2.0 | 15.3% | 44 |
| bvh.mini.Freya 0.55 | 3.1 | 12.6% | 12 |
| bts.mega.Gnarly 1.4 | 4.3 | 10.9% | 14 |
| kdf.KoulDestroyer 1.0 | 5.3 | 10.0% | 5 |
| cs.Wren 1.0 | 5.4 | 10.1% | 6 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.1 | 6.9% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.9 | 5.7% | 1 |
| matt.UnderDark3 2.4.34 | 9.1 | 4.2% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 90.8 | 24 / 35 | 5837 |
| 2 | 1 | 71.1 | 88.9 | 26 / 35 | 5996 |
| 3 | 1 | 72.8 | 94.9 | 30 / 35 | 6244 |
| 4 | 1 | 69.7 | 87.6 | 22 / 35 | 5621 |
| 5 | 1 | 72.6 | 95.2 | 28 / 35 | 6174 |
| 6 | 1 | 71.6 | 92.1 | 26 / 35 | 6296 |
| 7 | 1 | 70.1 | 88.6 | 18 / 35 | 6026 |
| 8 | 1 | 71.6 | 94.3 | 23 / 35 | 5917 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 122 | 86% |
| bvh.mini.Freya 0.55 | 43 | 81% |
| bts.mega.Gnarly 1.4 | 33 | 82% |
| kdf.KoulDestroyer 1.0 | 22 | 91% |
| cs.Wren 1.0 | 11 | 82% |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 50% |

Hadur died in 83 of 280 rounds, at a mean tick of 780. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 26 | 31% | 127 |
| bts.mega.Gnarly 1.4 | 20 | 24% | 49 |
| bvh.mini.Freya 0.55 | 14 | 17% | 42 |
| kdf.KoulDestroyer 1.0 | 11 | 13% | 21 |
| cs.Wren 1.0 | 4 | 5% | 17 |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 4% | 9 |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 4% | 7 |
| matt.UnderDark3 2.4.34 | 2 | 2% | 5 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 179328 melee ticks, 60233 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 67 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55652 sent, 49194 reached their opponent, 9856 virtual hits (20.0% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 307 over 8 battles (38.4 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 96.1 | 232 / 280 | 1.31 | 25.0% | 55556 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 25.0% | 232 |
| bvh.fry.Freya 0.82 | 2.0 | 16.3% | 11 |
| az.Ololobot 0.2.4 | 3.0 | 13.6% | 36 |
| winamp32.micro.MicroMacro 1.0 | 4.4 | 9.2% | 1 |
| gimp.GimpBot 0.1 | 4.9 | 8.8% | 0 |
| apollokidd.ApolloKidd 0.9 | 6.1 | 8.3% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.9 | 7.2% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.1 | 6.2% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 92.9 | 27 / 35 | 6463 |
| 2 | 1 | 74.3 | 98.2 | 33 / 35 | 7224 |
| 3 | 1 | 74.4 | 97.1 | 31 / 35 | 7489 |
| 4 | 1 | 73.4 | 95.7 | 27 / 35 | 6774 |
| 5 | 1 | 73.1 | 97.1 | 28 / 35 | 6417 |
| 6 | 1 | 73.4 | 96.1 | 27 / 35 | 6978 |
| 7 | 1 | 73.8 | 96.8 | 29 / 35 | 7239 |
| 8 | 1 | 73.2 | 94.6 | 30 / 35 | 6972 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 123 | 93% |
| az.Ololobot 0.2.4 | 111 | 82% |
| winamp32.micro.MicroMacro 1.0 | 15 | 93% |
| gimp.GimpBot 0.1 | 7 | 100% |
| apollokidd.ApolloKidd 0.9 | 2 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 2 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |

Hadur died in 48 of 280 rounds, at a mean tick of 1152. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 27 | 56% | 136 |
| bvh.fry.Freya 0.82 | 18 | 38% | 95 |
| winamp32.micro.MicroMacro 1.0 | 2 | 4% | 23 |
| stelo.SoRobotNanoMelee 1.2 | 1 | 2% | 6 |
| gimp.GimpBot 0.1 | 0 | 0% | 11 |
| apollokidd.ApolloKidd 0.9 | 0 | 0% | 5 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 3 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 194485 melee ticks, 123397 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55437 sent, 50059 reached their opponent, 9853 virtual hits (19.7% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 351 over 8 battles (43.9 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 93.3 | 215 / 280 | 1.60 | 22.2% | 54312 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.2% | 215 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.2% | 29 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 12.3% | 12 |
| mz.AntiGrav 1.0 | 4.5 | 10.8% | 4 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.5% | 9 |
| alpha.BlackIce 1.0 | 6.1 | 9.2% | 3 |
| stelo.Randomness 1.0 | 6.5 | 8.6% | 7 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.1% | 1 |
| testantiswapgun.AntiSwap 1.0 | 9.3 | 3.4% | 0 |
| sample.Corners 1.0 | 9.8 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 90.8 | 29 / 35 | 6783 |
| 2 | 1 | 74.0 | 96.2 | 29 / 35 | 6917 |
| 3 | 1 | 73.4 | 94.0 | 26 / 35 | 6939 |
| 4 | 1 | 72.1 | 91.1 | 25 / 35 | 6396 |
| 5 | 1 | 72.4 | 93.0 | 22 / 35 | 6607 |
| 6 | 1 | 72.4 | 90.5 | 27 / 35 | 6719 |
| 7 | 1 | 74.1 | 94.9 | 29 / 35 | 7188 |
| 8 | 1 | 73.6 | 96.2 | 28 / 35 | 6763 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 99 | 90% |
| kano.gamma.KanoGamma 1.8 | 56 | 95% |
| mz.AntiGrav 1.0 | 31 | 97% |
| Polkwane.SmashMelee 1.0 | 26 | 85% |
| stelo.Randomness 1.0 | 12 | 83% |
| alpha.BlackIce 1.0 | 8 | 100% |
| amk.superstrike.SuperStrike 0.3 | 2 | 100% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 818. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 23 | 35% | 77 |
| Polkwane.SmashMelee 1.0 | 15 | 23% | 43 |
| kano.gamma.KanoGamma 1.8 | 7 | 11% | 69 |
| mz.AntiGrav 1.0 | 5 | 8% | 35 |
| stelo.Randomness 1.0 | 5 | 8% | 29 |
| alpha.BlackIce 1.0 | 5 | 8% | 16 |
| amk.superstrike.SuperStrike 0.3 | 5 | 8% | 9 |

Posture (Hadur's M records, 265 rounds): 193036 melee ticks, 52421 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 97 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 60306 sent, 54091 reached their opponent, 11294 virtual hits (20.9% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 274 over 8 battles (34.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 90.3 | 188 / 280 | 1.88 | 20.1% | 43697 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 20.1% | 188 |
| eem.EvBotNG v12.8 | 2.0 | 15.0% | 56 |
| ary.Swarm 1.1 | 3.3 | 12.9% | 12 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.5% | 10 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 11.2% | 12 |
| shrub.Silver v048 | 6.0 | 8.9% | 2 |
| zyx.nano.Ant 1.1 | 7.0 | 7.3% | 0 |
| stelo.Mirror 1.1 | 8.4 | 5.0% | 0 |
| jsal.Jsalbot 1.0 | 8.6 | 4.9% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.5 | 21 / 35 | 5250 |
| 2 | 1 | 70.2 | 87.6 | 23 / 35 | 5207 |
| 3 | 1 | 71.0 | 91.1 | 22 / 35 | 5473 |
| 4 | 1 | 70.5 | 88.6 | 24 / 35 | 5414 |
| 5 | 1 | 71.4 | 90.5 | 26 / 35 | 5816 |
| 6 | 1 | 72.5 | 94.3 | 27 / 35 | 6125 |
| 7 | 1 | 71.1 | 92.4 | 25 / 35 | 5572 |
| 8 | 1 | 69.2 | 87.3 | 20 / 35 | 4840 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 108 | 75% |
| lessonz.robocode.Oz 0.5.0 | 45 | 93% |
| ary.Swarm 1.1 | 39 | 100% |
| simonton.nano.MeleeSeed 1.8 | 20 | 95% |
| shrub.Silver v048 | 7 | 71% |
| stelo.Mirror 1.1 | 2 | 100% |

Hadur died in 92 of 280 rounds, at a mean tick of 884. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 42 | 46% | 119 |
| lessonz.robocode.Oz 0.5.0 | 18 | 20% | 55 |
| ary.Swarm 1.1 | 14 | 15% | 54 |
| simonton.nano.MeleeSeed 1.8 | 12 | 13% | 32 |
| shrub.Silver v048 | 4 | 4% | 9 |
| stelo.Mirror 1.1 | 2 | 2% | 4 |
| jsal.Jsalbot 1.0 | 0 | 0% | 3 |
| acogdev.alpha 0.2 | 0 | 0% | 2 |
| zyx.nano.Ant 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 195089 melee ticks, 97961 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 80 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 61143 sent, 54825 reached their opponent, 8587 virtual hits (15.7% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 331 over 8 battles (41.4 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.0 | 243 / 280 | 1.36 | 22.8% | 59535 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.8% | 243 |
| wompi.Wallaby 5.1 | 2.0 | 14.7% | 18 |
| maribo.mini.MiniQuester 0.1 | 3.0 | 13.6% | 9 |
| ara.Shera 0.88 | 4.0 | 11.6% | 9 |
| amz.NanoClone 1.41 | 5.0 | 8.6% | 0 |
| dsw.StaticD 1.0 | 7.0 | 6.5% | 1 |
| maribo.IotaCT 1.1 | 7.3 | 6.4% | 0 |
| stelo.MirrorMicro 1.0 | 7.5 | 6.0% | 0 |
| mme.NikeEnhanced 2.0 | 8.4 | 5.6% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.9 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.6 | 30 / 35 | 7212 |
| 2 | 1 | 74.3 | 97.5 | 31 / 35 | 7703 |
| 3 | 1 | 73.2 | 94.0 | 30 / 35 | 7277 |
| 4 | 1 | 74.1 | 97.8 | 32 / 35 | 7539 |
| 5 | 1 | 74.1 | 96.5 | 29 / 35 | 7738 |
| 6 | 1 | 74.2 | 98.1 | 31 / 35 | 7844 |
| 7 | 1 | 72.0 | 91.1 | 27 / 35 | 6987 |
| 8 | 1 | 74.0 | 98.1 | 33 / 35 | 7235 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 130 | 98% |
| maribo.mini.MiniQuester 0.1 | 88 | 98% |
| ara.Shera 0.88 | 21 | 76% |
| dsw.StaticD 1.0 | 10 | 100% |
| stelo.MirrorMicro 1.0 | 1 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |

Hadur died in 37 of 280 rounds, at a mean tick of 806. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 16 | 43% | 43 |
| wompi.Wallaby 5.1 | 10 | 27% | 124 |
| maribo.mini.MiniQuester 0.1 | 8 | 22% | 84 |
| dsw.StaticD 1.0 | 1 | 3% | 15 |
| stelo.MirrorMicro 1.0 | 1 | 3% | 6 |
| amz.NanoClone 1.41 | 1 | 3% | 4 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |
| maribo.IotaCT 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 200960 melee ticks, 73052 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60994 sent, 55015 reached their opponent, 11992 virtual hits (21.8% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 298 over 8 battles (37.3 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 84.4 | 88 / 280 | 2.40 | 18.1% | 42351 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.5% | 156 |
| hadur117.Hadur 3.27bb | 1.9 | 18.1% | 88 |
| brainfade.melee.Dusk 0.44 | 3.0 | 12.6% | 22 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.6% | 9 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.6% | 2 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.1% | 2 |
| jab.DiamondStealer 5 | 7.3 | 7.5% | 0 |
| mz.NanoGod 2.02 | 7.8 | 7.3% | 1 |
| cvt.Firsty 1.0 | 9.0 | 3.4% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.7 | 81.6 | 14 / 35 | 5209 |
| 2 | 2 | 68.7 | 85.1 | 9 / 35 | 4961 |
| 3 | 2 | 67.7 | 81.0 | 6 / 35 | 4959 |
| 4 | 2 | 68.6 | 83.8 | 8 / 35 | 5373 |
| 5 | 2 | 70.2 | 87.9 | 12 / 35 | 5582 |
| 6 | 2 | 70.2 | 86.7 | 12 / 35 | 5605 |
| 7 | 2 | 68.4 | 83.2 | 11 / 35 | 5117 |
| 8 | 1 | 69.9 | 86.0 | 16 / 35 | 5545 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 134 | 37% |
| brainfade.melee.Dusk 0.44 | 27 | 78% |
| dummy.micro.Sparrow 2.5 | 14 | 71% |
| Krabb.akim2.Akim2 1.1b | 5 | 60% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 80% |

Hadur died in 192 of 280 rounds, at a mean tick of 1469. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 108 | 56% | 161 |
| brainfade.melee.Dusk 0.44 | 37 | 19% | 59 |
| wcsv.melee.EngineerMelee 0.1 | 18 | 9% | 19 |
| dummy.micro.Sparrow 2.5 | 14 | 7% | 24 |
| jab.DiamondStealer 5 | 6 | 3% | 6 |
| mz.NanoGod 2.02 | 5 | 3% | 5 |
| Krabb.akim2.Akim2 1.1b | 4 | 2% | 6 |

Posture (Hadur's M records, 267 rounds): 199859 melee ticks, 199023 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 2.

Targeting waves (267 rounds): 60486 sent, 54073 reached their opponent, 9138 virtual hits (16.9% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 420 over 8 battles (52.5 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 95.4 | 219 / 280 | 1.42 | 22.6% | 56253 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 22.6% | 219 |
| stelo.Liblix 0.3.1 | 2.4 | 14.9% | 41 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.6% | 17 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.1 | 9.0% | 0 |
| wompi.Quokka 1.6 | 5.9 | 7.8% | 2 |
| jwirde.Gort 2.0 | 6.3 | 7.5% | 1 |
| disan.Chair 2.2.0 | 6.5 | 7.5% | 0 |
| stf.PanzerGeneral 0.1 | 7.4 | 6.7% | 0 |
| sample.Crazy 1.0 | 9.4 | 4.7% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 95.9 | 28 / 35 | 7436 |
| 2 | 1 | 73.8 | 96.5 | 27 / 35 | 7279 |
| 3 | 1 | 74.0 | 96.8 | 29 / 35 | 7439 |
| 4 | 1 | 73.0 | 95.6 | 29 / 35 | 6580 |
| 5 | 1 | 73.7 | 97.1 | 29 / 35 | 7106 |
| 6 | 1 | 72.7 | 93.3 | 25 / 35 | 6886 |
| 7 | 1 | 72.7 | 92.7 | 26 / 35 | 6753 |
| 8 | 1 | 72.5 | 94.9 | 26 / 35 | 6774 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 116 | 86% |
| tzu.TheArtOfWar 1.2 | 109 | 89% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 7 | 100% |
| disan.Chair 2.2.0 | 6 | 100% |
| stf.PanzerGeneral 0.1 | 4 | 100% |
| sample.Crazy 1.0 | 2 | 100% |
| jwirde.Gort 2.0 | 2 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |

Hadur died in 61 of 280 rounds, at a mean tick of 937. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 30 | 49% | 130 |
| tzu.TheArtOfWar 1.2 | 17 | 28% | 90 |
| disan.Chair 2.2.0 | 4 | 7% | 12 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 5% | 14 |
| jwirde.Gort 2.0 | 3 | 5% | 10 |
| wompi.Quokka 1.6 | 2 | 3% | 7 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 8 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 5 |
| sample.Crazy 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 199353 melee ticks, 67381 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 62 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64389 sent, 58448 reached their opponent, 11806 virtual hits (20.2% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 343 over 8 battles (42.9 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 90.3 | 164 / 280 | 1.88 | 21.2% | 52813 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.0 | 21.2% | 164 |
| jje.BagPuss 1.2 | 2.1 | 12.8% | 15 |
| eem.IWillFireNoBullet v2.8 | 3.4 | 11.1% | 78 |
| myl.nano.Graviton 1.10 | 4.3 | 10.7% | 3 |
| sul.Lunar 1.1 | 4.3 | 10.8% | 15 |
| pez.mini.ChironexFleckeri 0.5 | 6.8 | 8.6% | 3 |
| fm.claire 1.7 | 7.0 | 8.1% | 0 |
| hvilela.HVilela 0.9 | 7.3 | 8.3% | 0 |
| wit.Deep7 2.0 | 9.3 | 4.7% | 2 |
| abud.ThirdRobo 1.0 | 9.8 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 89.5 | 22 / 35 | 6241 |
| 2 | 1 | 71.6 | 91.4 | 22 / 35 | 6332 |
| 3 | 1 | 72.2 | 92.7 | 23 / 35 | 6934 |
| 4 | 1 | 72.3 | 91.4 | 23 / 35 | 7124 |
| 5 | 1 | 70.0 | 86.3 | 16 / 35 | 6244 |
| 6 | 1 | 71.5 | 90.2 | 18 / 35 | 6806 |
| 7 | 1 | 71.0 | 88.3 | 18 / 35 | 6706 |
| 8 | 1 | 71.7 | 92.4 | 22 / 35 | 6426 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 81 | 43% |
| jje.BagPuss 1.2 | 55 | 85% |
| myl.nano.Graviton 1.10 | 33 | 94% |
| sul.Lunar 1.1 | 30 | 93% |
| pez.mini.ChironexFleckeri 0.5 | 18 | 89% |
| fm.claire 1.7 | 5 | 100% |
| wit.Deep7 2.0 | 1 | 100% |
| abud.ThirdRobo 1.0 | 1 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 1458. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 52 | 44% | 0 |
| jje.BagPuss 1.2 | 25 | 21% | 96 |
| myl.nano.Graviton 1.10 | 13 | 11% | 54 |
| pez.mini.ChironexFleckeri 0.5 | 12 | 10% | 39 |
| sul.Lunar 1.1 | 5 | 4% | 56 |
| fm.claire 1.7 | 5 | 4% | 15 |
| hvilela.HVilela 0.9 | 3 | 3% | 11 |
| wit.Deep7 2.0 | 1 | 1% | 7 |
| abud.ThirdRobo 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 264 rounds): 236798 melee ticks, 103954 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 86 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 70966 sent, 65051 reached their opponent, 10620 virtual hits (16.3% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 305 over 8 battles (38.1 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 87.1 | 116 / 280 | 2.16 | 18.1% | 40209 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27bb | 1.1 | 18.1% | 116 |
| kc.mini.Mirage 0.2 | 2.4 | 16.6% | 67 |
| rsalesc.melee.Medina 0.4.5 | 2.5 | 16.1% | 85 |
| mz.MicroSheep 1.0 | 4.4 | 10.3% | 0 |
| cx.Princess 1.0 | 5.1 | 9.8% | 11 |
| sadoner.killer 0.2 | 5.6 | 9.0% | 0 |
| arthord.NanoSatanMelee Beta | 6.9 | 7.6% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.8 | 4.6% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 85.7 | 15 / 35 | 4837 |
| 2 | 1 | 67.9 | 84.4 | 15 / 35 | 4930 |
| 3 | 2 | 67.0 | 84.1 | 11 / 35 | 4575 |
| 4 | 1 | 69.5 | 90.5 | 15 / 35 | 5486 |
| 5 | 1 | 68.9 | 87.6 | 16 / 35 | 5259 |
| 6 | 1 | 68.1 | 86.3 | 12 / 35 | 4942 |
| 7 | 1 | 68.9 | 88.9 | 16 / 35 | 5088 |
| 8 | 1 | 69.0 | 88.9 | 16 / 35 | 5092 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 110 | 72% |
| rsalesc.melee.Medina 0.4.5 | 55 | 35% |
| mz.MicroSheep 1.0 | 8 | 100% |
| cx.Princess 1.0 | 7 | 29% |
| arthord.NanoSatanMelee Beta | 5 | 100% |
| sadoner.killer 0.2 | 3 | 100% |

Hadur died in 164 of 280 rounds, at a mean tick of 1088. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 66 | 40% | 141 |
| rsalesc.melee.Medina 0.4.5 | 64 | 39% | 90 |
| cx.Princess 1.0 | 14 | 9% | 17 |
| sadoner.killer 0.2 | 8 | 5% | 10 |
| arthord.NanoSatanMelee Beta | 7 | 4% | 12 |
| mz.MicroSheep 1.0 | 4 | 2% | 9 |
| kurios.DOSexe .9a | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 197288 melee ticks, 111047 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55687 sent, 49424 reached their opponent, 7704 virtual hits (15.6% of those reached).

