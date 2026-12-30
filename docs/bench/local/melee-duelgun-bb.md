# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 240 over 8 battles (30.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 91.2 | 165 / 280 | 1.79 | 20.1% | 51089 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.1 | 20.1% | 165 |
| voidious.Diamond 1.8.28 | 1.9 | 18.1% | 93 |
| sgp.JollyNinja 3.53 | 3.1 | 11.6% | 15 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.9 | 10.7% | 4 |
| lorneswork.Predator 1.0 | 5.5 | 9.7% | 2 |
| mz.MicroGodMelee 1 | 5.6 | 9.4% | 1 |
| adt.Ar2 1.0 | 6.9 | 7.5% | 1 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.5% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.5% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.3 | 22 / 35 | 6885 |
| 2 | 1 | 72.5 | 95.6 | 27 / 35 | 6730 |
| 3 | 1 | 70.1 | 89.8 | 21 / 35 | 6175 |
| 4 | 1 | 70.9 | 91.1 | 19 / 35 | 6335 |
| 5 | 1 | 71.0 | 92.7 | 22 / 35 | 6214 |
| 6 | 1 | 70.6 | 90.5 | 18 / 35 | 6531 |
| 7 | 2 | 68.4 | 84.1 | 15 / 35 | 5769 |
| 8 | 1 | 71.3 | 92.4 | 21 / 35 | 6450 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 177 | 71% |
| sgp.JollyNinja 3.53 | 28 | 75% |
| lorneswork.Predator 1.0 | 9 | 78% |
| simonton.nano.WeekendObsession_Melee 1.0 | 7 | 100% |
| mz.MicroGodMelee 1 | 3 | 67% |
| skm.butterfly 1.0 | 1 | 100% |

Hadur died in 115 of 280 rounds, at a mean tick of 1318. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 63 | 55% | 195 |
| sgp.JollyNinja 3.53 | 21 | 18% | 38 |
| simonton.nano.WeekendObsession_Melee 1.0 | 13 | 11% | 18 |
| lorneswork.Predator 1.0 | 8 | 7% | 13 |
| mz.MicroGodMelee 1 | 4 | 3% | 6 |
| adt.Ar2 1.0 | 3 | 3% | 5 |
| kawigi.sbf.FloodSonnet 0.9 | 3 | 3% | 4 |

Posture (Hadur's M records, 265 rounds): 181025 melee ticks, 352170 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 88 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55423 sent, 49099 reached their opponent, 9800 virtual hits (20.0% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 291 over 8 battles (36.4 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 87.7 | 173 / 280 | 2.11 | 20.5% | 52050 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.5% | 173 |
| pulsar.PulsarMax 0.8.9 | 2.3 | 13.5% | 44 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.8 | 12.7% | 24 |
| lrem.micro.SpikeSoldier 0.4 | 4.3 | 11.2% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 4.8 | 10.8% | 17 |
| fnc.bandit.Bandit 5.2.0 | 6.6 | 8.1% | 1 |
| sch.Simone 0.3d | 7.0 | 7.4% | 13 |
| Noran.BitchingElk 0.054 | 7.4 | 7.6% | 6 |
| stelo.PatternRobot 1.0 | 9.0 | 4.6% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 85.4 | 20 / 35 | 6437 |
| 2 | 1 | 71.5 | 90.2 | 22 / 35 | 6668 |
| 3 | 1 | 69.0 | 82.2 | 18 / 35 | 6050 |
| 4 | 1 | 71.3 | 89.2 | 24 / 35 | 6453 |
| 5 | 1 | 71.6 | 88.6 | 24 / 35 | 6631 |
| 6 | 1 | 70.1 | 85.7 | 19 / 35 | 6584 |
| 7 | 1 | 70.6 | 86.0 | 22 / 35 | 6511 |
| 8 | 1 | 72.6 | 94.3 | 24 / 35 | 6716 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 63 | 75% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 48 | 85% |
| com.cohesiva.robocode.ManOwaR 1.0 | 40 | 85% |
| Noran.BitchingElk 0.054 | 20 | 85% |
| lrem.micro.SpikeSoldier 0.4 | 17 | 100% |
| sch.Simone 0.3d | 16 | 75% |
| fnc.bandit.Bandit 5.2.0 | 6 | 83% |

Hadur died in 107 of 280 rounds, at a mean tick of 902. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 28 | 26% | 72 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 22 | 21% | 61 |
| com.cohesiva.robocode.ManOwaR 1.0 | 18 | 17% | 50 |
| lrem.micro.SpikeSoldier 0.4 | 15 | 14% | 28 |
| sch.Simone 0.3d | 11 | 10% | 27 |
| fnc.bandit.Bandit 5.2.0 | 5 | 5% | 10 |
| Noran.BitchingElk 0.054 | 4 | 4% | 23 |
| stelo.PatternRobot 1.0 | 4 | 4% | 6 |
| fullsail.SweetTea 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 218144 melee ticks, 62991 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 63 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 63 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 73506 sent, 67580 reached their opponent, 12128 virtual hits (17.9% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 228 over 8 battles (28.5 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 97.3 | 258 / 280 | 1.25 | 23.4% | 64954 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.4% | 258 |
| radnor.DoctorBob 1.42 | 2.4 | 13.3% | 8 |
| vuen.Cake 2.51 | 3.0 | 12.6% | 9 |
| kawigi.nano.Lib 1.0 | 3.6 | 12.0% | 2 |
| adt.Ar1 2.1 | 5.6 | 7.9% | 0 |
| urdos.URDOS 1.3 | 5.9 | 8.0% | 1 |
| oa.weak.FlyMk1 0.1 | 6.5 | 7.4% | 2 |
| ghent.ArthurPanzergon 1.0.0 | 8.4 | 5.6% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.0 | 5.0% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.6 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.4 | 100.0 | 35 / 35 | 8126 |
| 2 | 1 | 74.0 | 96.5 | 33 / 35 | 8011 |
| 3 | 1 | 72.9 | 92.7 | 30 / 35 | 7908 |
| 4 | 1 | 73.8 | 96.8 | 31 / 35 | 7980 |
| 5 | 1 | 74.0 | 98.4 | 32 / 35 | 8078 |
| 6 | 1 | 74.1 | 97.8 | 32 / 35 | 8219 |
| 7 | 1 | 74.7 | 99.4 | 33 / 35 | 8249 |
| 8 | 1 | 74.1 | 96.5 | 32 / 35 | 8383 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 121 | 95% |
| radnor.DoctorBob 1.42 | 92 | 96% |
| kawigi.nano.Lib 1.0 | 39 | 100% |
| oa.weak.FlyMk1 0.1 | 10 | 100% |
| adt.Ar1 2.1 | 3 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 2 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |

Hadur died in 22 of 280 rounds, at a mean tick of 706. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| vuen.Cake 2.51 | 8 | 36% | 116 |
| radnor.DoctorBob 1.42 | 6 | 27% | 83 |
| bwbaugh.nano.Tirunculus 0.0.0a | 3 | 14% | 5 |
| oa.weak.FlyMk1 0.1 | 2 | 9% | 17 |
| urdos.URDOS 1.3 | 2 | 9% | 4 |
| kawigi.nano.Lib 1.0 | 1 | 5% | 32 |
| adt.Ar1 2.1 | 0 | 0% | 7 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 6 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 158906 melee ticks, 47991 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 46 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 46 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 47090 sent, 40839 reached their opponent, 12439 virtual hits (30.5% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 200 over 8 battles (25.0 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 89.9 | 102 / 280 | 1.91 | 19.9% | 55057 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.2% | 158 |
| hadur117.Hadur 3.27.1bb | 2.0 | 19.9% | 102 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.1% | 11 |
| TNT.TNT 0.99.1 | 4.0 | 10.6% | 7 |
| josago.Jorgito 0.16 | 5.0 | 8.9% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.5% | 2 |
| tj.zombie1n 1.0.1 | 7.4 | 5.9% | 0 |
| rampancy.Durandal 2.1d | 7.6 | 5.5% | 0 |
| spin.Bugstard 0.012b | 9.4 | 3.9% | 0 |
| sp.Nanos.Ember 1.1 | 9.6 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.3 | 91.4 | 15 / 35 | 6757 |
| 2 | 2 | 71.4 | 90.5 | 12 / 35 | 7026 |
| 3 | 2 | 71.6 | 91.1 | 12 / 35 | 7330 |
| 4 | 2 | 71.2 | 89.5 | 11 / 35 | 7045 |
| 5 | 2 | 70.6 | 89.5 | 12 / 35 | 6588 |
| 6 | 2 | 72.1 | 92.1 | 16 / 35 | 6978 |
| 7 | 2 | 70.9 | 88.9 | 15 / 35 | 6644 |
| 8 | 2 | 70.0 | 86.3 | 9 / 35 | 6689 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 185 | 35% |
| apc.LeeroyJenkins2 1.0 | 27 | 70% |
| TNT.TNT 0.99.1 | 18 | 78% |
| css.Delitioner 0.11 | 4 | 50% |
| josago.Jorgito 0.16 | 2 | 100% |

Hadur died in 178 of 280 rounds, at a mean tick of 2303. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 133 | 75% | 202 |
| apc.LeeroyJenkins2 1.0 | 25 | 14% | 40 |
| TNT.TNT 0.99.1 | 12 | 7% | 25 |
| css.Delitioner 0.11 | 5 | 3% | 8 |
| josago.Jorgito 0.16 | 3 | 2% | 4 |
| sp.Nanos.Ember 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 242119 melee ticks, 436217 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 88 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 71966 sent, 65961 reached their opponent, 10062 virtual hits (15.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 189 over 8 battles (23.6 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 82.2 | 90 / 280 | 2.60 | 17.3% | 41173 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 1.4 | 17.8% | 118 |
| hadur117.Hadur 3.27.1bb | 2.0 | 17.3% | 90 |
| justin.DemonicRage 3.4 | 2.6 | 16.3% | 55 |
| wompi.Numbat 2.1 | 4.0 | 12.1% | 15 |
| ms.Ares 0.19 | 5.0 | 9.2% | 2 |
| axeBots.HataMoto 3.09 | 6.0 | 8.4% | 0 |
| supersample.SuperBoxBot 1.0 | 7.1 | 5.8% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.5 | 4.8% | 0 |
| GarmBox.Oranges 1.0 | 9.1 | 4.2% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.3 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.4 | 82.9 | 9 / 35 | 5039 |
| 2 | 3 | 66.5 | 80.6 | 9 / 35 | 4940 |
| 3 | 1 | 68.9 | 86.0 | 17 / 35 | 5503 |
| 4 | 1 | 67.1 | 80.0 | 13 / 35 | 5163 |
| 5 | 2 | 68.2 | 82.9 | 13 / 35 | 5386 |
| 6 | 2 | 67.9 | 84.1 | 11 / 35 | 5143 |
| 7 | 2 | 67.3 | 81.3 | 10 / 35 | 5158 |
| 8 | 3 | 66.1 | 80.0 | 8 / 35 | 4841 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 67 | 37% |
| justin.DemonicRage 3.4 | 63 | 70% |
| wompi.Numbat 2.1 | 19 | 89% |
| axeBots.HataMoto 3.09 | 3 | 100% |
| ms.Ares 0.19 | 3 | 33% |

Hadur died in 190 of 280 rounds, at a mean tick of 1089. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 80 | 42% | 107 |
| justin.DemonicRage 3.4 | 60 | 32% | 99 |
| wompi.Numbat 2.1 | 26 | 14% | 41 |
| ms.Ares 0.19 | 12 | 6% | 18 |
| axeBots.HataMoto 3.09 | 7 | 4% | 9 |
| supersample.SuperBoxBot 1.0 | 3 | 2% | 3 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 1% | 1 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 1% | 1 |
| GarmBox.Oranges 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 197656 melee ticks, 146931 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 64 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 58147 sent, 51750 reached their opponent, 9056 virtual hits (17.5% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 95.6 | 230 / 280 | 1.40 | 22.5% | 54799 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.5% | 230 |
| jekl.StoneGhost 0.7 | 2.1 | 13.9% | 12 |
| origin.SleepSiphon 1.7b | 2.9 | 13.4% | 20 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.3 | 10.9% | 10 |
| mld.Wisdom 1.0 | 4.8 | 10.2% | 3 |
| gg.Wolverine 2.0 | 6.1 | 8.4% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.1% | 4 |
| DBall.NUKE 0.1 | 8.3 | 5.5% | 0 |
| spinnercat.Omen 1.0 | 8.6 | 5.6% | 0 |
| sample.Fire 1.0 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 94.9 | 29 / 35 | 6486 |
| 2 | 1 | 73.2 | 94.0 | 28 / 35 | 6770 |
| 3 | 1 | 73.7 | 96.2 | 28 / 35 | 7241 |
| 4 | 1 | 71.2 | 90.5 | 22 / 35 | 6240 |
| 5 | 1 | 73.9 | 95.9 | 29 / 35 | 7312 |
| 6 | 1 | 73.3 | 95.6 | 28 / 35 | 6887 |
| 7 | 1 | 74.5 | 99.0 | 34 / 35 | 7052 |
| 8 | 1 | 74.0 | 98.4 | 32 / 35 | 6811 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 104 | 97% |
| origin.SleepSiphon 1.7b | 95 | 95% |
| ers.nano.hawk.HawkLA 3.0m | 14 | 86% |
| pe.minimelee.SandboxMiniMelee 1.1 | 12 | 83% |
| mld.Wisdom 1.0 | 10 | 100% |
| gg.Wolverine 2.0 | 7 | 86% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 865. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 21 | 42% | 105 |
| jekl.StoneGhost 0.7 | 12 | 24% | 87 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5 | 10% | 29 |
| mld.Wisdom 1.0 | 4 | 8% | 19 |
| ers.nano.hawk.HawkLA 3.0m | 3 | 6% | 22 |
| gg.Wolverine 2.0 | 3 | 6% | 8 |
| spinnercat.Omen 1.0 | 2 | 4% | 5 |
| DBall.NUKE 0.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 185700 melee ticks, 61487 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 39 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55838 sent, 49601 reached their opponent, 11628 virtual hits (23.4% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 160 over 8 battles (20.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.0 | 96.9 | 230 / 280 | 1.28 | 23.3% | 63798 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.3% | 230 |
| rtk.Tachikoma 1.0 | 2.3 | 15.8% | 20 |
| rsalesc.melee.Monk 0.3.6c | 2.8 | 15.6% | 20 |
| oog.melee.CapuletDroid 1.1 | 4.4 | 10.8% | 2 |
| franzor.Lizt 1.3.1 | 4.6 | 10.6% | 8 |
| lrem.micro.MoggFanatic 0.2 | 6.4 | 7.8% | 0 |
| exauge.GateKeeper 1.1.121g | 6.6 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.6% | 0 |
| sample.Target 1.0 | 9.4 | 2.1% | 0 |
| drd.Dreadknoght 0.9 | 9.6 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 97.1 | 28 / 35 | 7571 |
| 2 | 1 | 75.4 | 95.6 | 30 / 35 | 8564 |
| 3 | 1 | 75.7 | 99.0 | 33 / 35 | 7870 |
| 4 | 1 | 74.5 | 96.2 | 26 / 35 | 7771 |
| 5 | 1 | 74.9 | 96.5 | 28 / 35 | 7948 |
| 6 | 1 | 74.6 | 96.2 | 27 / 35 | 8104 |
| 7 | 1 | 75.5 | 98.4 | 30 / 35 | 8036 |
| 8 | 1 | 75.2 | 95.9 | 28 / 35 | 7934 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 138 | 90% |
| rsalesc.melee.Monk 0.3.6c | 63 | 83% |
| franzor.Lizt 1.3.1 | 32 | 78% |
| oog.melee.CapuletDroid 1.1 | 27 | 96% |
| exauge.GateKeeper 1.1.121g | 3 | 100% |

Hadur died in 50 of 280 rounds, at a mean tick of 1395. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 23 | 46% | 145 |
| rsalesc.melee.Monk 0.3.6c | 16 | 32% | 82 |
| franzor.Lizt 1.3.1 | 7 | 14% | 2 |
| oog.melee.CapuletDroid 1.1 | 2 | 4% | 38 |
| exauge.GateKeeper 1.1.121g | 1 | 2% | 6 |
| lrem.micro.MoggFanatic 0.2 | 1 | 2% | 3 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 224107 melee ticks, 154553 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 64 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 65134 sent, 59122 reached their opponent, 12365 virtual hits (20.9% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 324 over 8 battles (40.5 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.4 | 209 / 280 | 1.68 | 21.2% | 49621 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.2% | 209 |
| tm.Yuugao 1.0 | 2.3 | 12.9% | 24 |
| shrub.Vapour v159 | 2.9 | 12.5% | 25 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.9% | 10 |
| com.spp.robocode.MostlyHarmless 010 | 5.3 | 9.7% | 5 |
| m3thos.Eva00 1.1 | 6.0 | 8.8% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 6.8 | 7.9% | 4 |
| qualidafial.MajorDick 1.0.1 | 7.9 | 6.6% | 1 |
| SHAM.WOW 1.4 | 9.3 | 5.1% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.8 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.7 | 83.8 | 26 / 35 | 5710 |
| 2 | 1 | 72.6 | 95.2 | 28 / 35 | 6676 |
| 3 | 1 | 71.9 | 94.9 | 27 / 35 | 6131 |
| 4 | 1 | 71.0 | 93.3 | 24 / 35 | 5814 |
| 5 | 1 | 70.8 | 90.5 | 24 / 35 | 6203 |
| 6 | 1 | 71.0 | 91.4 | 27 / 35 | 6061 |
| 7 | 1 | 72.0 | 94.3 | 27 / 35 | 6240 |
| 8 | 1 | 72.5 | 95.9 | 26 / 35 | 6786 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 75 | 87% |
| shrub.Vapour v159 | 59 | 78% |
| Krabb.sliNk.Garm 0.9u | 43 | 93% |
| com.spp.robocode.MostlyHarmless 010 | 31 | 97% |
| m3thos.Eva00 1.1 | 14 | 93% |
| jwst.DAD.DarkAndDarker 1.1 | 12 | 75% |
| qualidafial.MajorDick 1.0.1 | 5 | 100% |
| SHAM.WOW 1.4 | 1 | 100% |
| zyx.nano.BacillusComma 1.0 | 1 | 0% |

Hadur died in 71 of 280 rounds, at a mean tick of 806. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 17 | 24% | 87 |
| shrub.Vapour v159 | 15 | 21% | 61 |
| Krabb.sliNk.Garm 0.9u | 14 | 20% | 49 |
| com.spp.robocode.MostlyHarmless 010 | 10 | 14% | 35 |
| jwst.DAD.DarkAndDarker 1.1 | 8 | 11% | 21 |
| m3thos.Eva00 1.1 | 4 | 6% | 17 |
| zyx.nano.BacillusComma 1.0 | 2 | 3% | 4 |
| SHAM.WOW 1.4 | 1 | 1% | 3 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 183757 melee ticks, 58356 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 58085 sent, 51971 reached their opponent, 10165 virtual hits (19.6% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 251 over 8 battles (31.4 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.1 | 83.5 | 137 / 280 | 2.49 | 18.2% | 39578 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.1 | 18.2% | 137 |
| positive.Portia 1.26e | 1.9 | 16.6% | 92 |
| kc.micro.Figment 1.0 | 3.0 | 14.0% | 30 |
| yagami.Tidus 0.11 | 4.3 | 10.8% | 1 |
| mc2.enemy.Original 0.9 | 5.3 | 9.6% | 10 |
| pedersen.Grishnakh 1.0 | 5.5 | 9.5% | 10 |
| dft.Calliope 5.6 | 7.1 | 7.4% | 0 |
| step.nanoPri 1.0 | 8.4 | 5.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.5 | 4.7% | 0 |
| rdm.Dueler 0.4x | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 91.1 | 25 / 35 | 5885 |
| 2 | 2 | 66.3 | 78.4 | 14 / 35 | 4450 |
| 3 | 1 | 69.1 | 87.0 | 14 / 35 | 5280 |
| 4 | 1 | 67.2 | 81.6 | 18 / 35 | 4665 |
| 5 | 1 | 66.6 | 80.3 | 12 / 35 | 4569 |
| 6 | 1 | 68.9 | 85.7 | 20 / 35 | 4949 |
| 7 | 1 | 67.1 | 82.5 | 14 / 35 | 4830 |
| 8 | 1 | 68.1 | 81.0 | 20 / 35 | 4950 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 91 | 65% |
| kc.micro.Figment 1.0 | 53 | 85% |
| mc2.enemy.Original 0.9 | 12 | 100% |
| yagami.Tidus 0.11 | 11 | 100% |
| pedersen.Grishnakh 1.0 | 9 | 78% |
| step.nanoPri 1.0 | 2 | 100% |
| dft.Calliope 5.6 | 1 | 100% |

Hadur died in 143 of 280 rounds, at a mean tick of 784. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 51 | 36% | 114 |
| kc.micro.Figment 1.0 | 30 | 21% | 76 |
| mc2.enemy.Original 0.9 | 22 | 15% | 35 |
| yagami.Tidus 0.11 | 14 | 10% | 23 |
| pedersen.Grishnakh 1.0 | 13 | 9% | 17 |
| robar.nano.Assertive_Melee 0.2 | 7 | 5% | 7 |
| step.nanoPri 1.0 | 3 | 2% | 3 |
| dft.Calliope 5.6 | 2 | 1% | 4 |
| rdm.Dueler 0.4x | 1 | 1% | 1 |

Posture (Hadur's M records, 265 rounds): 191364 melee ticks, 82948 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 59 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 59 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 59901 sent, 54060 reached their opponent, 8494 virtual hits (15.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 315 over 8 battles (39.4 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 96.8 | 241 / 280 | 1.29 | 22.1% | 54245 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.1% | 241 |
| DTF.Kludgy 1.2b | 2.3 | 14.2% | 23 |
| ne.Chimera 1.2 | 3.1 | 12.5% | 4 |
| ejb.Polaris 1.0.1 | 3.6 | 12.4% | 6 |
| vStar.RAFzilla 2.15 | 5.0 | 9.8% | 0 |
| tvv.micro.Antares 1.1.1 | 6.0 | 9.1% | 3 |
| kurios.DOSexe .9b | 7.3 | 6.0% | 2 |
| sam.Samspin 1.0 | 8.5 | 5.1% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.8 | 4.6% | 0 |
| donjezza.Muncho 1.0 | 9.5 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 96.8 | 29 / 35 | 6979 |
| 2 | 1 | 72.8 | 96.8 | 30 / 35 | 6488 |
| 3 | 1 | 72.7 | 95.9 | 28 / 35 | 6811 |
| 4 | 1 | 73.5 | 98.4 | 32 / 35 | 7090 |
| 5 | 1 | 73.1 | 97.1 | 31 / 35 | 6830 |
| 6 | 1 | 72.5 | 96.8 | 31 / 35 | 6539 |
| 7 | 1 | 72.5 | 94.9 | 29 / 35 | 6592 |
| 8 | 1 | 73.3 | 97.8 | 31 / 35 | 6916 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 98 | 83% |
| ejb.Polaris 1.0.1 | 64 | 100% |
| ne.Chimera 1.2 | 57 | 96% |
| vStar.RAFzilla 2.15 | 22 | 100% |
| tvv.micro.Antares 1.1.1 | 11 | 91% |
| kurios.DOSexe .9b | 6 | 100% |
| Grystrion.RandomTrackerNOREV 1.0 | 1 | 100% |
| donjezza.Muncho 1.0 | 1 | 100% |
| sam.Samspin 1.0 | 1 | 100% |

Hadur died in 40 of 280 rounds, at a mean tick of 896. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 27 | 68% | 99 |
| ne.Chimera 1.2 | 7 | 18% | 58 |
| ejb.Polaris 1.0.1 | 2 | 5% | 70 |
| kurios.DOSexe .9b | 2 | 5% | 15 |
| vStar.RAFzilla 2.15 | 1 | 3% | 22 |
| tvv.micro.Antares 1.1.1 | 1 | 3% | 8 |
| sam.Samspin 1.0 | 0 | 0% | 3 |
| donjezza.Muncho 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 180474 melee ticks, 74304 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 72 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56832 sent, 50646 reached their opponent, 9870 virtual hits (19.5% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 276 over 8 battles (34.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 86.4 | 150 / 280 | 2.22 | 18.8% | 41022 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 18.8% | 150 |
| rz.Aleph 0.34 | 2.0 | 16.3% | 76 |
| cx.mini.Nimrod 0.55 | 3.1 | 11.8% | 19 |
| djc.DynaBot 0.1.1 | 4.1 | 10.6% | 10 |
| rdt199.Warlord 0.73 | 5.4 | 9.1% | 15 |
| br2.MobyDickBot 1.6 | 5.6 | 8.7% | 6 |
| uji.YellohFellah 1.0 | 7.3 | 7.4% | 5 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.3% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.1 | 5.2% | 0 |
| stelo.MirrorNano 1.3 | 9.9 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.7 | 88.3 | 19 / 35 | 4881 |
| 2 | 1 | 68.3 | 87.6 | 15 / 35 | 5058 |
| 3 | 1 | 67.6 | 82.2 | 16 / 35 | 5222 |
| 4 | 1 | 67.1 | 84.4 | 16 / 35 | 4673 |
| 5 | 1 | 70.6 | 92.1 | 24 / 35 | 5542 |
| 6 | 1 | 70.6 | 91.7 | 23 / 35 | 5564 |
| 7 | 1 | 67.9 | 84.4 | 18 / 35 | 5072 |
| 8 | 1 | 67.2 | 80.6 | 19 / 35 | 5010 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 104 | 76% |
| djc.DynaBot 0.1.1 | 27 | 81% |
| cx.mini.Nimrod 0.55 | 26 | 69% |
| rdt199.Warlord 0.73 | 16 | 69% |
| br2.MobyDickBot 1.6 | 13 | 92% |
| uji.YellohFellah 1.0 | 8 | 88% |
| KiraNL.Chupacabra 0.4 | 1 | 100% |

Hadur died in 130 of 280 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 53 | 41% | 130 |
| cx.mini.Nimrod 0.55 | 25 | 19% | 37 |
| rdt199.Warlord 0.73 | 16 | 12% | 32 |
| djc.DynaBot 0.1.1 | 14 | 11% | 35 |
| br2.MobyDickBot 1.6 | 7 | 5% | 19 |
| uji.YellohFellah 1.0 | 7 | 5% | 11 |
| KiraNL.Chupacabra 0.4 | 6 | 5% | 8 |
| jeremyreeder.Vincent 2011.12.09 | 2 | 2% | 5 |
| stelo.MirrorNano 1.3 | 0 | 0% | 2 |

Posture (Hadur's M records, 266 rounds): 199450 melee ticks, 66247 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 34 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62553 sent, 56309 reached their opponent, 8452 virtual hits (15.0% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 254 over 8 battles (31.8 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 87.0 | 176 / 280 | 2.17 | 19.1% | 38710 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 19.1% | 176 |
| bts.wiki.RipCurl 0.9b | 2.3 | 13.6% | 35 |
| nat.PallasHawk 1.0 | 3.5 | 12.4% | 33 |
| darkcanuck.Leon 1.01 | 3.5 | 12.2% | 16 |
| brainfade.melee.Genghis 0.36 | 4.8 | 10.3% | 10 |
| jrm.Test0 1.0 | 6.1 | 8.4% | 4 |
| cs.sheldor.Talon 1.1 | 7.1 | 7.2% | 1 |
| jp.Perpy 16.0 | 7.8 | 6.7% | 2 |
| jaybot.bots.Oddball 4.0 | 9.4 | 5.1% | 3 |
| stuff.Vlad 0.1 | 9.6 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.3 | 82.9 | 23 / 35 | 4931 |
| 2 | 1 | 69.4 | 88.9 | 24 / 35 | 4951 |
| 3 | 1 | 68.1 | 82.5 | 22 / 35 | 4980 |
| 4 | 1 | 70.1 | 92.1 | 24 / 35 | 4788 |
| 5 | 1 | 66.3 | 80.6 | 16 / 35 | 4571 |
| 6 | 1 | 68.4 | 87.3 | 19 / 35 | 4718 |
| 7 | 1 | 68.5 | 87.0 | 22 / 35 | 4843 |
| 8 | 1 | 70.8 | 94.9 | 26 / 35 | 4928 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 71 | 89% |
| nat.PallasHawk 1.0 | 49 | 76% |
| darkcanuck.Leon 1.01 | 42 | 90% |
| brainfade.melee.Genghis 0.36 | 23 | 87% |
| jrm.Test0 1.0 | 7 | 100% |
| jaybot.bots.Oddball 4.0 | 5 | 100% |
| jp.Perpy 16.0 | 5 | 80% |
| cs.sheldor.Talon 1.1 | 3 | 67% |

Hadur died in 105 of 280 rounds, at a mean tick of 636. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 30 | 29% | 68 |
| nat.PallasHawk 1.0 | 25 | 24% | 64 |
| darkcanuck.Leon 1.01 | 16 | 15% | 69 |
| brainfade.melee.Genghis 0.36 | 14 | 13% | 27 |
| jrm.Test0 1.0 | 9 | 9% | 18 |
| jp.Perpy 16.0 | 5 | 5% | 5 |
| cs.sheldor.Talon 1.1 | 3 | 3% | 14 |
| jaybot.bots.Oddball 4.0 | 2 | 2% | 8 |
| stuff.Vlad 0.1 | 1 | 1% | 5 |

Posture (Hadur's M records, 267 rounds): 163870 melee ticks, 41941 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 33 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 54041 sent, 47797 reached their opponent, 8377 virtual hits (17.5% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 248 over 8 battles (31.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 83.8 | 127 / 280 | 2.46 | 17.5% | 40466 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.3 | 17.5% | 127 |
| mn.Combat 3.25.0 | 2.4 | 16.0% | 92 |
| ags.Glacier 0.2.11 | 2.4 | 15.9% | 33 |
| gh.micro.Gruweltje 0.7 | 4.4 | 11.3% | 9 |
| shinh.Entangled 0.3 | 4.6 | 11.4% | 17 |
| apc.Colossus2 0.17 | 6.1 | 7.9% | 0 |
| stelo.Wang 1.0 | 6.9 | 6.9% | 2 |
| ayk.WallHugger 1.0 | 8.4 | 5.0% | 0 |
| maribo.FollowFire 1 | 8.6 | 4.6% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 87.6 | 18 / 35 | 5238 |
| 2 | 1 | 69.8 | 89.8 | 21 / 35 | 5577 |
| 3 | 1 | 65.6 | 79.4 | 13 / 35 | 4528 |
| 4 | 1 | 67.6 | 83.5 | 18 / 35 | 4888 |
| 5 | 2 | 66.5 | 82.2 | 13 / 35 | 4686 |
| 6 | 2 | 66.2 | 81.0 | 11 / 35 | 4914 |
| 7 | 1 | 69.3 | 87.3 | 19 / 35 | 5582 |
| 8 | 1 | 66.2 | 79.7 | 14 / 35 | 5053 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mn.Combat 3.25.0 | 75 | 65% |
| ags.Glacier 0.2.11 | 58 | 78% |
| shinh.Entangled 0.3 | 28 | 79% |
| gh.micro.Gruweltje 0.7 | 13 | 69% |
| apc.Colossus2 0.17 | 1 | 100% |
| ayk.WallHugger 1.0 | 1 | 100% |

Hadur died in 153 of 280 rounds, at a mean tick of 786. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.Combat 3.25.0 | 56 | 37% | 104 |
| ags.Glacier 0.2.11 | 47 | 31% | 88 |
| shinh.Entangled 0.3 | 20 | 13% | 45 |
| gh.micro.Gruweltje 0.7 | 17 | 11% | 28 |
| maribo.FollowFire 1 | 6 | 4% | 6 |
| stelo.Wang 1.0 | 4 | 3% | 5 |
| apc.Colossus2 0.17 | 3 | 2% | 4 |

Posture (Hadur's M records, 268 rounds): 188648 melee ticks, 75380 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (268 rounds): longest scan gap while four or more were alive 105 ticks (268 rounds over 8); rounds whose longest gap at any count was over 8: 268; robots dropped as dead without a death event: 0.

Targeting waves (268 rounds): 52797 sent, 46174 reached their opponent, 7725 virtual hits (16.7% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 8 battles (29.0 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.8 | 98.3 | 262 / 280 | 1.14 | 26.1% | 60200 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 26.1% | 262 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 16.2% | 13 |
| sanyi.mikrobi.Roberto 1.0 | 3.4 | 11.3% | 0 |
| Lo_Ian.Gandalf_V4 4.0 | 4.9 | 9.9% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.0 | 9.7% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 5.8 | 9.4% | 4 |
| dmh.robocode.robot.RedDwarf 0.4 | 6.0 | 9.0% | 0 |
| pa.Improved 1.0 | 8.0 | 6.6% | 1 |
| sample.TrackFire 1.0 | 9.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.8 | 99.6 | 34 / 35 | 7424 |
| 2 | 1 | 74.5 | 97.9 | 33 / 35 | 7347 |
| 3 | 1 | 75.3 | 98.2 | 33 / 35 | 7915 |
| 4 | 1 | 74.3 | 95.7 | 31 / 35 | 7413 |
| 5 | 1 | 75.4 | 100.0 | 35 / 35 | 7772 |
| 6 | 1 | 73.6 | 96.8 | 30 / 35 | 7084 |
| 7 | 1 | 76.0 | 99.6 | 34 / 35 | 8221 |
| 8 | 1 | 74.3 | 98.6 | 32 / 35 | 7024 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 160 | 96% |
| sanyi.mikrobi.Roberto 1.0 | 51 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 34 | 94% |
| co.edu.usb.rc.LidisTron 1.0 | 14 | 100% |
| pa.Improved 1.0 | 5 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 4 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 100% |

Hadur died in 18 of 280 rounds, at a mean tick of 767. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 10 | 56% | 136 |
| sheldor.micro.PointInLineRRAL 1.0 | 5 | 28% | 40 |
| Lo_Ian.Gandalf_V4 4.0 | 2 | 11% | 13 |
| sanyi.mikrobi.Roberto 1.0 | 1 | 6% | 53 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 22 |
| pa.Improved 1.0 | 0 | 0% | 4 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 3 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 156286 melee ticks, 63751 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 56 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 44434 sent, 39222 reached their opponent, 11208 virtual hits (28.6% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 250 over 8 battles (31.3 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 91.9 | 210 / 280 | 1.73 | 21.7% | 54511 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.7% | 210 |
| kawigi.micro.Shiz 1.1 | 2.3 | 13.7% | 17 |
| mld.DustBunny 3.8 | 3.4 | 12.2% | 7 |
| emp.Yngwie 1.11 | 3.4 | 12.4% | 25 |
| cb.nano.Insomnia 1.0 | 5.5 | 9.2% | 2 |
| kawigi.robot.Girl 1.2 | 5.5 | 9.2% | 18 |
| Grystrion.TrackerWO 1.0 | 7.5 | 6.6% | 0 |
| lambdaxy.TBot 0.1 | 7.6 | 6.2% | 0 |
| divineomega.TrialBot 0.003 | 9.0 | 4.8% | 1 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.9 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.5 | 98.4 | 31 / 35 | 6636 |
| 2 | 1 | 70.9 | 85.7 | 26 / 35 | 6576 |
| 3 | 1 | 71.4 | 88.3 | 22 / 35 | 6857 |
| 4 | 1 | 72.3 | 91.1 | 27 / 35 | 6859 |
| 5 | 1 | 71.6 | 90.5 | 23 / 35 | 6598 |
| 6 | 1 | 72.5 | 93.0 | 27 / 35 | 6895 |
| 7 | 1 | 72.4 | 91.1 | 24 / 35 | 6989 |
| 8 | 1 | 73.7 | 97.1 | 30 / 35 | 7101 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 92 | 89% |
| kawigi.micro.Shiz 1.1 | 54 | 100% |
| mld.DustBunny 3.8 | 40 | 93% |
| kawigi.robot.Girl 1.2 | 30 | 80% |
| divineomega.TrialBot 0.003 | 7 | 86% |
| cb.nano.Insomnia 1.0 | 6 | 83% |
| Grystrion.TrackerWO 1.0 | 2 | 100% |

Hadur died in 70 of 280 rounds, at a mean tick of 865. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 24 | 34% | 113 |
| mld.DustBunny 3.8 | 11 | 16% | 58 |
| kawigi.micro.Shiz 1.1 | 11 | 16% | 43 |
| kawigi.robot.Girl 1.2 | 10 | 14% | 21 |
| cb.nano.Insomnia 1.0 | 7 | 10% | 10 |
| lambdaxy.TBot 0.1 | 3 | 4% | 7 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 2 | 3% | 3 |
| divineomega.TrialBot 0.003 | 1 | 1% | 20 |
| Grystrion.TrackerWO 1.0 | 1 | 1% | 3 |

Posture (Hadur's M records, 266 rounds): 200490 melee ticks, 66798 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 74 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 74 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 63603 sent, 57427 reached their opponent, 10831 virtual hits (18.9% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 279 over 8 battles (34.9 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.9 | 223 / 280 | 1.46 | 22.5% | 56600 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.5% | 223 |
| gh.Griezel 0.5.2 | 2.3 | 14.8% | 25 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 2.8 | 13.7% | 7 |
| techdude.forest.FlamingForest 1.1 | 4.1 | 10.4% | 18 |
| bvh.fnr.Fenrir 0.36l | 5.1 | 9.4% | 2 |
| stelo.IntrinsicVolatility 1.4 | 6.1 | 8.2% | 5 |
| tvv.nano.Polaris 1.2 | 6.6 | 8.2% | 0 |
| divineomega.DivineBot 1.9.4.5 | 8.8 | 4.1% | 0 |
| asd.Cthulhu 1.3 | 9.1 | 4.4% | 0 |
| repositorio.NanoStep 1.0 | 9.1 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 96.8 | 30 / 35 | 7138 |
| 2 | 1 | 74.0 | 96.8 | 31 / 35 | 7146 |
| 3 | 1 | 73.0 | 92.7 | 27 / 35 | 6998 |
| 4 | 1 | 71.5 | 91.4 | 21 / 35 | 6458 |
| 5 | 1 | 73.5 | 95.6 | 26 / 35 | 7155 |
| 6 | 1 | 74.5 | 96.2 | 32 / 35 | 7664 |
| 7 | 1 | 73.0 | 94.6 | 29 / 35 | 6774 |
| 8 | 1 | 73.5 | 94.9 | 27 / 35 | 7267 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 111 | 91% |
| techdude.forest.FlamingForest 1.1 | 52 | 85% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 40 | 93% |
| bvh.fnr.Fenrir 0.36l | 18 | 94% |
| stelo.IntrinsicVolatility 1.4 | 17 | 82% |
| tvv.nano.Polaris 1.2 | 5 | 100% |
| divineomega.DivineBot 1.9.4.5 | 3 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 57 of 280 rounds, at a mean tick of 1050. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| gh.Griezel 0.5.2 | 23 | 40% | 126 |
| techdude.forest.FlamingForest 1.1 | 12 | 21% | 58 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 9 | 16% | 28 |
| bvh.fnr.Fenrir 0.36l | 7 | 12% | 21 |
| stelo.IntrinsicVolatility 1.4 | 5 | 9% | 19 |
| divineomega.DivineBot 1.9.4.5 | 1 | 2% | 16 |
| tvv.nano.Polaris 1.2 | 0 | 0% | 4 |
| asd.Cthulhu 1.3 | 0 | 0% | 4 |
| repositorio.NanoStep 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 222398 melee ticks, 95835 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 40 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 68982 sent, 63039 reached their opponent, 11399 virtual hits (18.1% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 247 over 8 battles (30.9 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 93.1 | 215 / 280 | 1.62 | 22.5% | 60249 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.5% | 215 |
| et.Predator 1.8 | 2.3 | 13.5% | 15 |
| cx.BlestPain 1.41 | 3.1 | 12.2% | 19 |
| oog.melee.Mercutio 1.0 | 3.8 | 11.6% | 26 |
| ahf.NanoAndrew .4 | 5.1 | 9.8% | 2 |
| maribo.melee.BMV 0.1 | 6.0 | 8.9% | 2 |
| nic.Nicator 2.4 | 6.8 | 8.1% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.1 | 5.8% | 1 |
| tex.Longbot 0.4 | 8.9 | 5.3% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 88.6 | 22 / 35 | 7054 |
| 2 | 1 | 73.8 | 94.3 | 30 / 35 | 7672 |
| 3 | 1 | 72.9 | 91.4 | 23 / 35 | 7469 |
| 4 | 1 | 73.4 | 92.7 | 26 / 35 | 7660 |
| 5 | 1 | 73.3 | 94.0 | 29 / 35 | 7366 |
| 6 | 1 | 74.2 | 96.5 | 30 / 35 | 7828 |
| 7 | 1 | 74.0 | 94.9 | 27 / 35 | 7888 |
| 8 | 1 | 73.2 | 92.4 | 28 / 35 | 7312 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 99 | 95% |
| oog.melee.Mercutio 1.0 | 58 | 83% |
| cx.BlestPain 1.41 | 49 | 86% |
| ahf.NanoAndrew .4 | 18 | 100% |
| maribo.melee.BMV 0.1 | 10 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 3 | 67% |
| nic.Nicator 2.4 | 1 | 100% |

Hadur died in 65 of 280 rounds, at a mean tick of 998. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 17 | 26% | 87 |
| oog.melee.Mercutio 1.0 | 17 | 26% | 68 |
| cx.BlestPain 1.41 | 15 | 23% | 74 |
| maribo.melee.BMV 0.1 | 5 | 8% | 12 |
| ahf.NanoAndrew .4 | 4 | 6% | 22 |
| nic.Nicator 2.4 | 3 | 5% | 6 |
| edu.otg.spr.TheTeacher 1.2 | 2 | 3% | 6 |
| tex.Longbot 0.4 | 2 | 3% | 5 |

Posture (Hadur's M records, 266 rounds): 205511 melee ticks, 103000 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 58 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 64465 sent, 58427 reached their opponent, 12943 virtual hits (22.2% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 313 over 8 battles (39.1 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 94.9 | 225 / 280 | 1.41 | 24.3% | 49354 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 24.3% | 225 |
| agd.Mooserwirt2 2.7 | 2.4 | 13.9% | 20 |
| uji.DBH 1.1 | 2.6 | 13.2% | 13 |
| sigterm.Sigterm 1.0 | 4.4 | 10.2% | 10 |
| ratosh.Nobo 0.21 | 4.6 | 9.7% | 2 |
| kawigi.mini.Fhqwhgads 1.1 | 6.5 | 8.1% | 2 |
| spinnercat.Robovirus 2.718 | 7.4 | 7.4% | 1 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.0 | 6.7% | 2 |
| stelo.WangRobot 1.0 | 8.1 | 6.3% | 5 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 96.4 | 27 / 35 | 6358 |
| 2 | 1 | 72.3 | 94.3 | 27 / 35 | 6275 |
| 3 | 1 | 72.7 | 95.7 | 29 / 35 | 6222 |
| 4 | 1 | 73.1 | 96.1 | 29 / 35 | 6317 |
| 5 | 1 | 72.3 | 94.6 | 30 / 35 | 6079 |
| 6 | 1 | 71.4 | 92.5 | 25 / 35 | 5903 |
| 7 | 1 | 72.5 | 95.4 | 29 / 35 | 6089 |
| 8 | 1 | 72.5 | 93.9 | 29 / 35 | 6111 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 86 | 91% |
| agd.Mooserwirt2 2.7 | 72 | 90% |
| sigterm.Sigterm 1.0 | 45 | 91% |
| ratosh.Nobo 0.21 | 13 | 85% |
| kawigi.mini.Fhqwhgads 1.1 | 12 | 100% |
| stelo.WangRobot 1.0 | 11 | 91% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 80% |
| spinnercat.Robovirus 2.718 | 4 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 851. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 15 | 27% | 81 |
| uji.DBH 1.1 | 14 | 25% | 63 |
| sigterm.Sigterm 1.0 | 7 | 13% | 38 |
| ratosh.Nobo 0.21 | 6 | 11% | 40 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 5 | 9% | 13 |
| kawigi.mini.Fhqwhgads 1.1 | 4 | 7% | 22 |
| stelo.WangRobot 1.0 | 4 | 7% | 11 |
| spinnercat.Robovirus 2.718 | 1 | 2% | 10 |

Posture (Hadur's M records, 265 rounds): 171406 melee ticks, 65426 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 65 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 65 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 50589 sent, 45178 reached their opponent, 10680 virtual hits (23.6% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 274 over 8 battles (34.3 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.3 | 97.6 | 263 / 280 | 1.22 | 23.2% | 57531 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.2% | 263 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.5% | 6 |
| krillr.mini.JointStrike 2.0.0 | 3.3 | 12.1% | 2 |
| mld.Infinity 2.2 | 3.8 | 11.3% | 4 |
| erdnis.Rover 0.3 | 5.0 | 10.5% | 2 |
| patson.PatsonTestBot 1.0 | 6.3 | 8.3% | 2 |
| mbh.Mbh 0.1 | 6.9 | 7.2% | 0 |
| pac.ABC 2.1 | 8.3 | 6.2% | 0 |
| pbg.R2D2 1.0 | 8.6 | 5.7% | 1 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.8 | 98.7 | 34 / 35 | 7372 |
| 2 | 1 | 73.8 | 95.2 | 32 / 35 | 7208 |
| 3 | 1 | 74.5 | 97.5 | 32 / 35 | 7296 |
| 4 | 1 | 74.1 | 97.1 | 32 / 35 | 6997 |
| 5 | 1 | 74.2 | 99.7 | 34 / 35 | 6859 |
| 6 | 1 | 74.3 | 96.2 | 32 / 35 | 7253 |
| 7 | 1 | 73.8 | 97.1 | 33 / 35 | 6846 |
| 8 | 1 | 75.2 | 99.0 | 34 / 35 | 7700 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 154 | 99% |
| krillr.mini.JointStrike 2.0.0 | 57 | 98% |
| mld.Infinity 2.2 | 17 | 100% |
| patson.PatsonTestBot 1.0 | 15 | 93% |
| erdnis.Rover 0.3 | 12 | 100% |
| pac.ABC 2.1 | 8 | 100% |
| mbh.Mbh 0.1 | 2 | 100% |
| pbg.R2D2 1.0 | 1 | 100% |

Hadur died in 19 of 280 rounds, at a mean tick of 594. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 5 | 26% | 88 |
| patson.PatsonTestBot 1.0 | 5 | 26% | 30 |
| krillr.mini.JointStrike 2.0.0 | 4 | 21% | 48 |
| erdnis.Rover 0.3 | 3 | 16% | 35 |
| mld.Infinity 2.2 | 2 | 11% | 34 |
| mbh.Mbh 0.1 | 0 | 0% | 16 |
| pac.ABC 2.1 | 0 | 0% | 11 |
| pbg.R2D2 1.0 | 0 | 0% | 9 |

Posture (Hadur's M records, 264 rounds): 161488 melee ticks, 46769 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 33 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52657 sent, 46622 reached their opponent, 10849 virtual hits (23.3% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 199 over 8 battles (24.9 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 96.2 | 227 / 280 | 1.35 | 23.3% | 61217 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.3% | 227 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.4% | 29 |
| fwb.Nine 1.0.1 | 3.4 | 11.6% | 11 |
| catcat20.Rabbit 0.001 | 4.3 | 10.3% | 9 |
| nz.jdc.nano.GridFu 1.0 | 4.4 | 10.4% | 2 |
| m3thos.mini.Eva01 0.5.5 | 6.1 | 8.4% | 0 |
| bayen.nut.Squirrel 1.615 | 7.0 | 6.1% | 2 |
| djdjdj.NanoSkunk10 1.0 | 8.3 | 5.4% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.6 | 5.2% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.1 | 96.2 | 27 / 35 | 7552 |
| 2 | 1 | 75.0 | 98.4 | 31 / 35 | 7837 |
| 3 | 1 | 74.3 | 98.1 | 31 / 35 | 7462 |
| 4 | 1 | 74.3 | 96.5 | 30 / 35 | 7735 |
| 5 | 1 | 73.5 | 94.6 | 25 / 35 | 7417 |
| 6 | 1 | 72.6 | 93.3 | 25 / 35 | 6993 |
| 7 | 1 | 74.7 | 96.5 | 28 / 35 | 8415 |
| 8 | 1 | 74.6 | 95.6 | 30 / 35 | 7806 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 135 | 87% |
| fwb.Nine 1.0.1 | 51 | 100% |
| catcat20.Rabbit 0.001 | 39 | 92% |
| nz.jdc.nano.GridFu 1.0 | 12 | 92% |
| m3thos.mini.Eva01 0.5.5 | 10 | 100% |
| djdjdj.NanoSkunk10 1.0 | 1 | 100% |
| bayen.nut.Squirrel 1.615 | 1 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 1047. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 38 | 72% | 144 |
| catcat20.Rabbit 0.001 | 8 | 15% | 51 |
| fwb.Nine 1.0.1 | 5 | 9% | 31 |
| nz.jdc.nano.GridFu 1.0 | 1 | 2% | 24 |
| bayen.nut.Squirrel 1.615 | 1 | 2% | 8 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 15 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 4 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 2 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 266 rounds): 207391 melee ticks, 85192 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 34 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 61982 sent, 55950 reached their opponent, 12777 virtual hits (22.8% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 8 battles (24.4 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.1 | 243 / 280 | 1.35 | 22.9% | 57008 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.9% | 243 |
| eem.EvBot v4.6.16 | 2.0 | 15.1% | 27 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.8% | 3 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.7% | 1 |
| eld.Hmm 1.0 | 5.3 | 8.2% | 6 |
| oa.weak.BotherBot 0.1 | 5.8 | 7.4% | 0 |
| fire219.CatBot 1.0 | 7.5 | 6.0% | 0 |
| el.JumpShoot 0.2 | 8.1 | 5.7% | 0 |
| PSW.Relentless 0.1 | 8.4 | 5.5% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 97.5 | 31 / 35 | 7159 |
| 2 | 1 | 72.7 | 92.7 | 28 / 35 | 6653 |
| 3 | 1 | 74.3 | 96.8 | 31 / 35 | 7524 |
| 4 | 1 | 74.0 | 95.6 | 33 / 35 | 7052 |
| 5 | 1 | 73.6 | 94.0 | 28 / 35 | 7366 |
| 6 | 1 | 74.1 | 98.1 | 32 / 35 | 6979 |
| 7 | 1 | 74.4 | 98.4 | 32 / 35 | 7188 |
| 8 | 1 | 73.6 | 95.6 | 28 / 35 | 7087 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 163 | 92% |
| dummy.mini.Scimitar 1.01 | 45 | 98% |
| cf.RiO.RiOx 4.2.1 | 38 | 100% |
| eld.Hmm 1.0 | 13 | 85% |

Hadur died in 37 of 280 rounds, at a mean tick of 1033. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 17 | 46% | 111 |
| dummy.mini.Scimitar 1.01 | 8 | 22% | 88 |
| eld.Hmm 1.0 | 4 | 11% | 35 |
| PSW.Relentless 0.1 | 3 | 8% | 3 |
| cf.RiO.RiOx 4.2.1 | 2 | 5% | 35 |
| oa.weak.BotherBot 0.1 | 1 | 3% | 3 |
| fire219.CatBot 1.0 | 1 | 3% | 2 |
| arthord.MannyPacquiao Beta | 1 | 3% | 1 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 227598 melee ticks, 114226 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 102 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 48 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 63197 sent, 57260 reached their opponent, 10299 virtual hits (18.0% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 261 over 8 battles (32.6 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.6 | 178 / 280 | 1.68 | 22.2% | 43247 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.2% | 178 |
| pe.SandboxDT 2.71m | 2.3 | 15.9% | 49 |
| kvk.HebusLeTroll 0.35 | 2.9 | 14.8% | 21 |
| jlm.javaDisturbance 0.59 | 3.9 | 13.3% | 23 |
| bigpete.Stewie 1.0 | 5.0 | 11.2% | 7 |
| yk.JahRoslav 1.1 | 6.6 | 6.4% | 1 |
| gg.Squaraus 0.6 | 7.3 | 5.9% | 0 |
| tad.Dalek98 0.98 | 7.3 | 5.9% | 0 |
| pbg.NinjaX 1.2 | 8.9 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 89.3 | 19 / 35 | 5815 |
| 2 | 1 | 71.5 | 91.4 | 22 / 35 | 5593 |
| 3 | 1 | 71.3 | 92.5 | 24 / 35 | 5376 |
| 4 | 1 | 70.0 | 91.1 | 22 / 35 | 5048 |
| 5 | 1 | 70.8 | 92.1 | 22 / 35 | 5410 |
| 6 | 1 | 71.6 | 93.9 | 23 / 35 | 5666 |
| 7 | 1 | 71.0 | 93.9 | 25 / 35 | 5231 |
| 8 | 1 | 69.9 | 88.2 | 21 / 35 | 5108 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 87 | 69% |
| jlm.javaDisturbance 0.59 | 58 | 76% |
| kvk.HebusLeTroll 0.35 | 55 | 85% |
| bigpete.Stewie 1.0 | 25 | 88% |
| tad.Dalek98 0.98 | 2 | 100% |
| yk.JahRoslav 1.1 | 2 | 100% |
| pbg.NinjaX 1.2 | 1 | 100% |

Hadur died in 102 of 280 rounds, at a mean tick of 983. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 42 | 41% | 107 |
| kvk.HebusLeTroll 0.35 | 26 | 25% | 61 |
| jlm.javaDisturbance 0.59 | 24 | 24% | 72 |
| bigpete.Stewie 1.0 | 7 | 7% | 21 |
| tad.Dalek98 0.98 | 2 | 2% | 6 |
| yk.JahRoslav 1.1 | 1 | 1% | 5 |
| pbg.NinjaX 1.2 | 0 | 0% | 3 |
| gg.Squaraus 0.6 | 0 | 0% | 3 |

Posture (Hadur's M records, 264 rounds): 197120 melee ticks, 76683 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 34 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 56362 sent, 51053 reached their opponent, 7725 virtual hits (15.1% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 217 over 8 battles (27.1 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 76.0 | 99.0 | 270 / 280 | 1.09 | 24.6% | 63924 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 24.6% | 270 |
| pe.SandboxLump 1.52 | 2.0 | 15.9% | 6 |
| cre.Karolos 0.32 | 3.0 | 13.1% | 2 |
| stelo.AreaTargetingBot 1.1 | 5.0 | 9.0% | 0 |
| stelo.RamTrackSurfer 1.2 | 5.3 | 9.1% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 6.0 | 8.7% | 1 |
| cw.megas.Blade 0.8 | 6.0 | 8.5% | 0 |
| sample.Walls 1.0 | 7.8 | 7.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.1 | 2.3% | 0 |
| rrh.Iwillfindyou 2.0 | 9.9 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 76.1 | 99.0 | 33 / 35 | 8150 |
| 2 | 1 | 75.9 | 99.7 | 34 / 35 | 7577 |
| 3 | 1 | 75.8 | 97.8 | 34 / 35 | 7744 |
| 4 | 1 | 75.5 | 98.1 | 33 / 35 | 8117 |
| 5 | 1 | 76.1 | 99.4 | 34 / 35 | 7898 |
| 6 | 1 | 75.9 | 98.4 | 33 / 35 | 8131 |
| 7 | 1 | 76.1 | 99.7 | 34 / 35 | 8122 |
| 8 | 1 | 76.4 | 100.0 | 35 / 35 | 8185 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 124 | 98% |
| cre.Karolos 0.32 | 99 | 99% |
| stelo.RamTrackSurfer 1.2 | 23 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 13 | 100% |
| cw.megas.Blade 0.8 | 5 | 100% |
| sample.Walls 1.0 | 5 | 100% |
| stelo.AreaTargetingBot 1.1 | 4 | 100% |

Hadur died in 10 of 280 rounds, at a mean tick of 827. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 5 | 50% | 114 |
| cre.Karolos 0.32 | 3 | 30% | 79 |
| stelo.AreaTargetingBot 1.1 | 1 | 10% | 19 |
| cw.megas.Blade 0.8 | 1 | 10% | 8 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 32 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 16 |
| sample.Walls 1.0 | 0 | 0% | 8 |

Posture (Hadur's M records, 264 rounds): 152527 melee ticks, 58760 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 45561 sent, 39560 reached their opponent, 12464 virtual hits (31.5% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 8 battles (24.6 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 86.5 | 146 / 280 | 2.22 | 18.8% | 41905 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 18.8% | 146 |
| rz.GlowBlowMelee 1.4 | 2.5 | 13.7% | 32 |
| florent.XSeries.X2 0.12 | 3.1 | 13.1% | 43 |
| davidalves.Phoenix 0.54 | 3.6 | 12.8% | 39 |
| pedersen.Ugluk 1.1.1 | 4.8 | 11.8% | 14 |
| oog.melee.Corsair 1.0 | 6.0 | 9.6% | 6 |
| lunchie.Lunchbox 0.93 | 7.6 | 5.6% | 1 |
| stelo.SoJNanoMelee 1.1 | 8.0 | 5.4% | 0 |
| as.FrankTheTank 1.3 | 9.1 | 4.7% | 0 |
| evd.X1 0.01 | 9.3 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.8 | 81.3 | 15 / 35 | 5017 |
| 2 | 1 | 68.9 | 87.0 | 17 / 35 | 5236 |
| 3 | 1 | 68.5 | 85.4 | 16 / 35 | 5245 |
| 4 | 1 | 69.6 | 87.3 | 21 / 35 | 5251 |
| 5 | 1 | 68.2 | 85.1 | 19 / 35 | 4979 |
| 6 | 1 | 70.0 | 87.9 | 21 / 35 | 5303 |
| 7 | 1 | 68.7 | 87.0 | 16 / 35 | 5191 |
| 8 | 1 | 70.3 | 90.8 | 21 / 35 | 5683 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 63 | 78% |
| davidalves.Phoenix 0.54 | 42 | 76% |
| florent.XSeries.X2 0.12 | 37 | 54% |
| pedersen.Ugluk 1.1.1 | 34 | 85% |
| oog.melee.Corsair 1.0 | 17 | 88% |
| stelo.SoJNanoMelee 1.1 | 1 | 100% |

Hadur died in 135 of 280 rounds, at a mean tick of 773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 38 | 28% | 59 |
| rz.GlowBlowMelee 1.4 | 30 | 22% | 73 |
| davidalves.Phoenix 0.54 | 24 | 18% | 61 |
| pedersen.Ugluk 1.1.1 | 17 | 13% | 35 |
| oog.melee.Corsair 1.0 | 14 | 10% | 38 |
| lunchie.Lunchbox 0.93 | 4 | 3% | 5 |
| stelo.SoJNanoMelee 1.1 | 3 | 2% | 3 |
| as.FrankTheTank 1.3 | 2 | 1% | 3 |
| evd.X1 0.01 | 2 | 1% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 181003 melee ticks, 62941 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 62 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 57173 sent, 50673 reached their opponent, 9147 virtual hits (18.1% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 267 over 8 battles (33.4 per battle, most in one battle 40). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 91.2 | 202 / 280 | 1.79 | 20.4% | 41087 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.4% | 202 |
| voidious.mini.BrokenSword 2.0.3 | 2.8 | 13.0% | 22 |
| voidious.micro.BlitzBat 1.05 | 2.9 | 12.8% | 15 |
| jdw.Hurricane 1.4 | 3.5 | 12.0% | 23 |
| ds.Oo 2.2 | 5.1 | 9.6% | 9 |
| gre.svman4.Morfeas 1.4.1 | 5.9 | 8.8% | 5 |
| awesomeness.Elite 1.0 | 7.3 | 7.1% | 3 |
| adt.Ar2 1.1 | 7.6 | 6.6% | 0 |
| gjr.Cephalosporin 0.1 | 9.3 | 5.4% | 1 |
| amk.ChumbaMini 0.2 | 9.8 | 4.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 91.4 | 24 / 35 | 5169 |
| 2 | 1 | 70.3 | 88.6 | 23 / 35 | 5305 |
| 3 | 1 | 70.6 | 94.0 | 26 / 35 | 4709 |
| 4 | 1 | 70.6 | 91.1 | 25 / 35 | 5282 |
| 5 | 1 | 69.6 | 87.3 | 22 / 35 | 5127 |
| 6 | 1 | 71.1 | 93.3 | 28 / 35 | 4951 |
| 7 | 1 | 71.8 | 93.7 | 28 / 35 | 5428 |
| 8 | 1 | 70.2 | 90.2 | 26 / 35 | 5116 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 68 | 85% |
| jdw.Hurricane 1.4 | 59 | 92% |
| voidious.micro.BlitzBat 1.05 | 50 | 88% |
| ds.Oo 2.2 | 23 | 91% |
| gre.svman4.Morfeas 1.4.1 | 13 | 69% |
| awesomeness.Elite 1.0 | 7 | 100% |
| adt.Ar2 1.1 | 6 | 100% |
| amk.ChumbaMini 0.2 | 3 | 67% |
| gjr.Cephalosporin 0.1 | 1 | 100% |

Hadur died in 78 of 280 rounds, at a mean tick of 653. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jdw.Hurricane 1.4 | 19 | 24% | 50 |
| voidious.mini.BrokenSword 2.0.3 | 18 | 23% | 75 |
| voidious.micro.BlitzBat 1.05 | 17 | 22% | 62 |
| ds.Oo 2.2 | 13 | 17% | 42 |
| gre.svman4.Morfeas 1.4.1 | 4 | 5% | 16 |
| awesomeness.Elite 1.0 | 3 | 4% | 11 |
| amk.ChumbaMini 0.2 | 3 | 4% | 7 |
| adt.Ar2 1.1 | 1 | 1% | 11 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 6 |

Posture (Hadur's M records, 265 rounds): 166651 melee ticks, 36903 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 26 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 55890 sent, 49944 reached their opponent, 8726 virtual hits (17.5% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 281 over 8 battles (35.1 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 95.8 | 226 / 280 | 1.38 | 23.0% | 62638 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.0% | 226 |
| ak.Fermat 2.0 | 2.0 | 14.6% | 24 |
| lrem.Spectre 0.4.4 | 3.4 | 12.2% | 9 |
| shu.nitro.LENIN .T34 | 3.6 | 12.0% | 20 |
| js.PinBall 1.6 | 5.0 | 10.2% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 6.1 | 9.1% | 0 |
| gh.mini.GrubbmOne 1.0 | 7.1 | 7.4% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.8 | 6.8% | 2 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 0.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.6 | 96.5 | 30 / 35 | 8045 |
| 2 | 1 | 74.3 | 95.2 | 30 / 35 | 7853 |
| 3 | 1 | 74.4 | 97.5 | 29 / 35 | 7674 |
| 4 | 1 | 73.6 | 95.9 | 27 / 35 | 7252 |
| 5 | 1 | 75.2 | 97.1 | 31 / 35 | 8356 |
| 6 | 1 | 73.4 | 93.0 | 23 / 35 | 7892 |
| 7 | 1 | 74.4 | 96.2 | 29 / 35 | 7762 |
| 8 | 1 | 74.0 | 95.2 | 27 / 35 | 7804 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 105 | 90% |
| lrem.Spectre 0.4.4 | 69 | 91% |
| shu.nitro.LENIN .T34 | 53 | 92% |
| js.PinBall 1.6 | 8 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 8 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 67% |
| gh.mini.GrubbmOne 1.0 | 2 | 100% |

Hadur died in 56 of 280 rounds, at a mean tick of 961. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 27 | 48% | 118 |
| shu.nitro.LENIN .T34 | 10 | 18% | 57 |
| lrem.Spectre 0.4.4 | 9 | 16% | 61 |
| fullsail.LaxativeTeaTwo 1.0 | 3 | 5% | 8 |
| js.PinBall 1.6 | 2 | 4% | 18 |
| jaybot.adv.bots.JayBot 2.0 | 2 | 4% | 13 |
| gh.mini.GrubbmOne 1.0 | 1 | 2% | 3 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 265 rounds): 201394 melee ticks, 64436 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 64 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 61830 sent, 55619 reached their opponent, 13571 virtual hits (24.4% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 239 over 8 battles (29.9 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 95.1 | 240 / 280 | 1.44 | 22.0% | 50692 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.0% | 240 |
| mk.Alpha 0.2.1 | 2.3 | 13.7% | 29 |
| EH.Eagle 1.0.6 | 2.9 | 11.7% | 5 |
| techdude.kombat.FlamingKombat 1.5 | 5.0 | 9.3% | 0 |
| throxbot.ThroxBot 0.1 | 5.5 | 8.8% | 2 |
| wee.Gem 1.8.4 | 5.8 | 8.7% | 3 |
| joe.ADinosaur 1.0 | 6.6 | 8.1% | 1 |
| sheldor.melee.nano.TestMelee 0.1 | 7.3 | 7.8% | 0 |
| caimano.Furia_Ceca 0.22 | 9.3 | 5.5% | 0 |
| cs.Grudge 1.0 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 92.7 | 30 / 35 | 6326 |
| 2 | 1 | 73.9 | 99.7 | 34 / 35 | 6687 |
| 3 | 1 | 72.3 | 91.4 | 26 / 35 | 6896 |
| 4 | 1 | 72.6 | 96.8 | 31 / 35 | 6022 |
| 5 | 1 | 73.4 | 96.8 | 32 / 35 | 7098 |
| 6 | 1 | 72.6 | 97.1 | 32 / 35 | 6193 |
| 7 | 1 | 72.3 | 95.6 | 29 / 35 | 6137 |
| 8 | 1 | 70.1 | 90.5 | 26 / 35 | 5333 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 146 | 93% |
| EH.Eagle 1.0.6 | 52 | 100% |
| throxbot.ThroxBot 0.1 | 18 | 94% |
| techdude.kombat.FlamingKombat 1.5 | 13 | 100% |
| wee.Gem 1.8.4 | 7 | 100% |
| joe.ADinosaur 1.0 | 6 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 5 | 100% |
| caimano.Furia_Ceca 0.22 | 4 | 100% |

Hadur died in 40 of 280 rounds, at a mean tick of 671. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 21 | 53% | 131 |
| joe.ADinosaur 1.0 | 5 | 13% | 13 |
| EH.Eagle 1.0.6 | 4 | 10% | 54 |
| sheldor.melee.nano.TestMelee 0.1 | 3 | 8% | 13 |
| throxbot.ThroxBot 0.1 | 2 | 5% | 27 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 5% | 24 |
| wee.Gem 1.8.4 | 2 | 5% | 13 |
| cs.Grudge 1.0 | 1 | 3% | 1 |
| caimano.Furia_Ceca 0.22 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 167342 melee ticks, 49859 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 40 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52330 sent, 46209 reached their opponent, 10569 virtual hits (22.9% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 237 over 8 battles (29.6 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 91.9 | 203 / 280 | 1.73 | 20.1% | 40872 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.1% | 203 |
| kid.test.NightFox .2 | 2.0 | 14.5% | 28 |
| uji.Antique 1.0 | 3.3 | 11.6% | 25 |
| pfvicm.Sobieski 7.2.3b | 4.4 | 10.2% | 3 |
| qohnil.blot.BlotBot 3.61 | 4.9 | 10.0% | 9 |
| amk.ChumbaWumba 0.3 | 5.8 | 8.6% | 7 |
| ahr.ice.Ice 1.0.2 | 6.9 | 7.8% | 4 |
| stelo.PianistNano 1.2 | 8.6 | 5.8% | 0 |
| matt.advanced.Katana 1.0 | 8.6 | 6.0% | 0 |
| stelo.Lifestealer 1.0 | 9.6 | 5.4% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 91.1 | 23 / 35 | 5162 |
| 2 | 1 | 70.8 | 92.4 | 29 / 35 | 5132 |
| 3 | 1 | 69.9 | 89.2 | 25 / 35 | 5310 |
| 4 | 1 | 70.3 | 94.3 | 28 / 35 | 4873 |
| 5 | 1 | 69.9 | 93.0 | 26 / 35 | 5080 |
| 6 | 1 | 70.5 | 93.3 | 25 / 35 | 5159 |
| 7 | 1 | 69.9 | 91.7 | 24 / 35 | 5198 |
| 8 | 1 | 69.4 | 90.5 | 23 / 35 | 4958 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 118 | 88% |
| uji.Antique 1.0 | 54 | 91% |
| pfvicm.Sobieski 7.2.3b | 16 | 94% |
| qohnil.blot.BlotBot 3.61 | 14 | 71% |
| amk.ChumbaWumba 0.3 | 13 | 92% |
| ahr.ice.Ice 1.0.2 | 11 | 82% |
| stelo.PianistNano 1.2 | 4 | 100% |

Hadur died in 77 of 280 rounds, at a mean tick of 662. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 23 | 30% | 67 |
| uji.Antique 1.0 | 18 | 23% | 74 |
| pfvicm.Sobieski 7.2.3b | 15 | 19% | 33 |
| amk.ChumbaWumba 0.3 | 8 | 10% | 24 |
| ahr.ice.Ice 1.0.2 | 7 | 9% | 24 |
| qohnil.blot.BlotBot 3.61 | 4 | 5% | 33 |
| stelo.PianistNano 1.2 | 1 | 1% | 6 |
| stelo.Lifestealer 1.0 | 1 | 1% | 4 |
| matt.advanced.Katana 1.0 | 0 | 0% | 10 |

Posture (Hadur's M records, 266 rounds): 165052 melee ticks, 45117 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 53838 sent, 47722 reached their opponent, 7806 virtual hits (16.4% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 224 over 8 battles (28.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 91.9 | 195 / 280 | 1.73 | 21.2% | 47016 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.2% | 195 |
| deewiant.Anomaly 0.2 | 2.4 | 14.6% | 37 |
| zyx.mega.YersiniaPestis 3.1 | 2.6 | 14.2% | 36 |
| myl.micro.Troodon 1.10 | 4.1 | 11.7% | 6 |
| jok.PheonixM 0.1.2 | 4.9 | 10.1% | 2 |
| ph.melee.ArcherME 0.3 | 6.0 | 8.6% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.3 | 6.2% | 0 |
| DBall.Anarchy 0.1 | 7.9 | 5.3% | 2 |
| ap.Frederick 1.1 | 9.1 | 4.3% | 2 |
| jangs.ns51 1.0 | 9.8 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 86.3 | 23 / 35 | 5847 |
| 2 | 1 | 72.9 | 94.9 | 28 / 35 | 5987 |
| 3 | 1 | 71.6 | 90.5 | 23 / 35 | 5803 |
| 4 | 1 | 71.9 | 91.4 | 25 / 35 | 5977 |
| 5 | 1 | 72.8 | 94.0 | 26 / 35 | 6092 |
| 6 | 1 | 72.5 | 95.9 | 26 / 35 | 5737 |
| 7 | 1 | 71.3 | 89.5 | 20 / 35 | 5676 |
| 8 | 1 | 72.1 | 93.0 | 24 / 35 | 5897 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 93 | 84% |
| zyx.mega.YersiniaPestis 3.1 | 82 | 84% |
| jok.PheonixM 0.1.2 | 24 | 100% |
| myl.micro.Troodon 1.10 | 23 | 91% |
| ap.Frederick 1.1 | 2 | 50% |
| jangs.ns51 1.0 | 2 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 956. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 38 | 45% | 112 |
| zyx.mega.YersiniaPestis 3.1 | 23 | 27% | 96 |
| myl.micro.Troodon 1.10 | 14 | 16% | 37 |
| jok.PheonixM 0.1.2 | 4 | 5% | 22 |
| ph.melee.ArcherME 0.3 | 3 | 4% | 5 |
| fullsail.TimbotNoPrediction 1.0 | 1 | 1% | 3 |
| DBall.Anarchy 0.1 | 1 | 1% | 2 |
| ap.Frederick 1.1 | 1 | 1% | 0 |
| jangs.ns51 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 265 rounds): 210910 melee ticks, 99882 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 47 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 65709 sent, 59730 reached their opponent, 9802 virtual hits (16.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 8 battles (24.6 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 83.7 | 136 / 280 | 2.30 | 20.3% | 41603 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.3% | 136 |
| darkcanuck.B26354 1.06 | 2.5 | 15.5% | 59 |
| stelo.PastFuture 2.3.2 | 3.1 | 14.3% | 24 |
| oog.melee.Capulet 1.2 | 3.4 | 14.2% | 42 |
| intruder.PrairieWolf 2.61 | 5.5 | 9.5% | 7 |
| tripphippy.Alice 1.1 | 6.0 | 8.7% | 6 |
| fowl3628800.LightningBolt 2.6.0 | 7.0 | 7.6% | 6 |
| ntc.Opposite 1.5 | 7.5 | 7.1% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 83.9 | 17 / 35 | 5263 |
| 2 | 1 | 68.0 | 81.1 | 15 / 35 | 5444 |
| 3 | 1 | 68.5 | 85.4 | 19 / 35 | 5200 |
| 4 | 1 | 69.2 | 85.4 | 18 / 35 | 5406 |
| 5 | 1 | 68.3 | 84.6 | 17 / 35 | 4995 |
| 6 | 1 | 69.0 | 86.1 | 21 / 35 | 5158 |
| 7 | 1 | 68.5 | 84.3 | 17 / 35 | 5323 |
| 8 | 1 | 66.3 | 78.9 | 12 / 35 | 4814 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 72 | 72% |
| stelo.PastFuture 2.3.2 | 43 | 77% |
| oog.melee.Capulet 1.2 | 36 | 75% |
| tripphippy.Alice 1.1 | 14 | 93% |
| intruder.PrairieWolf 2.61 | 8 | 75% |
| fowl3628800.LightningBolt 2.6.0 | 7 | 71% |

Hadur died in 144 of 280 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 46 | 32% | 97 |
| stelo.PastFuture 2.3.2 | 33 | 23% | 68 |
| oog.melee.Capulet 1.2 | 25 | 17% | 55 |
| tripphippy.Alice 1.1 | 13 | 9% | 22 |
| intruder.PrairieWolf 2.61 | 13 | 9% | 20 |
| fowl3628800.LightningBolt 2.6.0 | 8 | 6% | 10 |
| ntc.Opposite 1.5 | 6 | 4% | 8 |

Posture (Hadur's M records, 270 rounds): 210597 melee ticks, 62914 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (270 rounds): longest scan gap while four or more were alive 56 ticks (270 rounds over 8); rounds whose longest gap at any count was over 8: 270; robots dropped as dead without a death event: 0.

Targeting waves (270 rounds): 58910 sent, 53270 reached their opponent, 9391 virtual hits (17.6% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.4 | 85.0 | 136 / 280 | 2.35 | 18.4% | 40030 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.4 | 18.4% | 136 |
| abc.Shadow 3.84i | 1.6 | 17.1% | 91 |
| gh.mini.Griezel 0.2 | 3.0 | 12.9% | 37 |
| d414.nano.Quantum 1.0.0 | 4.4 | 11.2% | 5 |
| spinnercat.micro.Tyger 0.1 | 4.9 | 10.3% | 6 |
| gh.nano.Grofvuil 0.2 | 5.8 | 8.8% | 3 |
| timmit.nano.TimDog 0.33 | 7.0 | 6.9% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 8.6 | 5.1% | 0 |
| tlp.ThreeLeggedPig 1 | 9.0 | 4.7% | 1 |
| fm.mammillarias 1.3 | 9.4 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.5 | 86.0 | 19 / 35 | 4742 |
| 2 | 1 | 70.4 | 90.8 | 20 / 35 | 5316 |
| 3 | 1 | 69.7 | 87.9 | 21 / 35 | 5103 |
| 4 | 1 | 70.0 | 89.5 | 20 / 35 | 5452 |
| 5 | 2 | 65.1 | 75.2 | 15 / 35 | 4519 |
| 6 | 2 | 67.1 | 81.0 | 12 / 35 | 4914 |
| 7 | 2 | 67.5 | 82.9 | 12 / 35 | 4798 |
| 8 | 1 | 68.7 | 86.3 | 17 / 35 | 5186 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 99 | 69% |
| gh.mini.Griezel 0.2 | 48 | 77% |
| d414.nano.Quantum 1.0.0 | 17 | 82% |
| spinnercat.micro.Tyger 0.1 | 8 | 100% |
| timmit.nano.TimDog 0.33 | 6 | 100% |
| gh.nano.Grofvuil 0.2 | 2 | 100% |
| fm.mammillarias 1.3 | 1 | 100% |
| tlp.ThreeLeggedPig 1 | 1 | 0% |

Hadur died in 144 of 280 rounds, at a mean tick of 825. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 58 | 40% | 120 |
| gh.mini.Griezel 0.2 | 40 | 28% | 77 |
| d414.nano.Quantum 1.0.0 | 15 | 10% | 32 |
| spinnercat.micro.Tyger 0.1 | 11 | 8% | 18 |
| timmit.nano.TimDog 0.33 | 9 | 6% | 16 |
| gh.nano.Grofvuil 0.2 | 5 | 3% | 11 |
| tlp.ThreeLeggedPig 1 | 4 | 3% | 4 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 195455 melee ticks, 62674 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60550 sent, 54391 reached their opponent, 9371 virtual hits (17.2% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 283 over 8 battles (35.4 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 93.4 | 211 / 280 | 1.59 | 20.7% | 45982 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.7% | 211 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 14.4% | 42 |
| apc.botM 3.0 | 3.3 | 11.6% | 14 |
| lxx.ConceptA 0.8 | 4.0 | 10.5% | 3 |
| vjik.UnViolation 1.1 | 4.8 | 9.6% | 4 |
| bayen.UbaMicro 1.4 | 6.3 | 7.8% | 0 |
| panzer.Panzer 0.2 | 7.3 | 7.2% | 1 |
| yk.JahMicro 1.0 | 7.8 | 6.9% | 5 |
| conscience.Electron 1.3g | 9.0 | 6.1% | 0 |
| donjezza.Jezza 1.0 | 9.8 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 93.7 | 25 / 35 | 5788 |
| 2 | 1 | 71.5 | 94.3 | 26 / 35 | 6118 |
| 3 | 1 | 72.1 | 96.8 | 28 / 35 | 6054 |
| 4 | 1 | 69.5 | 87.9 | 25 / 35 | 5767 |
| 5 | 1 | 71.4 | 95.6 | 28 / 35 | 5599 |
| 6 | 1 | 70.6 | 93.3 | 26 / 35 | 5590 |
| 7 | 1 | 71.2 | 95.6 | 28 / 35 | 5644 |
| 8 | 1 | 69.5 | 90.2 | 25 / 35 | 5422 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 125 | 82% |
| apc.botM 3.0 | 47 | 83% |
| lxx.ConceptA 0.8 | 27 | 93% |
| vjik.UnViolation 1.1 | 14 | 93% |
| yk.JahMicro 1.0 | 9 | 89% |
| bayen.UbaMicro 1.4 | 9 | 100% |
| panzer.Panzer 0.2 | 9 | 100% |
| donjezza.Jezza 1.0 | 5 | 100% |

Hadur died in 69 of 280 rounds, at a mean tick of 735. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 31 | 45% | 120 |
| apc.botM 3.0 | 13 | 19% | 58 |
| lxx.ConceptA 0.8 | 13 | 19% | 33 |
| bayen.UbaMicro 1.4 | 5 | 7% | 15 |
| vjik.UnViolation 1.1 | 3 | 4% | 26 |
| yk.JahMicro 1.0 | 2 | 3% | 11 |
| donjezza.Jezza 1.0 | 1 | 1% | 5 |
| conscience.Electron 1.3g | 1 | 1% | 4 |
| panzer.Panzer 0.2 | 0 | 0% | 7 |

Posture (Hadur's M records, 264 rounds): 161218 melee ticks, 67592 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 48 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 52335 sent, 46272 reached their opponent, 9247 virtual hits (20.0% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 271 over 8 battles (33.9 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 91.6 | 196 / 280 | 1.76 | 21.0% | 47214 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.0% | 196 |
| maribo.Quester 0.3 | 2.0 | 15.3% | 39 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.0 | 12.9% | 26 |
| gre.svman4.Leonidas 1.3.2 | 4.5 | 10.3% | 8 |
| labg.Cataclysm 2.05 | 4.6 | 10.4% | 7 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.3 | 8.3% | 4 |
| baal.nano.N 1.42 | 6.6 | 8.3% | 0 |
| zyx.micro.Ant 1.1 | 8.5 | 5.2% | 0 |
| sanja.First 0.1 | 8.6 | 4.8% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.9 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 93.7 | 28 / 35 | 6074 |
| 2 | 1 | 72.5 | 94.3 | 26 / 35 | 6122 |
| 3 | 1 | 71.6 | 90.2 | 23 / 35 | 6056 |
| 4 | 1 | 72.4 | 93.0 | 23 / 35 | 6311 |
| 5 | 1 | 70.5 | 89.8 | 23 / 35 | 5418 |
| 6 | 1 | 71.2 | 90.8 | 23 / 35 | 5877 |
| 7 | 1 | 71.6 | 90.8 | 23 / 35 | 5945 |
| 8 | 1 | 70.9 | 90.2 | 27 / 35 | 5411 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 90 | 84% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 53 | 74% |
| gre.svman4.Leonidas 1.3.2 | 32 | 97% |
| labg.Cataclysm 2.05 | 31 | 94% |
| kinsen.melee.Angsaichmophobia 1.8c | 13 | 100% |
| baal.nano.N 1.42 | 6 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 85 of 280 rounds, at a mean tick of 955. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 24 | 28% | 94 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 20 | 24% | 66 |
| gre.svman4.Leonidas 1.3.2 | 14 | 16% | 37 |
| kinsen.melee.Angsaichmophobia 1.8c | 12 | 14% | 26 |
| labg.Cataclysm 2.05 | 10 | 12% | 36 |
| baal.nano.N 1.42 | 2 | 2% | 14 |
| zyx.micro.Ant 1.1 | 2 | 2% | 4 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 1% | 1 |
| sanja.First 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 265 rounds): 217026 melee ticks, 74095 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 72 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (265 rounds): longest scan gap while four or more were alive 72 ticks (265 rounds over 8); rounds whose longest gap at any count was over 8: 265; robots dropped as dead without a death event: 0.

Targeting waves (265 rounds): 66622 sent, 60571 reached their opponent, 9560 virtual hits (15.8% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 223 over 8 battles (27.9 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.0 | 91.5 | 181 / 280 | 1.76 | 20.9% | 52440 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.9% | 181 |
| kid.Gladiator .7.2 | 2.1 | 16.2% | 45 |
| stelo.Spread 0.9 | 2.9 | 15.1% | 41 |
| tcf.Reach 3 | 4.5 | 10.6% | 6 |
| jcs.Seth 1.8 | 4.6 | 10.7% | 9 |
| cli.Dancer 1.1 | 5.9 | 9.0% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 6.8% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 4.7% | 0 |
| sample.VelociRobot 1.0 | 9.1 | 3.5% | 0 |
| sample.RamFire 1.0 | 9.9 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 90.5 | 20 / 35 | 6468 |
| 2 | 1 | 72.1 | 92.4 | 24 / 35 | 6469 |
| 3 | 1 | 73.5 | 94.3 | 25 / 35 | 7093 |
| 4 | 1 | 71.8 | 91.7 | 23 / 35 | 6457 |
| 5 | 1 | 71.1 | 90.5 | 21 / 35 | 6106 |
| 6 | 1 | 72.1 | 91.4 | 21 / 35 | 6729 |
| 7 | 1 | 70.6 | 87.9 | 19 / 35 | 6094 |
| 8 | 1 | 73.2 | 93.3 | 28 / 35 | 7024 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.Gladiator .7.2 | 114 | 79% |
| stelo.Spread 0.9 | 67 | 81% |
| jcs.Seth 1.8 | 26 | 96% |
| tcf.Reach 3 | 9 | 89% |
| cli.Dancer 1.1 | 3 | 100% |
| ratosh.Wesco 1.4 | 1 | 100% |

Hadur died in 101 of 280 rounds, at a mean tick of 1002. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 40 | 40% | 99 |
| stelo.Spread 0.9 | 35 | 35% | 92 |
| tcf.Reach 3 | 10 | 10% | 23 |
| jcs.Seth 1.8 | 7 | 7% | 45 |
| cli.Dancer 1.1 | 4 | 4% | 11 |
| ratosh.Wesco 1.4 | 2 | 2% | 8 |
| amk.Punbot.Punbot 0.01 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 211914 melee ticks, 126298 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 33 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 62626 sent, 56728 reached their opponent, 9913 virtual hits (17.5% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 195 over 8 battles (24.4 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.9 | 85.4 | 108 / 280 | 2.31 | 17.9% | 38625 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.4 | 18.4% | 143 |
| hadur117.Hadur 3.27.1bb | 1.6 | 17.9% | 108 |
| gh.mini.Gruwel 0.9 | 3.1 | 12.7% | 16 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.4 | 11.6% | 12 |
| rz.HawkOnFire 0.1 | 4.5 | 11.3% | 2 |
| wit.Chuliath 1.0 | 6.4 | 6.7% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6.9 | 6.4% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.4 | 5.3% | 0 |
| stelo.MyAgileRobot 0.2 | 9.1 | 4.9% | 0 |
| dans.Cinnamon 1.2 | 9.3 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.4 | 87.9 | 14 / 35 | 4936 |
| 2 | 1 | 68.1 | 86.0 | 14 / 35 | 4857 |
| 3 | 2 | 66.2 | 82.2 | 11 / 35 | 4284 |
| 4 | 1 | 69.0 | 87.3 | 16 / 35 | 5115 |
| 5 | 2 | 66.2 | 79.7 | 10 / 35 | 4652 |
| 6 | 2 | 68.2 | 86.0 | 15 / 35 | 4782 |
| 7 | 1 | 69.0 | 90.2 | 15 / 35 | 4877 |
| 8 | 2 | 67.9 | 84.1 | 13 / 35 | 5122 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 132 | 44% |
| gh.mini.Gruwel 0.9 | 32 | 81% |
| dmh.robocode.robot.BlackDeath 9.2 | 17 | 82% |
| rz.HawkOnFire 0.1 | 9 | 89% |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 100% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 173 of 280 rounds, at a mean tick of 1101. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 100 | 58% | 160 |
| gh.mini.Gruwel 0.9 | 23 | 13% | 47 |
| dmh.robocode.robot.BlackDeath 9.2 | 20 | 12% | 32 |
| rz.HawkOnFire 0.1 | 16 | 9% | 21 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7 | 4% | 9 |
| wit.Chuliath 1.0 | 2 | 1% | 5 |
| stelo.MyAgileRobot 0.2 | 2 | 1% | 2 |
| dans.Cinnamon 1.2 | 1 | 1% | 2 |
| myl.nano.KomoriNinja 1.1 | 1 | 1% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 267 rounds): 186002 melee ticks, 157188 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 32 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 55232 sent, 48999 reached their opponent, 7986 virtual hits (16.3% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 297 over 8 battles (37.1 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.5 | 242 / 280 | 1.31 | 23.2% | 56936 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.2% | 242 |
| bzdp.Pansy 2.1 | 2.5 | 11.9% | 5 |
| alpha.RainingFire 1.0 | 2.6 | 12.4% | 15 |
| bvh.micro.Freya 0.3 | 4.4 | 10.8% | 7 |
| mz.Cork 0.1 | 5.4 | 10.1% | 3 |
| m3thos.Eva02 0.7.1 | 5.5 | 10.1% | 6 |
| bvh.mini.Fenrir 0.39 | 6.6 | 9.2% | 1 |
| dl.BetterWalls 1.0 | 8.0 | 5.4% | 1 |
| squidM.TentalceMeleeNano 1.1 | 9.3 | 3.7% | 0 |
| sample.MyFirstRobot 1.0 | 9.8 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.3 | 95.2 | 31 / 35 | 6726 |
| 2 | 1 | 74.3 | 98.7 | 32 / 35 | 7061 |
| 3 | 1 | 73.7 | 97.8 | 30 / 35 | 6888 |
| 4 | 1 | 74.4 | 97.1 | 29 / 35 | 7373 |
| 5 | 1 | 73.7 | 94.9 | 28 / 35 | 7239 |
| 6 | 1 | 73.4 | 93.3 | 29 / 35 | 7133 |
| 7 | 1 | 74.5 | 96.8 | 31 / 35 | 7243 |
| 8 | 1 | 74.7 | 98.1 | 32 / 35 | 7273 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 55 | 100% |
| bvh.micro.Freya 0.3 | 51 | 94% |
| alpha.RainingFire 1.0 | 49 | 92% |
| mz.Cork 0.1 | 48 | 98% |
| m3thos.Eva02 0.7.1 | 27 | 89% |
| bvh.mini.Fenrir 0.39 | 23 | 96% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 38 of 280 rounds, at a mean tick of 782. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 15 | 39% | 61 |
| mz.Cork 0.1 | 5 | 13% | 48 |
| m3thos.Eva02 0.7.1 | 5 | 13% | 44 |
| bvh.mini.Fenrir 0.39 | 5 | 13% | 25 |
| bzdp.Pansy 2.1 | 4 | 11% | 48 |
| bvh.micro.Freya 0.3 | 4 | 11% | 39 |
| dl.BetterWalls 1.0 | 0 | 0% | 7 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 4 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 266 rounds): 186363 melee ticks, 59359 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 52 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 51 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60884 sent, 54907 reached their opponent, 12035 virtual hits (21.9% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 357 over 8 battles (44.6 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 90.1 | 226 / 280 | 1.89 | 20.6% | 53344 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 20.6% | 226 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3.0 | 10.6% | 7 |
| EBBU.Sim2 1.02 | 3.8 | 9.8% | 4 |
| germ.TheMind .2 | 4.5 | 9.4% | 7 |
| agrach.Dalek 1.0 | 5.0 | 9.0% | 12 |
| stelo.UntouchableNano 1.3 | 6.6 | 8.7% | 8 |
| lmk.ACPFinal 0.1 | 6.9 | 8.4% | 6 |
| mb.Beast 0.1 | 7.3 | 8.3% | 7 |
| mn.nano.perceptual.Impact 1.3.0 | 7.6 | 8.1% | 1 |
| skm.Ryubot 1.0 | 9.4 | 7.0% | 2 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.2 | 86.3 | 28 / 35 | 6534 |
| 2 | 1 | 70.1 | 89.8 | 28 / 35 | 6737 |
| 3 | 1 | 70.2 | 92.7 | 30 / 35 | 6297 |
| 4 | 1 | 71.6 | 95.9 | 29 / 35 | 6946 |
| 5 | 1 | 71.5 | 93.7 | 29 / 35 | 7106 |
| 6 | 1 | 69.5 | 86.0 | 27 / 35 | 6753 |
| 7 | 1 | 68.5 | 86.0 | 26 / 35 | 6237 |
| 8 | 1 | 70.4 | 90.2 | 29 / 35 | 6734 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.UntouchableNano 1.3 | 46 | 87% |
| agrach.Dalek 1.0 | 40 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 32 | 97% |
| germ.TheMind .2 | 29 | 97% |
| EBBU.Sim2 1.02 | 26 | 100% |
| mb.Beast 0.1 | 21 | 100% |
| lmk.ACPFinal 0.1 | 19 | 100% |
| skm.Ryubot 1.0 | 16 | 100% |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 100% |

Hadur died in 54 of 280 rounds, at a mean tick of 389. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 13 | 24% | 24 |
| stelo.UntouchableNano 1.3 | 8 | 15% | 36 |
| lmk.ACPFinal 0.1 | 7 | 13% | 27 |
| agrach.Dalek 1.0 | 5 | 9% | 62 |
| com.syncleus.robocode.Dreadnaught 0.1 | 5 | 9% | 37 |
| EBBU.Sim2 1.02 | 5 | 9% | 34 |
| mb.Beast 0.1 | 5 | 9% | 27 |
| germ.TheMind .2 | 5 | 9% | 19 |
| skm.Ryubot 1.0 | 1 | 2% | 7 |

Posture (Hadur's M records, 266 rounds): 122322 melee ticks, 32820 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 56 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 39781 sent, 33913 reached their opponent, 10261 virtual hits (30.3% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 215 over 8 battles (26.9 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.9 | 207 / 280 | 1.55 | 21.4% | 50624 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.4% | 207 |
| justin.Mallais 14.0 | 2.0 | 15.2% | 35 |
| bvh.mini.Freya 0.55 | 3.0 | 12.9% | 15 |
| bts.mega.Gnarly 1.4 | 4.5 | 10.9% | 16 |
| cs.Wren 1.0 | 5.3 | 9.6% | 2 |
| kdf.KoulDestroyer 1.0 | 5.3 | 9.5% | 3 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.3 | 6.8% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.3 | 5.5% | 2 |
| matt.UnderDark3 2.4.34 | 8.5 | 4.8% | 0 |
| bzdp.BoxCar 2.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.5 | 23 / 35 | 5707 |
| 2 | 1 | 72.2 | 94.0 | 24 / 35 | 6533 |
| 3 | 1 | 71.2 | 90.8 | 23 / 35 | 5967 |
| 4 | 1 | 71.9 | 93.3 | 24 / 35 | 6349 |
| 5 | 1 | 72.1 | 94.9 | 28 / 35 | 6310 |
| 6 | 1 | 72.4 | 95.2 | 26 / 35 | 6330 |
| 7 | 1 | 72.9 | 94.9 | 28 / 35 | 6733 |
| 8 | 1 | 73.3 | 97.5 | 31 / 35 | 6695 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 131 | 89% |
| bvh.mini.Freya 0.55 | 40 | 80% |
| bts.mega.Gnarly 1.4 | 39 | 85% |
| kdf.KoulDestroyer 1.0 | 15 | 87% |
| cs.Wren 1.0 | 8 | 88% |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 100% |
| matt.UnderDark3 2.4.34 | 2 | 100% |

Hadur died in 74 of 280 rounds, at a mean tick of 819. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 30 | 41% | 129 |
| bvh.mini.Freya 0.55 | 16 | 22% | 41 |
| bts.mega.Gnarly 1.4 | 12 | 16% | 51 |
| kdf.KoulDestroyer 1.0 | 9 | 12% | 22 |
| cs.Wren 1.0 | 3 | 4% | 16 |
| kawigi.spare.SpareParts 0.7.6nosnd | 2 | 3% | 7 |
| davidalves.net.DuelistNanoMelee 1.01 | 1 | 1% | 6 |
| bzdp.BoxCar 2.0 | 1 | 1% | 2 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 4 |

Posture (Hadur's M records, 266 rounds): 182862 melee ticks, 58666 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 51 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 51 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 56355 sent, 49641 reached their opponent, 10890 virtual hits (21.9% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27.1bb against 8 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 232 over 8 battles (29.0 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.2 | 227 / 280 | 1.39 | 24.5% | 54544 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 24.5% | 227 |
| bvh.fry.Freya 0.82 | 2.0 | 15.8% | 12 |
| az.Ololobot 0.2.4 | 3.0 | 14.0% | 38 |
| winamp32.micro.MicroMacro 1.0 | 4.3 | 9.4% | 2 |
| gimp.GimpBot 0.1 | 5.0 | 8.9% | 0 |
| apollokidd.ApolloKidd 0.9 | 6.0 | 8.2% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.3 | 7.2% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 7.8 | 6.6% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.8 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 91.8 | 22 / 35 | 6054 |
| 2 | 1 | 73.2 | 95.7 | 29 / 35 | 6987 |
| 3 | 1 | 72.7 | 93.9 | 28 / 35 | 6791 |
| 4 | 1 | 72.7 | 95.0 | 30 / 35 | 6636 |
| 5 | 1 | 74.2 | 97.1 | 33 / 35 | 7336 |
| 6 | 1 | 73.1 | 96.1 | 31 / 35 | 6746 |
| 7 | 1 | 73.3 | 95.7 | 27 / 35 | 7066 |
| 8 | 1 | 73.0 | 96.1 | 27 / 35 | 6928 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| az.Ololobot 0.2.4 | 113 | 81% |
| bvh.fry.Freya 0.82 | 112 | 96% |
| winamp32.micro.MicroMacro 1.0 | 11 | 91% |
| gimp.GimpBot 0.1 | 8 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 6 | 83% |
| apollokidd.ApolloKidd 0.9 | 3 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 2 | 100% |

Hadur died in 53 of 280 rounds, at a mean tick of 1074. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 26 | 49% | 126 |
| bvh.fry.Freya 0.82 | 14 | 26% | 89 |
| winamp32.micro.MicroMacro 1.0 | 4 | 8% | 18 |
| stelo.SoRobotNanoMelee 1.2 | 4 | 8% | 9 |
| gimp.GimpBot 0.1 | 3 | 6% | 28 |
| apollokidd.ApolloKidd 0.9 | 1 | 2% | 3 |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 2% | 2 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 5 |

Posture (Hadur's M records, 264 rounds): 192775 melee ticks, 111310 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 126 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 126 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 54833 sent, 49304 reached their opponent, 9859 virtual hits (20.0% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 258 over 8 battles (32.3 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.7 | 93.5 | 212 / 280 | 1.58 | 21.8% | 51227 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 21.8% | 212 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.5% | 28 |
| kano.gamma.KanoGamma 1.8 | 3.1 | 12.1% | 15 |
| mz.AntiGrav 1.0 | 4.8 | 10.6% | 5 |
| Polkwane.SmashMelee 1.0 | 4.8 | 10.6% | 11 |
| stelo.Randomness 1.0 | 5.9 | 9.2% | 5 |
| alpha.BlackIce 1.0 | 6.5 | 8.8% | 4 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.2% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.5% | 0 |
| sample.Corners 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.9 | 26 / 35 | 6278 |
| 2 | 1 | 72.7 | 93.7 | 27 / 35 | 6315 |
| 3 | 1 | 71.8 | 89.8 | 24 / 35 | 6429 |
| 4 | 1 | 73.9 | 96.8 | 31 / 35 | 6617 |
| 5 | 1 | 71.8 | 92.1 | 24 / 35 | 6077 |
| 6 | 1 | 72.4 | 91.4 | 27 / 35 | 6522 |
| 7 | 1 | 73.1 | 94.6 | 28 / 35 | 6516 |
| 8 | 1 | 73.0 | 94.0 | 25 / 35 | 6473 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.mini.Coriantumr 1.1 | 99 | 90% |
| kano.gamma.KanoGamma 1.8 | 58 | 81% |
| mz.AntiGrav 1.0 | 25 | 92% |
| stelo.Randomness 1.0 | 22 | 95% |
| Polkwane.SmashMelee 1.0 | 16 | 100% |
| alpha.BlackIce 1.0 | 12 | 92% |
| amk.superstrike.SuperStrike 0.3 | 5 | 100% |

Hadur died in 68 of 280 rounds, at a mean tick of 863. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 22 | 32% | 82 |
| kawigi.mini.Coriantumr 1.1 | 20 | 29% | 76 |
| stelo.Randomness 1.0 | 10 | 15% | 42 |
| mz.AntiGrav 1.0 | 8 | 12% | 28 |
| Polkwane.SmashMelee 1.0 | 5 | 7% | 21 |
| alpha.BlackIce 1.0 | 2 | 3% | 16 |
| amk.superstrike.SuperStrike 0.3 | 1 | 1% | 10 |
| testantiswapgun.AntiSwap 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 264 rounds): 192014 melee ticks, 59065 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 98 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 98 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60160 sent, 53724 reached their opponent, 11192 virtual hits (20.8% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 197 over 8 battles (24.6 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.4 | 90.2 | 177 / 280 | 1.88 | 19.8% | 42577 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 19.8% | 177 |
| eem.EvBotNG v12.8 | 2.0 | 15.7% | 68 |
| ary.Swarm 1.1 | 3.4 | 12.8% | 9 |
| lessonz.robocode.Oz 0.5.0 | 3.9 | 12.2% | 12 |
| simonton.nano.MeleeSeed 1.8 | 4.8 | 10.8% | 11 |
| shrub.Silver v048 | 6.3 | 8.6% | 1 |
| zyx.nano.Ant 1.1 | 6.8 | 7.4% | 0 |
| jsal.Jsalbot 1.0 | 8.4 | 5.1% | 2 |
| stelo.Mirror 1.1 | 8.6 | 5.2% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.6 | 93.0 | 23 / 35 | 5608 |
| 2 | 1 | 71.2 | 91.7 | 22 / 35 | 5626 |
| 3 | 1 | 70.4 | 90.2 | 23 / 35 | 5070 |
| 4 | 1 | 69.9 | 87.9 | 20 / 35 | 5350 |
| 5 | 1 | 69.6 | 88.9 | 21 / 35 | 5024 |
| 6 | 1 | 68.4 | 86.0 | 18 / 35 | 4819 |
| 7 | 1 | 70.7 | 91.7 | 22 / 35 | 5353 |
| 8 | 1 | 71.7 | 92.4 | 28 / 35 | 5727 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 135 | 72% |
| lessonz.robocode.Oz 0.5.0 | 38 | 87% |
| ary.Swarm 1.1 | 34 | 91% |
| simonton.nano.MeleeSeed 1.8 | 11 | 91% |
| shrub.Silver v048 | 5 | 80% |
| stelo.Mirror 1.1 | 1 | 100% |
| zyx.nano.Ant 1.1 | 1 | 100% |

Hadur died in 103 of 280 rounds, at a mean tick of 970. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 53 | 51% | 145 |
| lessonz.robocode.Oz 0.5.0 | 19 | 18% | 42 |
| ary.Swarm 1.1 | 16 | 16% | 52 |
| simonton.nano.MeleeSeed 1.8 | 9 | 9% | 18 |
| shrub.Silver v048 | 3 | 3% | 9 |
| zyx.nano.Ant 1.1 | 2 | 2% | 6 |
| jsal.Jsalbot 1.0 | 1 | 1% | 4 |
| stelo.Mirror 1.1 | 0 | 0% | 2 |
| acogdev.alpha 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 267 rounds): 196544 melee ticks, 116020 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (267 rounds): longest scan gap while four or more were alive 48 ticks (267 rounds over 8); rounds whose longest gap at any count was over 8: 267; robots dropped as dead without a death event: 0.

Targeting waves (267 rounds): 61650 sent, 55292 reached their opponent, 8632 virtual hits (15.6% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 256 over 8 battles (32.0 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.5 | 244 / 280 | 1.32 | 23.3% | 61908 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.3% | 244 |
| wompi.Wallaby 5.1 | 2.1 | 14.6% | 26 |
| maribo.mini.MiniQuester 0.1 | 2.9 | 13.4% | 5 |
| ara.Shera 0.88 | 4.0 | 11.0% | 5 |
| amz.NanoClone 1.41 | 5.0 | 8.9% | 0 |
| dsw.StaticD 1.0 | 6.1 | 7.2% | 0 |
| maribo.IotaCT 1.1 | 7.6 | 6.0% | 0 |
| stelo.MirrorMicro 1.0 | 8.1 | 5.7% | 0 |
| mme.NikeEnhanced 2.0 | 8.8 | 5.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 9.4 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 75.0 | 98.1 | 33 / 35 | 8370 |
| 2 | 1 | 74.5 | 96.8 | 30 / 35 | 8057 |
| 3 | 1 | 74.3 | 96.8 | 30 / 35 | 7790 |
| 4 | 1 | 74.2 | 96.8 | 31 / 35 | 7713 |
| 5 | 1 | 73.4 | 94.3 | 29 / 35 | 7540 |
| 6 | 1 | 73.8 | 96.5 | 30 / 35 | 7625 |
| 7 | 1 | 73.2 | 95.2 | 30 / 35 | 7187 |
| 8 | 1 | 74.0 | 97.1 | 31 / 35 | 7626 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 150 | 95% |
| maribo.mini.MiniQuester 0.1 | 80 | 99% |
| ara.Shera 0.88 | 11 | 91% |
| dsw.StaticD 1.0 | 6 | 100% |
| stelo.MirrorMicro 1.0 | 2 | 100% |
| amz.NanoClone 1.41 | 2 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.1 | 2 | 100% |
| maribo.IotaCT 1.1 | 1 | 100% |

Hadur died in 36 of 280 rounds, at a mean tick of 872. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| wompi.Wallaby 5.1 | 18 | 50% | 122 |
| maribo.mini.MiniQuester 0.1 | 8 | 22% | 85 |
| ara.Shera 0.88 | 4 | 11% | 35 |
| amz.NanoClone 1.41 | 2 | 6% | 7 |
| dsw.StaticD 1.0 | 1 | 3% | 13 |
| stelo.MirrorMicro 1.0 | 1 | 3% | 6 |
| maribo.IotaCT 1.1 | 1 | 3% | 4 |
| mme.NikeEnhanced 2.0 | 1 | 3% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 264 rounds): 193731 melee ticks, 68954 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 41 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 60047 sent, 54030 reached their opponent, 12400 virtual hits (23.0% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 202 over 8 battles (25.3 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 85.0 | 102 / 280 | 2.35 | 18.4% | 43592 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.1 | 19.5% | 146 |
| hadur117.Hadur 3.27.1bb | 1.9 | 18.4% | 102 |
| brainfade.melee.Dusk 0.44 | 3.0 | 12.5% | 22 |
| dummy.micro.Sparrow 2.5 | 4.1 | 11.2% | 7 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.2% | 3 |
| Krabb.akim2.Akim2 1.1b | 5.9 | 9.2% | 0 |
| jab.DiamondStealer 5 | 7.5 | 7.6% | 0 |
| mz.NanoGod 2.02 | 7.5 | 7.5% | 2 |
| cvt.Firsty 1.0 | 9.0 | 3.5% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.2 | 85.1 | 14 / 35 | 5634 |
| 2 | 2 | 70.2 | 89.2 | 11 / 35 | 5397 |
| 3 | 2 | 69.0 | 83.5 | 13 / 35 | 5378 |
| 4 | 2 | 69.9 | 87.3 | 16 / 35 | 5303 |
| 5 | 2 | 69.2 | 84.1 | 11 / 35 | 5553 |
| 6 | 2 | 69.6 | 84.4 | 10 / 35 | 5592 |
| 7 | 2 | 67.9 | 79.7 | 8 / 35 | 5102 |
| 8 | 1 | 70.4 | 86.3 | 19 / 35 | 5633 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 128 | 46% |
| brainfade.melee.Dusk 0.44 | 37 | 76% |
| dummy.micro.Sparrow 2.5 | 10 | 70% |
| wcsv.melee.EngineerMelee 0.1 | 5 | 80% |
| mz.NanoGod 2.02 | 3 | 67% |
| Krabb.akim2.Akim2 1.1b | 2 | 100% |

Hadur died in 181 of 280 rounds, at a mean tick of 1524. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 106 | 59% | 161 |
| brainfade.melee.Dusk 0.44 | 30 | 17% | 60 |
| dummy.micro.Sparrow 2.5 | 20 | 11% | 26 |
| wcsv.melee.EngineerMelee 0.1 | 12 | 7% | 18 |
| mz.NanoGod 2.02 | 6 | 3% | 7 |
| Krabb.akim2.Akim2 1.1b | 2 | 1% | 4 |
| jab.DiamondStealer 5 | 2 | 1% | 2 |
| cvt.Firsty 1.0 | 1 | 1% | 1 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 266 rounds): 200637 melee ticks, 217933 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 34 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 60268 sent, 53940 reached their opponent, 9569 virtual hits (17.7% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 235 over 8 battles (29.4 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.0 | 233 / 280 | 1.36 | 23.1% | 58940 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 23.1% | 233 |
| stelo.Liblix 0.3.1 | 2.4 | 14.8% | 31 |
| tzu.TheArtOfWar 1.2 | 2.6 | 14.7% | 12 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.5% | 2 |
| disan.Chair 2.2.0 | 6.1 | 7.6% | 1 |
| stf.PanzerGeneral 0.1 | 6.4 | 7.5% | 0 |
| jwirde.Gort 2.0 | 6.6 | 7.0% | 0 |
| wompi.Quokka 1.6 | 6.9 | 6.9% | 1 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.4% | 0 |
| sample.Crazy 1.0 | 9.5 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 93.0 | 28 / 35 | 7122 |
| 2 | 1 | 73.7 | 93.7 | 27 / 35 | 7628 |
| 3 | 1 | 73.9 | 94.0 | 27 / 35 | 7552 |
| 4 | 1 | 74.2 | 97.8 | 30 / 35 | 7235 |
| 5 | 1 | 74.5 | 98.7 | 32 / 35 | 7579 |
| 6 | 1 | 74.5 | 97.5 | 31 / 35 | 7518 |
| 7 | 1 | 74.0 | 97.5 | 29 / 35 | 7189 |
| 8 | 1 | 73.6 | 96.2 | 29 / 35 | 7117 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tzu.TheArtOfWar 1.2 | 113 | 95% |
| stelo.Liblix 0.3.1 | 106 | 90% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 16 | 100% |
| stf.PanzerGeneral 0.1 | 7 | 100% |
| disan.Chair 2.2.0 | 6 | 83% |
| amk.jointstrike.JointStrike 0.2 | 1 | 100% |
| jwirde.Gort 2.0 | 1 | 100% |
| sample.Crazy 1.0 | 1 | 100% |

Hadur died in 47 of 280 rounds, at a mean tick of 864. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 23 | 49% | 129 |
| tzu.TheArtOfWar 1.2 | 15 | 32% | 93 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4 | 9% | 15 |
| stf.PanzerGeneral 0.1 | 1 | 2% | 11 |
| disan.Chair 2.2.0 | 1 | 2% | 11 |
| jwirde.Gort 2.0 | 1 | 2% | 9 |
| wompi.Quokka 1.6 | 1 | 2% | 7 |
| amk.jointstrike.JointStrike 0.2 | 1 | 2% | 3 |
| sample.Crazy 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 264 rounds): 192808 melee ticks, 60199 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (264 rounds): longest scan gap while four or more were alive 57 ticks (264 rounds over 8); rounds whose longest gap at any count was over 8: 264; robots dropped as dead without a death event: 0.

Targeting waves (264 rounds): 62787 sent, 56755 reached their opponent, 12451 virtual hits (21.9% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 291 over 8 battles (36.4 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.5 | 93.7 | 197 / 280 | 1.57 | 22.2% | 54588 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.0 | 22.2% | 197 |
| jje.BagPuss 1.2 | 2.0 | 12.8% | 14 |
| eem.IWillFireNoBullet v2.8 | 3.5 | 10.8% | 55 |
| myl.nano.Graviton 1.10 | 4.1 | 10.2% | 3 |
| sul.Lunar 1.1 | 5.3 | 9.5% | 4 |
| pez.mini.ChironexFleckeri 0.5 | 6.1 | 8.7% | 4 |
| fm.claire 1.7 | 6.8 | 8.5% | 2 |
| hvilela.HVilela 0.9 | 7.3 | 8.0% | 0 |
| wit.Deep7 2.0 | 9.0 | 5.6% | 3 |
| abud.ThirdRobo 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.9 | 24 / 35 | 7262 |
| 2 | 1 | 72.7 | 95.6 | 24 / 35 | 6734 |
| 3 | 1 | 71.2 | 91.7 | 22 / 35 | 6344 |
| 4 | 1 | 72.2 | 92.1 | 25 / 35 | 6549 |
| 5 | 1 | 71.5 | 91.4 | 21 / 35 | 6662 |
| 6 | 1 | 73.2 | 94.3 | 28 / 35 | 7047 |
| 7 | 1 | 72.7 | 94.0 | 27 / 35 | 6804 |
| 8 | 1 | 73.3 | 95.6 | 26 / 35 | 7186 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 80 | 61% |
| jje.BagPuss 1.2 | 67 | 84% |
| pez.mini.ChironexFleckeri 0.5 | 33 | 94% |
| myl.nano.Graviton 1.10 | 23 | 96% |
| sul.Lunar 1.1 | 22 | 95% |
| wit.Deep7 2.0 | 9 | 89% |
| fm.claire 1.7 | 6 | 100% |
| hvilela.HVilela 0.9 | 3 | 100% |
| abud.ThirdRobo 1.0 | 1 | 100% |

Hadur died in 86 of 280 rounds, at a mean tick of 1445. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 33 | 38% | 0 |
| jje.BagPuss 1.2 | 26 | 30% | 110 |
| fm.claire 1.7 | 8 | 9% | 28 |
| myl.nano.Graviton 1.10 | 7 | 8% | 37 |
| pez.mini.ChironexFleckeri 0.5 | 4 | 5% | 25 |
| sul.Lunar 1.1 | 3 | 3% | 42 |
| wit.Deep7 2.0 | 2 | 2% | 17 |
| hvilela.HVilela 0.9 | 1 | 1% | 16 |
| abud.ThirdRobo 1.0 | 0 | 0% | 3 |
2 death(s) with no robot to name.

Posture (Hadur's M records, 263 rounds): 235227 melee ticks, 94248 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (263 rounds): longest scan gap while four or more were alive 42 ticks (263 rounds over 8); rounds whose longest gap at any count was over 8: 263; robots dropped as dead without a death event: 1.

Targeting waves (263 rounds): 71306 sent, 65299 reached their opponent, 11108 virtual hits (17.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27.1bb against 9 opponents at once, 35 rounds per battle, 8 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 8. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 199 over 8 battles (24.9 per battle, most in one battle 30). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 8 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.8 | 87.0 | 124 / 280 | 2.17 | 18.4% | 41720 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1bb | 1.1 | 18.4% | 124 |
| kc.mini.Mirage 0.2 | 2.1 | 16.2% | 65 |
| rsalesc.melee.Medina 0.4.5 | 2.8 | 16.0% | 77 |
| mz.MicroSheep 1.0 | 4.3 | 10.4% | 4 |
| cx.Princess 1.0 | 5.5 | 9.3% | 6 |
| sadoner.killer 0.2 | 5.6 | 9.2% | 4 |
| arthord.NanoSatanMelee Beta | 6.6 | 7.5% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.3 | 5.6% | 0 |
| kurios.DOSexe .9a | 8.8 | 4.9% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 83.2 | 12 / 35 | 4816 |
| 2 | 2 | 67.0 | 82.9 | 9 / 35 | 4843 |
| 3 | 1 | 68.3 | 85.7 | 14 / 35 | 4868 |
| 4 | 1 | 70.8 | 90.8 | 22 / 35 | 5659 |
| 5 | 1 | 69.1 | 88.9 | 16 / 35 | 5262 |
| 6 | 1 | 69.6 | 88.3 | 18 / 35 | 5443 |
| 7 | 1 | 69.2 | 89.2 | 16 / 35 | 5318 |
| 8 | 1 | 69.3 | 87.0 | 17 / 35 | 5511 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 104 | 71% |
| rsalesc.melee.Medina 0.4.5 | 67 | 54% |
| cx.Princess 1.0 | 8 | 38% |
| mz.MicroSheep 1.0 | 6 | 67% |
| arthord.NanoSatanMelee Beta | 5 | 100% |
| sadoner.killer 0.2 | 2 | 100% |

Hadur died in 157 of 280 rounds, at a mean tick of 995. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 65 | 41% | 133 |
| rsalesc.melee.Medina 0.4.5 | 58 | 37% | 100 |
| sadoner.killer 0.2 | 11 | 7% | 13 |
| cx.Princess 1.0 | 9 | 6% | 11 |
| mz.MicroSheep 1.0 | 7 | 4% | 14 |
| arthord.NanoSatanMelee Beta | 6 | 4% | 7 |
| kurios.DOSexe .9a | 1 | 1% | 2 |

Posture (Hadur's M records, 266 rounds): 197397 melee ticks, 111688 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (266 rounds): longest scan gap while four or more were alive 41 ticks (266 rounds over 8); rounds whose longest gap at any count was over 8: 266; robots dropped as dead without a death event: 0.

Targeting waves (266 rounds): 55336 sent, 48966 reached their opponent, 7773 virtual hits (15.9% of those reached).

