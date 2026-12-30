# Bench suite: mb12.txt

## Melee bench: F01

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 2 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x1), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 143 over 2 battles (71.5 per battle, most in one battle 82). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.8 | 43 / 70 | 1.83 | 20.1% | 12784 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.1% | 43 |
| voidious.Diamond 1.8.28 | 2.0 | 17.3% | 19 |
| sgp.JollyNinja 3.53 | 3.0 | 11.4% | 3 |
| simonton.nano.WeekendObsession_Melee 1.0 | 4.0 | 11.2% | 1 |
| lorneswork.Predator 1.0 | 5.0 | 10.3% | 3 |
| mz.MicroGodMelee 1 | 6.0 | 9.3% | 1 |
| adt.Ar2 1.0 | 7.0 | 7.7% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.2% | 0 |
| skm.butterfly 1.0 | 9.5 | 4.0% | 0 |
| mym.EdgeStalker 1.0 | 9.5 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.1 | 18 / 35 | 6604 |
| 2 | 1 | 70.6 | 90.5 | 25 / 35 | 6180 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 40 | 70% |
| sgp.JollyNinja 3.53 | 9 | 78% |
| simonton.nano.WeekendObsession_Melee 1.0 | 4 | 100% |
| lorneswork.Predator 1.0 | 2 | 100% |
| mz.MicroGodMelee 1 | 1 | 100% |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 100% |

Hadur died in 27 of 70 rounds, at a mean tick of 955. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 14 | 52% | 43 |
| sgp.JollyNinja 3.53 | 7 | 26% | 13 |
| lorneswork.Predator 1.0 | 3 | 11% | 4 |
| simonton.nano.WeekendObsession_Melee 1.0 | 2 | 7% | 4 |
| mz.MicroGodMelee 1 | 1 | 4% | 4 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 46866 melee ticks, 65346 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 80 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 80 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 14415 sent, 12737 reached their opponent, 2610 virtual hits (20.5% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 98 over 2 battles (49.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 88.4 | 42 / 70 | 2.04 | 20.5% | 12805 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 20.5% | 42 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 14.2% | 14 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 13.0% | 4 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 11.2% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 5.0 | 9.9% | 2 |
| sch.Simone 0.3d | 7.0 | 7.4% | 2 |
| Noran.BitchingElk 0.054 | 7.0 | 7.6% | 3 |
| fnc.bandit.Bandit 5.2.0 | 7.0 | 7.9% | 0 |
| stelo.PatternRobot 1.0 | 9.0 | 4.4% | 0 |
| fullsail.SweetTea 1.1 | 10.0 | 3.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 85.7 | 20 / 35 | 6460 |
| 2 | 1 | 71.2 | 91.1 | 22 / 35 | 6345 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 19 | 53% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 14 | 93% |
| com.cohesiva.robocode.ManOwaR 1.0 | 8 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 7 | 71% |
| Noran.BitchingElk 0.054 | 3 | 67% |
| sch.Simone 0.3d | 3 | 67% |
| fullsail.SweetTea 1.1 | 1 | 100% |
| fnc.bandit.Bandit 5.2.0 | 1 | 100% |

Hadur died in 28 of 70 rounds, at a mean tick of 892. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 13 | 46% | 23 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 4 | 14% | 22 |
| lrem.micro.SpikeSoldier 0.4 | 4 | 14% | 6 |
| Noran.BitchingElk 0.054 | 3 | 11% | 7 |
| sch.Simone 0.3d | 2 | 7% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 4% | 9 |
| fnc.bandit.Bandit 5.2.0 | 1 | 4% | 1 |

Posture (Hadur's M records, 69 rounds): 55267 melee ticks, 16262 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 49 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 18502 sent, 17037 reached their opponent, 3147 virtual hits (18.5% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 77 over 2 battles (38.5 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.2 | 65 / 70 | 1.34 | 23.4% | 16750 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.4% | 65 |
| radnor.DoctorBob 1.42 | 2.0 | 13.9% | 2 |
| vuen.Cake 2.51 | 3.5 | 12.1% | 0 |
| kawigi.nano.Lib 1.0 | 3.5 | 11.8% | 1 |
| urdos.URDOS 1.3 | 6.0 | 7.3% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.6% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 6.0 | 7.6% | 0 |
| oa.weak.FlyMk1 0.1 | 8.5 | 6.3% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.0 | 5.0% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 94.3 | 31 / 35 | 7903 |
| 2 | 1 | 74.9 | 98.1 | 34 / 35 | 8847 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 33 | 100% |
| radnor.DoctorBob 1.42 | 20 | 100% |
| kawigi.nano.Lib 1.0 | 9 | 100% |
| oa.weak.FlyMk1 0.1 | 1 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |

Hadur died in 5 of 70 rounds, at a mean tick of 474. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 2 | 40% | 23 |
| kawigi.nano.Lib 1.0 | 1 | 20% | 8 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 20% | 2 |
| urdos.URDOS 1.3 | 1 | 20% | 1 |
| vuen.Cake 2.51 | 0 | 0% | 31 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 3 |
| adt.Ar1 2.1 | 0 | 0% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 41843 melee ticks, 13488 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 32 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 12191 sent, 10632 reached their opponent, 3317 virtual hits (31.2% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 2 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x1), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 204 over 2 battles (102.0 per battle, most in one battle 110). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 90.5 | 27 / 70 | 1.86 | 20.2% | 14001 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 20.7% | 37 |
| hadur117.Hadur 3.27.1aa | 2.0 | 20.2% | 27 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.1% | 3 |
| TNT.TNT 0.99.1 | 4.0 | 10.9% | 1 |
| josago.Jorgito 0.16 | 5.0 | 9.5% | 1 |
| css.Delitioner 0.11 | 6.0 | 7.1% | 1 |
| tj.zombie1n 1.0.1 | 7.0 | 6.1% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.5% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.5% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 71.3 | 89.2 | 13 / 35 | 7039 |
| 2 | 2 | 71.8 | 91.7 | 14 / 35 | 6962 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 46 | 41% |
| TNT.TNT 0.99.1 | 6 | 83% |
| apc.LeeroyJenkins2 1.0 | 3 | 100% |
| josago.Jorgito 0.16 | 1 | 0% |
| css.Delitioner 0.11 | 1 | 0% |

Hadur died in 43 of 70 rounds, at a mean tick of 1822. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 67% | 48 |
| apc.LeeroyJenkins2 1.0 | 8 | 19% | 11 |
| josago.Jorgito 0.16 | 3 | 7% | 4 |
| TNT.TNT 0.99.1 | 2 | 5% | 6 |
| css.Delitioner 0.11 | 1 | 2% | 1 |

Posture (Hadur's M records, 68 rounds): 63237 melee ticks, 89457 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 49 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 18730 sent, 17123 reached their opponent, 2621 virtual hits (15.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 123 over 2 battles (61.5 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 84.6 | 22 / 70 | 2.39 | 17.7% | 10531 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.5 | 17.8% | 21 |
| hadur117.Hadur 3.27.1aa | 2.0 | 17.7% | 22 |
| cb.fire.Firestarter 2.0f | 2.5 | 17.5% | 26 |
| wompi.Numbat 2.1 | 4.0 | 12.1% | 1 |
| ms.Ares 0.19 | 5.0 | 9.2% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 7.4% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 7.0 | 5.5% | 0 |
| supersample.SuperBoxBot 1.0 | 8.0 | 4.7% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 4.3% | 0 |
| GarmBox.Oranges 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 67.0 | 82.9 | 7 / 35 | 5077 |
| 2 | 1 | 69.4 | 86.3 | 15 / 35 | 5454 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 24 | 58% |
| cb.fire.Firestarter 2.0f | 15 | 40% |
| wompi.Numbat 2.1 | 2 | 100% |

Hadur died in 48 of 70 rounds, at a mean tick of 1300. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 22 | 46% | 37 |
| cb.fire.Firestarter 2.0f | 16 | 33% | 21 |
| wompi.Numbat 2.1 | 5 | 10% | 6 |
| axeBots.HataMoto 3.09 | 3 | 6% | 4 |
| ms.Ares 0.19 | 2 | 4% | 2 |

Posture (Hadur's M records, 70 rounds): 53482 melee ticks, 41234 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 39 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 0.

Targeting waves (70 rounds): 15595 sent, 13911 reached their opponent, 2427 virtual hits (17.4% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 111 over 2 battles (55.5 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 92.2 | 54 / 70 | 1.70 | 21.6% | 13253 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.6% | 54 |
| jekl.StoneGhost 0.7 | 2.5 | 14.6% | 4 |
| origin.SleepSiphon 1.7b | 2.5 | 13.8% | 7 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.2% | 1 |
| mld.Wisdom 1.0 | 5.0 | 9.6% | 0 |
| gg.Wolverine 2.0 | 6.5 | 7.9% | 1 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.1% | 3 |
| spinnercat.Omen 1.0 | 8.0 | 6.0% | 0 |
| DBall.NUKE 0.1 | 8.5 | 6.0% | 0 |
| sample.Fire 1.0 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.0 | 90.2 | 26 / 35 | 6745 |
| 2 | 1 | 72.8 | 94.3 | 28 / 35 | 6508 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 28 | 93% |
| origin.SleepSiphon 1.7b | 23 | 87% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 2 | 100% |
| gg.Wolverine 2.0 | 2 | 100% |
| mld.Wisdom 1.0 | 1 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 767. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 7 | 44% | 24 |
| jekl.StoneGhost 0.7 | 4 | 25% | 23 |
| mld.Wisdom 1.0 | 3 | 19% | 9 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 6% | 8 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 6% | 3 |
| gg.Wolverine 2.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 70 rounds): 47161 melee ticks, 16586 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 37 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 37 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 4.

Targeting waves (70 rounds): 14495 sent, 12837 reached their opponent, 2980 virtual hits (23.2% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 153 over 2 battles (76.5 per battle, most in one battle 83). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 75.0 | 96.3 | 54 / 70 | 1.33 | 23.2% | 15825 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 23.2% | 54 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 16.4% | 10 |
| rtk.Tachikoma 1.0 | 3.0 | 14.9% | 5 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.7% | 0 |
| franzor.Lizt 1.3.1 | 5.0 | 10.3% | 1 |
| lrem.micro.MoggFanatic 0.2 | 6.0 | 8.0% | 0 |
| exauge.GateKeeper 1.1.121g | 7.0 | 7.1% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 3.8% | 0 |
| sample.Target 1.0 | 9.0 | 2.7% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.9 | 96.5 | 27 / 35 | 8015 |
| 2 | 1 | 75.1 | 96.2 | 27 / 35 | 7810 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 28 | 75% |
| rtk.Tachikoma 1.0 | 22 | 86% |
| franzor.Lizt 1.3.1 | 7 | 86% |
| oog.melee.CapuletDroid 1.1 | 7 | 100% |

Hadur died in 17 of 70 rounds, at a mean tick of 1719. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 10 | 59% | 28 |
| rtk.Tachikoma 1.0 | 5 | 29% | 26 |
| franzor.Lizt 1.3.1 | 2 | 12% | 4 |
| oog.melee.CapuletDroid 1.1 | 0 | 0% | 9 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 1 |

Posture (Hadur's M records, 69 rounds): 60446 melee ticks, 60198 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 29 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 23 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 0.

Targeting waves (69 rounds): 17663 sent, 16056 reached their opponent, 3346 virtual hits (20.8% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 199 over 2 battles (99.5 per battle, most in one battle 103). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.3 | 92.9 | 52 / 70 | 1.64 | 21.1% | 11941 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 21.1% | 52 |
| tm.Yuugao 1.0 | 2.0 | 13.6% | 7 |
| Krabb.sliNk.Garm 0.9u | 3.5 | 11.5% | 2 |
| shrub.Vapour v159 | 3.5 | 11.4% | 7 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.9% | 1 |
| jwst.DAD.DarkAndDarker 1.1 | 6.0 | 8.7% | 1 |
| m3thos.Eva00 1.1 | 7.0 | 7.3% | 0 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.8% | 0 |
| SHAM.WOW 1.4 | 9.5 | 4.7% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.5 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 91.7 | 24 / 35 | 5907 |
| 2 | 1 | 71.8 | 94.0 | 28 / 35 | 6034 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 18 | 89% |
| shrub.Vapour v159 | 13 | 69% |
| Krabb.sliNk.Garm 0.9u | 11 | 82% |
| com.spp.robocode.MostlyHarmless 010 | 10 | 90% |
| jwst.DAD.DarkAndDarker 1.1 | 5 | 100% |
| m3thos.Eva00 1.1 | 3 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |

Hadur died in 18 of 70 rounds, at a mean tick of 762. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 5 | 28% | 23 |
| shrub.Vapour v159 | 5 | 28% | 13 |
| Krabb.sliNk.Garm 0.9u | 3 | 17% | 11 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 11% | 9 |
| jwst.DAD.DarkAndDarker 1.1 | 1 | 6% | 10 |
| m3thos.Eva00 1.1 | 1 | 6% | 2 |
| SHAM.WOW 1.4 | 1 | 6% | 1 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 70 rounds): 46811 melee ticks, 16504 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 38 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 1.

Targeting waves (70 rounds): 15150 sent, 13575 reached their opponent, 2587 virtual hits (19.1% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 233 over 2 battles (116.5 per battle, most in one battle 131). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.3 | 85.1 | 32 / 70 | 2.34 | 18.3% | 9885 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 18.3% | 32 |
| positive.Portia 1.26e | 2.0 | 17.2% | 28 |
| kc.micro.Figment 1.0 | 3.0 | 13.3% | 5 |
| yagami.Tidus 0.11 | 4.0 | 11.1% | 0 |
| pedersen.Grishnakh 1.0 | 5.0 | 9.4% | 4 |
| mc2.enemy.Original 0.9 | 6.0 | 9.0% | 0 |
| dft.Calliope 5.6 | 7.5 | 7.2% | 1 |
| step.nanoPri 1.0 | 8.0 | 5.6% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.6% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.8 | 83.8 | 14 / 35 | 4898 |
| 2 | 1 | 68.7 | 86.3 | 18 / 35 | 4987 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 22 | 50% |
| kc.micro.Figment 1.0 | 11 | 91% |
| yagami.Tidus 0.11 | 4 | 100% |
| mc2.enemy.Original 0.9 | 4 | 100% |
| pedersen.Grishnakh 1.0 | 4 | 75% |
| dft.Calliope 5.6 | 1 | 0% |

Hadur died in 38 of 70 rounds, at a mean tick of 929. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 16 | 42% | 26 |
| kc.micro.Figment 1.0 | 8 | 21% | 18 |
| pedersen.Grishnakh 1.0 | 5 | 13% | 7 |
| mc2.enemy.Original 0.9 | 4 | 11% | 10 |
| dft.Calliope 5.6 | 3 | 8% | 3 |
| yagami.Tidus 0.11 | 2 | 5% | 5 |
| robar.nano.Assertive_Melee 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 69 rounds): 52305 melee ticks, 19904 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 32 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 2.

Targeting waves (69 rounds): 15719 sent, 14217 reached their opponent, 2239 virtual hits (15.7% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 118 over 2 battles (59.0 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 98.4 | 63 / 70 | 1.14 | 22.6% | 13847 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 22.6% | 63 |
| DTF.Kludgy 1.2b | 2.0 | 14.4% | 6 |
| ejb.Polaris 1.0.1 | 3.5 | 12.2% | 1 |
| ne.Chimera 1.2 | 3.5 | 12.2% | 0 |
| vStar.RAFzilla 2.15 | 5.0 | 9.9% | 0 |
| tvv.micro.Antares 1.1.1 | 6.0 | 9.1% | 0 |
| kurios.DOSexe .9b | 8.0 | 6.0% | 0 |
| sam.Samspin 1.0 | 8.0 | 4.9% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 8.0 | 5.1% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 97.8 | 31 / 35 | 6822 |
| 2 | 1 | 73.7 | 99.0 | 32 / 35 | 7025 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 28 | 86% |
| ejb.Polaris 1.0.1 | 17 | 94% |
| ne.Chimera 1.2 | 13 | 100% |
| vStar.RAFzilla 2.15 | 7 | 100% |
| kurios.DOSexe .9b | 3 | 100% |

Hadur died in 7 of 70 rounds, at a mean tick of 928. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 5 | 71% | 22 |
| ejb.Polaris 1.0.1 | 1 | 14% | 15 |
| kurios.DOSexe .9b | 1 | 14% | 8 |
| ne.Chimera 1.2 | 0 | 0% | 14 |
| vStar.RAFzilla 2.15 | 0 | 0% | 8 |
| sam.Samspin 1.0 | 0 | 0% | 1 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 69 rounds): 47545 melee ticks, 19146 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 123 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (69 rounds): longest scan gap while four or more were alive 123 ticks (69 rounds over 8); rounds whose longest gap at any count was over 8: 69; robots dropped as dead without a death event: 1.

Targeting waves (69 rounds): 14992 sent, 13375 reached their opponent, 2580 virtual hits (19.3% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, 3 other Robocode JVMs running (hadur.bench.Bench x1, hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 114 over 2 battles (57.0 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 84.4 | 35 / 70 | 2.40 | 18.3% | 10018 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.5 | 18.3% | 35 |
| rz.Aleph 0.34 | 1.5 | 16.8% | 26 |
| cx.mini.Nimrod 0.55 | 3.0 | 11.5% | 4 |
| djc.DynaBot 0.1.1 | 4.0 | 10.8% | 1 |
| uji.YellohFellah 1.0 | 6.0 | 8.3% | 2 |
| br2.MobyDickBot 1.6 | 6.0 | 8.4% | 0 |
| rdt199.Warlord 0.73 | 6.0 | 8.3% | 2 |
| KiraNL.Chupacabra 0.4 | 8.0 | 6.8% | 0 |
| stelo.MirrorNano 1.3 | 9.5 | 5.2% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.5 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 89.8 | 21 / 35 | 5386 |
| 2 | 2 | 65.6 | 79.0 | 14 / 35 | 4632 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 25 | 56% |
| djc.DynaBot 0.1.1 | 9 | 100% |
| br2.MobyDickBot 1.6 | 4 | 100% |
| uji.YellohFellah 1.0 | 4 | 100% |
| cx.mini.Nimrod 0.55 | 3 | 100% |
| rdt199.Warlord 0.73 | 1 | 100% |

Hadur died in 35 of 70 rounds, at a mean tick of 812. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 19 | 54% | 30 |
| cx.mini.Nimrod 0.55 | 4 | 11% | 9 |
| djc.DynaBot 0.1.1 | 4 | 11% | 8 |
| KiraNL.Chupacabra 0.4 | 3 | 9% | 4 |
| uji.YellohFellah 1.0 | 2 | 6% | 6 |
| br2.MobyDickBot 1.6 | 1 | 3% | 8 |
| rdt199.Warlord 0.73 | 1 | 3% | 4 |
| stelo.MirrorNano 1.3 | 1 | 3% | 1 |

Posture (Hadur's M records, 66 rounds): 47196 melee ticks, 13514 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 41 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 1.

Targeting waves (66 rounds): 15137 sent, 13557 reached their opponent, 1942 virtual hits (14.3% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27.1aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=3000000 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5705, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 80 over 2 battles (40.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 90.2 | 50 / 70 | 1.89 | 19.7% | 9476 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27.1aa | 1.0 | 19.7% | 50 |
| bts.wiki.RipCurl 0.9b | 2.0 | 13.9% | 8 |
| darkcanuck.Leon 1.01 | 3.5 | 12.4% | 4 |
| nat.PallasHawk 1.0 | 3.5 | 12.7% | 4 |
| brainfade.melee.Genghis 0.36 | 5.0 | 9.5% | 2 |
| jrm.Test0 1.0 | 6.0 | 8.2% | 0 |
| jp.Perpy 16.0 | 7.5 | 6.5% | 0 |
| cs.sheldor.Talon 1.1 | 7.5 | 6.8% | 2 |
| jaybot.bots.Oddball 4.0 | 9.0 | 5.7% | 0 |
| stuff.Vlad 0.1 | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 87.6 | 24 / 35 | 4550 |
| 2 | 1 | 70.5 | 92.7 | 26 / 35 | 4926 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bts.wiki.RipCurl 0.9b | 20 | 90% |
| nat.PallasHawk 1.0 | 14 | 86% |
| darkcanuck.Leon 1.01 | 12 | 92% |
| brainfade.melee.Genghis 0.36 | 5 | 80% |
| jrm.Test0 1.0 | 3 | 100% |
| jaybot.bots.Oddball 4.0 | 2 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 696. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 7 | 35% | 19 |
| jrm.Test0 1.0 | 4 | 20% | 5 |
| nat.PallasHawk 1.0 | 2 | 10% | 16 |
| darkcanuck.Leon 1.01 | 2 | 10% | 14 |
| brainfade.melee.Genghis 0.36 | 2 | 10% | 6 |
| cs.sheldor.Talon 1.1 | 2 | 10% | 5 |
| jaybot.bots.Oddball 4.0 | 1 | 5% | 4 |

Posture (Hadur's M records, 70 rounds): 44958 melee ticks, 14962 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (70 rounds): longest scan gap while four or more were alive 26 ticks (70 rounds over 8); rounds whose longest gap at any count was over 8: 70; robots dropped as dead without a death event: 1.

Targeting waves (70 rounds): 14814 sent, 13158 reached their opponent, 2298 virtual hits (17.5% of those reached).

