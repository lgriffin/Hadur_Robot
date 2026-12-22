# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3227679. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 20). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 81.7 | 10 / 40 | 2.65 | 16.2% | 5090 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.8% | 16 |
| hadur117.Hadur 3.27aa | 2.5 | 16.2% | 10 |
| voidious.Diamond 1.8.28 | 2.5 | 16.5% | 12 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.5 | 10.2% | 1 |
| sgp.JollyNinja 3.53 | 5.0 | 9.6% | 0 |
| lorneswork.Predator 1.0 | 5.5 | 8.7% | 0 |
| adt.Ar2 1.0 | 7.0 | 7.8% | 0 |
| mz.MicroGodMelee 1 | 8.0 | 6.5% | 1 |
| skm.butterfly 1.0 | 9.5 | 3.1% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.9 | 84.4 | 5 / 20 | 2717 |
| 2 | 3 | 64.8 | 78.9 | 5 / 20 | 2373 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 47% |
| voidious.Diamond 1.8.28 | 6 | 17% |
| simonton.nano.WeekendObsession_Melee 1.0 | 1 | 0% |
| sgp.JollyNinja 3.53 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1738. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 40% | 20 |
| voidious.Diamond 1.8.28 | 11 | 37% | 12 |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 7% | 2 |
| lorneswork.Predator 1.0 | 2 | 7% | 2 |
| sgp.JollyNinja 3.53 | 1 | 3% | 2 |
| mz.MicroGodMelee 1 | 1 | 3% | 1 |
| adt.Ar2 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 29439 melee ticks, 47767 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 44 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8625 sent, 7566 reached their opponent, 1171 virtual hits (15.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3128828. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 37 over 2 battles (18.5 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.7 | 82.5 | 9 / 40 | 2.58 | 17.0% | 5319 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.1% | 24 |
| hadur117.Hadur 3.27aa | 2.0 | 17.0% | 9 |
| pulsar.PulsarMax 0.8.9 | 3.0 | 11.7% | 5 |
| lrem.micro.SpikeSoldier 0.4 | 4.5 | 10.3% | 1 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5.5 | 8.9% | 0 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.5 | 8.9% | 1 |
| Noran.BitchingElk 0.054 | 6.5 | 8.4% | 0 |
| fnc.bandit.Bandit 5.2.0 | 8.0 | 6.3% | 0 |
| sch.Simone 0.3d | 9.0 | 5.7% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 83.3 | 3 / 20 | 2614 |
| 2 | 2 | 66.7 | 81.7 | 6 / 20 | 2705 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 18 | 11% |
| pulsar.PulsarMax 0.8.9 | 6 | 67% |
| sch.Simone 0.3d | 1 | 100% |
| Noran.BitchingElk 0.054 | 1 | 100% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1433. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 16 | 52% | 19 |
| pulsar.PulsarMax 0.8.9 | 5 | 16% | 8 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5 | 16% | 7 |
| fnc.bandit.Bandit 5.2.0 | 2 | 6% | 2 |
| lrem.micro.SpikeSoldier 0.4 | 2 | 6% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 3% | 1 |
| sch.Simone 0.3d | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 32274 melee ticks, 25817 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 21 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 21 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 11010 sent, 10081 reached their opponent, 1425 virtual hits (14.1% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3058608. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.5 | 87.8 | 9 / 40 | 2.10 | 17.2% | 5524 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 22.1% | 29 |
| hadur117.Hadur 3.27aa | 2.0 | 17.2% | 9 |
| radnor.DoctorBob 1.42 | 3.5 | 12.6% | 0 |
| kawigi.nano.Lib 1.0 | 4.0 | 10.6% | 1 |
| vuen.Cake 2.51 | 4.5 | 10.8% | 1 |
| oa.weak.FlyMk1 0.1 | 7.0 | 6.3% | 0 |
| urdos.URDOS 1.3 | 7.5 | 5.4% | 0 |
| adt.Ar1 2.1 | 7.5 | 5.7% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 8.0 | 5.4% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.9 | 85.0 | 4 / 20 | 2783 |
| 2 | 2 | 68.0 | 90.6 | 5 / 20 | 2741 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 32 | 25% |
| radnor.DoctorBob 1.42 | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 2938. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 84% | 34 |
| radnor.DoctorBob 1.42 | 3 | 10% | 4 |
| kawigi.nano.Lib 1.0 | 2 | 6% | 2 |

Posture (Hadur's M records, 40 rounds): 27798 melee ticks, 94819 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 44 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 44 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7995 sent, 6979 reached their opponent, 1347 virtual hits (19.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=4143647. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 12 over 2 battles (6.0 per battle, most in one battle 7). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.4 | 75.8 | 5 / 40 | 3.18 | 14.6% | 4181 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.5% | 12 |
| cb.fire.Firestarter 2.0f | 2.5 | 15.9% | 12 |
| hadur117.Hadur 3.27aa | 3.0 | 14.6% | 5 |
| justin.DemonicRage 3.4 | 3.5 | 13.8% | 7 |
| wompi.Numbat 2.1 | 5.0 | 11.0% | 1 |
| axeBots.HataMoto 3.09 | 6.0 | 8.3% | 2 |
| ms.Ares 0.19 | 7.0 | 7.5% | 1 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.6% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 9.0 | 3.4% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.0 | 80.6 | 3 / 20 | 2258 |
| 2 | 4 | 61.7 | 71.1 | 2 / 20 | 1923 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 7 | 43% |
| axeBots.HataMoto 3.09 | 2 | 0% |
| justin.DemonicRage 3.4 | 2 | 100% |
| cb.fire.Firestarter 2.0f | 1 | 0% |

Hadur died in 35 of 40 rounds, at a mean tick of 957. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 37% | 17 |
| justin.DemonicRage 3.4 | 8 | 23% | 9 |
| cb.fire.Firestarter 2.0f | 7 | 20% | 7 |
| wompi.Numbat 2.1 | 4 | 11% | 4 |
| axeBots.HataMoto 3.09 | 3 | 9% | 3 |

Posture (Hadur's M records, 40 rounds): 30812 melee ticks, 12149 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 34 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9255 sent, 8253 reached their opponent, 1178 virtual hits (14.3% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3064833. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 15 over 2 battles (7.5 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.9 | 81.1 | 10 / 40 | 2.70 | 16.3% | 4710 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.0% | 28 |
| hadur117.Hadur 3.27aa | 2.0 | 16.3% | 10 |
| jekl.StoneGhost 0.7 | 3.0 | 12.4% | 1 |
| origin.SleepSiphon 1.7b | 4.0 | 11.4% | 1 |
| mld.Wisdom 1.0 | 5.0 | 9.6% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 6.0 | 8.9% | 0 |
| gg.Wolverine 2.0 | 7.0 | 7.2% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 8.5 | 5.3% | 0 |
| DBall.NUKE 0.1 | 8.5 | 4.6% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.9 | 81.7 | 3 / 20 | 2449 |
| 2 | 2 | 66.0 | 80.6 | 7 / 20 | 2261 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 35% |
| ers.nano.hawk.HawkLA 3.0m | 2 | 100% |
| origin.SleepSiphon 1.7b | 1 | 0% |
| jekl.StoneGhost 0.7 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1115. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 63% | 26 |
| origin.SleepSiphon 1.7b | 5 | 17% | 5 |
| mld.Wisdom 1.0 | 2 | 7% | 2 |
| jekl.StoneGhost 0.7 | 2 | 7% | 2 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 3% | 3 |
| gg.Wolverine 2.0 | 1 | 3% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 39 rounds): 26902 melee ticks, 31743 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 27 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (39 rounds): longest scan gap while four or more were alive 27 ticks (39 rounds over 8); rounds whose longest gap at any count was over 8: 39; robots dropped as dead without a death event: 0.

Targeting waves (39 rounds): 8230 sent, 7326 reached their opponent, 1148 virtual hits (15.7% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3097699. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 19). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 90.3 | 13 / 40 | 1.88 | 18.7% | 5967 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.5% | 23 |
| hadur117.Hadur 3.27aa | 2.0 | 18.7% | 13 |
| rsalesc.melee.Monk 0.3.6c | 3.5 | 13.2% | 1 |
| rtk.Tachikoma 1.0 | 3.5 | 12.8% | 1 |
| franzor.Lizt 1.3.1 | 5.5 | 9.2% | 2 |
| oog.melee.CapuletDroid 1.1 | 5.5 | 9.0% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 7.3% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 6.0% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 2.6% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.9 | 90.6 | 5 / 20 | 2946 |
| 2 | 2 | 70.5 | 90.0 | 8 / 20 | 3021 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 26% |
| rtk.Tachikoma 1.0 | 6 | 83% |
| rsalesc.melee.Monk 0.3.6c | 3 | 67% |
| franzor.Lizt 1.3.1 | 1 | 0% |

Hadur died in 27 of 40 rounds, at a mean tick of 1868. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 70% | 28 |
| rsalesc.melee.Monk 0.3.6c | 4 | 15% | 5 |
| rtk.Tachikoma 1.0 | 2 | 7% | 6 |
| franzor.Lizt 1.3.1 | 2 | 7% | 1 |

Posture (Hadur's M records, 40 rounds): 35675 melee ticks, 44196 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 17 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 17 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9743 sent, 8769 reached their opponent, 1292 virtual hits (14.7% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3710058. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 27 over 2 battles (13.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 89.2 | 15 / 40 | 1.98 | 18.0% | 5009 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.9% | 21 |
| hadur117.Hadur 3.27aa | 2.0 | 18.0% | 15 |
| tm.Yuugao 1.0 | 3.0 | 12.3% | 3 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.8% | 1 |
| shrub.Vapour v159 | 5.0 | 9.8% | 0 |
| m3thos.Eva00 1.1 | 6.0 | 7.8% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.0 | 7.3% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 6.0% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 8.5 | 6.1% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.0 | 90.0 | 7 / 20 | 2488 |
| 2 | 2 | 68.0 | 88.3 | 8 / 20 | 2521 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 30% |
| Krabb.sliNk.Garm 0.9u | 6 | 83% |
| tm.Yuugao 1.0 | 2 | 100% |

Hadur died in 25 of 40 rounds, at a mean tick of 1716. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 20 | 80% | 29 |
| shrub.Vapour v159 | 2 | 8% | 2 |
| tm.Yuugao 1.0 | 1 | 4% | 4 |
| Krabb.sliNk.Garm 0.9u | 1 | 4% | 4 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 29222 melee ticks, 47109 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 34 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9302 sent, 8302 reached their opponent, 1156 virtual hits (13.9% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3365509. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.3 | 67.2 | 5 / 40 | 3.95 | 13.6% | 4126 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.4% | 27 |
| kc.micro.Figment 1.0 | 2.5 | 14.7% | 1 |
| positive.Portia 1.26e | 2.5 | 15.2% | 7 |
| hadur117.Hadur 3.27aa | 4.0 | 13.6% | 5 |
| mc2.enemy.Original 0.9 | 5.0 | 9.0% | 0 |
| dft.Calliope 5.6 | 6.5 | 7.5% | 0 |
| yagami.Tidus 0.11 | 6.5 | 8.2% | 0 |
| step.nanoPri 1.0 | 8.5 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 8.5 | 5.3% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 62.2 | 66.1 | 3 / 20 | 2052 |
| 2 | 4 | 62.5 | 68.3 | 2 / 20 | 2074 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 0% |
| kc.micro.Figment 1.0 | 3 | 100% |
| positive.Portia 1.26e | 3 | 67% |

Hadur died in 35 of 40 rounds, at a mean tick of 1224. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 37% | 13 |
| positive.Portia 1.26e | 7 | 20% | 8 |
| kc.micro.Figment 1.0 | 6 | 17% | 10 |
| mc2.enemy.Original 0.9 | 4 | 11% | 4 |
| robar.nano.Assertive_Melee 0.2 | 3 | 9% | 3 |
| yagami.Tidus 0.11 | 2 | 6% | 2 |

Posture (Hadur's M records, 40 rounds): 27850 melee ticks, 21259 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 62 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8878 sent, 7975 reached their opponent, 1150 virtual hits (14.4% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3085806. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 25 over 2 battles (12.5 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 87.8 | 11 / 40 | 2.10 | 17.6% | 5686 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.9% | 28 |
| hadur117.Hadur 3.27aa | 2.0 | 17.6% | 11 |
| DTF.Kludgy 1.2b | 3.5 | 11.5% | 2 |
| ejb.Polaris 1.0.1 | 3.5 | 10.8% | 0 |
| ne.Chimera 1.2 | 5.5 | 9.7% | 0 |
| vStar.RAFzilla 2.15 | 5.5 | 9.2% | 0 |
| tvv.micro.Antares 1.1.1 | 7.0 | 7.8% | 0 |
| sam.Samspin 1.0 | 8.5 | 4.7% | 0 |
| kurios.DOSexe .9b | 8.5 | 4.7% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 68.2 | 88.3 | 7 / 20 | 2802 |
| 2 | 2 | 67.5 | 87.2 | 4 / 20 | 2884 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 28% |
| DTF.Kludgy 1.2b | 3 | 33% |
| ne.Chimera 1.2 | 1 | 100% |
| ejb.Polaris 1.0.1 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 2127. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 70% | 30 |
| DTF.Kludgy 1.2b | 3 | 10% | 4 |
| ejb.Polaris 1.0.1 | 2 | 7% | 3 |
| ne.Chimera 1.2 | 2 | 7% | 2 |
| sam.Samspin 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 29144 melee ticks, 55898 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 35 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 35 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8885 sent, 7892 reached their opponent, 1204 virtual hits (15.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3927550. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 22 over 2 battles (11.0 per battle, most in one battle 12). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.9 | 77.8 | 7 / 40 | 3.00 | 15.3% | 4090 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.6% | 26 |
| hadur117.Hadur 3.27aa | 2.5 | 15.3% | 7 |
| rz.Aleph 0.34 | 2.5 | 14.0% | 2 |
| cx.mini.Nimrod 0.55 | 4.5 | 10.4% | 2 |
| djc.DynaBot 0.1.1 | 4.5 | 10.2% | 0 |
| br2.MobyDickBot 1.6 | 6.0 | 8.3% | 2 |
| rdt199.Warlord 0.73 | 7.5 | 6.3% | 0 |
| uji.YellohFellah 1.0 | 8.0 | 6.5% | 1 |
| KiraNL.Chupacabra 0.4 | 8.5 | 6.1% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.2 | 81.7 | 5 / 20 | 2154 |
| 2 | 3 | 62.5 | 73.9 | 2 / 20 | 1936 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 25% |
| br2.MobyDickBot 1.6 | 3 | 67% |
| rz.Aleph 0.34 | 2 | 50% |
| cx.mini.Nimrod 0.55 | 1 | 100% |

Hadur died in 33 of 40 rounds, at a mean tick of 1037. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 52% | 20 |
| rz.Aleph 0.34 | 4 | 12% | 5 |
| cx.mini.Nimrod 0.55 | 4 | 12% | 5 |
| djc.DynaBot 0.1.1 | 4 | 12% | 4 |
| br2.MobyDickBot 1.6 | 2 | 6% | 3 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 1 |
| stelo.MirrorNano 1.3 | 1 | 3% | 1 |
| uji.YellohFellah 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 31183 melee ticks, 15216 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 23 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10052 sent, 9046 reached their opponent, 1122 virtual hits (12.4% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3216801. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 33 over 2 battles (16.5 per battle, most in one battle 24). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.0 | 81.9 | 6 / 40 | 2.63 | 15.5% | 3678 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 19.7% | 30 |
| hadur117.Hadur 3.27aa | 2.0 | 15.5% | 6 |
| bts.wiki.RipCurl 0.9b | 4.0 | 11.5% | 1 |
| nat.PallasHawk 1.0 | 4.0 | 10.7% | 2 |
| darkcanuck.Leon 1.01 | 4.0 | 10.7% | 1 |
| brainfade.melee.Genghis 0.36 | 6.0 | 9.2% | 0 |
| jrm.Test0 1.0 | 7.0 | 8.2% | 0 |
| stuff.Vlad 0.1 | 8.5 | 5.1% | 0 |
| cs.sheldor.Talon 1.1 | 8.5 | 5.2% | 0 |
| jp.Perpy 16.0 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.0 | 85.6 | 2 / 20 | 1925 |
| 2 | 2 | 63.1 | 78.3 | 4 / 20 | 1753 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 9% |
| bts.wiki.RipCurl 0.9b | 2 | 100% |
| nat.PallasHawk 1.0 | 2 | 50% |
| darkcanuck.Leon 1.01 | 1 | 0% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |

Hadur died in 34 of 40 rounds, at a mean tick of 1773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 26 | 76% | 28 |
| bts.wiki.RipCurl 0.9b | 3 | 9% | 5 |
| nat.PallasHawk 1.0 | 2 | 6% | 3 |
| darkcanuck.Leon 1.01 | 2 | 6% | 2 |
| jrm.Test0 1.0 | 1 | 3% | 1 |
| brainfade.melee.Genghis 0.36 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 25030 melee ticks, 45529 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 48 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8386 sent, 7351 reached their opponent, 1045 virtual hits (14.2% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3090148. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 19 over 2 battles (9.5 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.5 | 75.0 | 7 / 40 | 3.25 | 14.2% | 3862 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 17.6% | 17 |
| ags.Glacier 0.2.11 | 2.0 | 14.7% | 7 |
| hadur117.Hadur 3.27aa | 3.0 | 14.2% | 7 |
| mn.Combat 3.25.0 | 4.0 | 13.9% | 6 |
| shinh.Entangled 0.3 | 5.0 | 11.4% | 3 |
| gh.micro.Gruweltje 0.7 | 6.0 | 9.8% | 1 |
| apc.Colossus2 0.17 | 7.0 | 6.4% | 0 |
| maribo.FollowFire 1 | 8.5 | 4.6% | 0 |
| stelo.Wang 1.0 | 8.5 | 5.1% | 0 |
| ayk.WallHugger 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.2 | 75.6 | 4 / 20 | 2007 |
| 2 | 3 | 61.7 | 74.4 | 3 / 20 | 1855 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 9 | 33% |
| ags.Glacier 0.2.11 | 3 | 67% |
| shinh.Entangled 0.3 | 3 | 33% |
| gh.micro.Gruweltje 0.7 | 1 | 100% |

Hadur died in 34 of 40 rounds, at a mean tick of 830. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 29% | 13 |
| ags.Glacier 0.2.11 | 9 | 26% | 12 |
| shinh.Entangled 0.3 | 9 | 26% | 9 |
| maribo.FollowFire 1 | 2 | 6% | 2 |
| mn.Combat 3.25.0 | 2 | 6% | 2 |
| gh.micro.Gruweltje 0.7 | 1 | 3% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 26566 melee ticks, 12012 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 39 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8132 sent, 7062 reached their opponent, 928 virtual hits (13.1% of those reached).

