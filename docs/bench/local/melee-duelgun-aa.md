# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.8 | 165 / 280 | 1.74 | 20.3% | 51877 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 20.3% | 165 |
| voidious.Diamond 1.8.28 | 1.9 | 18.3% | 93 |
| sgp.JollyNinja 3.53 | 3.4 | 11.3% | 18 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.2% | 4 |
| lorneswork.Predator 1.0 | 5.5 | 9.6% | 1 |
| mz.MicroGodMelee 1 | 5.5 | 9.2% | 1 |
| adt.Ar2 1.0 | 6.9 | 7.6% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.3% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 9.9 | 3.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 87.6 | 18 / 35 | 6380 |
| 2 | 1 | 71.4 | 94.3 | 23 / 35 | 6162 |
| 3 | 1 | 72.5 | 93.7 | 26 / 35 | 6796 |
| 4 | 2 | 69.1 | 87.9 | 14 / 35 | 5833 |
| 5 | 1 | 70.6 | 91.7 | 20 / 35 | 6279 |
| 6 | 1 | 72.2 | 94.3 | 22 / 35 | 7005 |
| 7 | 1 | 71.5 | 91.1 | 20 / 35 | 6858 |
| 8 | 1 | 71.7 | 94.0 | 22 / 35 | 6564 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 184 | 66% |
| sgp.JollyNinja 3.53 | 28 | 75% |
| simonton.nano.WeekendObsession_Melee 1.0 | 10 | 90% |
| lorneswork.Predator 1.0 | 8 | 88% |
| mz.MicroGodMelee 1 | 4 | 100% |
| adt.Ar2 1.0 | 2 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 117 of 280 rounds, at a mean tick of 1399. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 72 | 62% | 198 |
| simonton.nano.WeekendObsession_Melee 1.0 | 16 | 14% | 24 |
| sgp.JollyNinja 3.53 | 12 | 10% | 27 |
| adt.Ar2 1.0 | 6 | 5% | 10 |
| mz.MicroGodMelee 1 | 4 | 3% | 12 |
| lorneswork.Predator 1.0 | 4 | 3% | 8 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 179371 melee ticks, 340099 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 82 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55230 sent, 48880 reached their opponent, 10086 virtual hits (20.6% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 313 over 8 battles (39.1 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 88.4 | 180 / 280 | 2.04 | 20.5% | 50698 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.5% | 180 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 13.7% | 40 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.4 | 12.4% | 20 |
| lrem.micro.SpikeSoldier 0.4 | 3.9 | 11.4% | 5 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.8 | 9.8% | 8 |
| Noran.BitchingElk 0.054 | 6.6 | 8.1% | 13 |
| fnc.bandit.Bandit 5.2.0 | 6.9 | 8.1% | 0 |
| sch.Simone 0.3d | 7.5 | 7.5% | 10 |
| stelo.PatternRobot 1.0 | 9.0 | 5.0% | 3 |
| fullsail.SweetTea 1.1 | 10.0 | 3.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 91.4 | 24 / 35 | 6726 |
| 2 | 1 | 71.3 | 89.5 | 25 / 35 | 6131 |
| 3 | 1 | 70.7 | 86.3 | 23 / 35 | 6449 |
| 4 | 1 | 70.3 | 87.9 | 24 / 35 | 5955 |
| 5 | 1 | 69.4 | 84.8 | 19 / 35 | 6023 |
| 6 | 1 | 71.9 | 91.1 | 24 / 35 | 6667 |
| 7 | 1 | 70.1 | 86.3 | 21 / 35 | 6252 |
| 8 | 1 | 70.9 | 89.8 | 20 / 35 | 6495 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 77 | 79% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 46 | 80% |
| com.cohesiva.robocode.ManOwaR 1.0 | 26 | 100% |
| Noran.BitchingElk 0.054 | 23 | 78% |
| lrem.micro.SpikeSoldier 0.4 | 21 | 90% |
| sch.Simone 0.3d | 12 | 67% |
| fnc.bandit.Bandit 5.2.0 | 7 | 100% |
| stelo.PatternRobot 1.0 | 4 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 873. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 32 | 32% | 85 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 26 | 26% | 74 |
| lrem.micro.SpikeSoldier 0.4 | 11 | 11% | 20 |
| sch.Simone 0.3d | 8 | 8% | 14 |
| Noran.BitchingElk 0.054 | 7 | 7% | 28 |
| fnc.bandit.Bandit 5.2.0 | 7 | 7% | 14 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6 | 6% | 36 |
| stelo.PatternRobot 1.0 | 3 | 3% | 7 |
| fullsail.SweetTea 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 264 rounds): 210777 melee ticks, 56011 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 72 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 71728 sent, 65753 reached their opponent, 11724 virtual hits (17.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 93.8 | 242 / 280 | 1.56 | 22.6% | 64536 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.6% | 242 |
| radnor.DoctorBob 1.42 | 2.3 | 13.5% | 11 |
| vuen.Cake 2.51 | 3.1 | 12.6% | 16 |
| kawigi.nano.Lib 1.0 | 3.6 | 12.4% | 10 |
| urdos.URDOS 1.3 | 5.5 | 7.8% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 7.4 | 6.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.6 | 6.2% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 8.9 | 5.5% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.6 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 96.2 | 31 / 35 | 8151 |
| 2 | 1 | 73.8 | 94.9 | 33 / 35 | 8350 |
| 3 | 1 | 74.2 | 98.1 | 33 / 35 | 8167 |
| 4 | 1 | 71.4 | 87.6 | 26 / 35 | 7655 |
| 5 | 1 | 73.3 | 93.7 | 31 / 35 | 8057 |
| 6 | 1 | 72.9 | 92.7 | 30 / 35 | 7919 |
| 7 | 1 | 72.4 | 92.1 | 27 / 35 | 7945 |
| 8 | 1 | 73.6 | 94.9 | 31 / 35 | 8292 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 114 | 93% |
| radnor.DoctorBob 1.42 | 98 | 98% |
| kawigi.nano.Lib 1.0 | 32 | 100% |
| oa.weak.FlyMk1 0.1 | 5 | 100% |
| adt.Ar1 2.1 | 1 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 541. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 11 | 29% | 111 |
| radnor.DoctorBob 1.42 | 9 | 24% | 88 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9 | 24% | 10 |
| urdos.URDOS 1.3 | 4 | 11% | 7 |
| ghent.ArthurPanzergon 1.0.0 | 2 | 5% | 6 |
| adt.Ar1 2.1 | 2 | 5% | 4 |
| kawigi.nano.Lib 1.0 | 1 | 3% | 34 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 10 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 150584 melee ticks, 47241 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 45094 sent, 38766 reached their opponent, 11938 virtual hits (30.8% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 170 over 8 battles (21.3 per battle, most in one battle 27). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.4 | 107 / 280 | 1.95 | 19.9% | 55682 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.3 | 21.0% | 157 |
| hadur117.Hadur 3.27.1aa | 1.8 | 19.9% | 107 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.2% | 11 |
| TNT.TNT 0.99.1 | 4.1 | 10.7% | 5 |
| josago.Jorgito 0.16 | 4.9 | 9.3% | 0 |
| css.Delitioner 0.11 | 6.3 | 6.8% | 0 |
| tj.zombie1n 1.0.1 | 7.1 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.5% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.8% | 2 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 90.5 | 16 / 35 | 7029 |
| 2 | 2 | 71.0 | 90.2 | 11 / 35 | 6878 |
| 3 | 2 | 70.5 | 87.9 | 13 / 35 | 6803 |
| 4 | 2 | 69.7 | 85.7 | 9 / 35 | 6592 |
| 5 | 2 | 71.7 | 89.2 | 14 / 35 | 7210 |
| 6 | 2 | 71.1 | 89.8 | 11 / 35 | 7022 |
| 7 | 1 | 72.0 | 91.7 | 18 / 35 | 7119 |
| 8 | 2 | 71.4 | 90.5 | 15 / 35 | 7029 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 178 | 39% |
| apc.LeeroyJenkins2 1.0 | 20 | 75% |
| TNT.TNT 0.99.1 | 19 | 95% |
| josago.Jorgito 0.16 | 3 | 100% |
| spin.Bugstard 0.012b | 1 | 0% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 174 of 280 rounds, at a mean tick of 2120. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 124 | 71% | 195 |
| apc.LeeroyJenkins2 1.0 | 31 | 18% | 45 |
| TNT.TNT 0.99.1 | 8 | 5% | 27 |
| josago.Jorgito 0.16 | 4 | 2% | 7 |
| css.Delitioner 0.11 | 3 | 2% | 4 |
| rampancy.Durandal 2.1d | 2 | 1% | 2 |
| spin.Bugstard 0.012b | 1 | 1% | 0 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 244633 melee ticks, 351908 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 57 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 72174 sent, 66056 reached their opponent, 10250 virtual hits (15.5% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 182 over 8 battles (22.8 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 82.2 | 90 / 280 | 2.60 | 17.3% | 40891 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.6 | 17.6% | 122 |
| hadur117.Hadur 3.27.1aa | 1.6 | 17.3% | 90 |
| justin.DemonicRage 3.4 | 2.8 | 16.3% | 48 |
| wompi.Numbat 2.1 | 4.0 | 12.2% | 14 |
| ms.Ares 0.19 | 5.1 | 9.5% | 1 |
| axeBots.HataMoto 3.09 | 5.9 | 8.4% | 5 |
| supersample.SuperBoxBot 1.0 | 7.3 | 5.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 4.9% | 0 |
| GarmBox.Oranges 1.0 | 9.4 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.4 | 80.0 | 9 / 35 | 5027 |
| 2 | 1 | 68.3 | 85.4 | 13 / 35 | 5183 |
| 3 | 1 | 69.0 | 86.0 | 13 / 35 | 5540 |
| 4 | 3 | 66.3 | 79.4 | 11 / 35 | 4876 |
| 5 | 2 | 66.3 | 79.4 | 10 / 35 | 4738 |
| 6 | 2 | 67.7 | 81.3 | 10 / 35 | 5316 |
| 7 | 1 | 67.7 | 84.1 | 12 / 35 | 5176 |
| 8 | 1 | 67.3 | 81.9 | 12 / 35 | 5035 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 72 | 79% |
| cb.fire.Firestarter 2.0f | 52 | 27% |
| wompi.Numbat 2.1 | 19 | 74% |
| ms.Ares 0.19 | 3 | 100% |
| axeBots.HataMoto 3.09 | 3 | 67% |

Hadur died in 190 of 280 rounds, at a mean tick of 988. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 72 | 38% | 93 |
| justin.DemonicRage 3.4 | 65 | 34% | 116 |
| wompi.Numbat 2.1 | 29 | 15% | 43 |
| axeBots.HataMoto 3.09 | 11 | 6% | 13 |
| ms.Ares 0.19 | 7 | 4% | 9 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 2 |
| GarmBox.Oranges 1.0 | 2 | 1% | 2 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 1 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 268 rounds): 198703 melee ticks, 87841 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 73 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 58665 sent, 52227 reached their opponent, 9240 virtual hits (17.7% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 241 over 8 battles (30.1 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 92.9 | 217 / 280 | 1.64 | 21.8% | 54276 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.8% | 217 |
| jekl.StoneGhost 0.7 | 2.4 | 14.0% | 16 |
| origin.SleepSiphon 1.7b | 3.0 | 13.0% | 30 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.3 | 11.3% | 5 |
| mld.Wisdom 1.0 | 4.9 | 10.5% | 2 |
| gg.Wolverine 2.0 | 5.6 | 9.0% | 5 |
| ers.nano.hawk.HawkLA 3.0m | 7.3 | 6.8% | 5 |
| DBall.NUKE 0.1 | 8.0 | 5.9% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.3% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 91.4 | 24 / 35 | 6651 |
| 2 | 1 | 72.2 | 91.1 | 25 / 35 | 6854 |
| 3 | 1 | 71.9 | 90.2 | 27 / 35 | 6382 |
| 4 | 1 | 72.7 | 92.4 | 26 / 35 | 6985 |
| 5 | 1 | 73.3 | 94.9 | 30 / 35 | 6760 |
| 6 | 1 | 72.5 | 93.0 | 25 / 35 | 6705 |
| 7 | 1 | 73.8 | 97.1 | 32 / 35 | 7015 |
| 8 | 1 | 72.7 | 93.3 | 28 / 35 | 6924 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 94 | 98% |
| origin.SleepSiphon 1.7b | 83 | 90% |
| pe.minimelee.SandboxMiniMelee 1.1 | 18 | 94% |
| ers.nano.hawk.HawkLA 3.0m | 13 | 92% |
| gg.Wolverine 2.0 | 12 | 92% |
| mld.Wisdom 1.0 | 10 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 738. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 23 | 37% | 99 |
| jekl.StoneGhost 0.7 | 21 | 33% | 81 |
| mld.Wisdom 1.0 | 8 | 13% | 32 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5 | 8% | 32 |
| gg.Wolverine 2.0 | 3 | 5% | 11 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 3% | 20 |
| spinnercat.Omen 1.0 | 1 | 2% | 3 |
| DBall.NUKE 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 179732 melee ticks, 65902 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 32 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54614 sent, 48566 reached their opponent, 11463 virtual hits (23.6% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 186 over 8 battles (23.3 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.8 | 96.0 | 217 / 280 | 1.36 | 23.1% | 63048 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.1% | 217 |
| rtk.Tachikoma 1.0 | 2.0 | 15.9% | 25 |
| rsalesc.melee.Monk 0.3.6c | 3.0 | 15.5% | 27 |
| oog.melee.CapuletDroid 1.1 | 4.1 | 11.2% | 6 |
| franzor.Lizt 1.3.1 | 4.9 | 10.1% | 6 |
| lrem.micro.MoggFanatic 0.2 | 6.1 | 8.3% | 0 |
| exauge.GateKeeper 1.1.121g | 6.9 | 7.3% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.3 | 2.1% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.2 | 97.5 | 30 / 35 | 7791 |
| 2 | 1 | 74.7 | 97.5 | 28 / 35 | 7654 |
| 3 | 1 | 74.5 | 94.6 | 25 / 35 | 7769 |
| 4 | 1 | 75.4 | 98.1 | 29 / 35 | 7957 |
| 5 | 1 | 74.3 | 94.9 | 25 / 35 | 7856 |
| 6 | 1 | 74.0 | 93.7 | 26 / 35 | 7699 |
| 7 | 1 | 75.1 | 94.9 | 25 / 35 | 8239 |
| 8 | 1 | 75.1 | 96.5 | 29 / 35 | 8083 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 143 | 87% |
| rsalesc.melee.Monk 0.3.6c | 62 | 69% |
| oog.melee.CapuletDroid 1.1 | 28 | 93% |
| franzor.Lizt 1.3.1 | 21 | 90% |
| exauge.GateKeeper 1.1.121g | 3 | 100% |
| lrem.micro.MoggFanatic 0.2 | 2 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 1447. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 34 | 54% | 139 |
| rsalesc.melee.Monk 0.3.6c | 22 | 35% | 92 |
| oog.melee.CapuletDroid 1.1 | 4 | 6% | 30 |
| franzor.Lizt 1.3.1 | 2 | 3% | 2 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 9 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 6 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 224095 melee ticks, 164342 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 49 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65215 sent, 59041 reached their opponent, 12140 virtual hits (20.6% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 330 over 8 battles (41.3 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 94.4 | 218 / 280 | 1.50 | 21.7% | 50438 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.7% | 218 |
| shrub.Vapour v159 | 2.3 | 12.9% | 20 |
| tm.Yuugao 1.0 | 2.8 | 12.5% | 22 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.8% | 11 |
| com.spp.robocode.MostlyHarmless 010 | 5.1 | 9.6% | 5 |
| jwst.DAD.DarkAndDarker 1.1 | 6.3 | 8.4% | 3 |
| m3thos.Eva00 1.1 | 6.6 | 8.1% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.3 | 6.3% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.3 | 5.0% | 0 |
| SHAM.WOW 1.4 | 9.5 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.2 | 24 / 35 | 6044 |
| 2 | 1 | 72.6 | 97.5 | 29 / 35 | 6357 |
| 3 | 1 | 73.0 | 95.9 | 29 / 35 | 6652 |
| 4 | 1 | 71.1 | 89.8 | 23 / 35 | 6447 |
| 5 | 1 | 72.5 | 94.9 | 27 / 35 | 6488 |
| 6 | 1 | 72.0 | 94.9 | 28 / 35 | 6032 |
| 7 | 1 | 72.7 | 97.1 | 30 / 35 | 6330 |
| 8 | 1 | 71.7 | 94.9 | 28 / 35 | 6088 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 71 | 87% |
| shrub.Vapour v159 | 59 | 81% |
| Krabb.sliNk.Garm 0.9u | 42 | 86% |
| com.spp.robocode.MostlyHarmless 010 | 42 | 93% |
| m3thos.Eva00 1.1 | 15 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 13 | 92% |
| qualidafial.MajorDick 1.0.1 | 4 | 100% |
| zyx.nano.BacillusComma 1.0 | 2 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 882. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| shrub.Vapour v159 | 21 | 34% | 74 |
| tm.Yuugao 1.0 | 14 | 23% | 86 |
| Krabb.sliNk.Garm 0.9u | 11 | 18% | 35 |
| com.spp.robocode.MostlyHarmless 010 | 9 | 15% | 36 |
| m3thos.Eva00 1.1 | 3 | 5% | 13 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 3% | 27 |
| SHAM.WOW 1.4 | 1 | 2% | 5 |
| zyx.nano.BacillusComma 1.0 | 1 | 2% | 3 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 187927 melee ticks, 65274 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 55 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59203 sent, 53128 reached their opponent, 10238 virtual hits (19.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 243 over 8 battles (30.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 84.7 | 151 / 280 | 2.38 | 18.6% | 40028 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.6% | 151 |
| positive.Portia 1.26e | 2.0 | 16.3% | 85 |
| kc.micro.Figment 1.0 | 3.0 | 13.7% | 19 |
| yagami.Tidus 0.11 | 4.6 | 10.3% | 1 |
| pedersen.Grishnakh 1.0 | 5.0 | 9.9% | 11 |
| mc2.enemy.Original 0.9 | 5.6 | 9.0% | 8 |
| dft.Calliope 5.6 | 6.9 | 7.5% | 4 |
| step.nanoPri 1.0 | 8.0 | 6.0% | 1 |
| robar.nano.Assertive_Melee 0.2 | 9.1 | 4.7% | 0 |
| rdm.Dueler 0.4x | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.6 | 22 / 35 | 5249 |
| 2 | 1 | 67.5 | 81.3 | 16 / 35 | 4787 |
| 3 | 1 | 69.4 | 85.4 | 22 / 35 | 5282 |
| 4 | 1 | 66.9 | 79.7 | 16 / 35 | 4583 |
| 5 | 1 | 68.9 | 85.4 | 20 / 35 | 5205 |
| 6 | 1 | 68.9 | 86.7 | 16 / 35 | 4885 |
| 7 | 1 | 69.8 | 88.3 | 20 / 35 | 5184 |
| 8 | 1 | 67.6 | 82.5 | 19 / 35 | 4853 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 81 | 74% |
| kc.micro.Figment 1.0 | 53 | 92% |
| pedersen.Grishnakh 1.0 | 15 | 87% |
| mc2.enemy.Original 0.9 | 14 | 86% |
| yagami.Tidus 0.11 | 13 | 100% |
| dft.Calliope 5.6 | 3 | 100% |
| step.nanoPri 1.0 | 1 | 100% |

Hadur died in 129 of 280 rounds, at a mean tick of 813. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 47 | 36% | 107 |
| kc.micro.Figment 1.0 | 23 | 18% | 75 |
| mc2.enemy.Original 0.9 | 17 | 13% | 28 |
| yagami.Tidus 0.11 | 14 | 11% | 25 |
| pedersen.Grishnakh 1.0 | 13 | 10% | 22 |
| dft.Calliope 5.6 | 7 | 5% | 13 |
| robar.nano.Assertive_Melee 0.2 | 5 | 4% | 5 |
| step.nanoPri 1.0 | 2 | 2% | 4 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |

Posture (Hadur's M records, 266 rounds): 196636 melee ticks, 75942 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 38 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60735 sent, 54969 reached their opponent, 8768 virtual hits (16.0% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 272 over 8 battles (34.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 97.7 | 247 / 280 | 1.21 | 22.3% | 54962 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.3% | 247 |
| DTF.Kludgy 1.2b | 2.1 | 13.9% | 23 |
| ne.Chimera 1.2 | 3.0 | 13.2% | 4 |
| ejb.Polaris 1.0.1 | 3.9 | 11.9% | 5 |
| vStar.RAFzilla 2.15 | 5.4 | 9.7% | 0 |
| tvv.micro.Antares 1.1.1 | 5.6 | 9.4% | 1 |
| kurios.DOSexe .9b | 7.8 | 5.4% | 0 |
| sam.Samspin 1.0 | 8.0 | 5.1% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.6 | 4.8% | 0 |
| donjezza.Muncho 1.0 | 9.6 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 97.8 | 31 / 35 | 6958 |
| 2 | 1 | 72.3 | 95.6 | 27 / 35 | 6654 |
| 3 | 1 | 72.6 | 97.5 | 31 / 35 | 6427 |
| 4 | 1 | 73.7 | 99.0 | 33 / 35 | 7171 |
| 5 | 1 | 72.8 | 97.5 | 32 / 35 | 6737 |
| 6 | 1 | 72.7 | 96.5 | 31 / 35 | 6919 |
| 7 | 1 | 73.8 | 99.4 | 33 / 35 | 6937 |
| 8 | 1 | 73.7 | 98.1 | 29 / 35 | 7159 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 98 | 81% |
| ejb.Polaris 1.0.1 | 72 | 97% |
| ne.Chimera 1.2 | 68 | 96% |
| vStar.RAFzilla 2.15 | 18 | 100% |
| tvv.micro.Antares 1.1.1 | 8 | 88% |
| donjezza.Muncho 1.0 | 5 | 100% |
| sam.Samspin 1.0 | 2 | 100% |
| kurios.DOSexe .9b | 1 | 100% |

Hadur died in 35 of 280 rounds, at a mean tick of 921. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 21 | 60% | 81 |
| ne.Chimera 1.2 | 7 | 20% | 79 |
| ejb.Polaris 1.0.1 | 3 | 9% | 59 |
| tvv.micro.Antares 1.1.1 | 1 | 3% | 19 |
| kurios.DOSexe .9b | 1 | 3% | 9 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 3% | 1 |
| sam.Samspin 1.0 | 1 | 3% | 1 |
| vStar.RAFzilla 2.15 | 0 | 0% | 25 |
| donjezza.Muncho 1.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 177573 melee ticks, 69322 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 80 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55989 sent, 49922 reached their opponent, 9821 virtual hits (19.7% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 275 over 8 battles (34.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 84.7 | 135 / 280 | 2.38 | 18.3% | 39802 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.3% | 135 |
| rz.Aleph 0.34 | 2.0 | 16.5% | 77 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.2% | 28 |
| djc.DynaBot 0.1.1 | 4.1 | 10.7% | 13 |
| br2.MobyDickBot 1.6 | 5.0 | 9.1% | 11 |
| rdt199.Warlord 0.73 | 6.0 | 8.5% | 10 |
| uji.YellohFellah 1.0 | 7.3 | 7.4% | 5 |
| KiraNL.Chupacabra 0.4 | 7.6 | 7.2% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.4% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 84.4 | 16 / 35 | 5255 |
| 2 | 1 | 66.3 | 81.9 | 13 / 35 | 4664 |
| 3 | 1 | 67.0 | 81.9 | 15 / 35 | 5049 |
| 4 | 1 | 68.6 | 87.0 | 18 / 35 | 5039 |
| 5 | 1 | 67.4 | 84.8 | 17 / 35 | 4704 |
| 6 | 1 | 67.4 | 82.2 | 20 / 35 | 4811 |
| 7 | 1 | 69.0 | 87.9 | 18 / 35 | 5159 |
| 8 | 1 | 68.9 | 87.3 | 18 / 35 | 5121 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 95 | 75% |
| cx.mini.Nimrod 0.55 | 23 | 65% |
| djc.DynaBot 0.1.1 | 23 | 87% |
| br2.MobyDickBot 1.6 | 18 | 83% |
| rdt199.Warlord 0.73 | 10 | 70% |
| uji.YellohFellah 1.0 | 6 | 67% |
| KiraNL.Chupacabra 0.4 | 2 | 100% |
| jeremyreeder.Vincent 2011.12.09 | 1 | 100% |

Hadur died in 146 of 280 rounds, at a mean tick of 830. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 63 | 43% | 135 |
| cx.mini.Nimrod 0.55 | 30 | 21% | 45 |
| djc.DynaBot 0.1.1 | 11 | 8% | 27 |
| rdt199.Warlord 0.73 | 11 | 8% | 26 |
| br2.MobyDickBot 1.6 | 9 | 6% | 18 |
| KiraNL.Chupacabra 0.4 | 9 | 6% | 9 |
| uji.YellohFellah 1.0 | 6 | 4% | 10 |
| stelo.MirrorNano 1.3 | 4 | 3% | 5 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 1% | 4 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 199676 melee ticks, 61789 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 46 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 62383 sent, 56184 reached their opponent, 8452 virtual hits (15.0% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 248 over 8 battles (31.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 89.5 | 189 / 280 | 1.94 | 19.8% | 40468 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.8% | 189 |
| bts.wiki.RipCurl 0.9b | 2.4 | 13.6% | 33 |
| darkcanuck.Leon 1.01 | 3.0 | 12.5% | 19 |
| nat.PallasHawk 1.0 | 3.6 | 12.1% | 22 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.5% | 10 |
| jrm.Test0 1.0 | 6.0 | 8.1% | 0 |
| cs.sheldor.Talon 1.1 | 7.4 | 6.8% | 1 |
| jp.Perpy 16.0 | 8.1 | 6.2% | 1 |
| jaybot.bots.Oddball 4.0 | 9.3 | 5.1% | 3 |
| stuff.Vlad 0.1 | 9.3 | 5.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 93.0 | 24 / 35 | 5288 |
| 2 | 1 | 70.8 | 93.0 | 23 / 35 | 5204 |
| 3 | 1 | 69.2 | 88.9 | 23 / 35 | 4691 |
| 4 | 1 | 68.9 | 86.3 | 24 / 35 | 4881 |
| 5 | 1 | 69.3 | 85.7 | 23 / 35 | 5212 |
| 6 | 1 | 70.5 | 90.2 | 25 / 35 | 5278 |
| 7 | 1 | 71.0 | 93.3 | 28 / 35 | 5100 |
| 8 | 1 | 68.2 | 85.7 | 19 / 35 | 4814 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 76 | 87% |
| darkcanuck.Leon 1.01 | 52 | 87% |
| nat.PallasHawk 1.0 | 52 | 83% |
| brainfade.melee.Genghis 0.36 | 23 | 87% |
| jrm.Test0 1.0 | 5 | 100% |
| cs.sheldor.Talon 1.1 | 4 | 100% |
| jaybot.bots.Oddball 4.0 | 4 | 100% |
| jp.Perpy 16.0 | 2 | 50% |

Hadur died in 91 of 280 rounds, at a mean tick of 668. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 24 | 26% | 68 |
| darkcanuck.Leon 1.01 | 23 | 25% | 71 |
| brainfade.melee.Genghis 0.36 | 14 | 15% | 32 |
| nat.PallasHawk 1.0 | 12 | 13% | 61 |
| jrm.Test0 1.0 | 12 | 13% | 22 |
| jp.Perpy 16.0 | 4 | 4% | 7 |
| cs.sheldor.Talon 1.1 | 2 | 2% | 8 |
| stuff.Vlad 0.1 | 0 | 0% | 4 |
| jaybot.bots.Oddball 4.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 168948 melee ticks, 48453 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 34 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55156 sent, 48912 reached their opponent, 8657 virtual hits (17.7% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 85.9 | 127 / 280 | 2.27 | 17.7% | 39358 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.1 | 17.7% | 127 |
| mn.Combat 3.25.0 | 2.4 | 15.9% | 81 |
| ags.Glacier 0.2.11 | 2.5 | 15.9% | 49 |
| gh.micro.Gruweltje 0.7 | 4.1 | 11.8% | 14 |
| shinh.Entangled 0.3 | 4.9 | 11.2% | 9 |
| apc.Colossus2 0.17 | 6.0 | 8.0% | 0 |
| stelo.Wang 1.0 | 7.0 | 6.8% | 0 |
| maribo.FollowFire 1 | 8.4 | 4.8% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.9% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.6 | 84.1 | 17 / 35 | 4968 |
| 2 | 1 | 67.8 | 86.0 | 15 / 35 | 4971 |
| 3 | 1 | 67.5 | 85.4 | 15 / 35 | 4680 |
| 4 | 1 | 67.2 | 83.8 | 15 / 35 | 4998 |
| 5 | 1 | 69.0 | 90.8 | 17 / 35 | 5131 |
| 6 | 2 | 67.5 | 83.8 | 14 / 35 | 4960 |
| 7 | 1 | 68.3 | 87.9 | 18 / 35 | 4921 |
| 8 | 1 | 67.2 | 85.1 | 16 / 35 | 4729 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 78 | 59% |
| ags.Glacier 0.2.11 | 72 | 71% |
| shinh.Entangled 0.3 | 17 | 88% |
| gh.micro.Gruweltje 0.7 | 17 | 76% |
| stelo.Wang 1.0 | 1 | 100% |
| apc.Colossus2 0.17 | 1 | 100% |

Hadur died in 153 of 280 rounds, at a mean tick of 826. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 56 | 37% | 102 |
| ags.Glacier 0.2.11 | 52 | 34% | 97 |
| gh.micro.Gruweltje 0.7 | 18 | 12% | 34 |
| shinh.Entangled 0.3 | 13 | 8% | 28 |
| maribo.FollowFire 1 | 6 | 4% | 7 |
| stelo.Wang 1.0 | 4 | 3% | 6 |
| apc.Colossus2 0.17 | 3 | 2% | 5 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 185527 melee ticks, 79948 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 88 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 53274 sent, 46643 reached their opponent, 7522 virtual hits (16.1% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.0 | 98.8 | 269 / 280 | 1.10 | 26.3% | 60556 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 26.3% | 269 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.0% | 6 |
| sanyi.mikrobi.Roberto 1.0 | 3.4 | 11.2% | 3 |
| Lo_Ian.Gandalf_V4 4.0 | 4.8 | 10.1% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.3 | 9.5% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.3 | 9.4% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.4 | 9.1% | 1 |
| pa.Improved 1.0 | 8.0 | 6.7% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 100.0 | 35 / 35 | 7534 |
| 2 | 1 | 74.8 | 98.9 | 33 / 35 | 7537 |
| 3 | 1 | 74.8 | 98.2 | 33 / 35 | 7543 |
| 4 | 1 | 75.1 | 99.3 | 34 / 35 | 7623 |
| 5 | 1 | 74.7 | 98.6 | 33 / 35 | 7257 |
| 6 | 1 | 74.9 | 97.5 | 34 / 35 | 7637 |
| 7 | 1 | 75.5 | 99.3 | 34 / 35 | 7721 |
| 8 | 1 | 75.3 | 98.6 | 33 / 35 | 7704 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 162 | 100% |
| sanyi.mikrobi.Roberto 1.0 | 50 | 98% |
| sheldor.micro.PointInLineRRAL 1.0 | 34 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 11 | 100% |
| pa.Improved 1.0 | 8 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 100% |

Hadur died in 12 of 280 rounds, at a mean tick of 711. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 7 | 58% | 146 |
| sheldor.micro.PointInLineRRAL 1.0 | 3 | 25% | 38 |
| sanyi.mikrobi.Roberto 1.0 | 2 | 17% | 55 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 13 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 9 |
| pa.Improved 1.0 | 0 | 0% | 7 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 155987 melee ticks, 61510 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 31 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 44626 sent, 39215 reached their opponent, 11422 virtual hits (29.1% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 94.0 | 216 / 280 | 1.54 | 22.1% | 54582 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.1% | 216 |
| kawigi.micro.Shiz 1.1 | 2.0 | 14.0% | 15 |
| mld.DustBunny 3.8 | 3.1 | 12.7% | 8 |
| emp.Yngwie 1.11 | 3.9 | 12.0% | 30 |
| cb.nano.Insomnia 1.0 | 5.3 | 9.0% | 1 |
| kawigi.robot.Girl 1.2 | 5.9 | 8.3% | 10 |
| lambdaxy.TBot 0.1 | 7.3 | 6.9% | 0 |
| Grystrion.TrackerWO 1.0 | 7.6 | 6.5% | 1 |
| divineomega.TrialBot 0.003 | 9.3 | 4.4% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.0 | 26 / 35 | 6725 |
| 2 | 1 | 73.3 | 96.2 | 29 / 35 | 6989 |
| 3 | 1 | 72.4 | 92.4 | 28 / 35 | 6579 |
| 4 | 1 | 73.6 | 95.6 | 31 / 35 | 7107 |
| 5 | 1 | 72.8 | 93.0 | 24 / 35 | 7220 |
| 6 | 1 | 73.2 | 96.8 | 28 / 35 | 6702 |
| 7 | 1 | 72.5 | 94.3 | 28 / 35 | 6657 |
| 8 | 1 | 71.4 | 90.2 | 22 / 35 | 6603 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 96 | 83% |
| kawigi.micro.Shiz 1.1 | 65 | 91% |
| mld.DustBunny 3.8 | 56 | 96% |
| kawigi.robot.Girl 1.2 | 20 | 85% |
| cb.nano.Insomnia 1.0 | 3 | 100% |
| divineomega.TrialBot 0.003 | 2 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 943. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 27 | 42% | 120 |
| kawigi.micro.Shiz 1.1 | 14 | 22% | 53 |
| mld.DustBunny 3.8 | 7 | 11% | 44 |
| cb.nano.Insomnia 1.0 | 6 | 9% | 13 |
| kawigi.robot.Girl 1.2 | 5 | 8% | 13 |
| lambdaxy.TBot 0.1 | 2 | 3% | 15 |
| Grystrion.TrackerWO 1.0 | 2 | 3% | 8 |
| divineomega.TrialBot 0.003 | 1 | 2% | 12 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 201138 melee ticks, 71315 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63419 sent, 57321 reached their opponent, 10662 virtual hits (18.6% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 94.0 | 224 / 280 | 1.54 | 22.5% | 57127 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.5% | 224 |
| gh.Griezel 0.5.2 | 2.1 | 14.9% | 30 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.9 | 14.0% | 6 |
| techdude.forest.FlamingForest 1.1 | 4.4 | 9.7% | 17 |
| bvh.fnr.Fenrir 0.36l | 5.0 | 9.2% | 0 |
| tvv.nano.Polaris 1.2 | 6.1 | 8.4% | 1 |
| stelo.IntrinsicVolatility 1.4 | 6.5 | 7.9% | 1 |
| asd.Cthulhu 1.3 | 8.5 | 4.8% | 0 |
| divineomega.DivineBot 1.9.4.5 | 8.8 | 4.5% | 2 |
| repositorio.NanoStep 1.0 | 9.8 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 93.0 | 27 / 35 | 7097 |
| 2 | 1 | 73.1 | 93.0 | 27 / 35 | 7205 |
| 3 | 1 | 72.3 | 92.4 | 26 / 35 | 6603 |
| 4 | 1 | 72.5 | 92.1 | 25 / 35 | 6872 |
| 5 | 1 | 74.6 | 97.8 | 31 / 35 | 7682 |
| 6 | 1 | 74.0 | 96.2 | 31 / 35 | 7238 |
| 7 | 1 | 74.0 | 96.2 | 29 / 35 | 7355 |
| 8 | 1 | 72.8 | 91.1 | 28 / 35 | 7075 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 99 | 90% |
| techdude.forest.FlamingForest 1.1 | 54 | 93% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 52 | 98% |
| bvh.fnr.Fenrir 0.36l | 15 | 100% |
| stelo.IntrinsicVolatility 1.4 | 11 | 100% |
| divineomega.DivineBot 1.9.4.5 | 4 | 100% |
| tvv.nano.Polaris 1.2 | 4 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 939. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 14 | 25% | 120 |
| bvh.fnr.Fenrir 0.36l | 13 | 23% | 24 |
| techdude.forest.FlamingForest 1.1 | 11 | 20% | 55 |
| divineomega.DivineBot 1.9.4.5 | 7 | 13% | 15 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 6 | 11% | 45 |
| asd.Cthulhu 1.3 | 3 | 5% | 5 |
| stelo.IntrinsicVolatility 1.4 | 2 | 4% | 12 |
| tvv.nano.Polaris 1.2 | 0 | 0% | 4 |

Posture (Hadur's M records, 267 rounds): 216364 melee ticks, 91567 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 33 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 67998 sent, 62072 reached their opponent, 11538 virtual hits (18.6% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 93.0 | 203 / 280 | 1.63 | 22.1% | 58659 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.1% | 203 |
| et.Predator 1.8 | 2.5 | 13.1% | 21 |
| cx.BlestPain 1.41 | 3.0 | 12.4% | 22 |
| oog.melee.Mercutio 1.0 | 3.5 | 12.1% | 26 |
| ahf.NanoAndrew .4 | 5.3 | 9.5% | 6 |
| maribo.melee.BMV 0.1 | 6.0 | 8.6% | 1 |
| nic.Nicator 2.4 | 6.8 | 8.2% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 6.2% | 0 |
| tex.Longbot 0.4 | 8.9 | 5.4% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 95.6 | 26 / 35 | 7352 |
| 2 | 1 | 73.5 | 94.6 | 25 / 35 | 7778 |
| 3 | 1 | 71.5 | 88.6 | 26 / 35 | 7072 |
| 4 | 1 | 72.7 | 93.0 | 25 / 35 | 7349 |
| 5 | 1 | 72.7 | 91.4 | 27 / 35 | 7265 |
| 6 | 1 | 72.1 | 92.1 | 24 / 35 | 7070 |
| 7 | 1 | 73.9 | 97.1 | 27 / 35 | 7693 |
| 8 | 1 | 72.1 | 91.4 | 23 / 35 | 7080 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 92 | 88% |
| oog.melee.Mercutio 1.0 | 68 | 79% |
| cx.BlestPain 1.41 | 56 | 82% |
| ahf.NanoAndrew .4 | 9 | 89% |
| edu.otg.spr.TheTeacher 1.2 | 6 | 100% |
| maribo.melee.BMV 0.1 | 5 | 100% |
| nic.Nicator 2.4 | 3 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 983. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 26 | 34% | 85 |
| cx.BlestPain 1.41 | 20 | 26% | 78 |
| oog.melee.Mercutio 1.0 | 20 | 26% | 71 |
| ahf.NanoAndrew .4 | 7 | 9% | 21 |
| nic.Nicator 2.4 | 2 | 3% | 6 |
| maribo.melee.BMV 0.1 | 1 | 1% | 8 |
| goblin.Bender 2.4 | 1 | 1% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 8 |

Posture (Hadur's M records, 265 rounds): 202613 melee ticks, 124440 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 64123 sent, 58039 reached their opponent, 12519 virtual hits (21.6% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 341 over 8 battles (42.6 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 96.1 | 241 / 280 | 1.31 | 24.8% | 49830 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 24.8% | 241 |
| agd.Mooserwirt2 2.7 | 2.4 | 13.3% | 17 |
| uji.DBH 1.1 | 2.6 | 13.1% | 14 |
| sigterm.Sigterm 1.0 | 4.4 | 10.3% | 6 |
| ratosh.Nobo 0.21 | 5.6 | 8.9% | 0 |
| kawigi.mini.Fhqwhgads 1.1 | 6.0 | 8.4% | 0 |
| spinnercat.Robovirus 2.718 | 6.3 | 8.7% | 1 |
| stelo.WangRobot 1.0 | 8.3 | 6.5% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 5.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 99.3 | 33 / 35 | 5929 |
| 2 | 1 | 74.0 | 96.8 | 31 / 35 | 6615 |
| 3 | 1 | 73.4 | 98.2 | 32 / 35 | 6261 |
| 4 | 1 | 72.7 | 94.3 | 30 / 35 | 6406 |
| 5 | 1 | 71.6 | 91.8 | 27 / 35 | 5963 |
| 6 | 1 | 73.3 | 98.6 | 32 / 35 | 6047 |
| 7 | 1 | 72.7 | 95.0 | 28 / 35 | 6263 |
| 8 | 1 | 72.7 | 95.0 | 28 / 35 | 6346 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 84 | 89% |
| agd.Mooserwirt2 2.7 | 68 | 94% |
| sigterm.Sigterm 1.0 | 46 | 93% |
| kawigi.mini.Fhqwhgads 1.1 | 17 | 100% |
| ratosh.Nobo 0.21 | 16 | 100% |
| stelo.WangRobot 1.0 | 14 | 93% |
| spinnercat.Robovirus 2.718 | 7 | 100% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 6 | 100% |

Hadur died in 39 of 280 rounds, at a mean tick of 858. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 11 | 28% | 74 |
| agd.Mooserwirt2 2.7 | 10 | 26% | 67 |
| sigterm.Sigterm 1.0 | 7 | 18% | 39 |
| kawigi.mini.Fhqwhgads 1.1 | 3 | 8% | 35 |
| ratosh.Nobo 0.21 | 3 | 8% | 22 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 8% | 10 |
| stelo.WangRobot 1.0 | 2 | 5% | 18 |
| spinnercat.Robovirus 2.718 | 0 | 0% | 11 |

Posture (Hadur's M records, 264 rounds): 170369 melee ticks, 67285 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49964 sent, 44517 reached their opponent, 10639 virtual hits (23.9% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 292 over 8 battles (36.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.6 | 98.8 | 267 / 280 | 1.11 | 23.5% | 57627 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.5% | 267 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.6% | 8 |
| mld.Infinity 2.2 | 3.5 | 11.8% | 4 |
| krillr.mini.JointStrike 2.0.0 | 3.8 | 11.5% | 1 |
| erdnis.Rover 0.3 | 4.8 | 10.8% | 0 |
| patson.PatsonTestBot 1.0 | 6.4 | 7.9% | 0 |
| mbh.Mbh 0.1 | 7.3 | 6.9% | 0 |
| pac.ABC 2.1 | 7.5 | 6.6% | 0 |
| pbg.R2D2 1.0 | 8.9 | 5.4% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.0 | 98.7 | 33 / 35 | 6908 |
| 2 | 1 | 74.7 | 97.8 | 34 / 35 | 7267 |
| 3 | 1 | 74.3 | 97.8 | 32 / 35 | 7181 |
| 4 | 1 | 74.6 | 99.0 | 33 / 35 | 7078 |
| 5 | 1 | 74.6 | 98.7 | 33 / 35 | 7200 |
| 6 | 1 | 74.9 | 99.7 | 34 / 35 | 7353 |
| 7 | 1 | 74.4 | 98.7 | 33 / 35 | 6926 |
| 8 | 1 | 75.3 | 100.0 | 35 / 35 | 7714 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 159 | 99% |
| krillr.mini.JointStrike 2.0.0 | 45 | 100% |
| erdnis.Rover 0.3 | 28 | 100% |
| mld.Infinity 2.2 | 18 | 89% |
| patson.PatsonTestBot 1.0 | 8 | 100% |
| pac.ABC 2.1 | 7 | 100% |
| pbg.R2D2 1.0 | 4 | 100% |
| mbh.Mbh 0.1 | 1 | 100% |

Hadur died in 13 of 280 rounds, at a mean tick of 783. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 7 | 54% | 85 |
| krillr.mini.JointStrike 2.0.0 | 3 | 23% | 43 |
| mld.Infinity 2.2 | 2 | 15% | 51 |
| erdnis.Rover 0.3 | 1 | 8% | 39 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 20 |
| pac.ABC 2.1 | 0 | 0% | 16 |
| mbh.Mbh 0.1 | 0 | 0% | 10 |
| pbg.R2D2 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 159936 melee ticks, 49612 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52270 sent, 46180 reached their opponent, 10620 virtual hits (23.0% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 95.5 | 226 / 280 | 1.40 | 23.2% | 60667 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 226 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.3% | 33 |
| fwb.Nine 1.0.1 | 3.8 | 10.9% | 7 |
| catcat20.Rabbit 0.001 | 3.9 | 10.7% | 13 |
| nz.jdc.nano.GridFu 1.0 | 4.4 | 10.2% | 1 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.3% | 0 |
| bayen.nut.Squirrel 1.615 | 7.5 | 6.2% | 0 |
| ntc.ControlledChaos 1.1.4 | 7.9 | 5.8% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.8 | 5.3% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 93.0 | 24 / 35 | 7522 |
| 2 | 1 | 73.8 | 96.2 | 28 / 35 | 7380 |
| 3 | 1 | 73.5 | 94.3 | 28 / 35 | 7500 |
| 4 | 1 | 74.1 | 96.2 | 30 / 35 | 7525 |
| 5 | 1 | 75.3 | 98.7 | 33 / 35 | 8000 |
| 6 | 1 | 73.6 | 95.6 | 29 / 35 | 7359 |
| 7 | 1 | 73.3 | 94.3 | 25 / 35 | 7568 |
| 8 | 1 | 74.4 | 95.9 | 29 / 35 | 7813 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 138 | 88% |
| catcat20.Rabbit 0.001 | 45 | 87% |
| fwb.Nine 1.0.1 | 44 | 95% |
| m3thos.mini.Eva01 0.5.5 | 13 | 100% |
| nz.jdc.nano.GridFu 1.0 | 7 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 2 | 100% |
| ntc.ControlledChaos 1.1.4 | 1 | 100% |
| bayen.nut.Squirrel 1.615 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 1000. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 31 | 57% | 129 |
| catcat20.Rabbit 0.001 | 10 | 19% | 59 |
| fwb.Nine 1.0.1 | 7 | 13% | 29 |
| ntc.ControlledChaos 1.1.4 | 3 | 6% | 8 |
| nz.jdc.nano.GridFu 1.0 | 2 | 4% | 15 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 7 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 21 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 202312 melee ticks, 82029 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61216 sent, 55176 reached their opponent, 12441 virtual hits (22.5% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 198 over 8 battles (24.8 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.5 | 95.5 | 229 / 280 | 1.41 | 22.6% | 56091 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.6% | 229 |
| eem.EvBot v4.6.16 | 2.0 | 15.7% | 40 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.0% | 6 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.6% | 1 |
| eld.Hmm 1.0 | 5.0 | 8.3% | 4 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.7% | 0 |
| fire219.CatBot 1.0 | 7.8 | 5.9% | 0 |
| PSW.Relentless 0.1 | 8.0 | 5.5% | 0 |
| el.JumpShoot 0.2 | 8.5 | 5.3% | 0 |
| arthord.MannyPacquiao Beta | 9.8 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 94.3 | 26 / 35 | 7463 |
| 2 | 1 | 73.0 | 94.3 | 29 / 35 | 6771 |
| 3 | 1 | 74.5 | 96.8 | 33 / 35 | 7339 |
| 4 | 1 | 74.0 | 97.5 | 28 / 35 | 7276 |
| 5 | 1 | 72.9 | 96.2 | 29 / 35 | 6450 |
| 6 | 1 | 73.3 | 94.6 | 28 / 35 | 6920 |
| 7 | 1 | 73.5 | 94.6 | 27 / 35 | 7211 |
| 8 | 1 | 73.4 | 95.6 | 29 / 35 | 6661 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 167 | 90% |
| dummy.mini.Scimitar 1.01 | 41 | 93% |
| cf.RiO.RiOx 4.2.1 | 28 | 100% |
| eld.Hmm 1.0 | 13 | 77% |
| oa.weak.BotherBot 0.1 | 2 | 100% |

Hadur died in 51 of 280 rounds, at a mean tick of 1152. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 24 | 47% | 129 |
| dummy.mini.Scimitar 1.01 | 11 | 22% | 71 |
| cf.RiO.RiOx 4.2.1 | 7 | 14% | 37 |
| eld.Hmm 1.0 | 5 | 10% | 29 |
| PSW.Relentless 0.1 | 2 | 4% | 3 |
| oa.weak.BotherBot 0.1 | 1 | 2% | 6 |
| fire219.CatBot 1.0 | 1 | 2% | 2 |
| arthord.MannyPacquiao Beta | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 223694 melee ticks, 111672 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 79 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 79 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62015 sent, 56126 reached their opponent, 9975 virtual hits (17.8% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.7 | 192 / 280 | 1.67 | 22.5% | 43618 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.5% | 192 |
| pe.SandboxDT 2.71m | 2.0 | 16.6% | 46 |
| kvk.HebusLeTroll 0.35 | 3.0 | 14.8% | 21 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.2% | 17 |
| bigpete.Stewie 1.0 | 5.0 | 10.6% | 5 |
| yk.JahRoslav 1.1 | 6.4 | 6.6% | 1 |
| tad.Dalek98 0.98 | 6.9 | 6.2% | 0 |
| gg.Squaraus 0.6 | 7.9 | 5.5% | 0 |
| pbg.NinjaX 1.2 | 8.9 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 87.1 | 20 / 35 | 5073 |
| 2 | 1 | 71.2 | 91.8 | 22 / 35 | 5601 |
| 3 | 1 | 72.7 | 95.0 | 28 / 35 | 6086 |
| 4 | 1 | 70.3 | 88.9 | 25 / 35 | 5079 |
| 5 | 1 | 71.1 | 91.8 | 24 / 35 | 5428 |
| 6 | 1 | 72.8 | 96.1 | 29 / 35 | 5655 |
| 7 | 1 | 70.6 | 90.7 | 21 / 35 | 5257 |
| 8 | 1 | 71.2 | 91.8 | 23 / 35 | 5439 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 99 | 80% |
| kvk.HebusLeTroll 0.35 | 56 | 86% |
| jlm.javaDisturbance 0.59 | 49 | 94% |
| bigpete.Stewie 1.0 | 15 | 93% |
| yk.JahRoslav 1.1 | 4 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 88 of 280 rounds, at a mean tick of 894. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 33 | 38% | 108 |
| kvk.HebusLeTroll 0.35 | 26 | 30% | 72 |
| jlm.javaDisturbance 0.59 | 16 | 18% | 57 |
| bigpete.Stewie 1.0 | 9 | 10% | 29 |
| yk.JahRoslav 1.1 | 2 | 2% | 4 |
| gg.Squaraus 0.6 | 1 | 1% | 5 |
| tad.Dalek98 0.98 | 1 | 1% | 2 |
| pbg.NinjaX 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 195366 melee ticks, 77429 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55977 sent, 50519 reached their opponent, 7575 virtual hits (15.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.5 | 98.3 | 258 / 280 | 1.15 | 24.2% | 62298 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 24.2% | 258 |
| pe.SandboxLump 1.52 | 2.1 | 14.9% | 13 |
| cre.Karolos 0.32 | 2.9 | 13.4% | 5 |
| stelo.AreaTargetingBot 1.1 | 4.9 | 9.5% | 1 |
| stelo.RamTrackSurfer 1.2 | 5.0 | 9.6% | 3 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.9% | 0 |
| cw.megas.Blade 0.8 | 6.3 | 8.6% | 0 |
| sample.Walls 1.0 | 7.9 | 7.3% | 0 |
| cli.WasteOfAmmo 1.0 | 9.3 | 2.1% | 0 |
| rrh.Iwillfindyou 2.0 | 9.8 | 1.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.4 | 98.4 | 32 / 35 | 7543 |
| 2 | 1 | 75.6 | 98.4 | 31 / 35 | 8122 |
| 3 | 1 | 75.4 | 96.5 | 33 / 35 | 7733 |
| 4 | 1 | 75.2 | 96.8 | 29 / 35 | 7794 |
| 5 | 1 | 76.0 | 99.7 | 34 / 35 | 8010 |
| 6 | 1 | 75.6 | 99.7 | 34 / 35 | 7739 |
| 7 | 1 | 75.2 | 98.4 | 31 / 35 | 7534 |
| 8 | 1 | 75.6 | 98.7 | 34 / 35 | 7823 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cre.Karolos 0.32 | 106 | 99% |
| pe.SandboxLump 1.52 | 99 | 91% |
| stelo.RamTrackSurfer 1.2 | 32 | 91% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 11 | 100% |
| stelo.AreaTargetingBot 1.1 | 9 | 100% |
| sample.Walls 1.0 | 8 | 100% |
| cw.megas.Blade 0.8 | 5 | 100% |

Hadur died in 22 of 280 rounds, at a mean tick of 826. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 11 | 50% | 108 |
| cre.Karolos 0.32 | 6 | 27% | 73 |
| stelo.RamTrackSurfer 1.2 | 3 | 14% | 46 |
| stelo.AreaTargetingBot 1.1 | 1 | 5% | 20 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 5% | 7 |
| cw.megas.Blade 0.8 | 0 | 0% | 9 |
| sample.Walls 1.0 | 0 | 0% | 8 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 151377 melee ticks, 55655 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 50 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45279 sent, 39176 reached their opponent, 12318 virtual hits (31.4% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 211 over 8 battles (26.4 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 88.0 | 153 / 280 | 2.08 | 19.2% | 42301 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.2% | 153 |
| rz.GlowBlowMelee 1.4 | 2.5 | 13.9% | 52 |
| davidalves.Phoenix 0.54 | 3.3 | 12.6% | 33 |
| florent.XSeries.X2 0.12 | 3.5 | 12.5% | 30 |
| pedersen.Ugluk 1.1.1 | 5.1 | 11.0% | 10 |
| oog.melee.Corsair 1.0 | 5.6 | 9.8% | 5 |
| stelo.SoJNanoMelee 1.1 | 7.4 | 5.9% | 0 |
| lunchie.Lunchbox 0.93 | 8.3 | 5.6% | 0 |
| as.FrankTheTank 1.3 | 8.5 | 5.3% | 0 |
| evd.X1 0.01 | 9.9 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 89.8 | 20 / 35 | 5588 |
| 2 | 1 | 68.8 | 87.0 | 17 / 35 | 4990 |
| 3 | 1 | 68.6 | 85.4 | 20 / 35 | 5175 |
| 4 | 1 | 69.7 | 90.2 | 19 / 35 | 5302 |
| 5 | 1 | 69.8 | 89.2 | 21 / 35 | 5202 |
| 6 | 1 | 67.9 | 85.1 | 18 / 35 | 4836 |
| 7 | 1 | 69.8 | 89.2 | 19 / 35 | 5564 |
| 8 | 1 | 69.6 | 87.9 | 19 / 35 | 5644 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 64 | 67% |
| davidalves.Phoenix 0.54 | 48 | 77% |
| florent.XSeries.X2 0.12 | 36 | 69% |
| pedersen.Ugluk 1.1.1 | 35 | 77% |
| oog.melee.Corsair 1.0 | 24 | 88% |

Hadur died in 130 of 280 rounds, at a mean tick of 801. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 31 | 24% | 74 |
| florent.XSeries.X2 0.12 | 31 | 24% | 57 |
| davidalves.Phoenix 0.54 | 29 | 22% | 64 |
| pedersen.Ugluk 1.1.1 | 14 | 11% | 26 |
| oog.melee.Corsair 1.0 | 13 | 10% | 43 |
| lunchie.Lunchbox 0.93 | 4 | 3% | 7 |
| stelo.SoJNanoMelee 1.1 | 2 | 2% | 5 |
| evd.X1 0.01 | 2 | 2% | 2 |
| as.FrankTheTank 1.3 | 1 | 1% | 2 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 181171 melee ticks, 73094 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 70 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 70 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57613 sent, 51076 reached their opponent, 9381 virtual hits (18.4% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 252 over 8 battles (31.5 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 89.6 | 197 / 280 | 1.93 | 20.1% | 41520 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.1% | 197 |
| voidious.mini.BrokenSword 2.0.3 | 2.1 | 13.5% | 24 |
| voidious.micro.BlitzBat 1.05 | 3.4 | 12.2% | 5 |
| jdw.Hurricane 1.4 | 3.5 | 11.9% | 29 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.3% | 11 |
| ds.Oo 2.2 | 6.0 | 8.7% | 7 |
| adt.Ar2 1.1 | 7.4 | 6.9% | 3 |
| awesomeness.Elite 1.0 | 7.5 | 7.0% | 2 |
| gjr.Cephalosporin 0.1 | 8.6 | 6.0% | 2 |
| amk.ChumbaMini 0.2 | 10.0 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 92.7 | 28 / 35 | 5401 |
| 2 | 1 | 69.1 | 85.4 | 23 / 35 | 5117 |
| 3 | 1 | 71.3 | 93.3 | 29 / 35 | 5264 |
| 4 | 1 | 70.0 | 89.5 | 24 / 35 | 5084 |
| 5 | 1 | 69.5 | 89.5 | 22 / 35 | 5009 |
| 6 | 1 | 70.2 | 90.2 | 23 / 35 | 5188 |
| 7 | 1 | 70.2 | 87.9 | 26 / 35 | 5364 |
| 8 | 1 | 69.5 | 88.6 | 22 / 35 | 5093 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 63 | 95% |
| voidious.micro.BlitzBat 1.05 | 55 | 98% |
| jdw.Hurricane 1.4 | 53 | 81% |
| ds.Oo 2.2 | 15 | 87% |
| gre.svman4.Morfeas 1.4.1 | 14 | 64% |
| awesomeness.Elite 1.0 | 8 | 100% |
| adt.Ar2 1.1 | 8 | 75% |
| gjr.Cephalosporin 0.1 | 5 | 80% |

Hadur died in 84 of 280 rounds, at a mean tick of 615. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 18 | 21% | 58 |
| jdw.Hurricane 1.4 | 14 | 17% | 55 |
| ds.Oo 2.2 | 14 | 17% | 32 |
| gre.svman4.Morfeas 1.4.1 | 11 | 13% | 29 |
| voidious.micro.BlitzBat 1.05 | 10 | 12% | 55 |
| awesomeness.Elite 1.0 | 7 | 8% | 17 |
| gjr.Cephalosporin 0.1 | 6 | 7% | 19 |
| adt.Ar2 1.1 | 4 | 5% | 14 |

Posture (Hadur's M records, 264 rounds): 162294 melee ticks, 33383 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54608 sent, 48611 reached their opponent, 8770 virtual hits (18.0% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 430 over 8 battles (53.8 per battle, most in one battle 153). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 96.3 | 227 / 280 | 1.33 | 23.1% | 62584 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.1% | 227 |
| ak.Fermat 2.0 | 2.1 | 14.4% | 25 |
| shu.nitro.LENIN .T34 | 3.5 | 12.2% | 19 |
| lrem.Spectre 0.4.4 | 3.5 | 12.0% | 5 |
| js.PinBall 1.6 | 5.0 | 10.3% | 2 |
| jaybot.adv.bots.JayBot 2.0 | 5.9 | 9.3% | 1 |
| gh.mini.GrubbmOne 1.0 | 7.3 | 7.3% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.9% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.5% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 95.2 | 26 / 35 | 7796 |
| 2 | 1 | 73.1 | 94.3 | 25 / 35 | 7437 |
| 3 | 1 | 75.2 | 99.0 | 32 / 35 | 8208 |
| 4 | 1 | 74.8 | 97.5 | 30 / 35 | 7853 |
| 5 | 1 | 73.4 | 92.4 | 24 / 35 | 7647 |
| 6 | 1 | 74.6 | 97.8 | 30 / 35 | 7541 |
| 7 | 1 | 74.5 | 96.2 | 29 / 35 | 7942 |
| 8 | 1 | 75.0 | 98.1 | 31 / 35 | 8160 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 103 | 88% |
| lrem.Spectre 0.4.4 | 65 | 95% |
| shu.nitro.LENIN .T34 | 55 | 84% |
| js.PinBall 1.6 | 17 | 88% |
| jaybot.adv.bots.JayBot 2.0 | 8 | 88% |
| fullsail.LaxativeTeaTwo 1.0 | 6 | 83% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 990. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 22 | 41% | 101 |
| shu.nitro.LENIN .T34 | 14 | 26% | 75 |
| lrem.Spectre 0.4.4 | 7 | 13% | 43 |
| jaybot.adv.bots.JayBot 2.0 | 6 | 11% | 19 |
| js.PinBall 1.6 | 3 | 6% | 27 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 4% | 10 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 204789 melee ticks, 60473 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 34 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62216 sent, 56077 reached their opponent, 13682 virtual hits (24.4% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 96.8 | 249 / 280 | 1.29 | 22.5% | 51849 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.5% | 249 |
| mk.Alpha 0.2.1 | 2.3 | 13.5% | 19 |
| EH.Eagle 1.0.6 | 3.0 | 11.3% | 3 |
| techdude.kombat.FlamingKombat 1.5 | 5.3 | 9.1% | 0 |
| joe.ADinosaur 1.0 | 5.6 | 8.7% | 0 |
| wee.Gem 1.8.4 | 6.3 | 8.4% | 3 |
| throxbot.ThroxBot 0.1 | 6.5 | 8.4% | 4 |
| sheldor.melee.nano.TestMelee 0.1 | 6.6 | 8.2% | 2 |
| caimano.Furia_Ceca 0.22 | 8.9 | 5.4% | 0 |
| cs.Grudge 1.0 | 9.6 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 98.7 | 31 / 35 | 6844 |
| 2 | 1 | 72.9 | 97.1 | 33 / 35 | 6458 |
| 3 | 1 | 73.4 | 97.8 | 32 / 35 | 6555 |
| 4 | 1 | 72.6 | 97.1 | 30 / 35 | 6222 |
| 5 | 1 | 72.5 | 94.3 | 31 / 35 | 6502 |
| 6 | 1 | 73.5 | 98.1 | 31 / 35 | 6892 |
| 7 | 1 | 72.4 | 95.9 | 30 / 35 | 6065 |
| 8 | 1 | 72.6 | 95.2 | 31 / 35 | 6311 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 148 | 93% |
| EH.Eagle 1.0.6 | 52 | 96% |
| throxbot.ThroxBot 0.1 | 25 | 92% |
| techdude.kombat.FlamingKombat 1.5 | 12 | 100% |
| joe.ADinosaur 1.0 | 9 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 8 | 100% |
| caimano.Furia_Ceca 0.22 | 5 | 100% |
| wee.Gem 1.8.4 | 3 | 100% |

Hadur died in 33 of 280 rounds, at a mean tick of 749. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 11 | 33% | 123 |
| throxbot.ThroxBot 0.1 | 6 | 18% | 21 |
| EH.Eagle 1.0.6 | 5 | 15% | 58 |
| joe.ADinosaur 1.0 | 3 | 9% | 17 |
| caimano.Furia_Ceca 0.22 | 3 | 9% | 6 |
| wee.Gem 1.8.4 | 2 | 6% | 15 |
| sheldor.melee.nano.TestMelee 0.1 | 2 | 6% | 12 |
| techdude.kombat.FlamingKombat 1.5 | 1 | 3% | 27 |

Posture (Hadur's M records, 265 rounds): 167227 melee ticks, 53393 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 52248 sent, 46012 reached their opponent, 10621 virtual hits (23.1% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 93.0 | 218 / 280 | 1.63 | 20.4% | 40733 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.4% | 218 |
| kid.test.NightFox .2 | 2.0 | 14.8% | 28 |
| uji.Antique 1.0 | 3.4 | 11.1% | 14 |
| qohnil.blot.BlotBot 3.61 | 4.4 | 10.2% | 10 |
| pfvicm.Sobieski 7.2.3b | 4.8 | 9.8% | 4 |
| amk.ChumbaWumba 0.3 | 6.1 | 8.4% | 2 |
| ahr.ice.Ice 1.0.2 | 6.4 | 8.1% | 3 |
| matt.advanced.Katana 1.0 | 8.6 | 6.1% | 0 |
| stelo.Lifestealer 1.0 | 9.1 | 5.5% | 0 |
| stelo.PianistNano 1.2 | 9.3 | 5.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 96.2 | 29 / 35 | 5403 |
| 2 | 1 | 70.8 | 94.9 | 27 / 35 | 5108 |
| 3 | 1 | 71.4 | 95.2 | 29 / 35 | 5326 |
| 4 | 1 | 69.7 | 89.5 | 26 / 35 | 5110 |
| 5 | 1 | 69.8 | 91.1 | 26 / 35 | 4882 |
| 6 | 1 | 69.0 | 89.8 | 23 / 35 | 4679 |
| 7 | 1 | 71.3 | 94.6 | 32 / 35 | 5182 |
| 8 | 1 | 70.5 | 92.7 | 26 / 35 | 5043 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 128 | 93% |
| uji.Antique 1.0 | 40 | 93% |
| qohnil.blot.BlotBot 3.61 | 19 | 79% |
| pfvicm.Sobieski 7.2.3b | 17 | 100% |
| amk.ChumbaWumba 0.3 | 16 | 100% |
| ahr.ice.Ice 1.0.2 | 12 | 92% |
| stelo.PianistNano 1.2 | 2 | 100% |
| stelo.Lifestealer 1.0 | 1 | 100% |

Hadur died in 63 of 280 rounds, at a mean tick of 659. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 14 | 22% | 74 |
| kid.test.NightFox .2 | 14 | 22% | 65 |
| pfvicm.Sobieski 7.2.3b | 12 | 19% | 32 |
| qohnil.blot.BlotBot 3.61 | 8 | 13% | 32 |
| amk.ChumbaWumba 0.3 | 7 | 11% | 24 |
| ahr.ice.Ice 1.0.2 | 5 | 8% | 27 |
| stelo.Lifestealer 1.0 | 2 | 3% | 7 |
| matt.advanced.Katana 1.0 | 1 | 2% | 9 |
| stelo.PianistNano 1.2 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 164290 melee ticks, 46774 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 55 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 53441 sent, 47265 reached their opponent, 7653 virtual hits (16.2% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 227 over 8 battles (28.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 91.3 | 203 / 280 | 1.78 | 21.4% | 48719 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.4% | 203 |
| zyx.mega.YersiniaPestis 3.1 | 2.4 | 14.5% | 33 |
| deewiant.Anomaly 0.2 | 2.6 | 14.3% | 31 |
| myl.micro.Troodon 1.10 | 4.1 | 12.1% | 7 |
| jok.PheonixM 0.1.2 | 5.0 | 10.3% | 4 |
| ph.melee.ArcherME 0.3 | 5.9 | 8.4% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.0% | 0 |
| DBall.Anarchy 0.1 | 8.3 | 4.9% | 0 |
| ap.Frederick 1.1 | 9.0 | 4.0% | 2 |
| jangs.ns51 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 88.9 | 23 / 35 | 6218 |
| 2 | 1 | 72.2 | 93.0 | 24 / 35 | 5789 |
| 3 | 1 | 72.2 | 90.5 | 23 / 35 | 6160 |
| 4 | 1 | 70.8 | 87.6 | 24 / 35 | 5554 |
| 5 | 1 | 73.6 | 95.9 | 28 / 35 | 6477 |
| 6 | 1 | 72.5 | 90.8 | 27 / 35 | 6120 |
| 7 | 1 | 72.4 | 93.0 | 27 / 35 | 6135 |
| 8 | 1 | 72.4 | 90.8 | 27 / 35 | 6266 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 95 | 91% |
| zyx.mega.YersiniaPestis 3.1 | 86 | 86% |
| myl.micro.Troodon 1.10 | 23 | 96% |
| jok.PheonixM 0.1.2 | 17 | 94% |
| ph.melee.ArcherME 0.3 | 3 | 100% |
| jangs.ns51 1.0 | 1 | 100% |
| fullsail.TimbotNoPrediction 1.0 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 797. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 30 | 38% | 110 |
| zyx.mega.YersiniaPestis 3.1 | 27 | 35% | 98 |
| myl.micro.Troodon 1.10 | 9 | 12% | 28 |
| jok.PheonixM 0.1.2 | 7 | 9% | 28 |
| ph.melee.ArcherME 0.3 | 3 | 4% | 7 |
| fullsail.TimbotNoPrediction 1.0 | 2 | 3% | 3 |
| DBall.Anarchy 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 200810 melee ticks, 91843 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 32 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 63673 sent, 57646 reached their opponent, 9459 virtual hits (16.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 215 over 8 battles (26.9 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 86.1 | 149 / 280 | 2.11 | 21.0% | 43657 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.0% | 149 |
| darkcanuck.B26354 1.06 | 2.5 | 15.4% | 65 |
| oog.melee.Capulet 1.2 | 3.1 | 13.9% | 34 |
| stelo.PastFuture 2.3.2 | 3.4 | 13.7% | 17 |
| intruder.PrairieWolf 2.61 | 5.1 | 9.5% | 7 |
| tripphippy.Alice 1.1 | 6.4 | 8.8% | 3 |
| fowl3628800.LightningBolt 2.6.0 | 7.3 | 7.0% | 3 |
| ntc.Opposite 1.5 | 7.3 | 7.7% | 2 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 87.1 | 19 / 35 | 5376 |
| 2 | 1 | 66.0 | 76.4 | 12 / 35 | 5011 |
| 3 | 1 | 70.3 | 91.4 | 23 / 35 | 5401 |
| 4 | 1 | 68.3 | 82.9 | 17 / 35 | 5270 |
| 5 | 1 | 67.8 | 81.4 | 14 / 35 | 5411 |
| 6 | 1 | 70.5 | 90.0 | 20 / 35 | 5456 |
| 7 | 1 | 71.7 | 92.1 | 23 / 35 | 6230 |
| 8 | 1 | 69.7 | 87.5 | 21 / 35 | 5502 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 76 | 64% |
| oog.melee.Capulet 1.2 | 55 | 73% |
| stelo.PastFuture 2.3.2 | 38 | 89% |
| intruder.PrairieWolf 2.61 | 14 | 100% |
| tripphippy.Alice 1.1 | 8 | 100% |
| fowl3628800.LightningBolt 2.6.0 | 5 | 80% |
| ntc.Opposite 1.5 | 1 | 0% |

Hadur died in 131 of 280 rounds, at a mean tick of 932. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 47 | 36% | 90 |
| oog.melee.Capulet 1.2 | 29 | 22% | 71 |
| stelo.PastFuture 2.3.2 | 25 | 19% | 61 |
| fowl3628800.LightningBolt 2.6.0 | 10 | 8% | 12 |
| tripphippy.Alice 1.1 | 9 | 7% | 17 |
| ntc.Opposite 1.5 | 6 | 5% | 7 |
| intruder.PrairieWolf 2.61 | 5 | 4% | 22 |

Posture (Hadur's M records, 268 rounds): 211832 melee ticks, 66750 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 56 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 59115 sent, 53374 reached their opponent, 9835 virtual hits (18.4% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 87.5 | 147 / 280 | 2.13 | 19.0% | 40917 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.0% | 147 |
| abc.Shadow 3.84i | 2.0 | 16.7% | 83 |
| gh.mini.Griezel 0.2 | 3.4 | 12.7% | 38 |
| spinnercat.micro.Tyger 0.1 | 4.3 | 10.8% | 7 |
| d414.nano.Quantum 1.0.0 | 4.4 | 10.9% | 2 |
| gh.nano.Grofvuil 0.2 | 6.0 | 8.2% | 1 |
| timmit.nano.TimDog 0.33 | 7.0 | 7.0% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 8.5 | 5.2% | 0 |
| tlp.ThreeLeggedPig 1 | 9.3 | 4.8% | 1 |
| fm.mammillarias 1.3 | 9.3 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 88.6 | 20 / 35 | 5242 |
| 2 | 1 | 70.2 | 90.5 | 23 / 35 | 5250 |
| 3 | 1 | 67.9 | 86.0 | 17 / 35 | 4767 |
| 4 | 1 | 68.3 | 84.4 | 18 / 35 | 4996 |
| 5 | 1 | 68.2 | 85.7 | 11 / 35 | 5259 |
| 6 | 1 | 67.7 | 83.2 | 15 / 35 | 4805 |
| 7 | 1 | 70.0 | 90.5 | 22 / 35 | 5133 |
| 8 | 1 | 70.5 | 90.8 | 21 / 35 | 5465 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 107 | 69% |
| gh.mini.Griezel 0.2 | 45 | 71% |
| d414.nano.Quantum 1.0.0 | 26 | 92% |
| spinnercat.micro.Tyger 0.1 | 8 | 75% |
| timmit.nano.TimDog 0.33 | 5 | 100% |
| gh.nano.Grofvuil 0.2 | 3 | 100% |
| fm.mammillarias 1.3 | 2 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 100% |

Hadur died in 133 of 280 rounds, at a mean tick of 877. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 66 | 50% | 132 |
| gh.mini.Griezel 0.2 | 25 | 19% | 56 |
| d414.nano.Quantum 1.0.0 | 13 | 10% | 33 |
| spinnercat.micro.Tyger 0.1 | 11 | 8% | 20 |
| gh.nano.Grofvuil 0.2 | 7 | 5% | 13 |
| timmit.nano.TimDog 0.33 | 6 | 5% | 11 |
| Gecko.ultimateGeckoBot 1.0 | 3 | 2% | 6 |
| fm.mammillarias 1.3 | 2 | 2% | 4 |
| tlp.ThreeLeggedPig 1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 199632 melee ticks, 67447 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 30 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 61132 sent, 54815 reached their opponent, 9301 virtual hits (17.0% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 8 battles (34.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 92.1 | 201 / 280 | 1.71 | 20.4% | 45638 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.4% | 201 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.5% | 52 |
| apc.botM 3.0 | 3.4 | 11.0% | 5 |
| lxx.ConceptA 0.8 | 4.1 | 10.4% | 5 |
| vjik.UnViolation 1.1 | 4.8 | 9.7% | 9 |
| bayen.UbaMicro 1.4 | 5.8 | 8.5% | 6 |
| panzer.Panzer 0.2 | 7.5 | 7.4% | 0 |
| conscience.Electron 1.3g | 8.3 | 6.3% | 0 |
| yk.JahMicro 1.0 | 8.8 | 6.5% | 1 |
| donjezza.Jezza 1.0 | 9.5 | 5.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.8 | 89.2 | 26 / 35 | 5493 |
| 2 | 1 | 71.1 | 95.9 | 26 / 35 | 5777 |
| 3 | 1 | 70.4 | 92.7 | 24 / 35 | 5933 |
| 4 | 1 | 70.6 | 94.3 | 25 / 35 | 5582 |
| 5 | 1 | 69.6 | 91.4 | 24 / 35 | 5628 |
| 6 | 1 | 71.4 | 94.9 | 25 / 35 | 5875 |
| 7 | 1 | 71.0 | 92.1 | 27 / 35 | 5997 |
| 8 | 1 | 68.6 | 86.7 | 24 / 35 | 5353 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 125 | 75% |
| apc.botM 3.0 | 44 | 95% |
| lxx.ConceptA 0.8 | 22 | 91% |
| vjik.UnViolation 1.1 | 15 | 87% |
| bayen.UbaMicro 1.4 | 14 | 86% |
| donjezza.Jezza 1.0 | 8 | 88% |
| yk.JahMicro 1.0 | 7 | 86% |
| panzer.Panzer 0.2 | 6 | 100% |
| conscience.Electron 1.3g | 1 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 737. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 42 | 53% | 123 |
| lxx.ConceptA 0.8 | 18 | 23% | 43 |
| vjik.UnViolation 1.1 | 6 | 8% | 24 |
| conscience.Electron 1.3g | 5 | 6% | 14 |
| apc.botM 3.0 | 4 | 5% | 44 |
| bayen.UbaMicro 1.4 | 4 | 5% | 13 |
| donjezza.Jezza 1.0 | 1 | 1% | 4 |
| yk.JahMicro 1.0 | 0 | 0% | 9 |
| panzer.Panzer 0.2 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 162828 melee ticks, 69995 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 65 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 52533 sent, 46334 reached their opponent, 9065 virtual hits (19.6% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 268 over 8 battles (33.5 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.9 | 197 / 280 | 1.64 | 21.2% | 47746 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.2% | 197 |
| maribo.Quester 0.3 | 2.0 | 15.2% | 42 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 12.7% | 17 |
| labg.Cataclysm 2.05 | 4.5 | 10.6% | 14 |
| gre.svman4.Leonidas 1.3.2 | 4.5 | 10.7% | 6 |
| baal.nano.N 1.42 | 6.1 | 8.6% | 2 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.9 | 8.0% | 2 |
| zyx.micro.Ant 1.1 | 8.4 | 5.1% | 0 |
| sanja.First 0.1 | 8.6 | 5.0% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 91.1 | 24 / 35 | 6149 |
| 2 | 1 | 72.1 | 95.6 | 26 / 35 | 5914 |
| 3 | 1 | 72.2 | 93.3 | 27 / 35 | 6082 |
| 4 | 1 | 71.3 | 91.1 | 25 / 35 | 5730 |
| 5 | 1 | 72.1 | 93.0 | 25 / 35 | 6168 |
| 6 | 1 | 72.3 | 94.0 | 27 / 35 | 5988 |
| 7 | 1 | 71.6 | 90.8 | 21 / 35 | 5822 |
| 8 | 1 | 71.8 | 94.0 | 22 / 35 | 5893 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 102 | 81% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 57 | 89% |
| gre.svman4.Leonidas 1.3.2 | 36 | 94% |
| labg.Cataclysm 2.05 | 21 | 76% |
| kinsen.melee.Angsaichmophobia 1.8c | 7 | 100% |
| baal.nano.N 1.42 | 5 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 994. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 32 | 38% | 103 |
| gre.svman4.Leonidas 1.3.2 | 16 | 19% | 42 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 15 | 18% | 66 |
| labg.Cataclysm 2.05 | 14 | 16% | 32 |
| baal.nano.N 1.42 | 4 | 5% | 16 |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 4% | 8 |
| zyx.micro.Ant 1.1 | 1 | 1% | 8 |
| sanja.First 0.1 | 0 | 0% | 5 |

Posture (Hadur's M records, 268 rounds): 227458 melee ticks, 77195 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 88 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 68892 sent, 62599 reached their opponent, 9857 virtual hits (15.7% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 236 over 8 battles (29.5 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.3 | 201 / 280 | 1.60 | 21.2% | 52024 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.2% | 201 |
| kid.Gladiator .7.2 | 2.4 | 15.4% | 29 |
| stelo.Spread 0.9 | 2.6 | 14.6% | 30 |
| jcs.Seth 1.8 | 4.4 | 11.0% | 16 |
| tcf.Reach 3 | 4.6 | 10.6% | 3 |
| cli.Dancer 1.1 | 6.0 | 8.8% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.5% | 2 |
| amk.Punbot.Punbot 0.01 | 8.1 | 5.2% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.1% | 0 |
| sample.RamFire 1.0 | 9.8 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 91.7 | 25 / 35 | 6561 |
| 2 | 1 | 72.5 | 94.9 | 27 / 35 | 6244 |
| 3 | 1 | 72.0 | 91.4 | 23 / 35 | 6771 |
| 4 | 1 | 72.6 | 94.3 | 25 / 35 | 6593 |
| 5 | 1 | 73.9 | 98.4 | 31 / 35 | 6792 |
| 6 | 1 | 71.7 | 93.0 | 23 / 35 | 6319 |
| 7 | 1 | 72.8 | 94.0 | 27 / 35 | 6536 |
| 8 | 1 | 70.7 | 88.9 | 20 / 35 | 6208 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 102 | 87% |
| stelo.Spread 0.9 | 75 | 84% |
| jcs.Seth 1.8 | 32 | 88% |
| tcf.Reach 3 | 11 | 100% |
| ratosh.Wesco 1.4 | 6 | 67% |
| cli.Dancer 1.1 | 4 | 100% |
| sample.VelociRobot 1.0 | 1 | 100% |

Hadur died in 80 of 280 rounds, at a mean tick of 987. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 33 | 41% | 108 |
| stelo.Spread 0.9 | 26 | 33% | 82 |
| tcf.Reach 3 | 9 | 11% | 25 |
| jcs.Seth 1.8 | 8 | 10% | 43 |
| ratosh.Wesco 1.4 | 2 | 3% | 6 |
| sample.VelociRobot 1.0 | 1 | 1% | 3 |
| cli.Dancer 1.1 | 0 | 0% | 10 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 211141 melee ticks, 114961 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 89 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62772 sent, 56583 reached their opponent, 9608 virtual hits (17.0% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 201 over 8 battles (25.1 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 86.1 | 96 / 280 | 2.25 | 17.8% | 37888 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.3 | 18.7% | 155 |
| hadur117.Hadur 3.27.1aa | 1.8 | 17.8% | 96 |
| gh.mini.Gruwel 0.9 | 3.1 | 12.8% | 16 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.3 | 11.7% | 10 |
| rz.HawkOnFire 0.1 | 4.6 | 11.5% | 4 |
| wit.Chuliath 1.0 | 6.8 | 6.5% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.1 | 6.1% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.1 | 5.4% | 0 |
| dans.Cinnamon 1.2 | 8.6 | 4.8% | 0 |
| stelo.MyAgileRobot 0.2 | 9.4 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.5 | 79.7 | 10 / 35 | 4227 |
| 2 | 1 | 67.8 | 86.7 | 12 / 35 | 4742 |
| 3 | 1 | 68.8 | 86.3 | 16 / 35 | 4989 |
| 4 | 2 | 68.5 | 87.3 | 13 / 35 | 4980 |
| 5 | 2 | 67.9 | 87.0 | 11 / 35 | 4611 |
| 6 | 2 | 68.5 | 88.6 | 13 / 35 | 4897 |
| 7 | 2 | 68.2 | 87.6 | 12 / 35 | 4761 |
| 8 | 2 | 67.3 | 85.4 | 9 / 35 | 4681 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 137 | 39% |
| gh.mini.Gruwel 0.9 | 27 | 81% |
| dmh.robocode.robot.BlackDeath 9.2 | 19 | 58% |
| rz.HawkOnFire 0.1 | 8 | 88% |
| wit.Chuliath 1.0 | 2 | 100% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |

Hadur died in 184 of 280 rounds, at a mean tick of 1116. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 116 | 63% | 174 |
| gh.mini.Gruwel 0.9 | 25 | 14% | 47 |
| dmh.robocode.robot.BlackDeath 9.2 | 18 | 10% | 28 |
| rz.HawkOnFire 0.1 | 18 | 10% | 21 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 4 | 2% | 6 |
| wit.Chuliath 1.0 | 2 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 194511 melee ticks, 132566 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56884 sent, 50618 reached their opponent, 8022 virtual hits (15.8% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 303 over 8 battles (37.9 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.2 | 245 / 280 | 1.34 | 23.2% | 56514 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 245 |
| alpha.RainingFire 1.0 | 2.3 | 12.2% | 5 |
| bzdp.Pansy 2.1 | 3.5 | 11.7% | 8 |
| bvh.micro.Freya 0.3 | 4.1 | 11.2% | 8 |
| mz.Cork 0.1 | 4.5 | 11.0% | 9 |
| m3thos.Eva02 0.7.1 | 6.0 | 9.7% | 4 |
| bvh.mini.Fenrir 0.39 | 6.6 | 8.9% | 1 |
| dl.BetterWalls 1.0 | 8.0 | 5.0% | 0 |
| squidM.TentalceMeleeNano 1.1 | 9.1 | 3.7% | 0 |
| sample.MyFirstRobot 1.0 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 94.9 | 28 / 35 | 6903 |
| 2 | 1 | 74.7 | 98.7 | 33 / 35 | 7163 |
| 3 | 1 | 74.5 | 97.5 | 33 / 35 | 7022 |
| 4 | 1 | 73.8 | 96.5 | 29 / 35 | 6972 |
| 5 | 1 | 74.5 | 96.5 | 33 / 35 | 7376 |
| 6 | 1 | 73.5 | 94.6 | 31 / 35 | 6787 |
| 7 | 1 | 74.3 | 97.5 | 32 / 35 | 7095 |
| 8 | 1 | 73.2 | 93.7 | 26 / 35 | 7196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| alpha.RainingFire 1.0 | 55 | 98% |
| bzdp.Pansy 2.1 | 55 | 100% |
| bvh.micro.Freya 0.3 | 52 | 96% |
| mz.Cork 0.1 | 47 | 94% |
| bvh.mini.Fenrir 0.39 | 23 | 100% |
| m3thos.Eva02 0.7.1 | 19 | 95% |
| sample.MyFirstRobot 1.0 | 1 | 100% |

Hadur died in 35 of 280 rounds, at a mean tick of 747. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.micro.Freya 0.3 | 9 | 26% | 52 |
| alpha.RainingFire 1.0 | 7 | 20% | 58 |
| m3thos.Eva02 0.7.1 | 7 | 20% | 43 |
| mz.Cork 0.1 | 6 | 17% | 49 |
| bvh.mini.Fenrir 0.39 | 5 | 14% | 20 |
| bzdp.Pansy 2.1 | 1 | 3% | 42 |
| dl.BetterWalls 1.0 | 0 | 0% | 10 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 6 |

Posture (Hadur's M records, 264 rounds): 185718 melee ticks, 56448 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60630 sent, 54626 reached their opponent, 11522 virtual hits (21.1% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 368 over 8 battles (46.0 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 89.2 | 225 / 280 | 1.97 | 19.9% | 49011 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.9% | 225 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.0 | 10.5% | 11 |
| germ.TheMind .2 | 3.8 | 10.1% | 8 |
| stelo.UntouchableNano 1.3 | 5.3 | 9.3% | 9 |
| EBBU.Sim2 1.02 | 5.5 | 9.2% | 8 |
| mn.nano.perceptual.Impact 1.3.0 | 5.5 | 9.0% | 1 |
| agrach.Dalek 1.0 | 6.1 | 9.0% | 11 |
| mb.Beast 0.1 | 7.4 | 8.1% | 3 |
| lmk.ACPFinal 0.1 | 7.6 | 8.2% | 3 |
| skm.Ryubot 1.0 | 9.9 | 6.7% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.1 | 95.9 | 33 / 35 | 6389 |
| 2 | 1 | 70.2 | 91.7 | 28 / 35 | 6446 |
| 3 | 1 | 67.6 | 84.4 | 24 / 35 | 5788 |
| 4 | 1 | 69.9 | 90.8 | 30 / 35 | 6175 |
| 5 | 1 | 68.5 | 86.7 | 26 / 35 | 6216 |
| 6 | 1 | 68.6 | 86.7 | 29 / 35 | 5907 |
| 7 | 1 | 69.1 | 87.6 | 28 / 35 | 6047 |
| 8 | 1 | 69.3 | 89.8 | 27 / 35 | 6043 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 39 | 97% |
| agrach.Dalek 1.0 | 36 | 94% |
| germ.TheMind .2 | 30 | 100% |
| mb.Beast 0.1 | 27 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 27 | 100% |
| EBBU.Sim2 1.02 | 26 | 88% |
| lmk.ACPFinal 0.1 | 26 | 96% |
| skm.Ryubot 1.0 | 13 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 9 | 89% |

Hadur died in 55 of 280 rounds, at a mean tick of 347. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 19 | 35% | 30 |
| agrach.Dalek 1.0 | 9 | 16% | 53 |
| EBBU.Sim2 1.02 | 7 | 13% | 33 |
| com.syncleus.robocode.Dreadnaught 0.1 | 6 | 11% | 47 |
| lmk.ACPFinal 0.1 | 5 | 9% | 27 |
| stelo.UntouchableNano 1.3 | 3 | 5% | 35 |
| germ.TheMind .2 | 3 | 5% | 23 |
| mb.Beast 0.1 | 3 | 5% | 21 |
| skm.Ryubot 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 266 rounds): 120372 melee ticks, 27461 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 48 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 39284 sent, 33278 reached their opponent, 9782 virtual hits (29.4% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 207 over 8 battles (25.9 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 93.6 | 204 / 280 | 1.58 | 21.1% | 49201 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.1% | 204 |
| justin.Mallais 14.0 | 2.0 | 15.6% | 49 |
| bvh.mini.Freya 0.55 | 3.0 | 12.8% | 9 |
| bts.mega.Gnarly 1.4 | 4.3 | 10.3% | 10 |
| cs.Wren 1.0 | 5.4 | 9.8% | 3 |
| kdf.KoulDestroyer 1.0 | 5.4 | 9.9% | 4 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.4 | 6.5% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.8 | 5.9% | 1 |
| matt.UnderDark3 2.4.34 | 9.0 | 4.5% | 0 |
| bzdp.BoxCar 2.0 | 9.9 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 90.5 | 21 / 35 | 6050 |
| 2 | 1 | 71.8 | 93.3 | 25 / 35 | 6125 |
| 3 | 1 | 72.0 | 92.4 | 28 / 35 | 6092 |
| 4 | 1 | 72.0 | 95.6 | 26 / 35 | 6165 |
| 5 | 1 | 72.6 | 95.2 | 26 / 35 | 6353 |
| 6 | 1 | 72.0 | 94.0 | 27 / 35 | 6094 |
| 7 | 1 | 71.5 | 93.7 | 26 / 35 | 5787 |
| 8 | 1 | 72.2 | 94.0 | 25 / 35 | 6535 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 124 | 84% |
| bvh.mini.Freya 0.55 | 39 | 92% |
| bts.mega.Gnarly 1.4 | 36 | 92% |
| kdf.KoulDestroyer 1.0 | 20 | 95% |
| cs.Wren 1.0 | 11 | 91% |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 50% |
| matt.UnderDark3 2.4.34 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 779. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 36 | 46% | 124 |
| bts.mega.Gnarly 1.4 | 13 | 17% | 48 |
| bvh.mini.Freya 0.55 | 12 | 15% | 36 |
| kdf.KoulDestroyer 1.0 | 9 | 12% | 34 |
| cs.Wren 1.0 | 5 | 6% | 20 |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 3% | 8 |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 1% | 9 |

Posture (Hadur's M records, 265 rounds): 180969 melee ticks, 57285 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 54 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55951 sent, 49544 reached their opponent, 10835 virtual hits (21.9% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1aa against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 8 battles (30.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 96.1 | 229 / 280 | 1.31 | 24.8% | 54360 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 24.8% | 229 |
| bvh.fry.Freya 0.82 | 2.0 | 16.0% | 9 |
| az.Ololobot 0.2.4 | 3.0 | 14.0% | 38 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.8% | 2 |
| gimp.GimpBot 0.1 | 4.8 | 9.2% | 1 |
| apollokidd.ApolloKidd 0.9 | 6.9 | 7.4% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.1 | 6.9% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.3 | 6.4% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 96.1 | 28 / 35 | 7075 |
| 2 | 1 | 73.9 | 97.5 | 30 / 35 | 6983 |
| 3 | 1 | 72.7 | 95.4 | 25 / 35 | 6569 |
| 4 | 1 | 72.8 | 95.0 | 27 / 35 | 6740 |
| 5 | 1 | 73.6 | 96.1 | 31 / 35 | 6860 |
| 6 | 1 | 72.9 | 94.3 | 27 / 35 | 6810 |
| 7 | 1 | 72.5 | 95.0 | 28 / 35 | 6381 |
| 8 | 1 | 74.2 | 99.3 | 33 / 35 | 6942 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 117 | 82% |
| bvh.fry.Freya 0.82 | 105 | 93% |
| gimp.GimpBot 0.1 | 17 | 100% |
| winamp32.micro.MicroMacro 1.0 | 15 | 93% |
| stelo.SoRobotNanoMelee 1.2 | 2 | 100% |
| apollokidd.ApolloKidd 0.9 | 2 | 100% |

Hadur died in 52 of 280 rounds, at a mean tick of 1169. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 28 | 54% | 128 |
| bvh.fry.Freya 0.82 | 17 | 33% | 83 |
| gimp.GimpBot 0.1 | 3 | 6% | 26 |
| winamp32.micro.MicroMacro 1.0 | 3 | 6% | 23 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 2% | 4 |
| apollokidd.ApolloKidd 0.9 | 0 | 0% | 8 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 6 |
| dcs.Eater_of_Worlds 1.1.3-A | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 199378 melee ticks, 114272 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 55910 sent, 50332 reached their opponent, 9745 virtual hits (19.4% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 93.3 | 218 / 280 | 1.60 | 22.0% | 52331 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.0% | 218 |
| kawigi.mini.Coriantumr 1.1 | 2.3 | 14.0% | 29 |
| kano.gamma.KanoGamma 1.8 | 2.8 | 12.9% | 15 |
| Polkwane.SmashMelee 1.0 | 4.5 | 10.5% | 5 |
| mz.AntiGrav 1.0 | 4.6 | 10.3% | 5 |
| alpha.BlackIce 1.0 | 6.4 | 9.0% | 3 |
| stelo.Randomness 1.0 | 6.5 | 8.9% | 3 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.2% | 2 |
| testantiswapgun.AntiSwap 1.0 | 9.1 | 3.5% | 0 |
| sample.Corners 1.0 | 9.9 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 88.9 | 27 / 35 | 6355 |
| 2 | 1 | 72.8 | 94.0 | 24 / 35 | 6456 |
| 3 | 1 | 72.8 | 94.9 | 28 / 35 | 6165 |
| 4 | 1 | 72.2 | 91.4 | 28 / 35 | 6392 |
| 5 | 1 | 72.9 | 93.0 | 29 / 35 | 6494 |
| 6 | 1 | 73.9 | 95.9 | 27 / 35 | 7108 |
| 7 | 1 | 72.3 | 91.1 | 27 / 35 | 6376 |
| 8 | 1 | 73.8 | 97.1 | 28 / 35 | 6985 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 93 | 92% |
| kano.gamma.KanoGamma 1.8 | 67 | 87% |
| Polkwane.SmashMelee 1.0 | 26 | 96% |
| mz.AntiGrav 1.0 | 25 | 100% |
| stelo.Randomness 1.0 | 17 | 88% |
| amk.superstrike.SuperStrike 0.3 | 6 | 83% |
| alpha.BlackIce 1.0 | 4 | 75% |
| testantiswapgun.AntiSwap 1.0 | 1 | 100% |

Hadur died in 62 of 280 rounds, at a mean tick of 756. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 18 | 29% | 78 |
| kano.gamma.KanoGamma 1.8 | 16 | 26% | 70 |
| Polkwane.SmashMelee 1.0 | 9 | 15% | 28 |
| alpha.BlackIce 1.0 | 8 | 13% | 21 |
| stelo.Randomness 1.0 | 6 | 10% | 36 |
| amk.superstrike.SuperStrike 0.3 | 3 | 5% | 13 |
| mz.AntiGrav 1.0 | 2 | 3% | 27 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 3 |
| sample.Corners 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 190261 melee ticks, 56467 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 118 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 118 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59605 sent, 53449 reached their opponent, 11246 virtual hits (21.0% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 175 over 8 battles (21.9 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 89.4 | 169 / 280 | 1.96 | 19.6% | 42884 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.6% | 169 |
| eem.EvBotNG v12.8 | 2.0 | 15.6% | 65 |
| ary.Swarm 1.1 | 3.1 | 13.2% | 12 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.4% | 18 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 11.0% | 10 |
| shrub.Silver v048 | 6.0 | 9.1% | 4 |
| zyx.nano.Ant 1.1 | 7.0 | 6.8% | 0 |
| stelo.Mirror 1.1 | 8.1 | 5.4% | 1 |
| jsal.Jsalbot 1.0 | 8.9 | 4.9% | 1 |
| acogdev.alpha 0.2 | 10.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 88.9 | 16 / 35 | 5432 |
| 2 | 1 | 70.5 | 90.2 | 21 / 35 | 5302 |
| 3 | 1 | 69.9 | 87.3 | 23 / 35 | 5126 |
| 4 | 1 | 70.5 | 92.1 | 22 / 35 | 5281 |
| 5 | 1 | 70.1 | 88.6 | 20 / 35 | 5548 |
| 6 | 1 | 71.4 | 91.7 | 24 / 35 | 5655 |
| 7 | 1 | 69.9 | 87.6 | 21 / 35 | 5353 |
| 8 | 1 | 70.3 | 88.6 | 22 / 35 | 5187 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 117 | 72% |
| ary.Swarm 1.1 | 41 | 93% |
| lessonz.robocode.Oz 0.5.0 | 39 | 82% |
| simonton.nano.MeleeSeed 1.8 | 15 | 87% |
| stelo.Mirror 1.1 | 1 | 100% |
| shrub.Silver v048 | 1 | 100% |

Hadur died in 111 of 280 rounds, at a mean tick of 938. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 49 | 44% | 129 |
| ary.Swarm 1.1 | 26 | 23% | 55 |
| lessonz.robocode.Oz 0.5.0 | 17 | 15% | 46 |
| simonton.nano.MeleeSeed 1.8 | 11 | 10% | 29 |
| shrub.Silver v048 | 2 | 2% | 7 |
| stelo.Mirror 1.1 | 2 | 2% | 5 |
| acogdev.alpha 0.2 | 2 | 2% | 3 |
| jsal.Jsalbot 1.0 | 1 | 1% | 3 |
| zyx.nano.Ant 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 199642 melee ticks, 106717 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 55 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 61676 sent, 55370 reached their opponent, 8687 virtual hits (15.7% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 8 battles (30.5 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 97.4 | 252 / 280 | 1.24 | 23.4% | 61233 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.4% | 252 |
| wompi.Wallaby 5.1 | 2.0 | 14.6% | 15 |
| maribo.mini.MiniQuester 0.1 | 3.1 | 12.9% | 8 |
| ara.Shera 0.88 | 3.9 | 11.8% | 4 |
| amz.NanoClone 1.41 | 5.0 | 9.1% | 0 |
| dsw.StaticD 1.0 | 6.6 | 6.4% | 1 |
| maribo.IotaCT 1.1 | 7.6 | 6.0% | 0 |
| mme.NikeEnhanced 2.0 | 8.0 | 5.6% | 0 |
| stelo.MirrorMicro 1.0 | 8.1 | 5.7% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.6 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 98.4 | 33 / 35 | 8014 |
| 2 | 1 | 73.5 | 97.8 | 31 / 35 | 7013 |
| 3 | 1 | 74.0 | 96.2 | 32 / 35 | 7466 |
| 4 | 1 | 74.9 | 98.7 | 33 / 35 | 7915 |
| 5 | 1 | 74.3 | 97.1 | 30 / 35 | 7945 |
| 6 | 1 | 73.7 | 95.9 | 29 / 35 | 7453 |
| 7 | 1 | 74.1 | 96.5 | 31 / 35 | 7553 |
| 8 | 1 | 74.4 | 98.4 | 33 / 35 | 7874 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 153 | 97% |
| maribo.mini.MiniQuester 0.1 | 67 | 94% |
| ara.Shera 0.88 | 33 | 97% |
| amz.NanoClone 1.41 | 3 | 100% |
| stelo.MirrorMicro 1.0 | 2 | 100% |
| dsw.StaticD 1.0 | 2 | 100% |
| mme.NikeEnhanced 2.0 | 1 | 100% |

Hadur died in 28 of 280 rounds, at a mean tick of 885. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 10 | 36% | 133 |
| maribo.mini.MiniQuester 0.1 | 5 | 18% | 65 |
| ara.Shera 0.88 | 5 | 18% | 49 |
| dsw.StaticD 1.0 | 3 | 11% | 11 |
| amz.NanoClone 1.41 | 3 | 11% | 7 |
| maribo.IotaCT 1.1 | 2 | 7% | 6 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 4 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 196389 melee ticks, 67021 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 59941 sent, 54006 reached their opponent, 12793 virtual hits (23.7% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 84.3 | 98 / 280 | 2.41 | 18.0% | 41399 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.3 | 19.3% | 153 |
| hadur117.Hadur 3.27.1aa | 1.8 | 18.0% | 98 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.5% | 23 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.5% | 3 |
| wcsv.melee.EngineerMelee 0.1 | 5.3 | 10.3% | 5 |
| Krabb.akim2.Akim2 1.1b | 5.6 | 9.7% | 2 |
| mz.NanoGod 2.02 | 7.4 | 7.5% | 1 |
| jab.DiamondStealer 5 | 7.5 | 7.2% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.8% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.9 | 80.6 | 11 / 35 | 4971 |
| 2 | 2 | 68.2 | 81.9 | 13 / 35 | 5126 |
| 3 | 1 | 70.9 | 89.2 | 19 / 35 | 5494 |
| 4 | 2 | 67.3 | 82.5 | 6 / 35 | 4781 |
| 5 | 2 | 68.4 | 82.2 | 11 / 35 | 5248 |
| 6 | 2 | 68.3 | 82.9 | 11 / 35 | 5129 |
| 7 | 1 | 71.1 | 89.5 | 15 / 35 | 5759 |
| 8 | 2 | 68.8 | 85.7 | 12 / 35 | 4891 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 112 | 40% |
| brainfade.melee.Dusk 0.44 | 38 | 82% |
| dummy.micro.Sparrow 2.5 | 15 | 87% |
| wcsv.melee.EngineerMelee 0.1 | 6 | 67% |
| jab.DiamondStealer 5 | 2 | 100% |
| mz.NanoGod 2.02 | 2 | 100% |
| cvt.Firsty 1.0 | 1 | 100% |
| Krabb.akim2.Akim2 1.1b | 1 | 0% |

Hadur died in 186 of 280 rounds, at a mean tick of 1570. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 109 | 59% | 156 |
| brainfade.melee.Dusk 0.44 | 26 | 14% | 60 |
| dummy.micro.Sparrow 2.5 | 16 | 9% | 24 |
| wcsv.melee.EngineerMelee 0.1 | 14 | 8% | 17 |
| Krabb.akim2.Akim2 1.1b | 9 | 5% | 9 |
| mz.NanoGod 2.02 | 5 | 3% | 9 |
| jab.DiamondStealer 5 | 3 | 2% | 5 |
4 death(s) with no robot to name.

Posture (Hadur's M records, 269 rounds): 203423 melee ticks, 239748 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (269 rounds): longest scan gap while four or more were alive 32 ticks (269 rounds over 8); rounds whose longest gap at any count was over 8: 269; robots dropped as dead without a death event: 0.

Targeting waves (269 rounds): 61421 sent, 54987 reached their opponent, 9621 virtual hits (17.5% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 220 over 8 battles (27.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.5 | 235 / 280 | 1.31 | 23.2% | 58772 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 235 |
| stelo.Liblix 0.3.1 | 2.0 | 15.3% | 24 |
| tzu.TheArtOfWar 1.2 | 3.0 | 13.8% | 20 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.5% | 0 |
| disan.Chair 2.2.0 | 5.6 | 7.8% | 0 |
| jwirde.Gort 2.0 | 6.6 | 7.2% | 1 |
| stf.PanzerGeneral 0.1 | 6.8 | 6.9% | 0 |
| wompi.Quokka 1.6 | 7.1 | 6.9% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.4 | 4.9% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 94.6 | 28 / 35 | 7389 |
| 2 | 1 | 74.0 | 96.8 | 29 / 35 | 7357 |
| 3 | 1 | 74.2 | 96.8 | 30 / 35 | 7521 |
| 4 | 1 | 74.5 | 97.8 | 32 / 35 | 7517 |
| 5 | 1 | 72.9 | 94.6 | 26 / 35 | 6896 |
| 6 | 1 | 74.4 | 97.1 | 31 / 35 | 7553 |
| 7 | 1 | 73.7 | 97.5 | 29 / 35 | 7285 |
| 8 | 1 | 74.1 | 96.8 | 30 / 35 | 7254 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 137 | 93% |
| tzu.TheArtOfWar 1.2 | 94 | 86% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 16 | 100% |
| disan.Chair 2.2.0 | 6 | 100% |
| jwirde.Gort 2.0 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |

Hadur died in 45 of 280 rounds, at a mean tick of 949. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 23 | 51% | 156 |
| tzu.TheArtOfWar 1.2 | 18 | 40% | 83 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 2 | 4% | 13 |
| disan.Chair 2.2.0 | 1 | 2% | 8 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 5 |
| jwirde.Gort 2.0 | 0 | 0% | 6 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 3 |
| sample.Crazy 1.0 | 0 | 0% | 3 |
| wompi.Quokka 1.6 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 191787 melee ticks, 70079 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 49 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62689 sent, 56714 reached their opponent, 12133 virtual hits (21.4% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 253 over 8 battles (31.6 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 92.6 | 196 / 280 | 1.66 | 22.3% | 56485 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.3% | 196 |
| jje.BagPuss 1.2 | 2.0 | 12.7% | 12 |
| eem.IWillFireNoBullet v2.8 | 3.9 | 10.6% | 51 |
| sul.Lunar 1.1 | 4.0 | 10.5% | 12 |
| myl.nano.Graviton 1.10 | 4.4 | 10.3% | 3 |
| hvilela.HVilela 0.9 | 6.5 | 8.7% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.0 | 8.2% | 2 |
| fm.claire 1.7 | 7.3 | 8.1% | 2 |
| wit.Deep7 2.0 | 9.1 | 4.9% | 2 |
| abud.ThirdRobo 1.0 | 9.9 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 92.4 | 24 / 35 | 6892 |
| 2 | 1 | 72.2 | 91.4 | 23 / 35 | 6754 |
| 3 | 1 | 72.1 | 92.4 | 21 / 35 | 6979 |
| 4 | 1 | 72.8 | 93.0 | 29 / 35 | 6836 |
| 5 | 1 | 72.6 | 93.7 | 25 / 35 | 6843 |
| 6 | 1 | 74.7 | 98.7 | 31 / 35 | 7639 |
| 7 | 1 | 71.7 | 87.9 | 18 / 35 | 7143 |
| 8 | 1 | 72.8 | 91.4 | 25 / 35 | 7399 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 87 | 57% |
| jje.BagPuss 1.2 | 59 | 90% |
| myl.nano.Graviton 1.10 | 33 | 100% |
| sul.Lunar 1.1 | 27 | 85% |
| pez.mini.ChironexFleckeri 0.5 | 27 | 100% |
| fm.claire 1.7 | 6 | 83% |
| hvilela.HVilela 0.9 | 4 | 100% |
| wit.Deep7 2.0 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 1515. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 39 | 46% | 0 |
| jje.BagPuss 1.2 | 15 | 18% | 106 |
| myl.nano.Graviton 1.10 | 9 | 11% | 51 |
| sul.Lunar 1.1 | 8 | 9% | 42 |
| fm.claire 1.7 | 7 | 8% | 20 |
| pez.mini.ChironexFleckeri 0.5 | 3 | 4% | 29 |
| wit.Deep7 2.0 | 3 | 4% | 8 |
| hvilela.HVilela 0.9 | 1 | 1% | 20 |
| abud.ThirdRobo 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 227996 melee ticks, 119039 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 63 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 70048 sent, 64119 reached their opponent, 11055 virtual hits (17.2% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 192 over 8 battles (24.0 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 87.0 | 115 / 280 | 2.17 | 18.1% | 40890 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.1% | 115 |
| rsalesc.melee.Medina 0.4.5 | 2.5 | 16.1% | 86 |
| kc.mini.Mirage 0.2 | 2.5 | 16.4% | 67 |
| mz.MicroSheep 1.0 | 4.1 | 10.2% | 1 |
| cx.Princess 1.0 | 5.1 | 9.6% | 9 |
| sadoner.killer 0.2 | 5.9 | 8.8% | 3 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.3% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.8 | 5.1% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 82.9 | 12 / 35 | 5160 |
| 2 | 1 | 68.3 | 88.6 | 13 / 35 | 4909 |
| 3 | 1 | 68.6 | 86.3 | 15 / 35 | 5313 |
| 4 | 1 | 66.9 | 85.1 | 11 / 35 | 4739 |
| 5 | 1 | 69.0 | 87.6 | 19 / 35 | 5203 |
| 6 | 1 | 69.1 | 88.6 | 17 / 35 | 5254 |
| 7 | 1 | 67.1 | 86.7 | 11 / 35 | 4476 |
| 8 | 1 | 70.2 | 90.2 | 17 / 35 | 5836 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 95 | 73% |
| rsalesc.melee.Medina 0.4.5 | 74 | 47% |
| cx.Princess 1.0 | 9 | 33% |
| mz.MicroSheep 1.0 | 5 | 100% |
| arthord.NanoSatanMelee Beta | 3 | 100% |
| sadoner.killer 0.2 | 1 | 0% |

Hadur died in 166 of 280 rounds, at a mean tick of 1108. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 67 | 40% | 107 |
| kc.mini.Mirage 0.2 | 62 | 37% | 125 |
| mz.MicroSheep 1.0 | 12 | 7% | 17 |
| cx.Princess 1.0 | 12 | 7% | 16 |
| sadoner.killer 0.2 | 8 | 5% | 8 |
| arthord.NanoSatanMelee Beta | 4 | 2% | 7 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 198884 melee ticks, 135878 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 33 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 55337 sent, 48888 reached their opponent, 7675 virtual hits (15.7% of those reached).

