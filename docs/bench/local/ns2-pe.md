# Bench suite: ns.txt

## Melee bench: F01

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=2998674. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 29 over 2 battles (14.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.3 | 79.2 | 6 / 40 | 2.88 | 15.3% | 4690 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 19.1% | 18 |
| voidious.Diamond 1.8.28 | 1.5 | 17.2% | 16 |
| hadur117.Hadur 3.27pe | 3.0 | 15.3% | 6 |
| sgp.JollyNinja 3.53 | 4.0 | 10.7% | 1 |
| simonton.nano.WeekendObsession_Melee 1.0 | 5.0 | 9.2% | 0 |
| lorneswork.Predator 1.0 | 6.5 | 7.6% | 0 |
| adt.Ar2 1.0 | 7.0 | 6.8% | 0 |
| mz.MicroGodMelee 1 | 7.5 | 5.4% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 9.0 | 4.6% | 0 |
| skm.butterfly 1.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.0 | 78.3 | 2 / 20 | 2261 |
| 2 | 3 | 64.6 | 80.0 | 4 / 20 | 2429 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 20% |
| voidious.Diamond 1.8.28 | 7 | 14% |
| sgp.JollyNinja 3.53 | 1 | 100% |
| lorneswork.Predator 1.0 | 1 | 100% |

Hadur died in 35 of 40 rounds, at a mean tick of 1504. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 49% | 20 |
| voidious.Diamond 1.8.28 | 11 | 31% | 13 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 9% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 2 | 6% | 2 |
| skm.butterfly 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 28958 melee ticks, 31598 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 31 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8736 sent, 7692 reached their opponent, 1077 virtual hits (14.0% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3009794. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 23 over 2 battles (11.5 per battle, most in one battle 15). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.5 | 77.5 | 14 / 40 | 3.03 | 16.3% | 4810 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.0% | 22 |
| hadur117.Hadur 3.27pe | 2.0 | 16.3% | 14 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3.5 | 11.2% | 0 |
| pulsar.PulsarMax 0.8.9 | 3.5 | 11.2% | 2 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 6.0 | 9.3% | 2 |
| lrem.micro.SpikeSoldier 0.4 | 6.0 | 9.1% | 0 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.1% | 0 |
| Noran.BitchingElk 0.054 | 7.5 | 7.6% | 0 |
| sch.Simone 0.3d | 8.5 | 6.2% | 0 |
| stelo.PatternRobot 1.0 | 10.0 | 2.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 63.2 | 71.1 | 5 / 20 | 2279 |
| 2 | 2 | 67.8 | 83.9 | 9 / 20 | 2531 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 31% |
| Noran.BitchingElk 0.054 | 3 | 100% |
| pulsar.PulsarMax 0.8.9 | 3 | 67% |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 100% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 2 | 50% |
| fnc.bandit.Bandit 5.2.0 | 1 | 100% |

Hadur died in 26 of 40 rounds, at a mean tick of 1146. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 11 | 42% | 15 |
| pulsar.PulsarMax 0.8.9 | 5 | 19% | 7 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 12% | 7 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3 | 12% | 3 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 12% | 3 |
| sch.Simone 0.3d | 1 | 4% | 1 |
| Noran.BitchingElk 0.054 | 0 | 0% | 3 |
| fnc.bandit.Bandit 5.2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 30033 melee ticks, 19861 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 41 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10770 sent, 9724 reached their opponent, 1330 virtual hits (13.7% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3016236. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 21 over 2 battles (10.5 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.4 | 82.2 | 8 / 40 | 2.60 | 16.1% | 5251 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.3% | 29 |
| hadur117.Hadur 3.27pe | 2.0 | 16.1% | 8 |
| radnor.DoctorBob 1.42 | 3.0 | 12.5% | 0 |
| vuen.Cake 2.51 | 4.0 | 11.3% | 3 |
| kawigi.nano.Lib 1.0 | 5.0 | 9.6% | 0 |
| urdos.URDOS 1.3 | 6.5 | 6.9% | 0 |
| adt.Ar1 2.1 | 6.5 | 7.2% | 0 |
| oa.weak.FlyMk1 0.1 | 8.5 | 5.2% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.0 | 5.0% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 9.5 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.7 | 78.3 | 4 / 20 | 2665 |
| 2 | 2 | 66.0 | 86.1 | 4 / 20 | 2586 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 25 | 24% |
| vuen.Cake 2.51 | 3 | 33% |
| kawigi.nano.Lib 1.0 | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 2316. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 69% | 28 |
| vuen.Cake 2.51 | 4 | 13% | 5 |
| radnor.DoctorBob 1.42 | 3 | 9% | 3 |
| kawigi.nano.Lib 1.0 | 1 | 3% | 2 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 3% | 1 |
| oa.weak.FlyMk1 0.1 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 25790 melee ticks, 75733 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 62 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 62 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 7379 sent, 6383 reached their opponent, 1208 virtual hits (18.9% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3089514. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 18 over 2 battles (9.0 per battle, most in one battle 10). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.3 | 72.8 | 5 / 40 | 3.45 | 13.9% | 3803 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.9% | 21 |
| justin.DemonicRage 3.4 | 2.5 | 14.5% | 7 |
| cb.fire.Firestarter 2.0f | 2.5 | 14.6% | 7 |
| hadur117.Hadur 3.27pe | 4.0 | 13.9% | 5 |
| wompi.Numbat 2.1 | 5.0 | 11.5% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 8.9% | 0 |
| ms.Ares 0.19 | 7.0 | 6.9% | 0 |
| supersample.SuperBoxBot 1.0 | 8.5 | 4.4% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.5 | 3.8% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 2.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 4 | 62.7 | 75.0 | 2 / 20 | 1923 |
| 2 | 4 | 61.9 | 70.6 | 3 / 20 | 1880 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 8 | 25% |
| cb.fire.Firestarter 2.0f | 3 | 67% |
| justin.DemonicRage 3.4 | 1 | 0% |
| axeBots.HataMoto 3.09 | 1 | 100% |

Hadur died in 35 of 40 rounds, at a mean tick of 874. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 11 | 31% | 11 |
| aaa.r.ScalarR 0.005g.047 | 10 | 29% | 11 |
| cb.fire.Firestarter 2.0f | 9 | 26% | 12 |
| wompi.Numbat 2.1 | 4 | 11% | 4 |
| supersample.SuperBoxBot 1.0 | 1 | 3% | 1 |
| axeBots.HataMoto 3.09 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 28086 melee ticks, 12653 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 66 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 66 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9173 sent, 8036 reached their opponent, 1105 virtual hits (13.8% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3122548. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 16). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.5 | 83.9 | 8 / 40 | 2.45 | 16.6% | 4718 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.1% | 30 |
| hadur117.Hadur 3.27pe | 2.0 | 16.6% | 8 |
| jekl.StoneGhost 0.7 | 3.0 | 13.2% | 0 |
| origin.SleepSiphon 1.7b | 4.0 | 10.8% | 1 |
| mld.Wisdom 1.0 | 5.5 | 8.8% | 0 |
| pe.minimelee.SandboxMiniMelee 1.1 | 5.5 | 9.5% | 0 |
| gg.Wolverine 2.0 | 7.5 | 6.7% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.5 | 6.2% | 0 |
| DBall.NUKE 0.1 | 9.0 | 4.1% | 0 |
| spinnercat.Omen 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.7 | 84.4 | 5 / 20 | 2353 |
| 2 | 2 | 66.4 | 83.3 | 3 / 20 | 2365 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 21 | 19% |
| jekl.StoneGhost 0.7 | 3 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 1 | 100% |

Hadur died in 32 of 40 rounds, at a mean tick of 1439. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 53% | 21 |
| jekl.StoneGhost 0.7 | 6 | 19% | 9 |
| origin.SleepSiphon 1.7b | 5 | 16% | 5 |
| gg.Wolverine 2.0 | 2 | 6% | 2 |
| mld.Wisdom 1.0 | 1 | 3% | 1 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 3% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 29614 melee ticks, 30080 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 25 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8874 sent, 7865 reached their opponent, 1110 virtual hits (14.1% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3197424. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.0 | 88.9 | 13 / 40 | 2.00 | 18.5% | 5861 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.1% | 22 |
| hadur117.Hadur 3.27pe | 2.0 | 18.5% | 13 |
| rtk.Tachikoma 1.0 | 3.0 | 14.3% | 4 |
| rsalesc.melee.Monk 0.3.6c | 4.0 | 13.3% | 1 |
| franzor.Lizt 1.3.1 | 5.5 | 8.4% | 0 |
| oog.melee.CapuletDroid 1.1 | 5.5 | 8.7% | 0 |
| lrem.micro.MoggFanatic 0.2 | 7.0 | 6.9% | 0 |
| exauge.GateKeeper 1.1.121g | 8.0 | 5.6% | 0 |
| skm.PateranBotlock2 1.0 | 9.0 | 3.8% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 70.3 | 89.4 | 8 / 20 | 2905 |
| 2 | 2 | 69.7 | 88.3 | 5 / 20 | 2956 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 35% |
| rtk.Tachikoma 1.0 | 6 | 67% |
| rsalesc.melee.Monk 0.3.6c | 4 | 75% |

Hadur died in 27 of 40 rounds, at a mean tick of 1490. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 15 | 56% | 22 |
| rtk.Tachikoma 1.0 | 10 | 37% | 13 |
| rsalesc.melee.Monk 0.3.6c | 2 | 7% | 5 |

Posture (Hadur's M records, 40 rounds): 35824 melee ticks, 42487 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 48 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 10428 sent, 9374 reached their opponent, 1351 virtual hits (14.4% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3057932. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 26 over 2 battles (13.0 per battle, most in one battle 14). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 63.5 | 78.6 | 10 / 40 | 2.93 | 15.3% | 4093 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.8% | 28 |
| hadur117.Hadur 3.27pe | 2.0 | 15.3% | 10 |
| Krabb.sliNk.Garm 0.9u | 4.0 | 10.6% | 0 |
| shrub.Vapour v159 | 4.0 | 9.6% | 1 |
| tm.Yuugao 1.0 | 4.0 | 11.1% | 2 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 7.8% | 0 |
| com.spp.robocode.MostlyHarmless 010 | 7.5 | 7.5% | 0 |
| m3thos.Eva00 1.1 | 7.5 | 6.8% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.5 | 6.4% | 0 |
| zyx.nano.BacillusComma 1.0 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 65.8 | 86.1 | 8 / 20 | 2018 |
| 2 | 2 | 61.3 | 71.1 | 2 / 20 | 2075 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 19 | 26% |
| tm.Yuugao 1.0 | 3 | 67% |
| com.spp.robocode.MostlyHarmless 010 | 1 | 100% |
| shrub.Vapour v159 | 1 | 100% |
| Krabb.sliNk.Garm 0.9u | 1 | 100% |

Hadur died in 31 of 40 rounds, at a mean tick of 1304. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 55% | 23 |
| shrub.Vapour v159 | 5 | 16% | 6 |
| tm.Yuugao 1.0 | 3 | 10% | 4 |
| Krabb.sliNk.Garm 0.9u | 2 | 6% | 3 |
| com.spp.robocode.MostlyHarmless 010 | 1 | 3% | 2 |
| m3thos.Eva00 1.1 | 1 | 3% | 1 |
| zyx.nano.BacillusComma 1.0 | 1 | 3% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 40 rounds): 27461 melee ticks, 33390 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 86 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 86 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8939 sent, 7933 reached their opponent, 1131 virtual hits (14.3% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3263270. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 30 over 2 battles (15.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 79.7 | 10 / 40 | 2.83 | 16.2% | 4618 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.7% | 22 |
| positive.Portia 1.26e | 2.5 | 15.2% | 6 |
| hadur117.Hadur 3.27pe | 2.5 | 16.2% | 10 |
| kc.micro.Figment 1.0 | 4.0 | 12.3% | 0 |
| mc2.enemy.Original 0.9 | 5.0 | 10.0% | 2 |
| yagami.Tidus 0.11 | 6.0 | 9.3% | 0 |
| dft.Calliope 5.6 | 7.0 | 7.5% | 0 |
| step.nanoPri 1.0 | 8.0 | 6.4% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.0% | 0 |
| pedersen.Grishnakh 1.0 | 10.0 | 0.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 64.8 | 74.4 | 4 / 20 | 2152 |
| 2 | 2 | 68.1 | 85.0 | 6 / 20 | 2466 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 10 | 0% |
| positive.Portia 1.26e | 10 | 70% |
| kc.micro.Figment 1.0 | 2 | 100% |
| dft.Calliope 5.6 | 1 | 100% |

Hadur died in 30 of 40 rounds, at a mean tick of 1176. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 43% | 13 |
| positive.Portia 1.26e | 6 | 20% | 13 |
| kc.micro.Figment 1.0 | 5 | 17% | 7 |
| yagami.Tidus 0.11 | 3 | 10% | 3 |
| mc2.enemy.Original 0.9 | 2 | 7% | 2 |
| dft.Calliope 5.6 | 1 | 3% | 2 |

Posture (Hadur's M records, 40 rounds): 30232 melee ticks, 17932 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 48 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9570 sent, 8591 reached their opponent, 1219 virtual hits (14.2% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3014346. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 36 over 2 battles (18.0 per battle, most in one battle 18). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.0 | 87.5 | 11 / 40 | 2.13 | 17.3% | 5198 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.9% | 29 |
| hadur117.Hadur 3.27pe | 2.0 | 17.3% | 11 |
| ne.Chimera 1.2 | 3.0 | 12.5% | 0 |
| ejb.Polaris 1.0.1 | 4.5 | 11.5% | 0 |
| DTF.Kludgy 1.2b | 4.5 | 11.4% | 0 |
| vStar.RAFzilla 2.15 | 6.0 | 8.7% | 0 |
| tvv.micro.Antares 1.1.1 | 7.0 | 8.0% | 0 |
| kurios.DOSexe .9b | 8.0 | 4.3% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 9.5 | 2.4% | 0 |
| sam.Samspin 1.0 | 9.5 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 85.0 | 5 / 20 | 2366 |
| 2 | 2 | 69.0 | 90.0 | 6 / 20 | 2832 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 27 | 22% |
| ejb.Polaris 1.0.1 | 3 | 100% |
| ne.Chimera 1.2 | 2 | 100% |

Hadur died in 29 of 40 rounds, at a mean tick of 2220. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 23 | 79% | 30 |
| tvv.micro.Antares 1.1.1 | 2 | 7% | 2 |
| DTF.Kludgy 1.2b | 2 | 7% | 2 |
| ejb.Polaris 1.0.1 | 1 | 3% | 4 |
| ne.Chimera 1.2 | 1 | 3% | 2 |

Posture (Hadur's M records, 40 rounds): 28750 melee ticks, 54270 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 25 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8841 sent, 7817 reached their opponent, 1104 virtual hits (14.1% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3225800. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 34 over 2 battles (17.0 per battle, most in one battle 22). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.5 | 78.9 | 12 / 40 | 2.90 | 15.9% | 4374 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.3% | 21 |
| hadur117.Hadur 3.27pe | 2.0 | 15.9% | 12 |
| rz.Aleph 0.34 | 3.5 | 13.0% | 3 |
| cx.mini.Nimrod 0.55 | 4.0 | 11.0% | 1 |
| djc.DynaBot 0.1.1 | 5.0 | 9.2% | 0 |
| KiraNL.Chupacabra 0.4 | 7.0 | 6.7% | 0 |
| rdt199.Warlord 0.73 | 7.0 | 7.2% | 0 |
| br2.MobyDickBot 1.6 | 7.5 | 7.9% | 1 |
| uji.YellohFellah 1.0 | 8.0 | 6.6% | 2 |
| stelo.MirrorNano 1.3 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 62.9 | 76.7 | 6 / 20 | 1956 |
| 2 | 2 | 66.0 | 81.1 | 6 / 20 | 2418 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 14 | 29% |
| rz.Aleph 0.34 | 4 | 75% |
| uji.YellohFellah 1.0 | 2 | 50% |
| cx.mini.Nimrod 0.55 | 2 | 100% |
| br2.MobyDickBot 1.6 | 2 | 50% |
| djc.DynaBot 0.1.1 | 1 | 100% |

Hadur died in 28 of 40 rounds, at a mean tick of 1249. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 13 | 46% | 18 |
| rz.Aleph 0.34 | 4 | 14% | 9 |
| djc.DynaBot 0.1.1 | 4 | 14% | 4 |
| cx.mini.Nimrod 0.55 | 3 | 11% | 3 |
| uji.YellohFellah 1.0 | 1 | 4% | 2 |
| br2.MobyDickBot 1.6 | 1 | 4% | 2 |
| rdt199.Warlord 0.73 | 1 | 4% | 1 |
| KiraNL.Chupacabra 0.4 | 1 | 4% | 1 |

Posture (Hadur's M records, 40 rounds): 28913 melee ticks, 28978 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 30 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 30 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 9516 sent, 8473 reached their opponent, 1038 virtual hits (12.3% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3299985. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 31 over 2 battles (15.5 per battle, most in one battle 17). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 85.8 | 13 / 40 | 2.28 | 17.1% | 4132 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 18.2% | 22 |
| hadur117.Hadur 3.27pe | 1.5 | 17.1% | 13 |
| darkcanuck.Leon 1.01 | 3.5 | 11.3% | 2 |
| nat.PallasHawk 1.0 | 4.0 | 11.0% | 0 |
| bts.wiki.RipCurl 0.9b | 4.5 | 10.4% | 2 |
| brainfade.melee.Genghis 0.36 | 6.0 | 8.5% | 1 |
| cs.sheldor.Talon 1.1 | 7.0 | 7.3% | 0 |
| jrm.Test0 1.0 | 8.0 | 6.9% | 0 |
| jp.Perpy 16.0 | 9.5 | 4.7% | 0 |
| stuff.Vlad 0.1 | 9.5 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.7 | 81.7 | 4 / 20 | 1944 |
| 2 | 1 | 68.1 | 90.0 | 9 / 20 | 2188 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 22 | 27% |
| nat.PallasHawk 1.0 | 3 | 100% |
| darkcanuck.Leon 1.01 | 3 | 100% |
| bts.wiki.RipCurl 0.9b | 1 | 0% |
| brainfade.melee.Genghis 0.36 | 1 | 100% |

Hadur died in 27 of 40 rounds, at a mean tick of 1771. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 17 | 63% | 24 |
| darkcanuck.Leon 1.01 | 3 | 11% | 6 |
| nat.PallasHawk 1.0 | 3 | 11% | 5 |
| bts.wiki.RipCurl 0.9b | 3 | 11% | 3 |
| jrm.Test0 1.0 | 1 | 4% | 1 |
| cs.sheldor.Talon 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 40 rounds): 26755 melee ticks, 46407 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 58 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8832 sent, 7744 reached their opponent, 1092 virtual hits (14.1% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27pe against 9 opponents at once, 20 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3095884. Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v4990, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.melee.trace=true.

Skipped turns: 20 over 2 battles (10.0 per battle, most in one battle 11). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 62.7 | 75.3 | 8 / 40 | 3.23 | 14.5% | 4160 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 18.2% | 22 |
| hadur117.Hadur 3.27pe | 3.0 | 14.5% | 8 |
| ags.Glacier 0.2.11 | 3.0 | 14.0% | 4 |
| mn.Combat 3.25.0 | 3.0 | 13.1% | 4 |
| gh.micro.Gruweltje 0.7 | 5.0 | 10.7% | 1 |
| shinh.Entangled 0.3 | 6.0 | 9.2% | 1 |
| apc.Colossus2 0.17 | 7.0 | 7.1% | 0 |
| stelo.Wang 1.0 | 8.0 | 5.6% | 0 |
| ayk.WallHugger 1.0 | 9.5 | 3.8% | 0 |
| maribo.FollowFire 1 | 9.5 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.6 | 81.7 | 5 / 20 | 2166 |
| 2 | 4 | 60.8 | 68.9 | 3 / 20 | 1994 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 6 | 17% |
| ags.Glacier 0.2.11 | 3 | 100% |
| mn.Combat 3.25.0 | 3 | 100% |
| shinh.Entangled 0.3 | 2 | 50% |
| gh.micro.Gruweltje 0.7 | 1 | 0% |

Hadur died in 32 of 40 rounds, at a mean tick of 777. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 12 | 38% | 13 |
| ags.Glacier 0.2.11 | 8 | 25% | 9 |
| gh.micro.Gruweltje 0.7 | 5 | 16% | 5 |
| mn.Combat 3.25.0 | 4 | 13% | 8 |
| shinh.Entangled 0.3 | 1 | 3% | 3 |
| stelo.Wang 1.0 | 1 | 3% | 1 |
| ayk.WallHugger 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 40 rounds): 27007 melee ticks, 7344 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (40 rounds): longest scan gap while four or more were alive 67 ticks (40 rounds over 8); rounds whose longest gap at any count was over 8: 40; robots dropped as dead without a death event: 0.

Targeting waves (40 rounds): 8208 sent, 7102 reached their opponent, 972 virtual hits (13.7% of those reached).

