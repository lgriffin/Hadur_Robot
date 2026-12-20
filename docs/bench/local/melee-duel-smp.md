# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 281 over 8 battles (35.1 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.7 | 153 / 280 | 1.93 | 19.3% | 45436 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.1 | 19.3% | 153 |
| voidious.Diamond 1.8.28 | 1.9 | 17.8% | 102 |
| sgp.JollyNinja 3.53 | 3.4 | 11.4% | 16 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.8 | 11.5% | 3 |
| lorneswork.Predator 1.0 | 5.4 | 9.7% | 3 |
| mz.MicroGodMelee 1 | 5.9 | 9.4% | 2 |
| adt.Ar2 1.0 | 6.6 | 8.0% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.1 | 5.4% | 1 |
| skm.butterfly 1.0 | 8.9 | 4.6% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 88.6 | 14 / 35 | 5778 |
| 2 | 1 | 69.9 | 88.6 | 22 / 35 | 5549 |
| 3 | 2 | 69.0 | 89.2 | 16 / 35 | 5467 |
| 4 | 1 | 70.5 | 93.0 | 23 / 35 | 5467 |
| 5 | 1 | 71.0 | 93.7 | 21 / 35 | 6044 |
| 6 | 1 | 68.9 | 84.8 | 21 / 35 | 5698 |
| 7 | 1 | 69.9 | 90.5 | 19 / 35 | 5763 |
| 8 | 1 | 69.3 | 89.2 | 17 / 35 | 5670 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 161 | 59% |
| sgp.JollyNinja 3.53 | 29 | 79% |
| simonton.nano.WeekendObsession_Melee 1.0 | 19 | 100% |
| mz.MicroGodMelee 1 | 9 | 89% |
| lorneswork.Predator 1.0 | 4 | 75% |
| adt.Ar2 1.0 | 3 | 67% |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 100% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 128 of 280 rounds, at a mean tick of 1289. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 79 | 62% | 180 |
| sgp.JollyNinja 3.53 | 21 | 16% | 37 |
| lorneswork.Predator 1.0 | 9 | 7% | 15 |
| simonton.nano.WeekendObsession_Melee 1.0 | 8 | 6% | 21 |
| mz.MicroGodMelee 1 | 5 | 4% | 14 |
| adt.Ar2 1.0 | 4 | 3% | 8 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 1% | 4 |
| skm.butterfly 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 176237 melee ticks, 314291 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 91 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 91 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 54120 sent, 47956 reached their opponent, 8894 virtual hits (18.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 291 over 8 battles (36.4 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 87.1 | 160 / 280 | 2.16 | 19.6% | 44474 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 19.6% | 160 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 14.4% | 55 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.8 | 13.5% | 30 |
| lrem.micro.SpikeSoldier 0.4 | 4.1 | 11.7% | 4 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.9 | 10.1% | 16 |
| fnc.bandit.Bandit 5.2.0 | 6.9 | 7.5% | 0 |
| sch.Simone 0.3d | 7.0 | 7.7% | 6 |
| Noran.BitchingElk 0.054 | 7.1 | 7.6% | 7 |
| stelo.PatternRobot 1.0 | 9.1 | 4.8% | 1 |
| fullsail.SweetTea 1.1 | 9.9 | 3.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 89.2 | 20 / 35 | 5847 |
| 2 | 1 | 69.2 | 84.8 | 21 / 35 | 5373 |
| 3 | 1 | 69.7 | 87.6 | 18 / 35 | 5557 |
| 4 | 1 | 70.4 | 87.0 | 23 / 35 | 5685 |
| 5 | 1 | 68.6 | 83.8 | 16 / 35 | 5290 |
| 6 | 1 | 71.2 | 90.2 | 25 / 35 | 5806 |
| 7 | 1 | 68.1 | 84.1 | 15 / 35 | 5387 |
| 8 | 1 | 70.5 | 89.8 | 22 / 35 | 5529 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 77 | 68% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 63 | 81% |
| com.cohesiva.robocode.ManOwaR 1.0 | 29 | 76% |
| Noran.BitchingElk 0.054 | 12 | 83% |
| sch.Simone 0.3d | 11 | 82% |
| lrem.micro.SpikeSoldier 0.4 | 11 | 100% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |

Hadur died in 120 of 280 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 47 | 39% | 92 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 25 | 21% | 74 |
| lrem.micro.SpikeSoldier 0.4 | 20 | 17% | 35 |
| com.cohesiva.robocode.ManOwaR 1.0 | 13 | 11% | 36 |
| sch.Simone 0.3d | 7 | 6% | 12 |
| Noran.BitchingElk 0.054 | 3 | 3% | 20 |
| fnc.bandit.Bandit 5.2.0 | 3 | 3% | 6 |
| stelo.PatternRobot 1.0 | 1 | 1% | 3 |
| fullsail.SweetTea 1.1 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 211025 melee ticks, 75434 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 47 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 71973 sent, 65793 reached their opponent, 10646 virtual hits (16.2% of those reached).

## Melee bench: F03

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 96.1 | 242 / 280 | 1.35 | 22.1% | 56524 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 22.1% | 242 |
| radnor.DoctorBob 1.42 | 2.6 | 13.5% | 17 |
| kawigi.nano.Lib 1.0 | 2.9 | 12.7% | 10 |
| vuen.Cake 2.51 | 3.5 | 12.1% | 9 |
| urdos.URDOS 1.3 | 5.0 | 9.0% | 2 |
| adt.Ar1 2.1 | 6.1 | 8.0% | 0 |
| oa.weak.FlyMk1 0.1 | 7.3 | 6.5% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.6 | 6.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.9% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 96.5 | 30 / 35 | 6998 |
| 2 | 1 | 72.8 | 95.9 | 29 / 35 | 7184 |
| 3 | 1 | 73.3 | 98.7 | 33 / 35 | 7064 |
| 4 | 1 | 72.8 | 95.6 | 31 / 35 | 7133 |
| 5 | 1 | 72.9 | 96.5 | 31 / 35 | 7127 |
| 6 | 1 | 72.5 | 97.1 | 30 / 35 | 6758 |
| 7 | 1 | 71.3 | 92.7 | 27 / 35 | 6698 |
| 8 | 1 | 73.1 | 95.9 | 31 / 35 | 7562 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 91 | 96% |
| radnor.DoctorBob 1.42 | 83 | 94% |
| kawigi.nano.Lib 1.0 | 62 | 94% |
| adt.Ar1 2.1 | 9 | 100% |
| urdos.URDOS 1.3 | 5 | 100% |
| oa.weak.FlyMk1 0.1 | 5 | 100% |

Hadur died in 39 of 280 rounds, at a mean tick of 798. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 16 | 41% | 81 |
| kawigi.nano.Lib 1.0 | 9 | 23% | 52 |
| vuen.Cake 2.51 | 7 | 18% | 95 |
| oa.weak.FlyMk1 0.1 | 2 | 5% | 16 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 5% | 4 |
| urdos.URDOS 1.3 | 1 | 3% | 11 |
| adt.Ar1 2.1 | 1 | 3% | 10 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 3% | 6 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 165528 melee ticks, 59005 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 72 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 47842 sent, 41750 reached their opponent, 9876 virtual hits (23.7% of those reached).

## Melee bench: F04

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 177 over 8 battles (22.1 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 87.7 | 80 / 280 | 2.11 | 18.9% | 50397 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.8% | 185 |
| hadur117.Hadur 3.26smp | 2.0 | 18.9% | 80 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.3% | 10 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 3 |
| josago.Jorgito 0.16 | 5.0 | 9.2% | 2 |
| css.Delitioner 0.11 | 6.0 | 7.5% | 0 |
| tj.zombie1n 1.0.1 | 7.1 | 6.1% | 2 |
| rampancy.Durandal 2.1d | 7.9 | 5.5% | 0 |
| sp.Nanos.Ember 1.1 | 9.4 | 3.7% | 0 |
| spin.Bugstard 0.012b | 9.6 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.7 | 85.1 | 8 / 35 | 6428 |
| 2 | 2 | 70.4 | 88.3 | 13 / 35 | 6466 |
| 3 | 2 | 69.1 | 86.7 | 5 / 35 | 6124 |
| 4 | 2 | 70.2 | 87.9 | 10 / 35 | 6434 |
| 5 | 2 | 71.0 | 90.2 | 15 / 35 | 6271 |
| 6 | 2 | 70.6 | 90.8 | 11 / 35 | 6336 |
| 7 | 2 | 69.3 | 85.7 | 9 / 35 | 6042 |
| 8 | 2 | 69.8 | 87.0 | 9 / 35 | 6296 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 173 | 28% |
| apc.LeeroyJenkins2 1.0 | 17 | 88% |
| TNT.TNT 0.99.1 | 16 | 88% |
| css.Delitioner 0.11 | 2 | 100% |
| josago.Jorgito 0.16 | 1 | 0% |
| tj.zombie1n 1.0.1 | 1 | 0% |

Hadur died in 202 of 280 rounds, at a mean tick of 1941. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 140 | 69% | 193 |
| apc.LeeroyJenkins2 1.0 | 22 | 11% | 33 |
| TNT.TNT 0.99.1 | 20 | 10% | 32 |
| josago.Jorgito 0.16 | 10 | 5% | 10 |
| css.Delitioner 0.11 | 5 | 2% | 8 |
| rampancy.Durandal 2.1d | 2 | 1% | 3 |
| sp.Nanos.Ember 1.1 | 1 | 0% | 1 |
| tj.zombie1n 1.0.1 | 1 | 0% | 0 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 242899 melee ticks, 341963 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 111 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 111 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 71395 sent, 65179 reached their opponent, 9243 virtual hits (14.2% of those reached).

## Melee bench: F05

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 204 over 8 battles (25.5 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.4 | 79.0 | 56 / 280 | 2.89 | 16.0% | 35675 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.6 | 17.6% | 128 |
| justin.DemonicRage 3.4 | 1.9 | 16.9% | 76 |
| hadur117.Hadur 3.26smp | 2.5 | 16.0% | 56 |
| wompi.Numbat 2.1 | 4.0 | 12.4% | 14 |
| axeBots.HataMoto 3.09 | 5.5 | 9.2% | 6 |
| ms.Ares 0.19 | 5.5 | 9.0% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.6% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 5.2% | 0 |
| GarmBox.Oranges 1.0 | 9.1 | 4.1% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.4 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.9 | 81.0 | 8 / 35 | 4461 |
| 2 | 3 | 64.9 | 76.2 | 4 / 35 | 4636 |
| 3 | 1 | 67.8 | 83.8 | 12 / 35 | 4916 |
| 4 | 3 | 64.4 | 77.5 | 4 / 35 | 4258 |
| 5 | 3 | 64.0 | 76.8 | 5 / 35 | 4026 |
| 6 | 3 | 64.6 | 76.2 | 6 / 35 | 4447 |
| 7 | 3 | 65.2 | 78.7 | 7 / 35 | 4309 |
| 8 | 2 | 66.5 | 81.9 | 10 / 35 | 4622 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 57 | 47% |
| cb.fire.Firestarter 2.0f | 52 | 25% |
| wompi.Numbat 2.1 | 13 | 77% |
| axeBots.HataMoto 3.09 | 3 | 67% |
| ms.Ares 0.19 | 3 | 100% |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 100% |

Hadur died in 224 of 280 rounds, at a mean tick of 938. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 83 | 37% | 98 |
| justin.DemonicRage 3.4 | 73 | 33% | 97 |
| wompi.Numbat 2.1 | 43 | 19% | 52 |
| axeBots.HataMoto 3.09 | 14 | 6% | 16 |
| ms.Ares 0.19 | 6 | 3% | 10 |
| davidalves.net.DuelistMicroMelee 1.4 | 2 | 1% | 3 |
| supersample.SuperBoxBot 1.0 | 2 | 1% | 3 |
| GarmBox.Oranges 1.0 | 1 | 0% | 1 |

Posture (Hadur's M records, 268 rounds): 195950 melee ticks, 74473 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 66 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 58642 sent, 52200 reached their opponent, 8166 virtual hits (15.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 8 battles (31.4 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 92.1 | 193 / 280 | 1.71 | 20.8% | 48119 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 20.8% | 193 |
| jekl.StoneGhost 0.7 | 2.1 | 14.8% | 34 |
| origin.SleepSiphon 1.7b | 3.1 | 13.1% | 31 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.8% | 17 |
| mld.Wisdom 1.0 | 4.8 | 10.4% | 3 |
| gg.Wolverine 2.0 | 6.1 | 8.1% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.4 | 6.6% | 1 |
| DBall.NUKE 0.1 | 8.0 | 6.1% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.6% | 0 |
| sample.Fire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 91.4 | 26 / 35 | 5871 |
| 2 | 1 | 72.0 | 92.7 | 25 / 35 | 6144 |
| 3 | 1 | 70.9 | 90.5 | 19 / 35 | 6195 |
| 4 | 1 | 71.9 | 93.0 | 26 / 35 | 5962 |
| 5 | 1 | 71.3 | 91.4 | 25 / 35 | 5887 |
| 6 | 1 | 71.1 | 91.4 | 21 / 35 | 6113 |
| 7 | 1 | 72.1 | 95.6 | 27 / 35 | 5952 |
| 8 | 1 | 71.5 | 91.1 | 24 / 35 | 5995 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 99 | 87% |
| origin.SleepSiphon 1.7b | 62 | 89% |
| pe.minimelee.SandboxMiniMelee 1.1 | 38 | 79% |
| ers.nano.hawk.HawkLA 3.0m | 9 | 100% |
| gg.Wolverine 2.0 | 8 | 88% |
| mld.Wisdom 1.0 | 5 | 100% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 828. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 26 | 30% | 90 |
| origin.SleepSiphon 1.7b | 25 | 29% | 82 |
| mld.Wisdom 1.0 | 14 | 16% | 25 |
| pe.minimelee.SandboxMiniMelee 1.1 | 12 | 14% | 54 |
| gg.Wolverine 2.0 | 5 | 6% | 10 |
| ers.nano.hawk.HawkLA 3.0m | 4 | 5% | 15 |
| DBall.NUKE 0.1 | 1 | 1% | 2 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 192644 melee ticks, 58816 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56740 sent, 50667 reached their opponent, 10445 virtual hits (20.6% of those reached).

## Melee bench: F07

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 175 over 8 battles (21.9 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 93.9 | 189 / 280 | 1.55 | 21.9% | 57596 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.9% | 189 |
| rsalesc.melee.Monk 0.3.6c | 2.5 | 16.1% | 30 |
| rtk.Tachikoma 1.0 | 2.5 | 16.1% | 42 |
| oog.melee.CapuletDroid 1.1 | 4.5 | 10.9% | 6 |
| franzor.Lizt 1.3.1 | 4.5 | 10.8% | 13 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 8.1% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.3 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 9.8 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.8 | 94.0 | 25 / 35 | 7147 |
| 2 | 1 | 72.4 | 92.1 | 21 / 35 | 6625 |
| 3 | 1 | 73.9 | 93.3 | 24 / 35 | 7520 |
| 4 | 1 | 74.6 | 96.2 | 25 / 35 | 7722 |
| 5 | 1 | 73.5 | 94.0 | 21 / 35 | 7289 |
| 6 | 1 | 73.5 | 94.0 | 25 / 35 | 6886 |
| 7 | 1 | 74.1 | 95.2 | 27 / 35 | 7419 |
| 8 | 1 | 72.9 | 92.4 | 21 / 35 | 6988 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 127 | 80% |
| rsalesc.melee.Monk 0.3.6c | 56 | 70% |
| franzor.Lizt 1.3.1 | 33 | 70% |
| oog.melee.CapuletDroid 1.1 | 25 | 88% |
| exauge.GateKeeper 1.1.121g | 3 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 1285. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 42 | 46% | 141 |
| rsalesc.melee.Monk 0.3.6c | 27 | 30% | 83 |
| franzor.Lizt 1.3.1 | 15 | 16% | 8 |
| oog.melee.CapuletDroid 1.1 | 5 | 5% | 36 |
| exauge.GateKeeper 1.1.121g | 2 | 2% | 6 |
| drd.Dreadknoght 0.9 | 0 | 0% | 3 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 2 |

Posture (Hadur's M records, 267 rounds): 229973 melee ticks, 157260 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 39 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 65964 sent, 59827 reached their opponent, 11425 virtual hits (19.1% of those reached).

## Melee bench: F08

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 320 over 8 battles (40.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 92.3 | 193 / 280 | 1.70 | 20.4% | 43243 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 20.4% | 193 |
| tm.Yuugao 1.0 | 2.4 | 12.8% | 31 |
| shrub.Vapour v159 | 2.6 | 12.9% | 28 |
| Krabb.sliNk.Garm 0.9u | 4.8 | 10.3% | 17 |
| com.spp.robocode.MostlyHarmless 010 | 4.9 | 9.6% | 3 |
| m3thos.Eva00 1.1 | 6.0 | 8.7% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 6.4 | 8.3% | 6 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.9% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.4 | 5.0% | 0 |
| SHAM.WOW 1.4 | 9.6 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 96.5 | 27 / 35 | 5528 |
| 2 | 1 | 69.1 | 87.6 | 19 / 35 | 5514 |
| 3 | 1 | 69.0 | 87.3 | 21 / 35 | 5271 |
| 4 | 1 | 69.8 | 91.4 | 23 / 35 | 5209 |
| 5 | 1 | 70.3 | 92.7 | 24 / 35 | 5428 |
| 6 | 1 | 71.9 | 96.8 | 29 / 35 | 5511 |
| 7 | 1 | 71.6 | 94.9 | 27 / 35 | 5609 |
| 8 | 1 | 69.8 | 90.8 | 23 / 35 | 5173 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 75 | 81% |
| shrub.Vapour v159 | 63 | 73% |
| Krabb.sliNk.Garm 0.9u | 36 | 81% |
| com.spp.robocode.MostlyHarmless 010 | 27 | 96% |
| m3thos.Eva00 1.1 | 15 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 14 | 93% |
| qualidafial.MajorDick 1.0.1 | 3 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 857. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 26 | 30% | 85 |
| shrub.Vapour v159 | 25 | 29% | 66 |
| Krabb.sliNk.Garm 0.9u | 17 | 20% | 40 |
| com.spp.robocode.MostlyHarmless 010 | 8 | 9% | 35 |
| m3thos.Eva00 1.1 | 5 | 6% | 16 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 2% | 23 |
| qualidafial.MajorDick 1.0.1 | 2 | 2% | 6 |
| zyx.nano.BacillusComma 1.0 | 2 | 2% | 4 |
| SHAM.WOW 1.4 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 192968 melee ticks, 67292 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 50 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60282 sent, 53942 reached their opponent, 9407 virtual hits (17.4% of those reached).

## Melee bench: F09

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 208 over 8 battles (26.0 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.0 | 77.2 | 96 / 280 | 3.05 | 16.1% | 32256 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.4 | 17.0% | 116 |
| hadur117.Hadur 3.26smp | 1.8 | 16.1% | 96 |
| kc.micro.Figment 1.0 | 2.9 | 14.2% | 37 |
| yagami.Tidus 0.11 | 4.5 | 11.0% | 3 |
| pedersen.Grishnakh 1.0 | 4.8 | 10.3% | 15 |
| mc2.enemy.Original 0.9 | 5.8 | 9.2% | 12 |
| dft.Calliope 5.6 | 7.1 | 7.4% | 1 |
| step.nanoPri 1.0 | 8.3 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.3 | 4.7% | 0 |
| rdm.Dueler 0.4x | 9.4 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.9 | 74.3 | 12 / 35 | 3741 |
| 2 | 1 | 66.0 | 81.3 | 11 / 35 | 4315 |
| 3 | 2 | 64.1 | 75.2 | 11 / 35 | 3750 |
| 4 | 2 | 63.4 | 72.7 | 9 / 35 | 3961 |
| 5 | 2 | 65.3 | 79.0 | 12 / 35 | 4078 |
| 6 | 1 | 65.9 | 81.0 | 14 / 35 | 3975 |
| 7 | 1 | 66.7 | 79.7 | 15 / 35 | 4529 |
| 8 | 3 | 64.3 | 74.6 | 12 / 35 | 3907 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 68 | 49% |
| kc.micro.Figment 1.0 | 50 | 82% |
| pedersen.Grishnakh 1.0 | 11 | 55% |
| mc2.enemy.Original 0.9 | 8 | 88% |
| yagami.Tidus 0.11 | 8 | 100% |
| dft.Calliope 5.6 | 1 | 100% |

Hadur died in 184 of 280 rounds, at a mean tick of 767. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 69 | 38% | 103 |
| kc.micro.Figment 1.0 | 29 | 16% | 63 |
| mc2.enemy.Original 0.9 | 25 | 14% | 37 |
| yagami.Tidus 0.11 | 18 | 10% | 29 |
| pedersen.Grishnakh 1.0 | 16 | 9% | 17 |
| robar.nano.Assertive_Melee 0.2 | 9 | 5% | 9 |
| step.nanoPri 1.0 | 7 | 4% | 7 |
| dft.Calliope 5.6 | 6 | 3% | 10 |
| rdm.Dueler 0.4x | 5 | 3% | 5 |

Posture (Hadur's M records, 265 rounds): 185438 melee ticks, 61879 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59338 sent, 53347 reached their opponent, 7143 virtual hits (13.4% of those reached).

## Melee bench: F10

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 334 over 8 battles (41.8 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 94.5 | 211 / 280 | 1.49 | 20.9% | 48527 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 20.9% | 211 |
| DTF.Kludgy 1.2b | 2.4 | 14.3% | 41 |
| ejb.Polaris 1.0.1 | 3.1 | 12.8% | 11 |
| ne.Chimera 1.2 | 3.6 | 12.4% | 7 |
| vStar.RAFzilla 2.15 | 4.9 | 10.4% | 4 |
| tvv.micro.Antares 1.1.1 | 6.0 | 9.4% | 5 |
| kurios.DOSexe .9b | 7.4 | 5.5% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.3 | 5.1% | 0 |
| sam.Samspin 1.0 | 8.4 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 4.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.2 | 93.0 | 23 / 35 | 6111 |
| 2 | 1 | 72.6 | 96.5 | 27 / 35 | 6606 |
| 3 | 1 | 71.6 | 95.9 | 28 / 35 | 6178 |
| 4 | 1 | 71.6 | 95.6 | 29 / 35 | 5946 |
| 5 | 1 | 71.7 | 95.6 | 27 / 35 | 6014 |
| 6 | 1 | 71.2 | 94.0 | 26 / 35 | 5896 |
| 7 | 1 | 70.2 | 89.5 | 24 / 35 | 5772 |
| 8 | 1 | 71.9 | 96.2 | 27 / 35 | 6004 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 83 | 70% |
| ejb.Polaris 1.0.1 | 61 | 95% |
| ne.Chimera 1.2 | 41 | 93% |
| vStar.RAFzilla 2.15 | 28 | 96% |
| tvv.micro.Antares 1.1.1 | 13 | 100% |
| kurios.DOSexe .9b | 10 | 100% |
| donjezza.Muncho 1.0 | 6 | 83% |
| sam.Samspin 1.0 | 2 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 911. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 40 | 58% | 95 |
| ejb.Polaris 1.0.1 | 13 | 19% | 73 |
| ne.Chimera 1.2 | 9 | 13% | 36 |
| vStar.RAFzilla 2.15 | 4 | 6% | 28 |
| tvv.micro.Antares 1.1.1 | 1 | 1% | 15 |
| donjezza.Muncho 1.0 | 1 | 1% | 7 |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 1% | 5 |
| kurios.DOSexe .9b | 0 | 0% | 14 |
| sam.Samspin 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 181488 melee ticks, 78106 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 47 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56950 sent, 50727 reached their opponent, 8878 virtual hits (17.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 81.8 | 110 / 280 | 2.64 | 17.0% | 34430 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.4 | 17.0% | 110 |
| rz.Aleph 0.34 | 1.6 | 16.2% | 84 |
| cx.mini.Nimrod 0.55 | 3.3 | 12.4% | 26 |
| djc.DynaBot 0.1.1 | 3.8 | 11.0% | 23 |
| rdt199.Warlord 0.73 | 5.9 | 8.8% | 15 |
| br2.MobyDickBot 1.6 | 6.3 | 8.5% | 11 |
| uji.YellohFellah 1.0 | 6.5 | 8.5% | 11 |
| KiraNL.Chupacabra 0.4 | 7.4 | 7.6% | 1 |
| jeremyreeder.Vincent 2011.12.09 | 9.3 | 5.6% | 0 |
| stelo.MirrorNano 1.3 | 9.8 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.1 | 79.0 | 13 / 35 | 4305 |
| 2 | 1 | 67.2 | 85.4 | 15 / 35 | 4434 |
| 3 | 1 | 68.8 | 88.9 | 18 / 35 | 4854 |
| 4 | 2 | 64.2 | 76.8 | 11 / 35 | 4058 |
| 5 | 1 | 65.6 | 81.6 | 14 / 35 | 4134 |
| 6 | 1 | 64.9 | 79.7 | 14 / 35 | 4060 |
| 7 | 1 | 66.7 | 84.4 | 14 / 35 | 4389 |
| 8 | 2 | 64.6 | 78.4 | 11 / 35 | 4196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 68 | 68% |
| cx.mini.Nimrod 0.55 | 30 | 67% |
| djc.DynaBot 0.1.1 | 22 | 55% |
| rdt199.Warlord 0.73 | 16 | 75% |
| br2.MobyDickBot 1.6 | 12 | 67% |
| uji.YellohFellah 1.0 | 12 | 83% |
| KiraNL.Chupacabra 0.4 | 3 | 67% |

Hadur died in 170 of 280 rounds, at a mean tick of 822. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 58 | 34% | 103 |
| cx.mini.Nimrod 0.55 | 38 | 22% | 51 |
| rdt199.Warlord 0.73 | 23 | 14% | 40 |
| djc.DynaBot 0.1.1 | 21 | 12% | 36 |
| br2.MobyDickBot 1.6 | 9 | 5% | 17 |
| KiraNL.Chupacabra 0.4 | 9 | 5% | 13 |
| uji.YellohFellah 1.0 | 6 | 4% | 13 |
| jeremyreeder.Vincent 2011.12.09 | 4 | 2% | 5 |
| stelo.MirrorNano 1.3 | 2 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 201574 melee ticks, 54976 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 48 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 63674 sent, 57251 reached their opponent, 7296 virtual hits (12.7% of those reached).

## Melee bench: F12

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 252 over 8 battles (31.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 86.4 | 162 / 280 | 2.23 | 18.6% | 35184 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 18.6% | 162 |
| bts.wiki.RipCurl 0.9b | 2.6 | 13.5% | 34 |
| nat.PallasHawk 1.0 | 2.8 | 13.3% | 48 |
| darkcanuck.Leon 1.01 | 3.6 | 12.7% | 22 |
| brainfade.melee.Genghis 0.36 | 5.1 | 9.6% | 10 |
| jrm.Test0 1.0 | 6.1 | 8.4% | 4 |
| cs.sheldor.Talon 1.1 | 7.1 | 7.0% | 0 |
| jp.Perpy 16.0 | 8.1 | 6.1% | 0 |
| stuff.Vlad 0.1 | 8.8 | 5.7% | 0 |
| jaybot.bots.Oddball 4.0 | 9.8 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 84.8 | 23 / 35 | 4407 |
| 2 | 1 | 68.5 | 86.7 | 20 / 35 | 4564 |
| 3 | 1 | 68.0 | 87.0 | 20 / 35 | 4132 |
| 4 | 1 | 67.5 | 84.1 | 18 / 35 | 4486 |
| 5 | 1 | 65.9 | 79.7 | 14 / 35 | 4394 |
| 6 | 1 | 68.9 | 87.6 | 23 / 35 | 4444 |
| 7 | 1 | 68.0 | 88.3 | 20 / 35 | 4008 |
| 8 | 1 | 70.4 | 93.0 | 24 / 35 | 4749 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 59 | 85% |
| darkcanuck.Leon 1.01 | 55 | 89% |
| nat.PallasHawk 1.0 | 49 | 73% |
| brainfade.melee.Genghis 0.36 | 16 | 75% |
| jrm.Test0 1.0 | 4 | 100% |
| jaybot.bots.Oddball 4.0 | 4 | 100% |
| stuff.Vlad 0.1 | 3 | 100% |
| cs.sheldor.Talon 1.1 | 3 | 100% |
| jp.Perpy 16.0 | 1 | 100% |

Hadur died in 119 of 280 rounds, at a mean tick of 639. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 32 | 27% | 69 |
| bts.wiki.RipCurl 0.9b | 28 | 24% | 60 |
| brainfade.melee.Genghis 0.36 | 16 | 13% | 26 |
| jrm.Test0 1.0 | 14 | 12% | 24 |
| darkcanuck.Leon 1.01 | 12 | 10% | 70 |
| cs.sheldor.Talon 1.1 | 11 | 9% | 14 |
| stuff.Vlad 0.1 | 4 | 3% | 9 |
| jp.Perpy 16.0 | 2 | 2% | 4 |
| jaybot.bots.Oddball 4.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 163136 melee ticks, 48575 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55169 sent, 48681 reached their opponent, 7546 virtual hits (15.5% of those reached).

## Melee bench: F13

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 248 over 8 battles (31.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 82.8 | 108 / 280 | 2.55 | 16.8% | 36885 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.6 | 16.8% | 108 |
| ags.Glacier 0.2.11 | 2.0 | 16.3% | 57 |
| mn.Combat 3.25.0 | 2.4 | 16.0% | 90 |
| shinh.Entangled 0.3 | 4.3 | 11.9% | 16 |
| gh.micro.Gruweltje 0.7 | 4.8 | 11.5% | 7 |
| apc.Colossus2 0.17 | 6.3 | 8.0% | 0 |
| stelo.Wang 1.0 | 6.8 | 7.1% | 2 |
| maribo.FollowFire 1 | 8.5 | 4.7% | 0 |
| ayk.WallHugger 1.0 | 8.6 | 4.5% | 0 |
| sample.Tracker 1.0 | 9.9 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 84.8 | 13 / 35 | 4861 |
| 2 | 2 | 67.7 | 85.4 | 14 / 35 | 4712 |
| 3 | 2 | 65.4 | 81.0 | 12 / 35 | 4211 |
| 4 | 2 | 65.4 | 80.6 | 13 / 35 | 4094 |
| 5 | 1 | 67.2 | 82.9 | 13 / 35 | 5038 |
| 6 | 1 | 69.1 | 90.2 | 18 / 35 | 5063 |
| 7 | 1 | 67.7 | 83.8 | 17 / 35 | 4925 |
| 8 | 3 | 62.9 | 74.0 | 8 / 35 | 3981 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 61 | 69% |
| mn.Combat 3.25.0 | 58 | 57% |
| shinh.Entangled 0.3 | 20 | 85% |
| gh.micro.Gruweltje 0.7 | 15 | 80% |
| stelo.Wang 1.0 | 3 | 100% |
| apc.Colossus2 0.17 | 1 | 100% |

Hadur died in 172 of 280 rounds, at a mean tick of 793. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 61 | 35% | 89 |
| mn.Combat 3.25.0 | 45 | 26% | 84 |
| gh.micro.Gruweltje 0.7 | 24 | 14% | 36 |
| shinh.Entangled 0.3 | 22 | 13% | 44 |
| stelo.Wang 1.0 | 13 | 8% | 18 |
| apc.Colossus2 0.17 | 4 | 2% | 6 |
| maribo.FollowFire 1 | 2 | 1% | 2 |
| ayk.WallHugger 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 186425 melee ticks, 67300 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 97 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 97 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 1.

Targeting waves (267 rounds): 52870 sent, 46368 reached their opponent, 7085 virtual hits (15.3% of those reached).

## Melee bench: F14

hadur117.Hadur 3.26smp against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 255 over 8 battles (31.9 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.6 | 96.6 | 246 / 280 | 1.28 | 24.8% | 54064 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 24.8% | 246 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.5% | 22 |
| Lo_Ian.Gandalf_V4 4.0 | 3.3 | 11.5% | 1 |
| sanyi.mikrobi.Roberto 1.0 | 4.3 | 10.8% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 5.0 | 10.1% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.0 | 9.1% | 8 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.5 | 8.5% | 0 |
| pa.Improved 1.0 | 8.0 | 7.0% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 97.5 | 31 / 35 | 6751 |
| 2 | 1 | 74.2 | 98.2 | 33 / 35 | 6890 |
| 3 | 1 | 73.2 | 96.4 | 29 / 35 | 6560 |
| 4 | 1 | 73.2 | 95.4 | 29 / 35 | 6646 |
| 5 | 1 | 73.4 | 97.1 | 30 / 35 | 6681 |
| 6 | 1 | 74.5 | 98.2 | 33 / 35 | 7233 |
| 7 | 1 | 73.6 | 96.4 | 31 / 35 | 6862 |
| 8 | 1 | 72.5 | 93.2 | 30 / 35 | 6441 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 150 | 93% |
| sanyi.mikrobi.Roberto 1.0 | 43 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 29 | 90% |
| co.edu.usb.rc.LidisTron 1.0 | 17 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 11 | 100% |
| pa.Improved 1.0 | 7 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 2 | 100% |

Hadur died in 34 of 280 rounds, at a mean tick of 751. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 17 | 50% | 131 |
| sheldor.micro.PointInLineRRAL 1.0 | 8 | 24% | 34 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 9% | 53 |
| dmh.robocode.robot.RedDwarf 0.4 | 3 | 9% | 13 |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 6% | 16 |
| co.edu.usb.rc.LidisTron 1.0 | 1 | 3% | 17 |
| pa.Improved 1.0 | 0 | 0% | 6 |
| sample.TrackFire 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 162746 melee ticks, 67138 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 33 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 45982 sent, 40608 reached their opponent, 9971 virtual hits (24.6% of those reached).

## Melee bench: F15

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 86.9 | 160 / 280 | 2.18 | 19.5% | 44386 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 19.5% | 160 |
| kawigi.micro.Shiz 1.1 | 2.1 | 14.1% | 36 |
| mld.DustBunny 3.8 | 3.5 | 12.4% | 12 |
| emp.Yngwie 1.11 | 3.6 | 12.4% | 39 |
| cb.nano.Insomnia 1.0 | 5.0 | 10.6% | 10 |
| kawigi.robot.Girl 1.2 | 5.8 | 9.1% | 20 |
| lambdaxy.TBot 0.1 | 7.4 | 6.9% | 0 |
| Grystrion.TrackerWO 1.0 | 7.6 | 6.7% | 1 |
| divineomega.TrialBot 0.003 | 9.3 | 4.2% | 2 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.8 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.5 | 85.1 | 21 / 35 | 5529 |
| 2 | 1 | 69.0 | 86.7 | 19 / 35 | 5253 |
| 3 | 1 | 71.3 | 89.2 | 25 / 35 | 6084 |
| 4 | 1 | 68.8 | 85.7 | 21 / 35 | 5113 |
| 5 | 1 | 69.4 | 86.3 | 18 / 35 | 5731 |
| 6 | 1 | 70.6 | 92.4 | 19 / 35 | 5677 |
| 7 | 1 | 69.5 | 87.3 | 20 / 35 | 5572 |
| 8 | 1 | 68.5 | 82.5 | 17 / 35 | 5427 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 59 | 86% |
| kawigi.micro.Shiz 1.1 | 52 | 88% |
| kawigi.robot.Girl 1.2 | 28 | 61% |
| mld.DustBunny 3.8 | 26 | 96% |
| cb.nano.Insomnia 1.0 | 20 | 75% |
| divineomega.TrialBot 0.003 | 2 | 100% |
| lambdaxy.TBot 0.1 | 2 | 100% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |

Hadur died in 120 of 280 rounds, at a mean tick of 880. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 33 | 28% | 105 |
| kawigi.micro.Shiz 1.1 | 24 | 20% | 55 |
| cb.nano.Insomnia 1.0 | 20 | 17% | 25 |
| kawigi.robot.Girl 1.2 | 19 | 16% | 28 |
| mld.DustBunny 3.8 | 11 | 9% | 33 |
| Grystrion.TrackerWO 1.0 | 6 | 5% | 10 |
| divineomega.TrialBot 0.003 | 4 | 3% | 18 |
| lambdaxy.TBot 0.1 | 2 | 2% | 4 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 205257 melee ticks, 70567 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 73 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 65732 sent, 59456 reached their opponent, 9278 virtual hits (15.6% of those reached).

## Melee bench: F16

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 90.9 | 186 / 280 | 1.82 | 21.0% | 50575 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.0% | 186 |
| gh.Griezel 0.5.2 | 2.0 | 15.9% | 49 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.7% | 12 |
| techdude.forest.FlamingForest 1.1 | 4.3 | 10.5% | 24 |
| bvh.fnr.Fenrir 0.36l | 5.8 | 8.8% | 3 |
| tvv.nano.Polaris 1.2 | 5.8 | 8.7% | 4 |
| stelo.IntrinsicVolatility 1.4 | 6.4 | 7.8% | 2 |
| asd.Cthulhu 1.3 | 8.6 | 4.7% | 0 |
| repositorio.NanoStep 1.0 | 8.6 | 4.9% | 0 |
| divineomega.DivineBot 1.9.4.5 | 9.6 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.0 | 22 / 35 | 6658 |
| 2 | 1 | 70.8 | 90.5 | 21 / 35 | 5795 |
| 3 | 1 | 73.5 | 95.9 | 31 / 35 | 6614 |
| 4 | 1 | 72.7 | 94.0 | 26 / 35 | 6561 |
| 5 | 1 | 72.5 | 92.1 | 25 / 35 | 6614 |
| 6 | 1 | 70.4 | 87.3 | 19 / 35 | 5954 |
| 7 | 1 | 70.7 | 86.3 | 23 / 35 | 6291 |
| 8 | 1 | 70.3 | 87.3 | 19 / 35 | 6088 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 116 | 84% |
| techdude.forest.FlamingForest 1.1 | 55 | 87% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 27 | 81% |
| tvv.nano.Polaris 1.2 | 7 | 100% |
| stelo.IntrinsicVolatility 1.4 | 7 | 86% |
| divineomega.DivineBot 1.9.4.5 | 4 | 100% |
| bvh.fnr.Fenrir 0.36l | 3 | 33% |
| repositorio.NanoStep 1.0 | 1 | 100% |

Hadur died in 94 of 280 rounds, at a mean tick of 969. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 36 | 38% | 124 |
| techdude.forest.FlamingForest 1.1 | 17 | 18% | 60 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 14 | 15% | 36 |
| bvh.fnr.Fenrir 0.36l | 10 | 11% | 13 |
| stelo.IntrinsicVolatility 1.4 | 9 | 10% | 22 |
| divineomega.DivineBot 1.9.4.5 | 3 | 3% | 9 |
| asd.Cthulhu 1.3 | 3 | 3% | 4 |
| tvv.nano.Polaris 1.2 | 1 | 1% | 10 |
| repositorio.NanoStep 1.0 | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 222094 melee ticks, 109146 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 69352 sent, 63208 reached their opponent, 10244 virtual hits (16.2% of those reached).

## Melee bench: F17

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 90.7 | 194 / 280 | 1.84 | 21.1% | 52147 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.1% | 194 |
| et.Predator 1.8 | 2.5 | 13.3% | 21 |
| oog.melee.Mercutio 1.0 | 2.9 | 13.0% | 34 |
| cx.BlestPain 1.41 | 3.9 | 11.8% | 24 |
| ahf.NanoAndrew .4 | 4.9 | 10.1% | 7 |
| maribo.melee.BMV 0.1 | 6.4 | 8.7% | 0 |
| nic.Nicator 2.4 | 6.5 | 8.9% | 1 |
| edu.otg.spr.TheTeacher 1.2 | 8.3 | 5.7% | 0 |
| tex.Longbot 0.4 | 8.8 | 5.1% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.1 | 90.8 | 25 / 35 | 6558 |
| 2 | 1 | 72.7 | 94.6 | 25 / 35 | 6679 |
| 3 | 1 | 69.5 | 84.1 | 23 / 35 | 5978 |
| 4 | 1 | 71.6 | 90.2 | 24 / 35 | 6542 |
| 5 | 1 | 72.1 | 92.1 | 23 / 35 | 6572 |
| 6 | 1 | 72.3 | 90.8 | 25 / 35 | 6719 |
| 7 | 1 | 72.5 | 93.7 | 26 / 35 | 6735 |
| 8 | 1 | 71.0 | 89.5 | 23 / 35 | 6364 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 73 | 89% |
| oog.melee.Mercutio 1.0 | 72 | 86% |
| cx.BlestPain 1.41 | 45 | 82% |
| ahf.NanoAndrew .4 | 20 | 95% |
| maribo.melee.BMV 0.1 | 7 | 100% |
| nic.Nicator 2.4 | 4 | 100% |

Hadur died in 87 of 280 rounds, at a mean tick of 893. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 29 | 33% | 80 |
| et.Predator 1.8 | 21 | 24% | 80 |
| cx.BlestPain 1.41 | 21 | 24% | 64 |
| ahf.NanoAndrew .4 | 5 | 6% | 28 |
| maribo.melee.BMV 0.1 | 3 | 3% | 9 |
| goblin.Bender 2.4 | 2 | 2% | 3 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 2% | 3 |
| tex.Longbot 0.4 | 2 | 2% | 2 |
| nic.Nicator 2.4 | 1 | 1% | 10 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 264 rounds): 207389 melee ticks, 131809 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65408 sent, 59263 reached their opponent, 12151 virtual hits (20.5% of those reached).

## Melee bench: F18

hadur117.Hadur 3.26smp against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 92.1 | 214 / 280 | 1.63 | 22.9% | 42101 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 22.9% | 214 |
| agd.Mooserwirt2 2.7 | 2.4 | 14.1% | 26 |
| uji.DBH 1.1 | 2.8 | 12.2% | 9 |
| sigterm.Sigterm 1.0 | 4.3 | 10.5% | 12 |
| spinnercat.Robovirus 2.718 | 5.4 | 9.9% | 5 |
| ratosh.Nobo 0.21 | 5.9 | 9.5% | 4 |
| kawigi.mini.Fhqwhgads 1.1 | 6.4 | 8.7% | 8 |
| stelo.WangRobot 1.0 | 8.5 | 6.0% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.5 | 6.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.6 | 28 / 35 | 5377 |
| 2 | 1 | 70.1 | 90.0 | 23 / 35 | 5236 |
| 3 | 1 | 70.0 | 88.9 | 25 / 35 | 5189 |
| 4 | 1 | 70.0 | 89.3 | 26 / 35 | 5126 |
| 5 | 1 | 72.6 | 96.8 | 30 / 35 | 5580 |
| 6 | 1 | 71.8 | 93.9 | 30 / 35 | 5389 |
| 7 | 1 | 71.9 | 96.4 | 29 / 35 | 5404 |
| 8 | 1 | 69.0 | 88.2 | 23 / 35 | 4800 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agd.Mooserwirt2 2.7 | 74 | 92% |
| uji.DBH 1.1 | 53 | 94% |
| sigterm.Sigterm 1.0 | 47 | 91% |
| spinnercat.Robovirus 2.718 | 16 | 88% |
| kawigi.mini.Fhqwhgads 1.1 | 15 | 87% |
| ratosh.Nobo 0.21 | 12 | 92% |
| stelo.WangRobot 1.0 | 11 | 91% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 100% |

Hadur died in 66 of 280 rounds, at a mean tick of 791. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 18 | 27% | 66 |
| sigterm.Sigterm 1.0 | 11 | 17% | 45 |
| uji.DBH 1.1 | 10 | 15% | 63 |
| kawigi.mini.Fhqwhgads 1.1 | 10 | 15% | 31 |
| spinnercat.Robovirus 2.718 | 7 | 11% | 25 |
| ratosh.Nobo 0.21 | 6 | 9% | 27 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 3 | 5% | 13 |
| stelo.WangRobot 1.0 | 1 | 2% | 7 |

Posture (Hadur's M records, 264 rounds): 164455 melee ticks, 78871 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 69 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 49089 sent, 43600 reached their opponent, 9290 virtual hits (21.3% of those reached).

## Melee bench: F19

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 273 over 8 battles (34.1 per battle, most in one battle 44). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 98.1 | 259 / 280 | 1.17 | 23.1% | 54615 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 23.1% | 259 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.4% | 6 |
| krillr.mini.JointStrike 2.0.0 | 3.6 | 11.3% | 1 |
| mld.Infinity 2.2 | 4.0 | 11.2% | 6 |
| erdnis.Rover 0.3 | 4.5 | 10.6% | 5 |
| patson.PatsonTestBot 1.0 | 6.1 | 8.2% | 1 |
| mbh.Mbh 0.1 | 6.9 | 7.6% | 0 |
| pac.ABC 2.1 | 7.9 | 6.8% | 2 |
| pbg.R2D2 1.0 | 9.0 | 5.7% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 98.4 | 33 / 35 | 6895 |
| 2 | 1 | 73.7 | 97.8 | 33 / 35 | 6595 |
| 3 | 1 | 73.9 | 96.8 | 32 / 35 | 6727 |
| 4 | 1 | 73.9 | 97.8 | 31 / 35 | 6752 |
| 5 | 1 | 75.0 | 99.4 | 34 / 35 | 7347 |
| 6 | 1 | 73.4 | 96.8 | 31 / 35 | 6508 |
| 7 | 1 | 74.5 | 99.7 | 34 / 35 | 7057 |
| 8 | 1 | 73.7 | 98.4 | 31 / 35 | 6734 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 158 | 98% |
| krillr.mini.JointStrike 2.0.0 | 35 | 100% |
| mld.Infinity 2.2 | 25 | 100% |
| erdnis.Rover 0.3 | 24 | 83% |
| patson.PatsonTestBot 1.0 | 10 | 100% |
| pac.ABC 2.1 | 8 | 88% |
| mbh.Mbh 0.1 | 5 | 100% |
| pbg.R2D2 1.0 | 2 | 100% |

Hadur died in 21 of 280 rounds, at a mean tick of 739. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 9 | 43% | 88 |
| erdnis.Rover 0.3 | 5 | 24% | 40 |
| krillr.mini.JointStrike 2.0.0 | 3 | 14% | 56 |
| patson.PatsonTestBot 1.0 | 2 | 10% | 24 |
| mld.Infinity 2.2 | 1 | 5% | 32 |
| pac.ABC 2.1 | 1 | 5% | 13 |
| mbh.Mbh 0.1 | 0 | 0% | 10 |
| pbg.R2D2 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 162159 melee ticks, 57566 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 59 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 1.

Targeting waves (264 rounds): 52760 sent, 46799 reached their opponent, 10399 virtual hits (22.2% of those reached).

## Melee bench: F20

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.2 | 198 / 280 | 1.61 | 21.9% | 54179 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.9% | 198 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.8% | 47 |
| fwb.Nine 1.0.1 | 3.3 | 11.2% | 12 |
| catcat20.Rabbit 0.001 | 4.3 | 10.2% | 15 |
| nz.jdc.nano.GridFu 1.0 | 4.8 | 10.0% | 1 |
| m3thos.mini.Eva01 0.5.5 | 5.8 | 9.1% | 5 |
| bayen.nut.Squirrel 1.615 | 7.4 | 6.7% | 2 |
| djdjdj.NanoSkunk10 1.0 | 8.1 | 6.0% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.5 | 5.6% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 94.6 | 26 / 35 | 6338 |
| 2 | 1 | 72.0 | 92.1 | 22 / 35 | 6645 |
| 3 | 1 | 73.2 | 94.3 | 28 / 35 | 7150 |
| 4 | 1 | 71.3 | 89.5 | 22 / 35 | 6392 |
| 5 | 1 | 72.8 | 93.7 | 25 / 35 | 6744 |
| 6 | 1 | 71.8 | 92.1 | 22 / 35 | 6703 |
| 7 | 1 | 73.9 | 96.8 | 28 / 35 | 7193 |
| 8 | 1 | 72.7 | 92.4 | 25 / 35 | 7014 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 118 | 86% |
| fwb.Nine 1.0.1 | 41 | 98% |
| catcat20.Rabbit 0.001 | 32 | 94% |
| m3thos.mini.Eva01 0.5.5 | 11 | 82% |
| nz.jdc.nano.GridFu 1.0 | 9 | 100% |
| bayen.nut.Squirrel 1.615 | 6 | 67% |
| ntc.ControlledChaos 1.1.4 | 2 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 83 of 280 rounds, at a mean tick of 962. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 47 | 57% | 127 |
| fwb.Nine 1.0.1 | 16 | 19% | 36 |
| catcat20.Rabbit 0.001 | 10 | 12% | 53 |
| m3thos.mini.Eva01 0.5.5 | 5 | 6% | 24 |
| bayen.nut.Squirrel 1.615 | 2 | 2% | 10 |
| ntc.ControlledChaos 1.1.4 | 2 | 2% | 7 |
| nz.jdc.nano.GridFu 1.0 | 1 | 1% | 15 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 211511 melee ticks, 77528 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63325 sent, 57187 reached their opponent, 12109 virtual hits (21.2% of those reached).

## Melee bench: F21

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 190 over 8 battles (23.8 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.8 | 210 / 280 | 1.47 | 21.7% | 51034 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.7% | 210 |
| eem.EvBot v4.6.16 | 2.0 | 15.9% | 49 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.7% | 7 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.4% | 7 |
| eld.Hmm 1.0 | 5.1 | 8.2% | 7 |
| oa.weak.BotherBot 0.1 | 6.3 | 7.2% | 0 |
| fire219.CatBot 1.0 | 7.4 | 6.2% | 0 |
| PSW.Relentless 0.1 | 8.1 | 5.8% | 0 |
| el.JumpShoot 0.2 | 8.5 | 5.6% | 0 |
| arthord.MannyPacquiao Beta | 9.6 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 93.7 | 23 / 35 | 5779 |
| 2 | 1 | 73.6 | 96.2 | 28 / 35 | 6665 |
| 3 | 1 | 72.9 | 95.2 | 27 / 35 | 6730 |
| 4 | 1 | 71.7 | 90.5 | 25 / 35 | 6518 |
| 5 | 1 | 73.3 | 96.2 | 27 / 35 | 6737 |
| 6 | 1 | 72.8 | 95.2 | 29 / 35 | 6293 |
| 7 | 1 | 71.4 | 94.6 | 24 / 35 | 5680 |
| 8 | 1 | 73.0 | 96.8 | 27 / 35 | 6632 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 161 | 85% |
| dummy.mini.Scimitar 1.01 | 37 | 89% |
| cf.RiO.RiOx 4.2.1 | 33 | 88% |
| eld.Hmm 1.0 | 13 | 85% |

Hadur died in 70 of 280 rounds, at a mean tick of 1186. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 32 | 46% | 123 |
| dummy.mini.Scimitar 1.01 | 14 | 20% | 71 |
| cf.RiO.RiOx 4.2.1 | 13 | 19% | 45 |
| eld.Hmm 1.0 | 7 | 10% | 32 |
| PSW.Relentless 0.1 | 2 | 3% | 2 |
| oa.weak.BotherBot 0.1 | 1 | 1% | 4 |
| arthord.MannyPacquiao Beta | 1 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 225321 melee ticks, 124012 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 119 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 119 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 1.

Targeting waves (265 rounds): 63261 sent, 57215 reached their opponent, 9097 virtual hits (15.9% of those reached).

## Melee bench: F22

hadur117.Hadur 3.26smp against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.3 | 154 / 280 | 1.93 | 20.8% | 38135 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 20.8% | 154 |
| pe.SandboxDT 2.71m | 2.1 | 16.5% | 57 |
| kvk.HebusLeTroll 0.35 | 2.9 | 15.8% | 43 |
| jlm.javaDisturbance 0.59 | 4.0 | 13.3% | 17 |
| bigpete.Stewie 1.0 | 5.0 | 10.9% | 6 |
| yk.JahRoslav 1.1 | 6.4 | 6.7% | 1 |
| tad.Dalek98 0.98 | 7.3 | 6.0% | 0 |
| gg.Squaraus 0.6 | 7.8 | 5.6% | 0 |
| pbg.NinjaX 1.2 | 8.6 | 4.3% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 88.6 | 17 / 35 | 4891 |
| 2 | 1 | 69.6 | 87.9 | 19 / 35 | 4956 |
| 3 | 1 | 69.8 | 90.0 | 20 / 35 | 4860 |
| 4 | 1 | 68.0 | 86.8 | 19 / 35 | 4403 |
| 5 | 1 | 71.1 | 92.9 | 26 / 35 | 4878 |
| 6 | 1 | 68.0 | 85.4 | 16 / 35 | 4435 |
| 7 | 1 | 68.3 | 83.9 | 16 / 35 | 4921 |
| 8 | 1 | 70.1 | 91.4 | 21 / 35 | 4791 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 71 | 63% |
| kvk.HebusLeTroll 0.35 | 64 | 66% |
| jlm.javaDisturbance 0.59 | 58 | 90% |
| bigpete.Stewie 1.0 | 11 | 91% |
| yk.JahRoslav 1.1 | 3 | 100% |
| gg.Squaraus 0.6 | 1 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 126 of 280 rounds, at a mean tick of 894. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kvk.HebusLeTroll 0.35 | 44 | 35% | 76 |
| pe.SandboxDT 2.71m | 43 | 34% | 92 |
| jlm.javaDisturbance 0.59 | 24 | 19% | 67 |
| bigpete.Stewie 1.0 | 12 | 10% | 29 |
| tad.Dalek98 0.98 | 3 | 2% | 5 |
| yk.JahRoslav 1.1 | 0 | 0% | 4 |
| pbg.NinjaX 1.2 | 0 | 0% | 3 |
| gg.Squaraus 0.6 | 0 | 0% | 3 |

Posture (Hadur's M records, 265 rounds): 196249 melee ticks, 75866 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 56310 sent, 50831 reached their opponent, 6667 virtual hits (13.1% of those reached).

## Melee bench: F23

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 221 over 8 battles (27.6 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 97.0 | 242 / 280 | 1.27 | 22.8% | 55129 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 22.8% | 242 |
| pe.SandboxLump 1.52 | 2.0 | 16.2% | 25 |
| cre.Karolos 0.32 | 3.0 | 13.7% | 10 |
| stelo.AreaTargetingBot 1.1 | 4.4 | 9.9% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.8 | 8.7% | 1 |
| cw.megas.Blade 0.8 | 5.8 | 8.4% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.1 | 8.4% | 0 |
| sample.Walls 1.0 | 8.0 | 6.9% | 2 |
| rrh.Iwillfindyou 2.0 | 9.1 | 2.8% | 0 |
| cli.WasteOfAmmo 1.0 | 9.9 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 97.5 | 31 / 35 | 6710 |
| 2 | 1 | 74.2 | 97.1 | 31 / 35 | 7001 |
| 3 | 1 | 73.9 | 95.9 | 27 / 35 | 7062 |
| 4 | 1 | 74.3 | 98.4 | 32 / 35 | 6780 |
| 5 | 1 | 74.5 | 96.8 | 28 / 35 | 7478 |
| 6 | 1 | 73.2 | 95.9 | 29 / 35 | 6589 |
| 7 | 1 | 74.0 | 97.5 | 31 / 35 | 6916 |
| 8 | 1 | 73.9 | 97.1 | 33 / 35 | 6593 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 148 | 89% |
| cre.Karolos 0.32 | 77 | 95% |
| stelo.AreaTargetingBot 1.1 | 13 | 100% |
| stelo.RamTrackSurfer 1.2 | 10 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6 | 100% |
| sample.Walls 1.0 | 5 | 100% |
| cw.megas.Blade 0.8 | 3 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 814. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 23 | 61% | 131 |
| cre.Karolos 0.32 | 11 | 29% | 68 |
| stelo.AreaTargetingBot 1.1 | 3 | 8% | 22 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 3% | 13 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 26 |
| cw.megas.Blade 0.8 | 0 | 0% | 6 |
| sample.Walls 1.0 | 0 | 0% | 5 |
| rrh.Iwillfindyou 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 159618 melee ticks, 65884 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 89 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 89 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 48435 sent, 42290 reached their opponent, 12018 virtual hits (28.4% of those reached).

## Melee bench: F24

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 205 over 8 battles (25.6 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 81.0 | 123 / 280 | 2.71 | 17.2% | 35841 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 17.2% | 123 |
| davidalves.Phoenix 0.54 | 2.8 | 13.3% | 51 |
| rz.GlowBlowMelee 1.4 | 3.0 | 13.5% | 45 |
| florent.XSeries.X2 0.12 | 4.1 | 12.4% | 28 |
| pedersen.Ugluk 1.1.1 | 4.4 | 11.5% | 17 |
| oog.melee.Corsair 1.0 | 5.8 | 10.1% | 10 |
| stelo.SoJNanoMelee 1.1 | 7.4 | 6.5% | 5 |
| lunchie.Lunchbox 0.93 | 7.9 | 5.9% | 2 |
| as.FrankTheTank 1.3 | 9.3 | 4.8% | 0 |
| evd.X1 0.01 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.3 | 76.2 | 16 / 35 | 4421 |
| 2 | 1 | 66.1 | 81.6 | 18 / 35 | 4163 |
| 3 | 1 | 65.1 | 76.2 | 12 / 35 | 4335 |
| 4 | 1 | 66.3 | 82.2 | 15 / 35 | 4338 |
| 5 | 1 | 66.6 | 83.2 | 14 / 35 | 4368 |
| 6 | 1 | 68.3 | 85.7 | 17 / 35 | 4995 |
| 7 | 1 | 68.7 | 86.7 | 19 / 35 | 4931 |
| 8 | 1 | 64.6 | 76.2 | 12 / 35 | 4290 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 46 | 76% |
| davidalves.Phoenix 0.54 | 35 | 69% |
| pedersen.Ugluk 1.1.1 | 34 | 85% |
| florent.XSeries.X2 0.12 | 30 | 73% |
| oog.melee.Corsair 1.0 | 11 | 73% |
| stelo.SoJNanoMelee 1.1 | 5 | 100% |
| lunchie.Lunchbox 0.93 | 1 | 0% |

Hadur died in 159 of 280 rounds, at a mean tick of 700. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 34 | 21% | 66 |
| davidalves.Phoenix 0.54 | 34 | 21% | 53 |
| rz.GlowBlowMelee 1.4 | 30 | 19% | 65 |
| pedersen.Ugluk 1.1.1 | 24 | 15% | 37 |
| oog.melee.Corsair 1.0 | 23 | 14% | 36 |
| stelo.SoJNanoMelee 1.1 | 8 | 5% | 14 |
| evd.X1 0.01 | 3 | 2% | 3 |
| lunchie.Lunchbox 0.93 | 1 | 1% | 4 |
| as.FrankTheTank 1.3 | 1 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 176324 melee ticks, 51446 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 82 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55881 sent, 49433 reached their opponent, 8755 virtual hits (17.7% of those reached).

## Melee bench: F25

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 87.0 | 181 / 280 | 2.17 | 18.9% | 35407 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 18.9% | 181 |
| voidious.micro.BlitzBat 1.05 | 2.5 | 13.1% | 19 |
| voidious.mini.BrokenSword 2.0.3 | 2.6 | 13.4% | 30 |
| jdw.Hurricane 1.4 | 4.0 | 11.2% | 26 |
| gre.svman4.Morfeas 1.4.1 | 5.4 | 9.4% | 8 |
| ds.Oo 2.2 | 6.3 | 8.5% | 4 |
| awesomeness.Elite 1.0 | 7.1 | 7.5% | 3 |
| adt.Ar2 1.1 | 7.9 | 6.9% | 5 |
| gjr.Cephalosporin 0.1 | 8.3 | 6.4% | 4 |
| amk.ChumbaMini 0.2 | 10.0 | 4.6% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.3 | 84.4 | 22 / 35 | 4045 |
| 2 | 1 | 70.0 | 93.3 | 26 / 35 | 4416 |
| 3 | 1 | 68.1 | 84.4 | 23 / 35 | 4418 |
| 4 | 1 | 69.0 | 89.5 | 23 / 35 | 4561 |
| 5 | 1 | 68.2 | 85.1 | 22 / 35 | 4382 |
| 6 | 1 | 66.1 | 80.6 | 16 / 35 | 4219 |
| 7 | 1 | 68.4 | 86.7 | 23 / 35 | 4494 |
| 8 | 1 | 70.6 | 91.7 | 26 / 35 | 4872 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.micro.BlitzBat 1.05 | 65 | 97% |
| voidious.mini.BrokenSword 2.0.3 | 57 | 88% |
| jdw.Hurricane 1.4 | 41 | 76% |
| ds.Oo 2.2 | 11 | 91% |
| gre.svman4.Morfeas 1.4.1 | 11 | 73% |
| awesomeness.Elite 1.0 | 8 | 88% |
| gjr.Cephalosporin 0.1 | 8 | 75% |
| adt.Ar2 1.1 | 6 | 67% |
| amk.ChumbaMini 0.2 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 627. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 22 | 22% | 42 |
| voidious.mini.BrokenSword 2.0.3 | 21 | 21% | 61 |
| voidious.micro.BlitzBat 1.05 | 17 | 17% | 57 |
| gre.svman4.Morfeas 1.4.1 | 10 | 10% | 33 |
| adt.Ar2 1.1 | 8 | 8% | 17 |
| ds.Oo 2.2 | 7 | 7% | 21 |
| awesomeness.Elite 1.0 | 6 | 6% | 23 |
| gjr.Cephalosporin 0.1 | 5 | 5% | 19 |
| amk.ChumbaMini 0.2 | 4 | 4% | 7 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 160489 melee ticks, 41518 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 34 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55055 sent, 48965 reached their opponent, 7687 virtual hits (15.7% of those reached).

## Melee bench: F26

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 289 over 8 battles (36.1 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.0 | 92.8 | 205 / 280 | 1.65 | 21.9% | 57310 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.9% | 205 |
| ak.Fermat 2.0 | 2.0 | 14.8% | 33 |
| lrem.Spectre 0.4.4 | 3.5 | 12.4% | 13 |
| shu.nitro.LENIN .T34 | 3.5 | 12.6% | 23 |
| js.PinBall 1.6 | 5.1 | 10.3% | 4 |
| jaybot.adv.bots.JayBot 2.0 | 5.9 | 9.1% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.7% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.9 | 6.3% | 0 |
| sample.SpinBot 1.0 | 9.0 | 3.9% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 95.2 | 30 / 35 | 7696 |
| 2 | 1 | 72.4 | 92.1 | 22 / 35 | 7039 |
| 3 | 1 | 72.4 | 91.1 | 26 / 35 | 6812 |
| 4 | 1 | 72.4 | 90.8 | 26 / 35 | 6856 |
| 5 | 1 | 73.3 | 94.9 | 26 / 35 | 7110 |
| 6 | 1 | 74.0 | 94.9 | 28 / 35 | 7663 |
| 7 | 1 | 73.0 | 92.1 | 25 / 35 | 7224 |
| 8 | 1 | 72.4 | 91.4 | 22 / 35 | 6910 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 92 | 84% |
| shu.nitro.LENIN .T34 | 59 | 93% |
| lrem.Spectre 0.4.4 | 56 | 91% |
| js.PinBall 1.6 | 12 | 92% |
| jaybot.adv.bots.JayBot 2.0 | 6 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 4 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 76 of 280 rounds, at a mean tick of 875. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 32 | 42% | 100 |
| shu.nitro.LENIN .T34 | 17 | 22% | 79 |
| lrem.Spectre 0.4.4 | 10 | 13% | 52 |
| jaybot.adv.bots.JayBot 2.0 | 7 | 9% | 13 |
| js.PinBall 1.6 | 6 | 8% | 23 |
| fullsail.LaxativeTeaTwo 1.0 | 2 | 3% | 7 |
| gh.mini.GrubbmOne 1.0 | 1 | 1% | 5 |
| sample.SpinBot 1.0 | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 199674 melee ticks, 68631 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61353 sent, 55294 reached their opponent, 12818 virtual hits (23.2% of those reached).

## Melee bench: F27

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 8 battles (29.1 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 83.1 | 189 / 280 | 2.52 | 19.6% | 46354 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.1 | 19.6% | 189 |
| mk.Alpha 0.2.1 | 2.6 | 13.8% | 49 |
| EH.Eagle 1.0.6 | 3.4 | 11.3% | 6 |
| sheldor.melee.nano.TestMelee 0.1 | 4.6 | 9.8% | 9 |
| techdude.kombat.FlamingKombat 1.5 | 5.5 | 9.1% | 0 |
| wee.Gem 1.8.4 | 6.1 | 9.1% | 21 |
| throxbot.ThroxBot 0.1 | 6.6 | 8.0% | 1 |
| joe.ADinosaur 1.0 | 6.8 | 8.3% | 2 |
| caimano.Furia_Ceca 0.22 | 8.5 | 6.6% | 3 |
| cs.Grudge 1.0 | 9.8 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 90.5 | 27 / 35 | 5885 |
| 2 | 1 | 71.2 | 92.4 | 29 / 35 | 5912 |
| 3 | 1 | 66.7 | 71.1 | 16 / 35 | 5949 |
| 4 | 1 | 71.3 | 91.4 | 26 / 35 | 5985 |
| 5 | 2 | 63.6 | 62.9 | 14 / 35 | 5479 |
| 6 | 1 | 72.5 | 97.1 | 32 / 35 | 5950 |
| 7 | 1 | 71.5 | 94.6 | 30 / 35 | 5433 |
| 8 | 1 | 64.9 | 65.1 | 15 / 35 | 5761 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 106 | 90% |
| EH.Eagle 1.0.6 | 51 | 98% |
| throxbot.ThroxBot 0.1 | 13 | 92% |
| sheldor.melee.nano.TestMelee 0.1 | 13 | 92% |
| techdude.kombat.FlamingKombat 1.5 | 12 | 100% |
| wee.Gem 1.8.4 | 5 | 100% |
| caimano.Furia_Ceca 0.22 | 2 | 50% |
| joe.ADinosaur 1.0 | 2 | 100% |

Hadur died in 91 of 280 rounds, at a mean tick of 516. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 22 | 24% | 110 |
| joe.ADinosaur 1.0 | 16 | 18% | 22 |
| cs.Grudge 1.0 | 14 | 15% | 15 |
| EH.Eagle 1.0.6 | 13 | 14% | 51 |
| throxbot.ThroxBot 0.1 | 8 | 9% | 17 |
| caimano.Furia_Ceca 0.22 | 7 | 8% | 11 |
| sheldor.melee.nano.TestMelee 0.1 | 6 | 7% | 27 |
| wee.Gem 1.8.4 | 3 | 3% | 11 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 2% | 14 |

Posture (Hadur's M records, 267 rounds): 153998 melee ticks, 47795 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 72 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 50274 sent, 44019 reached their opponent, 10423 virtual hits (23.7% of those reached).

## Melee bench: F28

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 249 over 8 battles (31.1 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 88.7 | 179 / 280 | 2.02 | 18.8% | 34870 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 18.8% | 179 |
| kid.test.NightFox .2 | 2.0 | 14.6% | 36 |
| qohnil.blot.BlotBot 3.61 | 3.8 | 11.2% | 20 |
| uji.Antique 1.0 | 4.0 | 11.1% | 24 |
| pfvicm.Sobieski 7.2.3b | 4.5 | 10.3% | 6 |
| amk.ChumbaWumba 0.3 | 6.3 | 8.3% | 4 |
| ahr.ice.Ice 1.0.2 | 6.5 | 8.3% | 6 |
| matt.advanced.Katana 1.0 | 8.4 | 6.6% | 5 |
| stelo.Lifestealer 1.0 | 9.3 | 5.4% | 0 |
| stelo.PianistNano 1.2 | 9.4 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.1 | 93.7 | 27 / 35 | 4511 |
| 2 | 1 | 67.9 | 87.9 | 19 / 35 | 4266 |
| 3 | 1 | 68.8 | 88.9 | 21 / 35 | 4821 |
| 4 | 1 | 68.4 | 89.2 | 22 / 35 | 4413 |
| 5 | 1 | 67.9 | 85.7 | 24 / 35 | 4350 |
| 6 | 1 | 68.9 | 91.4 | 24 / 35 | 4347 |
| 7 | 1 | 67.7 | 87.9 | 23 / 35 | 4001 |
| 8 | 1 | 66.6 | 84.8 | 19 / 35 | 4161 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 98 | 89% |
| uji.Antique 1.0 | 54 | 89% |
| qohnil.blot.BlotBot 3.61 | 20 | 65% |
| pfvicm.Sobieski 7.2.3b | 14 | 86% |
| amk.ChumbaWumba 0.3 | 9 | 67% |
| ahr.ice.Ice 1.0.2 | 8 | 100% |
| matt.advanced.Katana 1.0 | 6 | 83% |

Hadur died in 101 of 280 rounds, at a mean tick of 687. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 24 | 24% | 64 |
| uji.Antique 1.0 | 19 | 19% | 61 |
| qohnil.blot.BlotBot 3.61 | 16 | 16% | 49 |
| pfvicm.Sobieski 7.2.3b | 16 | 16% | 35 |
| amk.ChumbaWumba 0.3 | 14 | 14% | 23 |
| ahr.ice.Ice 1.0.2 | 6 | 6% | 24 |
| stelo.Lifestealer 1.0 | 3 | 3% | 5 |
| matt.advanced.Katana 1.0 | 2 | 2% | 14 |
| stelo.PianistNano 1.2 | 1 | 1% | 4 |

Posture (Hadur's M records, 263 rounds): 163253 melee ticks, 51301 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 47 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 53610 sent, 47417 reached their opponent, 6403 virtual hits (13.5% of those reached).

## Melee bench: F29

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 242 over 8 battles (30.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 89.4 | 159 / 280 | 1.95 | 20.1% | 42751 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 20.1% | 159 |
| zyx.mega.YersiniaPestis 3.1 | 2.6 | 14.5% | 50 |
| deewiant.Anomaly 0.2 | 2.6 | 14.6% | 45 |
| myl.micro.Troodon 1.10 | 4.1 | 12.0% | 8 |
| jok.PheonixM 0.1.2 | 4.6 | 10.9% | 14 |
| ph.melee.ArcherME 0.3 | 6.0 | 7.9% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.5 | 5.9% | 0 |
| DBall.Anarchy 0.1 | 7.9 | 5.8% | 3 |
| ap.Frederick 1.1 | 9.0 | 4.5% | 0 |
| jangs.ns51 1.0 | 9.6 | 3.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.4 | 87.6 | 19 / 35 | 5471 |
| 2 | 1 | 70.3 | 90.2 | 20 / 35 | 4817 |
| 3 | 1 | 70.5 | 87.6 | 20 / 35 | 5607 |
| 4 | 1 | 71.3 | 93.0 | 21 / 35 | 5146 |
| 5 | 1 | 72.1 | 93.7 | 23 / 35 | 5520 |
| 6 | 1 | 71.2 | 91.1 | 21 / 35 | 5388 |
| 7 | 1 | 70.7 | 88.9 | 19 / 35 | 5504 |
| 8 | 1 | 68.9 | 83.2 | 16 / 35 | 5298 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 90 | 76% |
| zyx.mega.YersiniaPestis 3.1 | 57 | 74% |
| jok.PheonixM 0.1.2 | 28 | 68% |
| myl.micro.Troodon 1.10 | 27 | 93% |
| ap.Frederick 1.1 | 3 | 100% |
| DBall.Anarchy 0.1 | 1 | 0% |
| jangs.ns51 1.0 | 1 | 100% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 121 of 280 rounds, at a mean tick of 912. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 45 | 37% | 101 |
| zyx.mega.YersiniaPestis 3.1 | 33 | 27% | 89 |
| myl.micro.Troodon 1.10 | 22 | 18% | 39 |
| jok.PheonixM 0.1.2 | 18 | 15% | 35 |
| DBall.Anarchy 0.1 | 2 | 2% | 5 |
| ph.melee.ArcherME 0.3 | 1 | 1% | 4 |
| fullsail.TimbotNoPrediction 1.0 | 0 | 0% | 3 |
| jangs.ns51 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 215711 melee ticks, 79406 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 39 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66186 sent, 59977 reached their opponent, 8645 virtual hits (14.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.26smp against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 210 over 8 battles (26.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 80.0 | 115 / 280 | 2.60 | 19.0% | 36998 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 19.0% | 115 |
| darkcanuck.B26354 1.06 | 2.3 | 15.2% | 65 |
| oog.melee.Capulet 1.2 | 3.3 | 14.0% | 42 |
| stelo.PastFuture 2.3.2 | 3.5 | 13.9% | 25 |
| intruder.PrairieWolf 2.61 | 5.5 | 10.0% | 19 |
| tripphippy.Alice 1.1 | 5.6 | 9.5% | 10 |
| fowl3628800.LightningBolt 2.6.0 | 7.1 | 7.8% | 4 |
| ntc.Opposite 1.5 | 7.8 | 7.7% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 82.1 | 13 / 35 | 4883 |
| 2 | 1 | 67.2 | 80.0 | 16 / 35 | 5030 |
| 3 | 1 | 66.3 | 79.3 | 16 / 35 | 4489 |
| 4 | 1 | 68.5 | 84.6 | 16 / 35 | 4917 |
| 5 | 1 | 66.0 | 79.6 | 15 / 35 | 4362 |
| 6 | 1 | 64.4 | 76.4 | 10 / 35 | 4387 |
| 7 | 1 | 65.5 | 77.1 | 14 / 35 | 4558 |
| 8 | 1 | 66.1 | 81.1 | 15 / 35 | 4372 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 47 | 66% |
| oog.melee.Capulet 1.2 | 43 | 63% |
| stelo.PastFuture 2.3.2 | 38 | 76% |
| intruder.PrairieWolf 2.61 | 16 | 81% |
| tripphippy.Alice 1.1 | 8 | 75% |
| fowl3628800.LightningBolt 2.6.0 | 8 | 88% |
| ntc.Opposite 1.5 | 2 | 100% |

Hadur died in 166 of 280 rounds, at a mean tick of 827. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 42 | 25% | 74 |
| oog.melee.Capulet 1.2 | 40 | 24% | 68 |
| stelo.PastFuture 2.3.2 | 32 | 19% | 61 |
| tripphippy.Alice 1.1 | 17 | 10% | 22 |
| intruder.PrairieWolf 2.61 | 15 | 9% | 28 |
| fowl3628800.LightningBolt 2.6.0 | 9 | 5% | 14 |
| ntc.Opposite 1.5 | 9 | 5% | 10 |
| GarmBox.Anger 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 268 rounds): 200987 melee ticks, 59166 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 54 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 54 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 57672 sent, 52000 reached their opponent, 8490 virtual hits (16.3% of those reached).

## Melee bench: F31

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 227 over 8 battles (28.4 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.6 | 78.8 | 98 / 280 | 2.91 | 16.4% | 33730 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.3 | 17.6% | 109 |
| hadur117.Hadur 3.26smp | 1.8 | 16.4% | 98 |
| gh.mini.Griezel 0.2 | 3.1 | 13.2% | 42 |
| spinnercat.micro.Tyger 0.1 | 4.3 | 11.3% | 21 |
| d414.nano.Quantum 1.0.0 | 4.6 | 11.5% | 7 |
| gh.nano.Grofvuil 0.2 | 6.1 | 8.6% | 1 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.7% | 3 |
| fm.mammillarias 1.3 | 8.8 | 5.3% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 4.7% | 0 |
| tlp.ThreeLeggedPig 1 | 9.1 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.9 | 76.2 | 13 / 35 | 3827 |
| 2 | 2 | 65.5 | 80.3 | 11 / 35 | 4045 |
| 3 | 2 | 65.2 | 76.2 | 13 / 35 | 4520 |
| 4 | 1 | 66.3 | 82.2 | 16 / 35 | 4018 |
| 5 | 2 | 65.4 | 76.8 | 10 / 35 | 4323 |
| 6 | 2 | 65.9 | 81.0 | 13 / 35 | 3988 |
| 7 | 2 | 64.8 | 76.5 | 9 / 35 | 4378 |
| 8 | 1 | 66.5 | 81.0 | 13 / 35 | 4631 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 71 | 62% |
| gh.mini.Griezel 0.2 | 38 | 61% |
| d414.nano.Quantum 1.0.0 | 18 | 94% |
| spinnercat.micro.Tyger 0.1 | 15 | 73% |
| timmit.nano.TimDog 0.33 | 4 | 75% |

Hadur died in 182 of 280 rounds, at a mean tick of 757. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 61 | 34% | 108 |
| gh.mini.Griezel 0.2 | 53 | 29% | 75 |
| spinnercat.micro.Tyger 0.1 | 25 | 14% | 35 |
| d414.nano.Quantum 1.0.0 | 15 | 8% | 29 |
| gh.nano.Grofvuil 0.2 | 13 | 7% | 16 |
| timmit.nano.TimDog 0.33 | 9 | 5% | 10 |
| fm.mammillarias 1.3 | 5 | 3% | 6 |
| tlp.ThreeLeggedPig 1 | 1 | 1% | 1 |

Posture (Hadur's M records, 267 rounds): 190654 melee ticks, 46087 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 65 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 59299 sent, 52928 reached their opponent, 8440 virtual hits (15.9% of those reached).

## Melee bench: F32

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 277 over 8 battles (34.6 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 91.1 | 186 / 280 | 1.80 | 19.5% | 40229 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 19.5% | 186 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.4% | 52 |
| apc.botM 3.0 | 3.0 | 12.0% | 17 |
| lxx.ConceptA 0.8 | 4.3 | 10.4% | 5 |
| vjik.UnViolation 1.1 | 4.9 | 9.7% | 9 |
| bayen.UbaMicro 1.4 | 6.3 | 8.4% | 3 |
| panzer.Panzer 0.2 | 7.0 | 7.4% | 2 |
| yk.JahMicro 1.0 | 8.0 | 6.8% | 2 |
| conscience.Electron 1.3g | 8.8 | 6.4% | 1 |
| donjezza.Jezza 1.0 | 9.9 | 5.0% | 3 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.9 | 85.1 | 20 / 35 | 4561 |
| 2 | 1 | 68.4 | 89.8 | 21 / 35 | 4638 |
| 3 | 1 | 69.5 | 92.1 | 23 / 35 | 5069 |
| 4 | 1 | 70.3 | 94.9 | 27 / 35 | 5052 |
| 5 | 1 | 69.9 | 92.7 | 24 / 35 | 5182 |
| 6 | 1 | 69.5 | 89.8 | 24 / 35 | 5347 |
| 7 | 1 | 70.0 | 91.4 | 25 / 35 | 5336 |
| 8 | 1 | 69.6 | 92.7 | 22 / 35 | 5044 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 110 | 77% |
| apc.botM 3.0 | 52 | 79% |
| lxx.ConceptA 0.8 | 22 | 91% |
| vjik.UnViolation 1.1 | 17 | 94% |
| bayen.UbaMicro 1.4 | 10 | 80% |
| yk.JahMicro 1.0 | 8 | 100% |
| donjezza.Jezza 1.0 | 5 | 80% |
| panzer.Panzer 0.2 | 5 | 80% |

Hadur died in 94 of 280 rounds, at a mean tick of 726. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 37 | 39% | 111 |
| apc.botM 3.0 | 21 | 22% | 66 |
| lxx.ConceptA 0.8 | 12 | 13% | 24 |
| bayen.UbaMicro 1.4 | 9 | 10% | 18 |
| vjik.UnViolation 1.1 | 4 | 4% | 32 |
| panzer.Panzer 0.2 | 4 | 4% | 10 |
| conscience.Electron 1.3g | 3 | 3% | 5 |
| yk.JahMicro 1.0 | 2 | 2% | 7 |
| donjezza.Jezza 1.0 | 2 | 2% | 5 |

Posture (Hadur's M records, 266 rounds): 160801 melee ticks, 68746 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 52754 sent, 46474 reached their opponent, 8260 virtual hits (17.8% of those reached).

## Melee bench: F33

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 8 battles (31.4 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 85.4 | 154 / 280 | 2.32 | 19.1% | 42008 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 19.1% | 154 |
| maribo.Quester 0.3 | 2.0 | 16.3% | 54 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.4 | 12.5% | 32 |
| gre.svman4.Leonidas 1.3.2 | 4.1 | 10.8% | 15 |
| labg.Cataclysm 2.05 | 4.5 | 10.4% | 17 |
| baal.nano.N 1.42 | 6.1 | 8.9% | 0 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.9 | 8.4% | 6 |
| zyx.micro.Ant 1.1 | 8.3 | 5.3% | 2 |
| sanja.First 0.1 | 8.9 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 83.5 | 15 / 35 | 5387 |
| 2 | 1 | 68.3 | 82.2 | 18 / 35 | 4975 |
| 3 | 1 | 69.6 | 85.1 | 18 / 35 | 5357 |
| 4 | 1 | 68.4 | 82.2 | 19 / 35 | 5142 |
| 5 | 1 | 70.4 | 88.6 | 23 / 35 | 5411 |
| 6 | 1 | 69.4 | 86.0 | 20 / 35 | 5236 |
| 7 | 1 | 70.9 | 89.8 | 21 / 35 | 5442 |
| 8 | 1 | 69.4 | 85.4 | 20 / 35 | 5058 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 88 | 82% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 39 | 69% |
| gre.svman4.Leonidas 1.3.2 | 34 | 94% |
| labg.Cataclysm 2.05 | 14 | 86% |
| kinsen.melee.Angsaichmophobia 1.8c | 5 | 100% |
| baal.nano.N 1.42 | 3 | 100% |
| zyx.micro.Ant 1.1 | 2 | 50% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 127 of 280 rounds, at a mean tick of 877. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 38 | 30% | 107 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 28 | 22% | 59 |
| gre.svman4.Leonidas 1.3.2 | 22 | 17% | 40 |
| labg.Cataclysm 2.05 | 15 | 12% | 31 |
| kinsen.melee.Angsaichmophobia 1.8c | 10 | 8% | 19 |
| baal.nano.N 1.42 | 7 | 6% | 10 |
| zyx.micro.Ant 1.1 | 4 | 3% | 5 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 3 | 2% | 3 |
| sanja.First 0.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 215346 melee ticks, 66718 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 64 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 67118 sent, 60733 reached their opponent, 8431 virtual hits (13.9% of those reached).

## Melee bench: F34

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 200 over 8 battles (25.0 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 90.0 | 164 / 280 | 1.90 | 19.9% | 46971 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 19.9% | 164 |
| kid.Gladiator .7.2 | 2.5 | 15.9% | 45 |
| stelo.Spread 0.9 | 2.5 | 15.6% | 55 |
| tcf.Reach 3 | 4.5 | 10.8% | 3 |
| jcs.Seth 1.8 | 4.6 | 10.7% | 14 |
| cli.Dancer 1.1 | 5.9 | 8.9% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.4% | 1 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.8% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.3% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 89.5 | 20 / 35 | 5506 |
| 2 | 1 | 71.8 | 89.8 | 21 / 35 | 6312 |
| 3 | 1 | 71.3 | 90.5 | 22 / 35 | 5995 |
| 4 | 1 | 71.6 | 92.4 | 22 / 35 | 5899 |
| 5 | 1 | 70.1 | 87.0 | 18 / 35 | 5877 |
| 6 | 1 | 70.4 | 89.8 | 17 / 35 | 5715 |
| 7 | 1 | 70.1 | 88.6 | 20 / 35 | 5450 |
| 8 | 1 | 72.0 | 92.4 | 24 / 35 | 6217 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 90 | 74% |
| stelo.Spread 0.9 | 86 | 79% |
| jcs.Seth 1.8 | 19 | 89% |
| tcf.Reach 3 | 11 | 91% |
| ratosh.Wesco 1.4 | 2 | 50% |
| cli.Dancer 1.1 | 1 | 100% |

Hadur died in 118 of 280 rounds, at a mean tick of 995. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 43 | 36% | 92 |
| stelo.Spread 0.9 | 36 | 31% | 114 |
| jcs.Seth 1.8 | 17 | 14% | 38 |
| tcf.Reach 3 | 9 | 8% | 23 |
| cli.Dancer 1.1 | 6 | 5% | 7 |
| ratosh.Wesco 1.4 | 5 | 4% | 6 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 210502 melee ticks, 112684 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 31 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62785 sent, 56522 reached their opponent, 8867 virtual hits (15.7% of those reached).

## Melee bench: F35

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 202 over 8 battles (25.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.1 | 84.7 | 91 / 280 | 2.38 | 17.3% | 35630 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.7% | 159 |
| hadur117.Hadur 3.26smp | 2.0 | 17.3% | 91 |
| gh.mini.Gruwel 0.9 | 3.3 | 12.8% | 18 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.4 | 12.0% | 12 |
| rz.HawkOnFire 0.1 | 4.4 | 11.6% | 3 |
| wit.Chuliath 1.0 | 6.3 | 6.5% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.3 | 5.9% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.0 | 5.5% | 0 |
| dans.Cinnamon 1.2 | 9.0 | 5.0% | 0 |
| stelo.MyAgileRobot 0.2 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.8 | 84.4 | 12 / 35 | 4321 |
| 2 | 2 | 67.3 | 86.7 | 10 / 35 | 4338 |
| 3 | 2 | 68.2 | 87.9 | 12 / 35 | 4660 |
| 4 | 2 | 68.1 | 87.0 | 12 / 35 | 4760 |
| 5 | 2 | 65.5 | 80.6 | 9 / 35 | 4170 |
| 6 | 2 | 65.6 | 78.1 | 10 / 35 | 4441 |
| 7 | 2 | 67.9 | 86.0 | 15 / 35 | 4571 |
| 8 | 2 | 67.7 | 86.7 | 11 / 35 | 4369 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 116 | 39% |
| gh.mini.Gruwel 0.9 | 27 | 63% |
| dmh.robocode.robot.BlackDeath 9.2 | 21 | 67% |
| rz.HawkOnFire 0.1 | 15 | 93% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 192 of 280 rounds, at a mean tick of 1025. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 107 | 56% | 156 |
| gh.mini.Gruwel 0.9 | 32 | 17% | 50 |
| dmh.robocode.robot.BlackDeath 9.2 | 27 | 14% | 40 |
| rz.HawkOnFire 0.1 | 15 | 8% | 24 |
| myl.nano.KomoriNinja 1.1 | 4 | 2% | 4 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 2 | 1% | 3 |
| wit.Chuliath 1.0 | 1 | 1% | 2 |
| stelo.MyAgileRobot 0.2 | 1 | 1% | 1 |
3 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 189597 melee ticks, 123350 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 49 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 56261 sent, 49772 reached their opponent, 7095 virtual hits (14.3% of those reached).

## Melee bench: F36

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 280 over 8 battles (35.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.8 | 224 / 280 | 1.56 | 21.9% | 49719 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.9% | 224 |
| bzdp.Pansy 2.1 | 2.5 | 12.5% | 14 |
| alpha.RainingFire 1.0 | 3.4 | 12.1% | 15 |
| mz.Cork 0.1 | 3.9 | 11.2% | 11 |
| bvh.micro.Freya 0.3 | 4.4 | 10.7% | 5 |
| m3thos.Eva02 0.7.1 | 6.3 | 9.5% | 8 |
| bvh.mini.Fenrir 0.39 | 6.6 | 9.1% | 3 |
| squidM.TentalceMeleeNano 1.1 | 8.3 | 5.1% | 0 |
| dl.BetterWalls 1.0 | 8.8 | 4.6% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 95.2 | 29 / 35 | 5754 |
| 2 | 1 | 71.0 | 88.9 | 25 / 35 | 5878 |
| 3 | 1 | 72.2 | 92.7 | 28 / 35 | 6327 |
| 4 | 1 | 71.6 | 91.4 | 23 / 35 | 6078 |
| 5 | 1 | 72.1 | 91.1 | 28 / 35 | 6201 |
| 6 | 1 | 73.2 | 95.6 | 29 / 35 | 6460 |
| 7 | 1 | 74.0 | 97.5 | 32 / 35 | 6666 |
| 8 | 1 | 73.6 | 97.8 | 30 / 35 | 6355 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 68 | 94% |
| bvh.micro.Freya 0.3 | 49 | 96% |
| mz.Cork 0.1 | 46 | 96% |
| alpha.RainingFire 1.0 | 39 | 87% |
| bvh.mini.Fenrir 0.39 | 16 | 100% |
| m3thos.Eva02 0.7.1 | 13 | 92% |
| sample.MyFirstRobot 1.0 | 3 | 100% |
| dl.BetterWalls 1.0 | 2 | 100% |
| squidM.TentalceMeleeNano 1.1 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 700. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 19 | 33% | 60 |
| bzdp.Pansy 2.1 | 10 | 18% | 57 |
| bvh.micro.Freya 0.3 | 10 | 18% | 50 |
| m3thos.Eva02 0.7.1 | 6 | 11% | 30 |
| bvh.mini.Fenrir 0.39 | 6 | 11% | 18 |
| mz.Cork 0.1 | 4 | 7% | 49 |
| dl.BetterWalls 1.0 | 1 | 2% | 10 |
| squidM.TentalceMeleeNano 1.1 | 1 | 2% | 4 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 181873 melee ticks, 55957 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 41 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 60569 sent, 54545 reached their opponent, 10474 virtual hits (19.2% of those reached).

## Melee bench: F37

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 350 over 8 battles (43.8 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 89.9 | 211 / 280 | 1.91 | 19.9% | 48385 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 19.9% | 211 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.4 | 10.2% | 10 |
| germ.TheMind .2 | 4.3 | 9.9% | 11 |
| stelo.UntouchableNano 1.3 | 4.8 | 9.3% | 19 |
| EBBU.Sim2 1.02 | 5.3 | 9.3% | 4 |
| agrach.Dalek 1.0 | 5.6 | 9.0% | 9 |
| mb.Beast 0.1 | 6.5 | 8.6% | 7 |
| lmk.ACPFinal 0.1 | 6.9 | 8.6% | 7 |
| mn.nano.perceptual.Impact 1.3.0 | 8.1 | 8.0% | 2 |
| skm.Ryubot 1.0 | 9.3 | 7.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 91.7 | 27 / 35 | 6400 |
| 2 | 1 | 68.0 | 83.8 | 26 / 35 | 5957 |
| 3 | 1 | 70.6 | 93.3 | 27 / 35 | 6508 |
| 4 | 1 | 68.7 | 88.9 | 25 / 35 | 5753 |
| 5 | 1 | 69.3 | 91.1 | 27 / 35 | 5882 |
| 6 | 1 | 69.2 | 90.5 | 27 / 35 | 5830 |
| 7 | 1 | 70.2 | 94.6 | 29 / 35 | 5968 |
| 8 | 1 | 67.9 | 85.4 | 23 / 35 | 6087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 48 | 75% |
| lmk.ACPFinal 0.1 | 33 | 94% |
| agrach.Dalek 1.0 | 31 | 100% |
| EBBU.Sim2 1.02 | 30 | 97% |
| germ.TheMind .2 | 24 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 23 | 87% |
| mb.Beast 0.1 | 22 | 95% |
| skm.Ryubot 1.0 | 17 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 2 | 100% |

Hadur died in 71 of 280 rounds, at a mean tick of 463. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 15 | 21% | 22 |
| com.syncleus.robocode.Dreadnaught 0.1 | 14 | 20% | 44 |
| stelo.UntouchableNano 1.3 | 13 | 18% | 40 |
| agrach.Dalek 1.0 | 7 | 10% | 48 |
| germ.TheMind .2 | 6 | 8% | 26 |
| EBBU.Sim2 1.02 | 5 | 7% | 33 |
| mb.Beast 0.1 | 5 | 7% | 26 |
| lmk.ACPFinal 0.1 | 5 | 7% | 25 |
| skm.Ryubot 1.0 | 1 | 1% | 10 |

Posture (Hadur's M records, 264 rounds): 122134 melee ticks, 37444 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 71 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 39431 sent, 33672 reached their opponent, 9297 virtual hits (27.6% of those reached).

## Melee bench: F38

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 218 over 8 battles (27.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 88.6 | 164 / 280 | 2.03 | 19.3% | 42062 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 19.3% | 164 |
| justin.Mallais 14.0 | 2.0 | 16.0% | 75 |
| bvh.mini.Freya 0.55 | 3.1 | 12.6% | 9 |
| bts.mega.Gnarly 1.4 | 4.3 | 10.9% | 18 |
| cs.Wren 1.0 | 4.8 | 10.2% | 5 |
| kdf.KoulDestroyer 1.0 | 6.3 | 8.7% | 4 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.3 | 7.5% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 7.4 | 7.2% | 5 |
| matt.UnderDark3 2.4.34 | 9.3 | 4.2% | 0 |
| bzdp.BoxCar 2.0 | 9.8 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 88.6 | 19 / 35 | 5131 |
| 2 | 1 | 65.9 | 77.5 | 15 / 35 | 4747 |
| 3 | 1 | 69.0 | 85.7 | 18 / 35 | 5196 |
| 4 | 1 | 70.6 | 93.0 | 25 / 35 | 5214 |
| 5 | 1 | 70.9 | 92.7 | 24 / 35 | 5426 |
| 6 | 1 | 69.1 | 88.6 | 19 / 35 | 5086 |
| 7 | 1 | 71.0 | 92.1 | 23 / 35 | 5762 |
| 8 | 1 | 70.6 | 90.8 | 21 / 35 | 5500 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 100 | 74% |
| bts.mega.Gnarly 1.4 | 30 | 80% |
| bvh.mini.Freya 0.55 | 30 | 87% |
| cs.Wren 1.0 | 27 | 96% |
| kdf.KoulDestroyer 1.0 | 10 | 80% |
| davidalves.net.DuelistNanoMelee 1.01 | 3 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 3 | 100% |

Hadur died in 116 of 280 rounds, at a mean tick of 759. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 51 | 44% | 124 |
| bvh.mini.Freya 0.55 | 21 | 18% | 38 |
| bts.mega.Gnarly 1.4 | 16 | 14% | 40 |
| kdf.KoulDestroyer 1.0 | 12 | 10% | 22 |
| cs.Wren 1.0 | 9 | 8% | 31 |
| kawigi.spare.SpareParts 0.7.6nosnd | 4 | 3% | 13 |
| matt.UnderDark3 2.4.34 | 2 | 2% | 3 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 8 |
| bzdp.BoxCar 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 263 rounds): 175518 melee ticks, 58457 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 65 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 0.

Targeting waves (263 rounds): 55686 sent, 49208 reached their opponent, 9745 virtual hits (19.8% of those reached).

## Melee bench: F39

hadur117.Hadur 3.26smp against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 225 over 8 battles (28.1 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.2 | 196 / 280 | 1.71 | 22.9% | 48381 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 22.9% | 196 |
| bvh.fry.Freya 0.82 | 2.0 | 16.5% | 29 |
| az.Ololobot 0.2.4 | 3.0 | 14.3% | 50 |
| winamp32.micro.MicroMacro 1.0 | 4.8 | 9.3% | 0 |
| gimp.GimpBot 0.1 | 4.8 | 8.9% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.8 | 8.4% | 1 |
| stelo.SoRobotNanoMelee 1.2 | 7.0 | 7.5% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.1 | 6.3% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.6 | 5.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 96.4 | 28 / 35 | 6304 |
| 2 | 1 | 71.7 | 92.9 | 25 / 35 | 6160 |
| 3 | 1 | 68.8 | 85.4 | 21 / 35 | 5336 |
| 4 | 1 | 72.3 | 93.2 | 27 / 35 | 6365 |
| 5 | 1 | 70.8 | 90.4 | 26 / 35 | 5899 |
| 6 | 1 | 70.2 | 88.2 | 21 / 35 | 6047 |
| 7 | 1 | 71.3 | 92.1 | 26 / 35 | 5969 |
| 8 | 1 | 71.2 | 90.7 | 22 / 35 | 6301 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 96 | 88% |
| az.Ololobot 0.2.4 | 96 | 81% |
| winamp32.micro.MicroMacro 1.0 | 16 | 100% |
| gimp.GimpBot 0.1 | 11 | 100% |
| apollokidd.ApolloKidd 0.9 | 4 | 75% |
| stelo.SoRobotNanoMelee 1.2 | 2 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 2 | 100% |

Hadur died in 84 of 280 rounds, at a mean tick of 942. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fry.Freya 0.82 | 40 | 48% | 104 |
| az.Ololobot 0.2.4 | 30 | 36% | 108 |
| winamp32.micro.MicroMacro 1.0 | 4 | 5% | 22 |
| stelo.SoRobotNanoMelee 1.2 | 3 | 4% | 12 |
| apollokidd.ApolloKidd 0.9 | 3 | 4% | 11 |
| dcs.Eater_of_Worlds 1.1.3-A | 2 | 2% | 5 |
| gimp.GimpBot 0.1 | 1 | 1% | 15 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 1% | 2 |

Posture (Hadur's M records, 267 rounds): 201213 melee ticks, 105329 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 37 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 57131 sent, 51732 reached their opponent, 9181 virtual hits (17.7% of those reached).

## Melee bench: F40

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 244 over 8 battles (30.5 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 89.6 | 185 / 280 | 1.94 | 20.4% | 44969 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 20.4% | 185 |
| kawigi.mini.Coriantumr 1.1 | 2.3 | 14.4% | 38 |
| kano.gamma.KanoGamma 1.8 | 2.9 | 12.8% | 26 |
| Polkwane.SmashMelee 1.0 | 4.4 | 10.7% | 9 |
| mz.AntiGrav 1.0 | 4.8 | 10.6% | 4 |
| alpha.BlackIce 1.0 | 6.3 | 9.2% | 7 |
| stelo.Randomness 1.0 | 6.5 | 9.0% | 10 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.6% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.5% | 0 |
| sample.Corners 1.0 | 10.0 | 2.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 88.6 | 21 / 35 | 5717 |
| 2 | 1 | 69.5 | 86.0 | 18 / 35 | 5414 |
| 3 | 1 | 72.0 | 93.3 | 25 / 35 | 5885 |
| 4 | 1 | 68.8 | 82.9 | 21 / 35 | 5253 |
| 5 | 1 | 71.4 | 89.8 | 26 / 35 | 5843 |
| 6 | 1 | 70.5 | 88.6 | 22 / 35 | 5345 |
| 7 | 1 | 71.7 | 92.4 | 25 / 35 | 5788 |
| 8 | 1 | 72.4 | 95.2 | 27 / 35 | 5724 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 77 | 83% |
| kano.gamma.KanoGamma 1.8 | 53 | 87% |
| mz.AntiGrav 1.0 | 35 | 97% |
| Polkwane.SmashMelee 1.0 | 22 | 95% |
| stelo.Randomness 1.0 | 14 | 86% |
| alpha.BlackIce 1.0 | 7 | 100% |
| amk.superstrike.SuperStrike 0.3 | 1 | 100% |

Hadur died in 95 of 280 rounds, at a mean tick of 767. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 34 | 36% | 78 |
| kano.gamma.KanoGamma 1.8 | 23 | 24% | 84 |
| Polkwane.SmashMelee 1.0 | 12 | 13% | 31 |
| stelo.Randomness 1.0 | 9 | 9% | 27 |
| amk.superstrike.SuperStrike 0.3 | 7 | 7% | 13 |
| alpha.BlackIce 1.0 | 6 | 6% | 18 |
| mz.AntiGrav 1.0 | 4 | 4% | 23 |
| sample.Corners 1.0 | 0 | 0% | 3 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 190428 melee ticks, 50733 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 103 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 103 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60037 sent, 53803 reached their opponent, 10447 virtual hits (19.4% of those reached).

## Melee bench: F41

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 8 battles (24.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 87.2 | 155 / 280 | 2.15 | 18.9% | 39582 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 18.9% | 155 |
| eem.EvBotNG v12.8 | 2.0 | 15.5% | 69 |
| ary.Swarm 1.1 | 3.1 | 13.6% | 21 |
| lessonz.robocode.Oz 0.5.0 | 4.0 | 12.3% | 18 |
| simonton.nano.MeleeSeed 1.8 | 4.9 | 11.2% | 12 |
| shrub.Silver v048 | 6.0 | 8.8% | 3 |
| zyx.nano.Ant 1.1 | 7.0 | 7.4% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.0% | 1 |
| stelo.Mirror 1.1 | 8.5 | 5.0% | 1 |
| acogdev.alpha 0.2 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 85.7 | 19 / 35 | 4783 |
| 2 | 1 | 67.5 | 81.9 | 15 / 35 | 4796 |
| 3 | 1 | 70.2 | 88.9 | 22 / 35 | 5214 |
| 4 | 1 | 69.0 | 86.3 | 16 / 35 | 4878 |
| 5 | 1 | 70.6 | 92.7 | 24 / 35 | 4899 |
| 6 | 1 | 68.9 | 86.0 | 18 / 35 | 4790 |
| 7 | 1 | 69.8 | 89.8 | 23 / 35 | 4914 |
| 8 | 1 | 69.7 | 86.3 | 18 / 35 | 5308 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 99 | 70% |
| lessonz.robocode.Oz 0.5.0 | 36 | 78% |
| ary.Swarm 1.1 | 36 | 83% |
| simonton.nano.MeleeSeed 1.8 | 21 | 95% |
| shrub.Silver v048 | 5 | 100% |
| stelo.Mirror 1.1 | 1 | 100% |
| jsal.Jsalbot 1.0 | 1 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 125 of 280 rounds, at a mean tick of 897. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 55 | 44% | 123 |
| ary.Swarm 1.1 | 32 | 26% | 62 |
| lessonz.robocode.Oz 0.5.0 | 15 | 12% | 36 |
| simonton.nano.MeleeSeed 1.8 | 12 | 10% | 34 |
| shrub.Silver v048 | 4 | 3% | 10 |
| zyx.nano.Ant 1.1 | 3 | 2% | 6 |
| stelo.Mirror 1.1 | 2 | 2% | 4 |
| acogdev.alpha 0.2 | 2 | 2% | 2 |
| jsal.Jsalbot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 193993 melee ticks, 94952 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 77 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 77 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60802 sent, 54451 reached their opponent, 8011 virtual hits (14.7% of those reached).

## Melee bench: F42

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 248 over 8 battles (31.0 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 91.8 | 202 / 280 | 1.74 | 21.3% | 52588 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.3% | 202 |
| wompi.Wallaby 5.1 | 2.0 | 14.9% | 35 |
| maribo.mini.MiniQuester 0.1 | 3.4 | 13.5% | 25 |
| ara.Shera 0.88 | 3.6 | 12.8% | 17 |
| amz.NanoClone 1.41 | 5.1 | 8.7% | 0 |
| dsw.StaticD 1.0 | 6.6 | 6.8% | 1 |
| maribo.IotaCT 1.1 | 7.0 | 6.4% | 0 |
| stelo.MirrorMicro 1.0 | 8.1 | 5.7% | 0 |
| mme.NikeEnhanced 2.0 | 8.1 | 5.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 94.0 | 28 / 35 | 6939 |
| 2 | 1 | 72.3 | 94.0 | 25 / 35 | 6598 |
| 3 | 1 | 71.4 | 90.2 | 24 / 35 | 6353 |
| 4 | 1 | 71.9 | 92.4 | 22 / 35 | 6840 |
| 5 | 1 | 72.8 | 93.7 | 29 / 35 | 6794 |
| 6 | 1 | 71.6 | 89.2 | 25 / 35 | 6547 |
| 7 | 1 | 71.6 | 92.4 | 25 / 35 | 6254 |
| 8 | 1 | 71.0 | 88.6 | 24 / 35 | 6263 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 108 | 94% |
| maribo.mini.MiniQuester 0.1 | 62 | 92% |
| ara.Shera 0.88 | 40 | 83% |
| dsw.StaticD 1.0 | 8 | 88% |
| amz.NanoClone 1.41 | 3 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 888. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 28 | 36% | 75 |
| wompi.Wallaby 5.1 | 26 | 33% | 98 |
| maribo.mini.MiniQuester 0.1 | 15 | 19% | 71 |
| amz.NanoClone 1.41 | 4 | 5% | 6 |
| maribo.IotaCT 1.1 | 2 | 3% | 5 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 2 | 3% | 2 |
| dsw.StaticD 1.0 | 1 | 1% | 15 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 5 |
| stelo.MirrorMicro 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 205085 melee ticks, 69725 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 34 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 62063 sent, 55943 reached their opponent, 10746 virtual hits (19.2% of those reached).

## Melee bench: F43

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 174 over 8 battles (21.8 per battle, most in one battle 25). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 81.7 | 69 / 280 | 2.65 | 17.0% | 37934 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.3% | 178 |
| hadur117.Hadur 3.26smp | 2.0 | 17.0% | 69 |
| brainfade.melee.Dusk 0.44 | 3.1 | 12.4% | 21 |
| dummy.micro.Sparrow 2.5 | 4.0 | 11.7% | 8 |
| wcsv.melee.EngineerMelee 0.1 | 5.1 | 10.3% | 4 |
| Krabb.akim2.Akim2 1.1b | 5.8 | 9.4% | 2 |
| mz.NanoGod 2.02 | 7.4 | 7.5% | 0 |
| jab.DiamondStealer 5 | 7.6 | 7.2% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.8% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.7 | 81.9 | 8 / 35 | 4621 |
| 2 | 2 | 66.8 | 79.4 | 6 / 35 | 4879 |
| 3 | 2 | 67.2 | 80.0 | 8 / 35 | 4805 |
| 4 | 2 | 68.9 | 84.4 | 12 / 35 | 4979 |
| 5 | 2 | 67.7 | 79.7 | 9 / 35 | 4733 |
| 6 | 2 | 68.7 | 85.4 | 10 / 35 | 4846 |
| 7 | 2 | 67.7 | 81.0 | 8 / 35 | 4781 |
| 8 | 2 | 66.9 | 81.6 | 8 / 35 | 4290 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 111 | 37% |
| brainfade.melee.Dusk 0.44 | 22 | 82% |
| dummy.micro.Sparrow 2.5 | 8 | 63% |
| wcsv.melee.EngineerMelee 0.1 | 3 | 100% |
| Krabb.akim2.Akim2 1.1b | 2 | 100% |

Hadur died in 212 of 280 rounds, at a mean tick of 1313. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 117 | 55% | 159 |
| brainfade.melee.Dusk 0.44 | 42 | 20% | 57 |
| dummy.micro.Sparrow 2.5 | 25 | 12% | 33 |
| wcsv.melee.EngineerMelee 0.1 | 14 | 7% | 16 |
| Krabb.akim2.Akim2 1.1b | 6 | 3% | 8 |
| mz.NanoGod 2.02 | 6 | 3% | 6 |
| jab.DiamondStealer 5 | 1 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 268 rounds): 205310 melee ticks, 168673 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 65 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 1.

Targeting waves (268 rounds): 61865 sent, 55466 reached their opponent, 8957 virtual hits (16.1% of those reached).

## Melee bench: F44

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 234 over 8 battles (29.3 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.9 | 211 / 280 | 1.55 | 21.9% | 51636 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 21.9% | 211 |
| stelo.Liblix 0.3.1 | 2.0 | 15.4% | 43 |
| tzu.TheArtOfWar 1.2 | 3.0 | 14.0% | 19 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.3% | 0 |
| jwirde.Gort 2.0 | 4.8 | 9.2% | 5 |
| disan.Chair 2.2.0 | 6.4 | 7.6% | 3 |
| wompi.Quokka 1.6 | 7.0 | 6.8% | 0 |
| stf.PanzerGeneral 0.1 | 7.4 | 6.6% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.4 | 4.6% | 0 |
| sample.Crazy 1.0 | 9.6 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 94.3 | 28 / 35 | 6696 |
| 2 | 1 | 71.8 | 92.4 | 22 / 35 | 6421 |
| 3 | 1 | 72.0 | 91.4 | 24 / 35 | 6342 |
| 4 | 1 | 72.3 | 93.0 | 26 / 35 | 6361 |
| 5 | 1 | 73.1 | 95.6 | 27 / 35 | 6501 |
| 6 | 1 | 72.5 | 93.0 | 28 / 35 | 6409 |
| 7 | 1 | 73.4 | 97.5 | 29 / 35 | 6542 |
| 8 | 1 | 72.5 | 94.0 | 27 / 35 | 6364 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 128 | 83% |
| tzu.TheArtOfWar 1.2 | 79 | 90% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 11 | 100% |
| jwirde.Gort 2.0 | 9 | 100% |
| disan.Chair 2.2.0 | 8 | 100% |
| stf.PanzerGeneral 0.1 | 3 | 100% |
| wompi.Quokka 1.6 | 2 | 100% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 907. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 35 | 51% | 143 |
| tzu.TheArtOfWar 1.2 | 17 | 25% | 70 |
| jwirde.Gort 2.0 | 6 | 9% | 24 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 5 | 7% | 15 |
| stf.PanzerGeneral 0.1 | 3 | 4% | 9 |
| wompi.Quokka 1.6 | 2 | 3% | 5 |
| amk.jointstrike.JointStrike 0.2 | 1 | 1% | 3 |
| disan.Chair 2.2.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 265 rounds): 198837 melee ticks, 76055 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 40 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65509 sent, 59437 reached their opponent, 11762 virtual hits (19.8% of those reached).

## Melee bench: F45

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 89.5 | 163 / 280 | 1.95 | 20.6% | 47557 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.26smp | 1.0 | 20.6% | 163 |
| jje.BagPuss 1.2 | 2.4 | 12.3% | 13 |
| myl.nano.Graviton 1.10 | 3.3 | 11.2% | 5 |
| eem.IWillFireNoBullet v2.8 | 3.9 | 11.1% | 75 |
| sul.Lunar 1.1 | 4.9 | 10.4% | 19 |
| hvilela.HVilela 0.9 | 6.6 | 8.6% | 2 |
| fm.claire 1.7 | 7.0 | 8.3% | 1 |
| pez.mini.ChironexFleckeri 0.5 | 7.1 | 8.2% | 0 |
| wit.Deep7 2.0 | 9.0 | 5.5% | 2 |
| abud.ThirdRobo 1.0 | 9.9 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 92.4 | 25 / 35 | 6334 |
| 2 | 1 | 69.5 | 87.6 | 21 / 35 | 5526 |
| 3 | 1 | 71.3 | 91.4 | 21 / 35 | 6130 |
| 4 | 1 | 70.3 | 90.8 | 18 / 35 | 5862 |
| 5 | 1 | 70.0 | 87.3 | 20 / 35 | 5554 |
| 6 | 1 | 69.9 | 87.6 | 18 / 35 | 5714 |
| 7 | 1 | 70.6 | 89.8 | 19 / 35 | 5988 |
| 8 | 1 | 71.3 | 88.9 | 21 / 35 | 6449 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 82 | 57% |
| jje.BagPuss 1.2 | 39 | 79% |
| sul.Lunar 1.1 | 34 | 82% |
| myl.nano.Graviton 1.10 | 33 | 91% |
| pez.mini.ChironexFleckeri 0.5 | 13 | 100% |
| fm.claire 1.7 | 7 | 100% |
| wit.Deep7 2.0 | 5 | 100% |
| hvilela.HVilela 0.9 | 3 | 67% |

Hadur died in 118 of 280 rounds, at a mean tick of 1428. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 42 | 36% | 0 |
| jje.BagPuss 1.2 | 27 | 23% | 87 |
| myl.nano.Graviton 1.10 | 12 | 10% | 47 |
| sul.Lunar 1.1 | 10 | 8% | 55 |
| hvilela.HVilela 0.9 | 10 | 8% | 21 |
| pez.mini.ChironexFleckeri 0.5 | 7 | 6% | 30 |
| fm.claire 1.7 | 5 | 4% | 19 |
| wit.Deep7 2.0 | 5 | 4% | 13 |
| abud.ThirdRobo 1.0 | 0 | 0% | 4 |

Posture (Hadur's M records, 265 rounds): 234350 melee ticks, 120035 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 38 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 71217 sent, 65175 reached their opponent, 9177 virtual hits (14.1% of those reached).

## Melee bench: F46

hadur117.Hadur 3.26smp against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1544834 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 180 over 8 battles (22.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 83.7 | 96 / 280 | 2.47 | 17.2% | 36847 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 1.9 | 16.7% | 107 |
| hadur117.Hadur 3.26smp | 2.0 | 17.2% | 96 |
| kc.mini.Mirage 0.2 | 2.1 | 16.6% | 62 |
| mz.MicroSheep 1.0 | 4.3 | 10.5% | 6 |
| cx.Princess 1.0 | 5.3 | 9.2% | 7 |
| sadoner.killer 0.2 | 5.5 | 9.0% | 1 |
| arthord.NanoSatanMelee Beta | 7.0 | 7.3% | 1 |
| jeremyreeder.collective.Prophet 5 | 8.1 | 5.7% | 0 |
| kurios.DOSexe .9a | 8.9 | 5.0% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.4 | 87.9 | 18 / 35 | 5312 |
| 2 | 1 | 67.6 | 86.3 | 14 / 35 | 4718 |
| 3 | 3 | 65.9 | 81.3 | 8 / 35 | 4304 |
| 4 | 2 | 67.0 | 81.0 | 13 / 35 | 4933 |
| 5 | 2 | 66.4 | 83.8 | 10 / 35 | 4539 |
| 6 | 3 | 66.7 | 81.6 | 10 / 35 | 4552 |
| 7 | 1 | 67.4 | 83.8 | 13 / 35 | 4525 |
| 8 | 3 | 65.8 | 83.8 | 10 / 35 | 3964 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 79 | 68% |
| rsalesc.melee.Medina 0.4.5 | 49 | 41% |
| mz.MicroSheep 1.0 | 8 | 88% |
| cx.Princess 1.0 | 8 | 88% |
| arthord.NanoSatanMelee Beta | 5 | 80% |
| sadoner.killer 0.2 | 4 | 100% |

Hadur died in 184 of 280 rounds, at a mean tick of 933. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 73 | 40% | 128 |
| rsalesc.melee.Medina 0.4.5 | 72 | 39% | 92 |
| sadoner.killer 0.2 | 10 | 5% | 17 |
| mz.MicroSheep 1.0 | 9 | 5% | 19 |
| cx.Princess 1.0 | 9 | 5% | 10 |
| arthord.NanoSatanMelee Beta | 7 | 4% | 10 |
| jeremyreeder.collective.Prophet 5 | 2 | 1% | 2 |
| kurios.DOSexe .9a | 2 | 1% | 2 |

Posture (Hadur's M records, 265 rounds): 199239 melee ticks, 77983 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55598 sent, 49325 reached their opponent, 7022 virtual hits (14.2% of those reached).

