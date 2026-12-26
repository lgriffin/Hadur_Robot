# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2674897. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 92.1 | 43 / 70 | 1.71 | 20.3% | 12657 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 20.3% | 43 |
| voidious.Diamond 1.8.28 | 2.0 | 18.1% | 22 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 10.7% | 0 |
| sgp.JollyNinja 3.53 | 3.5 | 11.1% | 4 |
| lorneswork.Predator 1.0 | 5.0 | 10.1% | 1 |
| mz.MicroGodMelee 1 | 6.5 | 9.1% | 0 |
| adt.Ar2 1.0 | 6.5 | 7.9% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.5% | 0 |
| mym.EdgeStalker 1.0 | 9.5 | 3.7% | 0 |
| skm.butterfly 1.0 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 92.7 | 24 / 35 | 6454 |
| 2 | 1 | 70.5 | 91.4 | 19 / 35 | 6203 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 46 | 70% |
| sgp.JollyNinja 3.53 | 8 | 63% |
| mz.MicroGodMelee 1 | 2 | 100% |
| lorneswork.Predator 1.0 | 2 | 50% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 100% |
| adt.Ar2 1.0 | 1 | 100% |

Hadur died in 27 of 70 rounds, at a mean tick of 1224. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 17 | 63% | 49 |
| sgp.JollyNinja 3.53 | 5 | 19% | 10 |
| lorneswork.Predator 1.0 | 2 | 7% | 2 |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 4% | 3 |
| adt.Ar2 1.0 | 1 | 4% | 3 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 4% | 2 |
| mz.MicroGodMelee 1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 47726 melee ticks, 92150 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14598 sent, 12966 reached their opponent, 2556 virtual hits (19.7% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2612181. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 48 over 2 battles (24.0 per battle, most in one battle 26). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 88.7 | 47 / 70 | 2.01 | 20.6% | 12459 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 20.6% | 47 |
| pulsar.PulsarMax 0.8.9 | 2.5 | 13.3% | 7 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2.5 | 13.0% | 8 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.1% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 9.7% | 1 |
| Noran.BitchingElk 0.054 | 6.5 | 8.3% | 6 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 8.2% | 1 |
| sch.Simone 0.3d | 7.0 | 7.6% | 0 |
| stelo.PatternRobot 1.0 | 9.0 | 4.8% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.9 | 89.5 | 22 / 35 | 6145 |
| 2 | 1 | 70.8 | 87.9 | 25 / 35 | 6314 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 17 | 76% |
| lrem.micro.SpikeSoldier 0.4 | 12 | 100% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 8 | 75% |
| com.cohesiva.robocode.ManOwaR 1.0 | 8 | 88% |
| Noran.BitchingElk 0.054 | 5 | 40% |
| sch.Simone 0.3d | 4 | 100% |
| fnc.bandit.Bandit 5.2.0 | 3 | 100% |

Hadur died in 24 of 70 rounds, at a mean tick of 925. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 5 | 21% | 19 |
| lrem.micro.SpikeSoldier 0.4 | 5 | 21% | 11 |
| Noran.BitchingElk 0.054 | 5 | 21% | 5 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 13% | 9 |
| fnc.bandit.Bandit 5.2.0 | 3 | 13% | 6 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 4% | 13 |
| fullsail.SweetTea 1.1 | 1 | 4% | 1 |
| stelo.PatternRobot 1.0 | 1 | 4% | 1 |
| sch.Simone 0.3d | 0 | 0% | 4 |

Posture (Hadur's M records, 70 rounds): 55691 melee ticks, 17929 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 508 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 176 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 18758 sent, 17163 reached their opponent, 3047 virtual hits (17.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=4067229. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 95.6 | 62 / 70 | 1.40 | 22.6% | 15539 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 22.6% | 62 |
| radnor.DoctorBob 1.42 | 2.5 | 13.6% | 3 |
| vuen.Cake 2.51 | 3.0 | 12.5% | 5 |
| kawigi.nano.Lib 1.0 | 3.5 | 11.5% | 0 |
| adt.Ar1 2.1 | 5.5 | 8.4% | 0 |
| urdos.URDOS 1.3 | 5.5 | 8.5% | 0 |
| oa.weak.FlyMk1 0.1 | 7.0 | 7.0% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 6.4% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.7% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 97.5 | 33 / 35 | 7613 |
| 2 | 1 | 73.0 | 93.7 | 29 / 35 | 7926 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 30 | 93% |
| radnor.DoctorBob 1.42 | 23 | 96% |
| kawigi.nano.Lib 1.0 | 6 | 100% |
| oa.weak.FlyMk1 0.1 | 3 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |
| adt.Ar1 2.1 | 1 | 100% |
| urdos.URDOS 1.3 | 1 | 100% |

Hadur died in 8 of 70 rounds, at a mean tick of 667. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 3 | 38% | 17 |
| vuen.Cake 2.51 | 2 | 25% | 27 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 25% | 2 |
| adt.Ar1 2.1 | 1 | 13% | 3 |
| kawigi.nano.Lib 1.0 | 0 | 0% | 10 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 7 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 1 |
| urdos.URDOS 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 41995 melee ticks, 13665 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 12363 sent, 10624 reached their opponent, 3178 virtual hits (29.9% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2905328. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 56 over 2 battles (28.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 90.0 | 30 / 70 | 1.90 | 20.3% | 13971 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.5 | 20.3% | 30 |
| aaa.r.ScalarR 0.005g.047 | 1.5 | 20.5% | 37 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.1% | 0 |
| TNT.TNT 0.99.1 | 4.0 | 10.9% | 2 |
| josago.Jorgito 0.16 | 5.0 | 8.8% | 1 |
| css.Delitioner 0.11 | 6.0 | 8.1% | 0 |
| tj.zombie1n 1.0.1 | 7.0 | 6.7% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 4.7% | 0 |
| spin.Bugstard 0.012b | 9.0 | 3.8% | 0 |
| sp.Nanos.Ember 1.1 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 91.1 | 16 / 35 | 7212 |
| 2 | 2 | 70.9 | 88.9 | 14 / 35 | 6759 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 43 | 35% |
| apc.LeeroyJenkins2 1.0 | 8 | 100% |
| TNT.TNT 0.99.1 | 7 | 71% |
| josago.Jorgito 0.16 | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 40 of 70 rounds, at a mean tick of 2314. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 73% | 48 |
| TNT.TNT 0.99.1 | 6 | 15% | 9 |
| josago.Jorgito 0.16 | 3 | 8% | 4 |
| apc.LeeroyJenkins2 1.0 | 1 | 3% | 6 |
| css.Delitioner 0.11 | 1 | 3% | 2 |
| tj.zombie1n 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 65639 melee ticks, 90482 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 64 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 64 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 19109 sent, 17481 reached their opponent, 2643 virtual hits (15.1% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3063938. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 47 over 2 battles (23.5 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.0 | 85.1 | 29 / 70 | 2.34 | 18.5% | 11104 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 18.5% | 29 |
| cb.fire.Firestarter 2.0f | 2.5 | 16.6% | 21 |
| justin.DemonicRage 3.4 | 2.5 | 16.5% | 15 |
| wompi.Numbat 2.1 | 4.0 | 12.6% | 4 |
| axeBots.HataMoto 3.09 | 5.5 | 8.7% | 1 |
| ms.Ares 0.19 | 5.5 | 8.7% | 0 |
| supersample.SuperBoxBot 1.0 | 7.5 | 5.3% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.5 | 5.2% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.3% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.9 | 80.6 | 12 / 35 | 5555 |
| 2 | 1 | 70.1 | 89.5 | 17 / 35 | 5549 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 20 | 65% |
| cb.fire.Firestarter 2.0f | 15 | 67% |
| wompi.Numbat 2.1 | 7 | 71% |
| axeBots.HataMoto 3.09 | 2 | 50% |

Hadur died in 41 of 70 rounds, at a mean tick of 1012. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 16 | 39% | 27 |
| cb.fire.Firestarter 2.0f | 14 | 34% | 25 |
| axeBots.HataMoto 3.09 | 5 | 12% | 7 |
| wompi.Numbat 2.1 | 3 | 7% | 7 |
| supersample.SuperBoxBot 1.0 | 1 | 2% | 2 |
| Queens_teamrobot.UltraRazor 1.0 | 1 | 2% | 1 |
| ms.Ares 0.19 | 1 | 2% | 1 |

Posture (Hadur's M records, 70 rounds): 52525 melee ticks, 39244 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 58 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15288 sent, 13658 reached their opponent, 2361 virtual hits (17.3% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3004281. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 43 over 2 battles (21.5 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.1 | 59 / 70 | 1.44 | 22.3% | 13443 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 22.3% | 59 |
| jekl.StoneGhost 0.7 | 2.0 | 14.0% | 3 |
| origin.SleepSiphon 1.7b | 3.0 | 12.4% | 5 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.5 | 10.8% | 1 |
| mld.Wisdom 1.0 | 4.5 | 10.7% | 1 |
| gg.Wolverine 2.0 | 6.0 | 7.8% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.3% | 1 |
| DBall.NUKE 0.1 | 8.0 | 6.4% | 0 |
| spinnercat.Omen 1.0 | 9.0 | 5.7% | 0 |
| sample.Fire 1.0 | 10.0 | 2.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.6 | 96.2 | 30 / 35 | 6959 |
| 2 | 1 | 72.5 | 94.0 | 29 / 35 | 6484 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 29 | 97% |
| origin.SleepSiphon 1.7b | 21 | 95% |
| pe.minimelee.SandboxMiniMelee 1.1 | 6 | 100% |
| gg.Wolverine 2.0 | 3 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 2 | 50% |
| DBall.NUKE 0.1 | 1 | 100% |

Hadur died in 11 of 70 rounds, at a mean tick of 759. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 4 | 36% | 20 |
| origin.SleepSiphon 1.7b | 3 | 27% | 21 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 18% | 5 |
| mld.Wisdom 1.0 | 1 | 9% | 9 |
| gg.Wolverine 2.0 | 1 | 9% | 4 |
| pe.minimelee.SandboxMiniMelee 1.1 | 0 | 0% | 6 |
| DBall.NUKE 0.1 | 0 | 0% | 4 |
| spinnercat.Omen 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 48139 melee ticks, 17244 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 31 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14626 sent, 13058 reached their opponent, 3093 virtual hits (23.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3324460. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.2 | 96.8 | 58 / 70 | 1.29 | 23.4% | 15987 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 23.4% | 58 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 16.9% | 9 |
| rtk.Tachikoma 1.0 | 3.0 | 15.4% | 3 |
| franzor.Lizt 1.3.1 | 4.5 | 10.4% | 0 |
| oog.melee.CapuletDroid 1.1 | 4.5 | 10.7% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.0 | 7.5% | 0 |
| exauge.GateKeeper 1.1.121g | 7.0 | 7.1% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.9% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 95.6 | 27 / 35 | 7654 |
| 2 | 1 | 75.8 | 98.1 | 31 / 35 | 8333 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 29 | 93% |
| rsalesc.melee.Monk 0.3.6c | 23 | 78% |
| franzor.Lizt 1.3.1 | 8 | 100% |
| oog.melee.CapuletDroid 1.1 | 5 | 100% |

Hadur died in 12 of 70 rounds, at a mean tick of 1566. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 8 | 67% | 30 |
| rtk.Tachikoma 1.0 | 3 | 25% | 28 |
| franzor.Lizt 1.3.1 | 1 | 8% | 3 |
| oog.melee.CapuletDroid 1.1 | 0 | 0% | 7 |
| drd.Dreadknoght 0.9 | 0 | 0% | 1 |
| lrem.micro.MoggFanatic 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 59682 melee ticks, 52899 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 17447 sent, 15844 reached their opponent, 3237 virtual hits (20.4% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3368008. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 21). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.6 | 94.4 | 54 / 70 | 1.50 | 21.3% | 11977 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 21.3% | 54 |
| Krabb.sliNk.Garm 0.9u | 2.5 | 12.5% | 4 |
| tm.Yuugao 1.0 | 2.5 | 12.7% | 7 |
| shrub.Vapour v159 | 4.0 | 11.6% | 4 |
| m3thos.Eva00 1.1 | 5.5 | 9.0% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 5.5 | 9.1% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 7.0 | 8.1% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 6.1% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.0 | 4.8% | 0 |
| SHAM.WOW 1.4 | 9.5 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 94.9 | 26 / 35 | 6015 |
| 2 | 1 | 71.8 | 94.0 | 28 / 35 | 5962 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 22 | 91% |
| Krabb.sliNk.Garm 0.9u | 12 | 83% |
| shrub.Vapour v159 | 11 | 64% |
| m3thos.Eva00 1.1 | 8 | 100% |
| com.spp.robocode.MostlyHarmless 010 | 5 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 844. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 5 | 31% | 20 |
| shrub.Vapour v159 | 4 | 25% | 14 |
| Krabb.sliNk.Garm 0.9u | 4 | 25% | 13 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 13% | 7 |
| qualidafial.MajorDick 1.0.1 | 1 | 6% | 1 |
| com.spp.robocode.MostlyHarmless 010 | 0 | 0% | 7 |
| m3thos.Eva00 1.1 | 0 | 0% | 6 |
| SHAM.WOW 1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 49329 melee ticks, 16092 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 71 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15568 sent, 13984 reached their opponent, 2622 virtual hits (18.8% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2909772. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 52 over 2 battles (26.0 per battle, most in one battle 33). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.6 | 81.3 | 31 / 70 | 2.69 | 17.3% | 8991 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.5 | 16.7% | 26 |
| hadur117.Hadur 3.27.1kq | 1.5 | 17.3% | 31 |
| kc.micro.Figment 1.0 | 3.0 | 12.8% | 7 |
| yagami.Tidus 0.11 | 4.0 | 10.5% | 0 |
| pedersen.Grishnakh 1.0 | 5.0 | 10.2% | 4 |
| mc2.enemy.Original 0.9 | 6.0 | 9.6% | 2 |
| dft.Calliope 5.6 | 7.0 | 8.0% | 0 |
| step.nanoPri 1.0 | 8.5 | 5.8% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.5 | 5.3% | 0 |
| rdm.Dueler 0.4x | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.2 | 81.0 | 13 / 35 | 4213 |
| 2 | 1 | 67.1 | 81.6 | 18 / 35 | 4778 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 20 | 45% |
| kc.micro.Figment 1.0 | 13 | 85% |
| pedersen.Grishnakh 1.0 | 4 | 75% |
| dft.Calliope 5.6 | 3 | 100% |
| yagami.Tidus 0.11 | 3 | 100% |
| mc2.enemy.Original 0.9 | 2 | 100% |

Hadur died in 39 of 70 rounds, at a mean tick of 756. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 14 | 36% | 27 |
| kc.micro.Figment 1.0 | 8 | 21% | 19 |
| mc2.enemy.Original 0.9 | 5 | 13% | 7 |
| pedersen.Grishnakh 1.0 | 5 | 13% | 6 |
| yagami.Tidus 0.11 | 3 | 8% | 4 |
| dft.Calliope 5.6 | 1 | 3% | 3 |
| step.nanoPri 1.0 | 1 | 3% | 1 |
| rdm.Dueler 0.4x | 1 | 3% | 1 |
| robar.nano.Assertive_Melee 0.2 | 1 | 3% | 1 |

Posture (Hadur's M records, 70 rounds): 50626 melee ticks, 18568 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 33 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15510 sent, 14029 reached their opponent, 2183 virtual hits (15.6% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2828302. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 61 over 2 battles (30.5 per battle, most in one battle 32). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 94.6 | 56 / 70 | 1.49 | 21.5% | 13198 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 21.5% | 56 |
| DTF.Kludgy 1.2b | 2.0 | 14.7% | 8 |
| ne.Chimera 1.2 | 3.5 | 12.5% | 3 |
| ejb.Polaris 1.0.1 | 3.5 | 12.2% | 1 |
| tvv.micro.Antares 1.1.1 | 5.5 | 10.2% | 1 |
| vStar.RAFzilla 2.15 | 5.5 | 10.2% | 1 |
| sam.Samspin 1.0 | 7.5 | 5.0% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.5 | 4.6% | 0 |
| kurios.DOSexe .9b | 9.0 | 4.6% | 0 |
| donjezza.Muncho 1.0 | 9.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.9 | 93.3 | 27 / 35 | 6482 |
| 2 | 1 | 72.6 | 95.9 | 29 / 35 | 6716 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 25 | 80% |
| ne.Chimera 1.2 | 13 | 100% |
| ejb.Polaris 1.0.1 | 11 | 91% |
| vStar.RAFzilla 2.15 | 6 | 100% |
| tvv.micro.Antares 1.1.1 | 6 | 100% |
| kurios.DOSexe .9b | 1 | 100% |

Hadur died in 14 of 70 rounds, at a mean tick of 781. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 10 | 71% | 24 |
| ejb.Polaris 1.0.1 | 2 | 14% | 14 |
| ne.Chimera 1.2 | 1 | 7% | 14 |
| kurios.DOSexe .9b | 1 | 7% | 3 |
| vStar.RAFzilla 2.15 | 0 | 0% | 9 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 5 |

Posture (Hadur's M records, 70 rounds): 47589 melee ticks, 16836 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 24 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14982 sent, 13326 reached their opponent, 2669 virtual hits (20.0% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=4214792. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 18 over 2 battles (9.0 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 80.3 | 34 / 70 | 2.77 | 17.5% | 9743 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 17.5% | 34 |
| cx.mini.Nimrod 0.55 | 2.5 | 13.9% | 7 |
| rz.Aleph 0.34 | 2.5 | 15.2% | 14 |
| djc.DynaBot 0.1.1 | 4.0 | 11.3% | 7 |
| rdt199.Warlord 0.73 | 5.0 | 10.0% | 4 |
| br2.MobyDickBot 1.6 | 6.0 | 7.9% | 2 |
| KiraNL.Chupacabra 0.4 | 7.5 | 7.0% | 0 |
| uji.YellohFellah 1.0 | 7.5 | 6.5% | 2 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.8% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.1 | 77.8 | 15 / 35 | 4921 |
| 2 | 1 | 67.5 | 82.9 | 19 / 35 | 4822 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 15 | 80% |
| cx.mini.Nimrod 0.55 | 12 | 83% |
| rdt199.Warlord 0.73 | 6 | 83% |
| djc.DynaBot 0.1.1 | 4 | 75% |
| br2.MobyDickBot 1.6 | 3 | 100% |
| uji.YellohFellah 1.0 | 1 | 100% |

Hadur died in 36 of 70 rounds, at a mean tick of 722. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 11 | 31% | 24 |
| rdt199.Warlord 0.73 | 8 | 22% | 13 |
| djc.DynaBot 0.1.1 | 7 | 19% | 9 |
| cx.mini.Nimrod 0.55 | 6 | 17% | 15 |
| uji.YellohFellah 1.0 | 1 | 3% | 3 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 3 |
| br2.MobyDickBot 1.6 | 1 | 3% | 2 |
| stelo.MirrorNano 1.3 | 1 | 3% | 1 |

Posture (Hadur's M records, 70 rounds): 49086 melee ticks, 13797 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 57 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15534 sent, 13906 reached their opponent, 2039 virtual hits (14.7% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1kq against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2694336. Host: Intel(R) Xeon(R) Processor @ 2.30GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 46 over 2 battles (23.0 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 89.2 | 49 / 70 | 1.97 | 19.9% | 10039 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1kq | 1.0 | 19.9% | 49 |
| bts.wiki.RipCurl 0.9b | 2.0 | 13.8% | 7 |
| nat.PallasHawk 1.0 | 3.0 | 12.7% | 9 |
| darkcanuck.Leon 1.01 | 4.0 | 11.1% | 2 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.1% | 2 |
| jrm.Test0 1.0 | 6.0 | 8.3% | 1 |
| cs.sheldor.Talon 1.1 | 7.0 | 6.9% | 0 |
| jp.Perpy 16.0 | 8.0 | 6.4% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 5.7% | 0 |
| stuff.Vlad 0.1 | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.0 | 83.8 | 21 / 35 | 4777 |
| 2 | 1 | 71.5 | 94.6 | 28 / 35 | 5262 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 18 | 83% |
| nat.PallasHawk 1.0 | 15 | 93% |
| darkcanuck.Leon 1.01 | 8 | 88% |
| brainfade.melee.Genghis 0.36 | 7 | 100% |
| jrm.Test0 1.0 | 4 | 100% |
| jp.Perpy 16.0 | 1 | 100% |
| cs.sheldor.Talon 1.1 | 1 | 100% |

Hadur died in 21 of 70 rounds, at a mean tick of 628. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 5 | 24% | 19 |
| jrm.Test0 1.0 | 4 | 19% | 8 |
| nat.PallasHawk 1.0 | 3 | 14% | 16 |
| brainfade.melee.Genghis 0.36 | 3 | 14% | 7 |
| darkcanuck.Leon 1.01 | 2 | 10% | 11 |
| jaybot.bots.Oddball 4.0 | 2 | 10% | 5 |
| stuff.Vlad 0.1 | 1 | 5% | 3 |
| cs.sheldor.Talon 1.1 | 1 | 5% | 1 |

Posture (Hadur's M records, 70 rounds): 43767 melee ticks, 10678 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14272 sent, 12687 reached their opponent, 2310 virtual hits (18.2% of those reached).

