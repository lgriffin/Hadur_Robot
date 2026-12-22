# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 131 over 2 battles (65.5 per battle, most in one battle 70). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 88.7 | 39 / 70 | 2.01 | 19.1% | 11406 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.1% | 39 |
| voidious.Diamond 1.8.28 | 2.0 | 18.5% | 27 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 11.3% | 0 |
| sgp.JollyNinja 3.53 | 3.5 | 11.9% | 4 |
| mz.MicroGodMelee 1 | 5.0 | 10.8% | 0 |
| lorneswork.Predator 1.0 | 6.0 | 8.8% | 1 |
| adt.Ar2 1.0 | 7.0 | 6.7% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.8% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.9% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 89.5 | 20 / 35 | 5754 |
| 2 | 1 | 69.6 | 87.9 | 19 / 35 | 5652 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 43 | 63% |
| sgp.JollyNinja 3.53 | 8 | 88% |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 100% |
| mz.MicroGodMelee 1 | 2 | 100% |
| lorneswork.Predator 1.0 | 1 | 0% |

Hadur died in 32 of 70 rounds, at a mean tick of 1328. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 17 | 53% | 46 |
| sgp.JollyNinja 3.53 | 7 | 22% | 11 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 9% | 5 |
| lorneswork.Predator 1.0 | 2 | 6% | 2 |
| kawigi.sbf.FloodSonnet 0.9 | 1 | 3% | 2 |
| adt.Ar2 1.0 | 1 | 3% | 1 |
| mz.MicroGodMelee 1 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 67 rounds): 45586 melee ticks, 93787 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 71 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 71 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14335 sent, 12675 reached their opponent, 2524 virtual hits (19.9% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 145 over 2 battles (72.5 per battle, most in one battle 77). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 88.4 | 44 / 70 | 2.04 | 19.9% | 11001 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.9% | 44 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 13.3% | 11 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.5 | 12.6% | 7 |
| lrem.micro.SpikeSoldier 0.4 | 3.5 | 11.5% | 0 |
| Noran.BitchingElk 0.054 | 6.0 | 8.2% | 4 |
| sch.Simone 0.3d | 6.0 | 8.7% | 1 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.0 | 9.5% | 1 |
| fnc.bandit.Bandit 5.2.0 | 8.0 | 7.7% | 0 |
| stelo.PatternRobot 1.0 | 9.5 | 4.3% | 2 |
| fullsail.SweetTea 1.1 | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 90.8 | 24 / 35 | 5665 |
| 2 | 1 | 68.8 | 86.0 | 20 / 35 | 5336 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 14 | 64% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 12 | 67% |
| Noran.BitchingElk 0.054 | 9 | 67% |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 6 | 100% |
| sch.Simone 0.3d | 6 | 100% |
| fullsail.SweetTea 1.1 | 2 | 100% |

Hadur died in 27 of 70 rounds, at a mean tick of 935. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 9 | 33% | 18 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 5 | 19% | 17 |
| fnc.bandit.Bandit 5.2.0 | 4 | 15% | 4 |
| Noran.BitchingElk 0.054 | 3 | 11% | 9 |
| lrem.micro.SpikeSoldier 0.4 | 3 | 11% | 7 |
| sch.Simone 0.3d | 1 | 4% | 7 |
| com.cohesiva.robocode.ManOwaR 1.0 | 1 | 4% | 6 |
| stelo.PatternRobot 1.0 | 1 | 4% | 1 |
| fullsail.SweetTea 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 54378 melee ticks, 16191 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 31 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 18661 sent, 17007 reached their opponent, 2887 virtual hits (17.0% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 142 over 2 battles (71.0 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.6 | 58 / 70 | 1.49 | 21.8% | 14300 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.8% | 58 |
| vuen.Cake 2.51 | 2.0 | 13.3% | 4 |
| radnor.DoctorBob 1.42 | 3.5 | 12.1% | 1 |
| kawigi.nano.Lib 1.0 | 3.5 | 12.7% | 5 |
| urdos.URDOS 1.3 | 5.0 | 8.7% | 0 |
| adt.Ar1 2.1 | 6.0 | 7.6% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 7.0 | 7.1% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 8.0 | 5.8% | 1 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.2% | 0 |
| oa.weak.FlyMk1 0.1 | 9.5 | 5.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 95.9 | 31 / 35 | 7150 |
| 2 | 1 | 71.9 | 93.3 | 27 / 35 | 7150 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 35 | 91% |
| kawigi.nano.Lib 1.0 | 11 | 100% |
| radnor.DoctorBob 1.42 | 10 | 100% |
| adt.Ar1 2.1 | 3 | 67% |
| urdos.URDOS 1.3 | 1 | 100% |
| ghent.ArthurPanzergon 1.0.0 | 1 | 100% |
| oa.weak.FlyMk1 0.1 | 1 | 100% |

Hadur died in 12 of 70 rounds, at a mean tick of 607. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.nano.Lib 1.0 | 4 | 33% | 16 |
| vuen.Cake 2.51 | 3 | 25% | 34 |
| radnor.DoctorBob 1.42 | 2 | 17% | 9 |
| urdos.URDOS 1.3 | 2 | 17% | 5 |
| bwbaugh.nano.Tirunculus 0.0.0a | 1 | 8% | 1 |
| ghent.ArthurPanzergon 1.0.0 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 38604 melee ticks, 16446 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 105 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 105 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 11620 sent, 9954 reached their opponent, 2806 virtual hits (28.2% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 118 over 2 battles (59.0 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 88.3 | 26 / 70 | 2.06 | 19.5% | 13139 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.5 | 20.3% | 36 |
| hadur117.Hadur 3.27mc | 1.5 | 19.5% | 26 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 13.5% | 6 |
| TNT.TNT 0.99.1 | 4.0 | 10.8% | 2 |
| josago.Jorgito 0.16 | 5.0 | 9.2% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.7% | 0 |
| tj.zombie1n 1.0.1 | 7.0 | 6.2% | 0 |
| rampancy.Durandal 2.1d | 8.0 | 5.1% | 0 |
| sp.Nanos.Ember 1.1 | 9.5 | 3.9% | 0 |
| spin.Bugstard 0.012b | 9.5 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.8 | 87.9 | 11 / 35 | 6377 |
| 2 | 1 | 71.2 | 88.6 | 15 / 35 | 6762 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 42 | 38% |
| TNT.TNT 0.99.1 | 6 | 83% |
| apc.LeeroyJenkins2 1.0 | 5 | 60% |
| josago.Jorgito 0.16 | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 44 of 70 rounds, at a mean tick of 2280. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 29 | 66% | 45 |
| apc.LeeroyJenkins2 1.0 | 7 | 16% | 10 |
| TNT.TNT 0.99.1 | 3 | 7% | 7 |
| josago.Jorgito 0.16 | 3 | 7% | 4 |
| css.Delitioner 0.11 | 2 | 5% | 4 |

Posture (Hadur's M records, 66 rounds): 58384 melee ticks, 113752 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 41 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 41 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 17868 sent, 16275 reached their opponent, 2509 virtual hits (15.4% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 85 over 2 battles (42.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 64.7 | 78.1 | 11 / 70 | 2.97 | 15.4% | 8367 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| justin.DemonicRage 3.4 | 1.0 | 17.6% | 25 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.5% | 29 |
| hadur117.Hadur 3.27mc | 3.0 | 15.4% | 11 |
| wompi.Numbat 2.1 | 4.0 | 12.4% | 1 |
| axeBots.HataMoto 3.09 | 5.5 | 9.4% | 3 |
| ms.Ares 0.19 | 5.5 | 8.9% | 1 |
| supersample.SuperBoxBot 1.0 | 7.0 | 6.1% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.4% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 9.0 | 3.8% | 0 |
| GarmBox.Oranges 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 63.7 | 75.6 | 5 / 35 | 3995 |
| 2 | 3 | 65.6 | 80.6 | 6 / 35 | 4372 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cb.fire.Firestarter 2.0f | 16 | 19% |
| justin.DemonicRage 3.4 | 13 | 46% |
| wompi.Numbat 2.1 | 3 | 67% |
| ms.Ares 0.19 | 1 | 0% |

Hadur died in 59 of 70 rounds, at a mean tick of 1117. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.DemonicRage 3.4 | 22 | 37% | 28 |
| cb.fire.Firestarter 2.0f | 21 | 36% | 25 |
| wompi.Numbat 2.1 | 9 | 15% | 10 |
| axeBots.HataMoto 3.09 | 5 | 8% | 5 |
| ms.Ares 0.19 | 2 | 3% | 2 |

Posture (Hadur's M records, 67 rounds): 49010 melee ticks, 29404 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 49 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15203 sent, 13462 reached their opponent, 2233 virtual hits (16.6% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 122 over 2 battles (61.0 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.7 | 58 / 70 | 1.39 | 22.1% | 12697 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.1% | 58 |
| jekl.StoneGhost 0.7 | 2.0 | 14.3% | 3 |
| origin.SleepSiphon 1.7b | 3.0 | 13.1% | 9 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 11.6% | 0 |
| mld.Wisdom 1.0 | 5.0 | 9.4% | 0 |
| gg.Wolverine 2.0 | 6.0 | 8.5% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 6.4% | 1 |
| DBall.NUKE 0.1 | 8.5 | 5.8% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.9% | 0 |
| sample.Fire 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.0 | 96.5 | 31 / 35 | 6412 |
| 2 | 1 | 72.7 | 94.9 | 27 / 35 | 6285 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jekl.StoneGhost 0.7 | 21 | 100% |
| origin.SleepSiphon 1.7b | 18 | 89% |
| pe.minimelee.SandboxMiniMelee 1.1 | 13 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 3 | 67% |
| DBall.NUKE 0.1 | 2 | 100% |
| gg.Wolverine 2.0 | 2 | 100% |
| mld.Wisdom 1.0 | 1 | 100% |
| spinnercat.Omen 1.0 | 1 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 1002. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| origin.SleepSiphon 1.7b | 6 | 46% | 18 |
| jekl.StoneGhost 0.7 | 4 | 31% | 19 |
| pe.minimelee.SandboxMiniMelee 1.1 | 1 | 8% | 17 |
| ers.nano.hawk.HawkLA 3.0m | 1 | 8% | 4 |
| mld.Wisdom 1.0 | 0 | 0% | 4 |
| gg.Wolverine 2.0 | 0 | 0% | 3 |
| DBall.NUKE 0.1 | 0 | 0% | 2 |
| spinnercat.Omen 1.0 | 0 | 0% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 67 rounds): 47059 melee ticks, 19396 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 24 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14612 sent, 12957 reached their opponent, 3000 virtual hits (23.2% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 80 over 2 battles (40.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.7 | 94.0 | 48 / 70 | 1.54 | 21.9% | 14052 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.9% | 48 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 17.0% | 11 |
| rtk.Tachikoma 1.0 | 3.0 | 15.8% | 8 |
| franzor.Lizt 1.3.1 | 4.5 | 10.6% | 1 |
| oog.melee.CapuletDroid 1.1 | 4.5 | 10.9% | 2 |
| exauge.GateKeeper 1.1.121g | 6.5 | 8.0% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.4% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.5% | 0 |
| sample.Target 1.0 | 9.0 | 2.2% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 96.2 | 25 / 35 | 7356 |
| 2 | 1 | 73.1 | 91.7 | 23 / 35 | 6696 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 31 | 81% |
| rsalesc.melee.Monk 0.3.6c | 17 | 53% |
| oog.melee.CapuletDroid 1.1 | 9 | 78% |
| franzor.Lizt 1.3.1 | 8 | 88% |

Hadur died in 22 of 70 rounds, at a mean tick of 1376. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Monk 0.3.6c | 8 | 36% | 25 |
| rtk.Tachikoma 1.0 | 6 | 27% | 28 |
| oog.melee.CapuletDroid 1.1 | 5 | 23% | 12 |
| exauge.GateKeeper 1.1.121g | 1 | 5% | 2 |
| lrem.micro.MoggFanatic 0.2 | 1 | 5% | 1 |
| franzor.Lizt 1.3.1 | 1 | 5% | 0 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 56484 melee ticks, 42455 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 24 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 17049 sent, 15442 reached their opponent, 2971 virtual hits (19.2% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 175 over 2 battles (87.5 per battle, most in one battle 88). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 95.4 | 54 / 70 | 1.41 | 21.3% | 11201 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.3% | 54 |
| tm.Yuugao 1.0 | 2.5 | 13.1% | 6 |
| Krabb.sliNk.Garm 0.9u | 3.0 | 12.0% | 7 |
| shrub.Vapour v159 | 3.5 | 11.3% | 2 |
| com.spp.robocode.MostlyHarmless 010 | 5.0 | 9.9% | 0 |
| m3thos.Eva00 1.1 | 6.5 | 7.9% | 0 |
| jwst.DAD.DarkAndDarker 1.1 | 6.5 | 8.0% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.5% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.0 | 5.2% | 0 |
| SHAM.WOW 1.4 | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 94.9 | 25 / 35 | 5349 |
| 2 | 1 | 72.0 | 95.9 | 29 / 35 | 5852 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 25 | 88% |
| Krabb.sliNk.Garm 0.9u | 14 | 79% |
| shrub.Vapour v159 | 9 | 89% |
| com.spp.robocode.MostlyHarmless 010 | 7 | 100% |
| jwst.DAD.DarkAndDarker 1.1 | 4 | 100% |
| qualidafial.MajorDick 1.0.1 | 1 | 100% |
| m3thos.Eva00 1.1 | 1 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 923. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| Krabb.sliNk.Garm 0.9u | 6 | 38% | 13 |
| tm.Yuugao 1.0 | 5 | 31% | 27 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 13% | 9 |
| com.spp.robocode.MostlyHarmless 010 | 2 | 13% | 9 |
| shrub.Vapour v159 | 1 | 6% | 4 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 3 |
| m3thos.Eva00 1.1 | 0 | 0% | 3 |
| SHAM.WOW 1.4 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 48027 melee ticks, 20310 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 49 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15385 sent, 13724 reached their opponent, 2717 virtual hits (19.8% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 110 over 2 battles (55.0 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.4 | 84.3 | 32 / 70 | 2.41 | 17.7% | 8433 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| positive.Portia 1.26e | 1.5 | 17.2% | 27 |
| hadur117.Hadur 3.27mc | 1.5 | 17.7% | 32 |
| kc.micro.Figment 1.0 | 3.0 | 14.1% | 5 |
| yagami.Tidus 0.11 | 4.0 | 10.5% | 0 |
| pedersen.Grishnakh 1.0 | 5.0 | 9.7% | 4 |
| mc2.enemy.Original 0.9 | 6.0 | 9.0% | 1 |
| dft.Calliope 5.6 | 7.0 | 7.3% | 0 |
| step.nanoPri 1.0 | 8.0 | 6.0% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.5 | 4.2% | 0 |
| rdm.Dueler 0.4x | 9.5 | 4.3% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.1 | 81.0 | 12 / 35 | 3905 |
| 2 | 1 | 68.6 | 87.6 | 20 / 35 | 4528 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 17 | 65% |
| kc.micro.Figment 1.0 | 15 | 87% |
| yagami.Tidus 0.11 | 4 | 100% |
| mc2.enemy.Original 0.9 | 3 | 100% |
| pedersen.Grishnakh 1.0 | 1 | 0% |
| dft.Calliope 5.6 | 1 | 100% |
| rdm.Dueler 0.4x | 1 | 0% |

Hadur died in 38 of 70 rounds, at a mean tick of 863. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 15 | 39% | 26 |
| kc.micro.Figment 1.0 | 13 | 34% | 24 |
| yagami.Tidus 0.11 | 3 | 8% | 5 |
| mc2.enemy.Original 0.9 | 2 | 5% | 7 |
| pedersen.Grishnakh 1.0 | 2 | 5% | 3 |
| dft.Calliope 5.6 | 2 | 5% | 3 |
| rdm.Dueler 0.4x | 1 | 3% | 0 |
| robar.nano.Assertive_Melee 0.2 | 0 | 0% | 1 |
| step.nanoPri 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 51615 melee ticks, 18811 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 48 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16315 sent, 14713 reached their opponent, 2186 virtual hits (14.9% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 135 over 2 battles (67.5 per battle, most in one battle 77). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 96.8 | 59 / 70 | 1.29 | 21.6% | 12417 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.6% | 59 |
| DTF.Kludgy 1.2b | 2.0 | 14.7% | 9 |
| ne.Chimera 1.2 | 3.5 | 12.4% | 0 |
| ejb.Polaris 1.0.1 | 3.5 | 12.7% | 2 |
| tvv.micro.Antares 1.1.1 | 5.5 | 9.5% | 0 |
| vStar.RAFzilla 2.15 | 5.5 | 8.8% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 7.5 | 5.7% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.2% | 0 |
| sam.Samspin 1.0 | 8.5 | 4.9% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 4.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 98.1 | 30 / 35 | 6248 |
| 2 | 1 | 72.1 | 95.6 | 29 / 35 | 6169 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 26 | 73% |
| ejb.Polaris 1.0.1 | 18 | 89% |
| ne.Chimera 1.2 | 14 | 100% |
| tvv.micro.Antares 1.1.1 | 3 | 100% |
| vStar.RAFzilla 2.15 | 3 | 100% |
| donjezza.Muncho 1.0 | 2 | 100% |
| kurios.DOSexe .9b | 2 | 100% |

Hadur died in 11 of 70 rounds, at a mean tick of 1021. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 8 | 73% | 24 |
| ejb.Polaris 1.0.1 | 2 | 18% | 22 |
| ne.Chimera 1.2 | 1 | 9% | 12 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 4 |
| kurios.DOSexe .9b | 0 | 0% | 4 |
| vStar.RAFzilla 2.15 | 0 | 0% | 2 |
| donjezza.Muncho 1.0 | 0 | 0% | 1 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 45512 melee ticks, 20737 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 24 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14563 sent, 12935 reached their opponent, 2439 virtual hits (18.9% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 149 over 2 battles (74.5 per battle, most in one battle 81). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 87.3 | 34 / 70 | 2.14 | 18.4% | 9321 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 18.4% | 34 |
| rz.Aleph 0.34 | 2.0 | 15.9% | 18 |
| cx.mini.Nimrod 0.55 | 3.0 | 11.6% | 6 |
| rdt199.Warlord 0.73 | 4.5 | 9.6% | 4 |
| djc.DynaBot 0.1.1 | 4.5 | 9.9% | 5 |
| uji.YellohFellah 1.0 | 7.0 | 7.5% | 2 |
| br2.MobyDickBot 1.6 | 7.0 | 8.0% | 1 |
| KiraNL.Chupacabra 0.4 | 7.0 | 8.3% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.9% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 5.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 85.7 | 18 / 35 | 4567 |
| 2 | 1 | 68.1 | 88.9 | 16 / 35 | 4754 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 20 | 70% |
| cx.mini.Nimrod 0.55 | 9 | 67% |
| rdt199.Warlord 0.73 | 8 | 75% |
| djc.DynaBot 0.1.1 | 6 | 33% |
| uji.YellohFellah 1.0 | 5 | 100% |
| br2.MobyDickBot 1.6 | 2 | 50% |

Hadur died in 36 of 70 rounds, at a mean tick of 915. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rdt199.Warlord 0.73 | 9 | 25% | 12 |
| rz.Aleph 0.34 | 8 | 22% | 27 |
| cx.mini.Nimrod 0.55 | 6 | 17% | 11 |
| djc.DynaBot 0.1.1 | 6 | 17% | 7 |
| jeremyreeder.Vincent 2011.12.09 | 4 | 11% | 5 |
| uji.YellohFellah 1.0 | 1 | 3% | 5 |
| br2.MobyDickBot 1.6 | 1 | 3% | 2 |
| KiraNL.Chupacabra 0.4 | 1 | 3% | 1 |

Posture (Hadur's M records, 67 rounds): 53411 melee ticks, 17144 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 25 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16789 sent, 15097 reached their opponent, 2140 virtual hits (14.2% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 133 over 2 battles (66.5 per battle, most in one battle 68). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.1 | 88.3 | 48 / 70 | 2.06 | 19.3% | 9132 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.3% | 48 |
| darkcanuck.Leon 1.01 | 2.0 | 13.4% | 8 |
| nat.PallasHawk 1.0 | 3.0 | 13.3% | 6 |
| bts.wiki.RipCurl 0.9b | 4.0 | 12.0% | 6 |
| brainfade.melee.Genghis 0.36 | 5.0 | 9.7% | 0 |
| cs.sheldor.Talon 1.1 | 6.5 | 7.7% | 1 |
| jrm.Test0 1.0 | 6.5 | 7.7% | 0 |
| jp.Perpy 16.0 | 8.0 | 6.2% | 0 |
| jaybot.bots.Oddball 4.0 | 9.5 | 5.5% | 0 |
| stuff.Vlad 0.1 | 9.5 | 5.2% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 88.9 | 23 / 35 | 4445 |
| 2 | 1 | 69.2 | 87.6 | 25 / 35 | 4687 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 17 | 100% |
| darkcanuck.Leon 1.01 | 16 | 94% |
| bts.wiki.RipCurl 0.9b | 14 | 64% |
| brainfade.melee.Genghis 0.36 | 5 | 100% |
| stuff.Vlad 0.1 | 1 | 0% |
| cs.sheldor.Talon 1.1 | 1 | 100% |
| jrm.Test0 1.0 | 1 | 100% |

Hadur died in 22 of 70 rounds, at a mean tick of 571. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bts.wiki.RipCurl 0.9b | 8 | 36% | 15 |
| darkcanuck.Leon 1.01 | 4 | 18% | 21 |
| brainfade.melee.Genghis 0.36 | 3 | 14% | 7 |
| jrm.Test0 1.0 | 2 | 9% | 6 |
| jp.Perpy 16.0 | 2 | 9% | 2 |
| nat.PallasHawk 1.0 | 1 | 5% | 16 |
| cs.sheldor.Talon 1.1 | 1 | 5% | 2 |
| jaybot.bots.Oddball 4.0 | 1 | 5% | 1 |

Posture (Hadur's M records, 66 rounds): 41104 melee ticks, 12688 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 39 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13826 sent, 12157 reached their opponent, 2085 virtual hits (17.2% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 107 over 2 battles (53.5 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.3 | 85.6 | 31 / 70 | 2.30 | 17.4% | 9246 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 17.4% | 31 |
| ags.Glacier 0.2.11 | 2.0 | 16.7% | 13 |
| mn.Combat 3.25.0 | 3.0 | 15.1% | 17 |
| shinh.Entangled 0.3 | 4.5 | 11.3% | 8 |
| gh.micro.Gruweltje 0.7 | 4.5 | 10.9% | 0 |
| apc.Colossus2 0.17 | 6.0 | 8.2% | 0 |
| stelo.Wang 1.0 | 7.0 | 7.4% | 1 |
| ayk.WallHugger 1.0 | 8.0 | 5.1% | 0 |
| maribo.FollowFire 1 | 9.0 | 4.9% | 0 |
| sample.Tracker 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.0 | 84.8 | 15 / 35 | 4581 |
| 2 | 1 | 67.6 | 86.3 | 16 / 35 | 4665 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 21 | 71% |
| mn.Combat 3.25.0 | 16 | 63% |
| shinh.Entangled 0.3 | 4 | 75% |
| stelo.Wang 1.0 | 2 | 50% |
| gh.micro.Gruweltje 0.7 | 2 | 100% |

Hadur died in 39 of 70 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 12 | 31% | 25 |
| mn.Combat 3.25.0 | 11 | 28% | 21 |
| shinh.Entangled 0.3 | 7 | 18% | 11 |
| stelo.Wang 1.0 | 3 | 8% | 4 |
| apc.Colossus2 0.17 | 3 | 8% | 3 |
| gh.micro.Gruweltje 0.7 | 2 | 5% | 5 |
| maribo.FollowFire 1 | 1 | 3% | 1 |

Posture (Hadur's M records, 66 rounds): 47891 melee ticks, 20022 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 40 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13872 sent, 12126 reached their opponent, 1907 virtual hits (15.7% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 118 over 2 battles (59.0 per battle, most in one battle 60). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 97.3 | 61 / 70 | 1.21 | 25.2% | 13971 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 25.2% | 61 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 17.2% | 5 |
| sanyi.mikrobi.Roberto 1.0 | 3.0 | 12.1% | 3 |
| co.edu.usb.rc.LidisTron 1.0 | 5.0 | 9.5% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.5 | 8.6% | 0 |
| Lo_Ian.Gandalf_V4 4.0 | 5.5 | 9.8% | 1 |
| sheldor.micro.PointInLineRRAL 1.0 | 6.0 | 8.7% | 0 |
| pa.Improved 1.0 | 8.0 | 7.1% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.7 | 97.5 | 31 / 35 | 6704 |
| 2 | 1 | 74.3 | 97.1 | 30 / 35 | 7267 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 41 | 95% |
| sanyi.mikrobi.Roberto 1.0 | 13 | 85% |
| sheldor.micro.PointInLineRRAL 1.0 | 4 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 3 | 100% |
| pa.Improved 1.0 | 3 | 100% |
| dmh.robocode.robot.RedDwarf 0.4 | 1 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 0% |

Hadur died in 9 of 70 rounds, at a mean tick of 922. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 5 | 56% | 39 |
| sanyi.mikrobi.Roberto 1.0 | 3 | 33% | 14 |
| Lo_Ian.Gandalf_V4 4.0 | 1 | 11% | 4 |
| sheldor.micro.PointInLineRRAL 1.0 | 0 | 0% | 4 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 4 |
| pa.Improved 1.0 | 0 | 0% | 3 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 40571 melee ticks, 18595 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 73 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 73 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 11782 sent, 10410 reached their opponent, 2753 virtual hits (26.4% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 138 over 2 battles (69.0 per battle, most in one battle 77). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 90.0 | 46 / 70 | 1.90 | 20.3% | 11510 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.3% | 46 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.5% | 8 |
| mld.DustBunny 3.8 | 3.0 | 12.2% | 2 |
| emp.Yngwie 1.11 | 3.5 | 12.2% | 10 |
| kawigi.robot.Girl 1.2 | 5.5 | 9.3% | 3 |
| cb.nano.Insomnia 1.0 | 5.5 | 9.5% | 1 |
| Grystrion.TrackerWO 1.0 | 7.0 | 7.4% | 0 |
| divineomega.TrialBot 0.003 | 8.5 | 5.3% | 0 |
| lambdaxy.TBot 0.1 | 8.5 | 6.5% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 88.6 | 22 / 35 | 6000 |
| 2 | 1 | 70.7 | 91.4 | 24 / 35 | 5510 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 17 | 71% |
| kawigi.micro.Shiz 1.1 | 15 | 87% |
| mld.DustBunny 3.8 | 9 | 100% |
| kawigi.robot.Girl 1.2 | 8 | 88% |
| cb.nano.Insomnia 1.0 | 5 | 100% |

Hadur died in 24 of 70 rounds, at a mean tick of 1004. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 11 | 46% | 27 |
| kawigi.micro.Shiz 1.1 | 4 | 17% | 10 |
| cb.nano.Insomnia 1.0 | 3 | 13% | 5 |
| mld.DustBunny 3.8 | 2 | 8% | 16 |
| kawigi.robot.Girl 1.2 | 2 | 8% | 4 |
| divineomega.TrialBot 0.003 | 1 | 4% | 7 |
| Grystrion.TrackerWO 1.0 | 1 | 4% | 1 |

Posture (Hadur's M records, 67 rounds): 53434 melee ticks, 19916 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 48 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 17162 sent, 15552 reached their opponent, 2677 virtual hits (17.2% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 120 over 2 battles (60.0 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 94.8 | 59 / 70 | 1.47 | 22.3% | 13174 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.3% | 59 |
| gh.Griezel 0.5.2 | 2.0 | 15.7% | 6 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.0 | 13.5% | 1 |
| techdude.forest.FlamingForest 1.1 | 4.0 | 9.8% | 4 |
| bvh.fnr.Fenrir 0.36l | 5.5 | 9.3% | 0 |
| stelo.IntrinsicVolatility 1.4 | 6.0 | 7.5% | 0 |
| tvv.nano.Polaris 1.2 | 6.5 | 8.1% | 0 |
| asd.Cthulhu 1.3 | 8.5 | 5.2% | 0 |
| repositorio.NanoStep 1.0 | 8.5 | 4.9% | 0 |
| divineomega.DivineBot 1.9.4.5 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 91.7 | 28 / 35 | 6534 |
| 2 | 1 | 74.0 | 97.8 | 31 / 35 | 6640 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 37 | 95% |
| techdude.forest.FlamingForest 1.1 | 12 | 100% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 7 | 100% |
| stelo.IntrinsicVolatility 1.4 | 3 | 100% |
| tvv.nano.Polaris 1.2 | 1 | 100% |
| bvh.fnr.Fenrir 0.36l | 1 | 100% |

Hadur died in 11 of 70 rounds, at a mean tick of 791. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| techdude.forest.FlamingForest 1.1 | 3 | 27% | 17 |
| gh.Griezel 0.5.2 | 2 | 18% | 32 |
| stelo.IntrinsicVolatility 1.4 | 2 | 18% | 4 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 1 | 9% | 10 |
| tvv.nano.Polaris 1.2 | 1 | 9% | 4 |
| divineomega.DivineBot 1.9.4.5 | 1 | 9% | 1 |
| asd.Cthulhu 1.3 | 1 | 9% | 1 |
| bvh.fnr.Fenrir 0.36l | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 52230 melee ticks, 26117 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 17 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 17 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 17302 sent, 15693 reached their opponent, 2618 virtual hits (16.7% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 155 over 2 battles (77.5 per battle, most in one battle 89). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 90.8 | 50 / 70 | 1.83 | 21.2% | 13036 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.2% | 50 |
| oog.melee.Mercutio 1.0 | 2.5 | 13.2% | 8 |
| et.Predator 1.8 | 2.5 | 13.1% | 5 |
| cx.BlestPain 1.41 | 4.0 | 11.2% | 4 |
| ahf.NanoAndrew .4 | 5.5 | 9.8% | 2 |
| maribo.melee.BMV 0.1 | 6.0 | 9.4% | 1 |
| nic.Nicator 2.4 | 6.5 | 9.1% | 0 |
| tex.Longbot 0.4 | 8.5 | 5.5% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.5 | 5.2% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 89.8 | 25 / 35 | 6337 |
| 2 | 1 | 72.1 | 91.7 | 25 / 35 | 6699 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| oog.melee.Mercutio 1.0 | 18 | 94% |
| cx.BlestPain 1.41 | 15 | 93% |
| et.Predator 1.8 | 14 | 93% |
| ahf.NanoAndrew .4 | 4 | 100% |
| nic.Nicator 2.4 | 1 | 100% |
| edu.otg.spr.TheTeacher 1.2 | 1 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 836. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| et.Predator 1.8 | 7 | 35% | 16 |
| ahf.NanoAndrew .4 | 5 | 25% | 8 |
| cx.BlestPain 1.41 | 3 | 15% | 19 |
| maribo.melee.BMV 0.1 | 3 | 15% | 3 |
| oog.melee.Mercutio 1.0 | 2 | 10% | 17 |
| nic.Nicator 2.4 | 0 | 0% | 4 |
| edu.otg.spr.TheTeacher 1.2 | 0 | 0% | 2 |
| tex.Longbot 0.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 52548 melee ticks, 35495 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 50 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 17086 sent, 15480 reached their opponent, 3305 virtual hits (21.4% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 141 over 2 battles (70.5 per battle, most in one battle 72). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 92.1 | 49 / 70 | 1.63 | 22.6% | 10229 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.6% | 49 |
| agd.Mooserwirt2 2.7 | 2.5 | 13.8% | 3 |
| uji.DBH 1.1 | 2.5 | 13.8% | 5 |
| sigterm.Sigterm 1.0 | 4.5 | 9.8% | 6 |
| ratosh.Nobo 0.21 | 4.5 | 10.0% | 0 |
| kawigi.mini.Fhqwhgads 1.1 | 6.5 | 8.4% | 3 |
| spinnercat.Robovirus 2.718 | 6.5 | 8.6% | 4 |
| stelo.WangRobot 1.0 | 8.0 | 7.2% | 0 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 9.0 | 5.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 91.1 | 24 / 35 | 5354 |
| 2 | 1 | 70.3 | 93.2 | 25 / 35 | 4875 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 20 | 85% |
| sigterm.Sigterm 1.0 | 14 | 71% |
| agd.Mooserwirt2 2.7 | 12 | 83% |
| stelo.WangRobot 1.0 | 7 | 100% |
| spinnercat.Robovirus 2.718 | 4 | 50% |
| kawigi.mini.Fhqwhgads 1.1 | 2 | 0% |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 2 | 100% |
| ratosh.Nobo 0.21 | 1 | 100% |

Hadur died in 21 of 70 rounds, at a mean tick of 891. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.DBH 1.1 | 6 | 29% | 19 |
| sigterm.Sigterm 1.0 | 4 | 19% | 9 |
| agd.Mooserwirt2 2.7 | 3 | 14% | 17 |
| ratosh.Nobo 0.21 | 3 | 14% | 8 |
| kawigi.mini.Fhqwhgads 1.1 | 2 | 10% | 4 |
| stelo.WangRobot 1.0 | 1 | 5% | 6 |
| spinnercat.Robovirus 2.718 | 1 | 5% | 3 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 1 | 5% | 2 |

Posture (Hadur's M records, 66 rounds): 44111 melee ticks, 20433 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 144 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 144 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13159 sent, 11715 reached their opponent, 2484 virtual hits (21.2% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 125 over 2 battles (62.5 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 98.7 | 67 / 70 | 1.11 | 22.9% | 13218 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.9% | 67 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 14.9% | 2 |
| mld.Infinity 2.2 | 3.5 | 11.9% | 0 |
| krillr.mini.JointStrike 2.0.0 | 4.0 | 11.2% | 0 |
| erdnis.Rover 0.3 | 4.5 | 10.7% | 1 |
| patson.PatsonTestBot 1.0 | 6.0 | 8.7% | 0 |
| mbh.Mbh 0.1 | 7.0 | 7.7% | 0 |
| pac.ABC 2.1 | 8.0 | 6.0% | 0 |
| pbg.R2D2 1.0 | 9.0 | 4.5% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.2 | 99.4 | 34 / 35 | 6659 |
| 2 | 1 | 73.9 | 98.1 | 33 / 35 | 6559 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 41 | 100% |
| mld.Infinity 2.2 | 12 | 100% |
| krillr.mini.JointStrike 2.0.0 | 6 | 100% |
| erdnis.Rover 0.3 | 5 | 100% |
| patson.PatsonTestBot 1.0 | 3 | 100% |

Hadur died in 3 of 70 rounds, at a mean tick of 659. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 1 | 33% | 21 |
| krillr.mini.JointStrike 2.0.0 | 1 | 33% | 17 |
| erdnis.Rover 0.3 | 1 | 33% | 11 |
| mld.Infinity 2.2 | 0 | 0% | 10 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 6 |
| mbh.Mbh 0.1 | 0 | 0% | 3 |

Posture (Hadur's M records, 66 rounds): 41600 melee ticks, 14232 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 24 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13611 sent, 12031 reached their opponent, 2676 virtual hits (22.2% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 119 over 2 battles (59.5 per battle, most in one battle 66). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.2 | 95.2 | 55 / 70 | 1.43 | 22.5% | 13798 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.5% | 55 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.5% | 10 |
| catcat20.Rabbit 0.001 | 3.5 | 11.1% | 3 |
| fwb.Nine 1.0.1 | 4.0 | 11.1% | 2 |
| nz.jdc.nano.GridFu 1.0 | 5.0 | 10.1% | 0 |
| m3thos.mini.Eva01 0.5.5 | 5.5 | 8.6% | 0 |
| ntc.ControlledChaos 1.1.4 | 7.0 | 5.8% | 0 |
| bayen.nut.Squirrel 1.615 | 8.5 | 5.3% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 8.5 | 5.1% | 0 |
| djdjdj.NanoSkunk10 1.0 | 10.0 | 4.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 96.2 | 28 / 35 | 6785 |
| 2 | 1 | 73.1 | 94.3 | 27 / 35 | 7013 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 32 | 88% |
| fwb.Nine 1.0.1 | 15 | 100% |
| catcat20.Rabbit 0.001 | 11 | 91% |
| nz.jdc.nano.GridFu 1.0 | 1 | 100% |
| sample.MyFirstJuniorRobot 1.0 | 1 | 100% |

Hadur died in 15 of 70 rounds, at a mean tick of 1061. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 9 | 60% | 33 |
| catcat20.Rabbit 0.001 | 3 | 20% | 17 |
| fwb.Nine 1.0.1 | 2 | 13% | 5 |
| nz.jdc.nano.GridFu 1.0 | 1 | 7% | 4 |
| sample.MyFirstJuniorRobot 1.0 | 0 | 0% | 4 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 3 |
| djdjdj.NanoSkunk10 1.0 | 0 | 0% | 2 |
| bayen.nut.Squirrel 1.615 | 0 | 0% | 1 |
| ntc.ControlledChaos 1.1.4 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 54865 melee ticks, 16917 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 23 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16521 sent, 14973 reached their opponent, 3140 virtual hits (21.0% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 95 over 2 battles (47.5 per battle, most in one battle 53). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.9 | 95.7 | 54 / 70 | 1.39 | 22.0% | 12647 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.0% | 54 |
| eem.EvBot v4.6.16 | 2.0 | 15.6% | 11 |
| dummy.mini.Scimitar 1.01 | 3.0 | 14.3% | 4 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 12.1% | 1 |
| eld.Hmm 1.0 | 5.0 | 8.0% | 1 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.8% | 0 |
| PSW.Relentless 0.1 | 7.0 | 5.5% | 0 |
| fire219.CatBot 1.0 | 8.0 | 5.4% | 0 |
| el.JumpShoot 0.2 | 9.0 | 5.2% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.1 | 97.1 | 27 / 35 | 6297 |
| 2 | 1 | 72.8 | 94.3 | 27 / 35 | 6350 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 45 | 84% |
| dummy.mini.Scimitar 1.01 | 9 | 89% |
| cf.RiO.RiOx 4.2.1 | 5 | 100% |
| eld.Hmm 1.0 | 3 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 1193. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 7 | 44% | 38 |
| cf.RiO.RiOx 4.2.1 | 5 | 31% | 8 |
| dummy.mini.Scimitar 1.01 | 3 | 19% | 15 |
| PSW.Relentless 0.1 | 1 | 6% | 1 |
| eld.Hmm 1.0 | 0 | 0% | 5 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 2 |
| el.JumpShoot 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 57390 melee ticks, 31742 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 67 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 67 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16534 sent, 14956 reached their opponent, 2507 virtual hits (16.8% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 90 over 2 battles (45.0 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 94.5 | 47 / 70 | 1.44 | 22.7% | 10432 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.7% | 47 |
| pe.SandboxDT 2.71m | 2.0 | 16.7% | 13 |
| kvk.HebusLeTroll 0.35 | 3.0 | 15.7% | 6 |
| jlm.javaDisturbance 0.59 | 4.0 | 12.4% | 3 |
| bigpete.Stewie 1.0 | 5.0 | 9.6% | 1 |
| tad.Dalek98 0.98 | 6.0 | 6.6% | 0 |
| yk.JahRoslav 1.1 | 7.5 | 5.9% | 0 |
| gg.Squaraus 0.6 | 7.5 | 6.1% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.0 | 93.9 | 22 / 35 | 5186 |
| 2 | 1 | 71.9 | 95.0 | 25 / 35 | 5246 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kvk.HebusLeTroll 0.35 | 25 | 84% |
| pe.SandboxDT 2.71m | 23 | 57% |
| jlm.javaDisturbance 0.59 | 11 | 82% |
| bigpete.Stewie 1.0 | 3 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 23 of 70 rounds, at a mean tick of 1153. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 14 | 61% | 31 |
| jlm.javaDisturbance 0.59 | 5 | 22% | 14 |
| kvk.HebusLeTroll 0.35 | 4 | 17% | 16 |
| pbg.NinjaX 1.2 | 0 | 0% | 4 |
| bigpete.Stewie 1.0 | 0 | 0% | 2 |
| tad.Dalek98 0.98 | 0 | 0% | 1 |
| gg.Squaraus 0.6 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 51120 melee ticks, 22509 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 18 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 17 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 1.

Targeting waves (66 rounds): 14745 sent, 13357 reached their opponent, 1815 virtual hits (13.6% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 78 over 2 battles (39.0 per battle, most in one battle 43). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.0 | 96.7 | 61 / 70 | 1.30 | 22.8% | 13698 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.8% | 61 |
| pe.SandboxLump 1.52 | 2.0 | 16.4% | 7 |
| cre.Karolos 0.32 | 3.0 | 13.1% | 2 |
| stelo.AreaTargetingBot 1.1 | 4.0 | 10.0% | 0 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.5 | 9.2% | 0 |
| stelo.RamTrackSurfer 1.2 | 6.0 | 8.7% | 0 |
| cw.megas.Blade 0.8 | 6.5 | 8.6% | 0 |
| sample.Walls 1.0 | 8.0 | 6.5% | 0 |
| cli.WasteOfAmmo 1.0 | 9.5 | 2.2% | 0 |
| rrh.Iwillfindyou 2.0 | 9.5 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.5 | 96.8 | 30 / 35 | 6950 |
| 2 | 1 | 73.6 | 96.5 | 31 / 35 | 6748 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 33 | 94% |
| cre.Karolos 0.32 | 20 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 4 | 100% |
| stelo.AreaTargetingBot 1.1 | 4 | 100% |
| stelo.RamTrackSurfer 1.2 | 1 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |

Hadur died in 10 of 70 rounds, at a mean tick of 760. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 4 | 40% | 28 |
| cre.Karolos 0.32 | 4 | 40% | 24 |
| cw.megas.Blade 0.8 | 1 | 10% | 3 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 10% | 3 |
| stelo.RamTrackSurfer 1.2 | 0 | 0% | 5 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 3 |
| sample.Walls 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 39469 melee ticks, 15556 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 603 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 336 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 2.

Targeting waves (66 rounds): 12259 sent, 10676 reached their opponent, 3222 virtual hits (30.2% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 97 over 2 battles (48.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 82.9 | 37 / 70 | 2.54 | 17.4% | 8417 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 17.4% | 37 |
| rz.GlowBlowMelee 1.4 | 2.0 | 13.8% | 11 |
| davidalves.Phoenix 0.54 | 3.5 | 13.0% | 7 |
| florent.XSeries.X2 0.12 | 4.0 | 12.2% | 6 |
| pedersen.Ugluk 1.1.1 | 4.5 | 12.7% | 8 |
| oog.melee.Corsair 1.0 | 6.0 | 10.3% | 1 |
| lunchie.Lunchbox 0.93 | 7.5 | 6.0% | 0 |
| stelo.SoJNanoMelee 1.1 | 7.5 | 6.1% | 2 |
| evd.X1 0.01 | 9.5 | 4.3% | 0 |
| as.FrankTheTank 1.3 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.9 | 80.6 | 16 / 35 | 4027 |
| 2 | 1 | 67.7 | 85.1 | 21 / 35 | 4390 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.GlowBlowMelee 1.4 | 16 | 81% |
| pedersen.Ugluk 1.1.1 | 10 | 70% |
| davidalves.Phoenix 0.54 | 7 | 86% |
| florent.XSeries.X2 0.12 | 5 | 100% |
| oog.melee.Corsair 1.0 | 4 | 100% |
| lunchie.Lunchbox 0.93 | 2 | 100% |

Hadur died in 34 of 70 rounds, at a mean tick of 701. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.GlowBlowMelee 1.4 | 11 | 32% | 24 |
| florent.XSeries.X2 0.12 | 7 | 21% | 10 |
| pedersen.Ugluk 1.1.1 | 5 | 15% | 12 |
| davidalves.Phoenix 0.54 | 4 | 12% | 8 |
| oog.melee.Corsair 1.0 | 3 | 9% | 12 |
| evd.X1 0.01 | 2 | 6% | 2 |
| lunchie.Lunchbox 0.93 | 1 | 3% | 2 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 66 rounds): 44208 melee ticks, 12880 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 47 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14681 sent, 12969 reached their opponent, 2242 virtual hits (17.3% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 95 over 2 battles (47.5 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 86.5 | 47 / 70 | 2.21 | 18.9% | 8792 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 18.9% | 47 |
| voidious.mini.BrokenSword 2.0.3 | 2.5 | 13.3% | 7 |
| voidious.micro.BlitzBat 1.05 | 2.5 | 13.2% | 4 |
| jdw.Hurricane 1.4 | 4.0 | 12.3% | 4 |
| gre.svman4.Morfeas 1.4.1 | 5.5 | 9.4% | 4 |
| ds.Oo 2.2 | 5.5 | 9.8% | 3 |
| awesomeness.Elite 1.0 | 7.5 | 6.5% | 0 |
| adt.Ar2 1.1 | 7.5 | 6.7% | 0 |
| gjr.Cephalosporin 0.1 | 9.0 | 6.0% | 0 |
| amk.ChumbaMini 0.2 | 10.0 | 3.9% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.2 | 84.8 | 23 / 35 | 4452 |
| 2 | 1 | 69.1 | 88.3 | 24 / 35 | 4340 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 15 | 87% |
| voidious.micro.BlitzBat 1.05 | 15 | 93% |
| jdw.Hurricane 1.4 | 14 | 100% |
| amk.ChumbaMini 0.2 | 2 | 50% |
| ds.Oo 2.2 | 2 | 100% |
| awesomeness.Elite 1.0 | 1 | 100% |
| gjr.Cephalosporin 0.1 | 1 | 100% |
| gre.svman4.Morfeas 1.4.1 | 1 | 100% |

Hadur died in 23 of 70 rounds, at a mean tick of 532. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ds.Oo 2.2 | 7 | 30% | 16 |
| voidious.mini.BrokenSword 2.0.3 | 6 | 26% | 14 |
| voidious.micro.BlitzBat 1.05 | 3 | 13% | 16 |
| adt.Ar2 1.1 | 3 | 13% | 5 |
| amk.ChumbaMini 0.2 | 2 | 9% | 4 |
| jdw.Hurricane 1.4 | 1 | 4% | 8 |
| gre.svman4.Morfeas 1.4.1 | 1 | 4% | 3 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 2 |
| awesomeness.Elite 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 68 rounds): 39823 melee ticks, 9532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 20 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 20 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 14524 sent, 12865 reached their opponent, 2157 virtual hits (16.8% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 109 over 2 battles (54.5 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.4 | 94.8 | 57 / 70 | 1.47 | 22.3% | 14280 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.3% | 57 |
| ak.Fermat 2.0 | 2.0 | 15.1% | 5 |
| shu.nitro.LENIN .T34 | 3.0 | 12.9% | 3 |
| lrem.Spectre 0.4.4 | 4.0 | 11.6% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 5.5 | 9.7% | 1 |
| js.PinBall 1.6 | 5.5 | 9.6% | 2 |
| gh.mini.GrubbmOne 1.0 | 7.5 | 6.8% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.5 | 6.6% | 1 |
| sample.SpinBot 1.0 | 9.0 | 4.1% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.4 | 93.7 | 28 / 35 | 7230 |
| 2 | 1 | 73.4 | 95.9 | 29 / 35 | 7050 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 28 | 96% |
| shu.nitro.LENIN .T34 | 17 | 94% |
| lrem.Spectre 0.4.4 | 10 | 100% |
| jaybot.adv.bots.JayBot 2.0 | 2 | 100% |
| js.PinBall 1.6 | 2 | 50% |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 780. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 5 | 38% | 22 |
| lrem.Spectre 0.4.4 | 3 | 23% | 16 |
| shu.nitro.LENIN .T34 | 2 | 15% | 19 |
| jaybot.adv.bots.JayBot 2.0 | 1 | 8% | 5 |
| js.PinBall 1.6 | 1 | 8% | 4 |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 8% | 2 |
| sample.SpinBot 1.0 | 0 | 0% | 1 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 48027 melee ticks, 16956 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 20 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 20 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15684 sent, 14023 reached their opponent, 3461 virtual hits (24.7% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 104 over 2 battles (52.0 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 94.1 | 60 / 70 | 1.53 | 21.3% | 10957 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.3% | 60 |
| mk.Alpha 0.2.1 | 2.5 | 12.4% | 5 |
| EH.Eagle 1.0.6 | 3.0 | 11.2% | 1 |
| sheldor.melee.nano.TestMelee 0.1 | 4.5 | 10.1% | 0 |
| throxbot.ThroxBot 0.1 | 6.0 | 8.8% | 1 |
| techdude.kombat.FlamingKombat 1.5 | 6.0 | 8.8% | 1 |
| joe.ADinosaur 1.0 | 6.5 | 8.6% | 0 |
| wee.Gem 1.8.4 | 6.5 | 9.0% | 2 |
| caimano.Furia_Ceca 0.22 | 9.0 | 6.9% | 0 |
| cs.Grudge 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 91.1 | 30 / 35 | 5098 |
| 2 | 1 | 72.4 | 97.1 | 30 / 35 | 5859 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 28 | 93% |
| EH.Eagle 1.0.6 | 14 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 6 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 5 | 100% |
| joe.ADinosaur 1.0 | 3 | 100% |
| throxbot.ThroxBot 0.1 | 3 | 100% |
| caimano.Furia_Ceca 0.22 | 2 | 100% |
| wee.Gem 1.8.4 | 2 | 50% |

Hadur died in 10 of 70 rounds, at a mean tick of 629. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 5 | 50% | 21 |
| throxbot.ThroxBot 0.1 | 2 | 20% | 8 |
| EH.Eagle 1.0.6 | 1 | 10% | 13 |
| joe.ADinosaur 1.0 | 1 | 10% | 7 |
| wee.Gem 1.8.4 | 1 | 10% | 3 |
| sheldor.melee.nano.TestMelee 0.1 | 0 | 0% | 9 |
| techdude.kombat.FlamingKombat 1.5 | 0 | 0% | 7 |
| caimano.Furia_Ceca 0.22 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 40896 melee ticks, 11899 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 26 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13378 sent, 11764 reached their opponent, 2600 virtual hits (22.1% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 110 over 2 battles (55.0 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 92.9 | 54 / 70 | 1.64 | 20.1% | 9353 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.1% | 54 |
| kid.test.NightFox .2 | 2.0 | 14.9% | 10 |
| uji.Antique 1.0 | 3.0 | 12.3% | 4 |
| qohnil.blot.BlotBot 3.61 | 4.0 | 10.4% | 1 |
| pfvicm.Sobieski 7.2.3b | 5.0 | 9.2% | 0 |
| ahr.ice.Ice 1.0.2 | 6.5 | 8.1% | 0 |
| amk.ChumbaWumba 0.3 | 6.5 | 8.1% | 1 |
| stelo.PianistNano 1.2 | 9.0 | 5.8% | 0 |
| matt.advanced.Katana 1.0 | 9.0 | 5.7% | 0 |
| stelo.Lifestealer 1.0 | 9.0 | 5.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 94.0 | 26 / 35 | 4561 |
| 2 | 1 | 70.0 | 91.7 | 28 / 35 | 4792 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 22 | 82% |
| uji.Antique 1.0 | 21 | 95% |
| amk.ChumbaWumba 0.3 | 7 | 100% |
| qohnil.blot.BlotBot 3.61 | 3 | 100% |
| pfvicm.Sobieski 7.2.3b | 2 | 100% |
| ahr.ice.Ice 1.0.2 | 2 | 100% |
| stelo.Lifestealer 1.0 | 1 | 100% |
| matt.advanced.Katana 1.0 | 1 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 798. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.test.NightFox .2 | 8 | 50% | 18 |
| uji.Antique 1.0 | 5 | 31% | 24 |
| qohnil.blot.BlotBot 3.61 | 3 | 19% | 11 |
| ahr.ice.Ice 1.0.2 | 0 | 0% | 5 |
| pfvicm.Sobieski 7.2.3b | 0 | 0% | 4 |
| amk.ChumbaWumba 0.3 | 0 | 0% | 4 |
| matt.advanced.Katana 1.0 | 0 | 0% | 2 |
| stelo.PianistNano 1.2 | 0 | 0% | 1 |
| stelo.Lifestealer 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 42659 melee ticks, 13494 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 23 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13844 sent, 12238 reached their opponent, 1893 virtual hits (15.5% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 85 over 2 battles (42.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 92.9 | 46 / 70 | 1.64 | 20.4% | 9884 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.4% | 46 |
| zyx.mega.YersiniaPestis 3.1 | 2.0 | 15.0% | 13 |
| deewiant.Anomaly 0.2 | 3.0 | 14.4% | 6 |
| myl.micro.Troodon 1.10 | 4.0 | 11.8% | 2 |
| jok.PheonixM 0.1.2 | 5.0 | 10.8% | 3 |
| ph.melee.ArcherME 0.3 | 6.0 | 7.4% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 7.0 | 6.1% | 0 |
| DBall.Anarchy 0.1 | 8.5 | 5.4% | 0 |
| ap.Frederick 1.1 | 9.0 | 4.3% | 0 |
| jangs.ns51 1.0 | 9.5 | 4.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 93.7 | 25 / 35 | 4978 |
| 2 | 1 | 70.8 | 92.1 | 21 / 35 | 4906 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 23 | 65% |
| deewiant.Anomaly 0.2 | 22 | 91% |
| myl.micro.Troodon 1.10 | 8 | 88% |
| jok.PheonixM 0.1.2 | 4 | 75% |
| ap.Frederick 1.1 | 1 | 100% |

Hadur died in 26 of 70 rounds, at a mean tick of 1044. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| zyx.mega.YersiniaPestis 3.1 | 12 | 46% | 28 |
| deewiant.Anomaly 0.2 | 6 | 23% | 24 |
| jok.PheonixM 0.1.2 | 6 | 23% | 8 |
| myl.micro.Troodon 1.10 | 1 | 4% | 6 |
| ph.melee.ArcherME 0.3 | 1 | 4% | 1 |
| DBall.Anarchy 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 54016 melee ticks, 27845 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 40 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 17297 sent, 15648 reached their opponent, 2402 virtual hits (15.4% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 95 over 2 battles (47.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.9 | 86.1 | 34 / 70 | 2.11 | 20.8% | 10183 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.8% | 34 |
| stelo.PastFuture 2.3.2 | 2.5 | 14.3% | 9 |
| darkcanuck.B26354 1.06 | 3.0 | 14.2% | 10 |
| oog.melee.Capulet 1.2 | 3.5 | 14.0% | 12 |
| intruder.PrairieWolf 2.61 | 5.0 | 10.7% | 4 |
| tripphippy.Alice 1.1 | 6.0 | 8.5% | 0 |
| fowl3628800.LightningBolt 2.6.0 | 7.5 | 6.9% | 1 |
| ntc.Opposite 1.5 | 7.5 | 7.6% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.6 | 84.3 | 16 / 35 | 5158 |
| 2 | 1 | 69.2 | 87.9 | 18 / 35 | 5025 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 19 | 68% |
| oog.melee.Capulet 1.2 | 16 | 63% |
| stelo.PastFuture 2.3.2 | 10 | 70% |
| tripphippy.Alice 1.1 | 2 | 100% |
| intruder.PrairieWolf 2.61 | 1 | 100% |
| ntc.Opposite 1.5 | 1 | 100% |

Hadur died in 36 of 70 rounds, at a mean tick of 975. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.PastFuture 2.3.2 | 11 | 31% | 18 |
| darkcanuck.B26354 1.06 | 10 | 28% | 23 |
| oog.melee.Capulet 1.2 | 10 | 28% | 21 |
| tripphippy.Alice 1.1 | 3 | 8% | 4 |
| intruder.PrairieWolf 2.61 | 1 | 3% | 2 |
| ntc.Opposite 1.5 | 1 | 3% | 2 |

Posture (Hadur's M records, 67 rounds): 52439 melee ticks, 18426 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 31 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15113 sent, 13579 reached their opponent, 2514 virtual hits (18.5% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 97 over 2 battles (48.5 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.8 | 81.4 | 31 / 70 | 2.67 | 17.3% | 8700 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.0 | 17.9% | 27 |
| hadur117.Hadur 3.27mc | 2.0 | 17.3% | 31 |
| gh.mini.Griezel 0.2 | 3.0 | 12.6% | 10 |
| d414.nano.Quantum 1.0.0 | 4.0 | 11.8% | 1 |
| spinnercat.micro.Tyger 0.1 | 5.0 | 10.9% | 2 |
| gh.nano.Grofvuil 0.2 | 6.5 | 7.3% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 7.5 | 5.6% | 0 |
| timmit.nano.TimDog 0.33 | 8.0 | 6.8% | 0 |
| fm.mammillarias 1.3 | 8.0 | 6.2% | 0 |
| tlp.ThreeLeggedPig 1 | 10.0 | 3.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.2 | 81.6 | 17 / 35 | 4397 |
| 2 | 2 | 66.5 | 81.3 | 14 / 35 | 4303 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 19 | 68% |
| gh.mini.Griezel 0.2 | 15 | 87% |
| d414.nano.Quantum 1.0.0 | 3 | 100% |
| spinnercat.micro.Tyger 0.1 | 2 | 100% |

Hadur died in 39 of 70 rounds, at a mean tick of 740. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 16 | 41% | 28 |
| gh.mini.Griezel 0.2 | 10 | 26% | 24 |
| d414.nano.Quantum 1.0.0 | 4 | 10% | 7 |
| spinnercat.micro.Tyger 0.1 | 4 | 10% | 5 |
| gh.nano.Grofvuil 0.2 | 2 | 5% | 2 |
| Gecko.ultimateGeckoBot 1.0 | 2 | 5% | 2 |
| fm.mammillarias 1.3 | 1 | 3% | 2 |

Posture (Hadur's M records, 66 rounds): 49047 melee ticks, 14680 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 31 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15521 sent, 13879 reached their opponent, 2303 virtual hits (16.6% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 111 over 2 battles (55.5 per battle, most in one battle 63). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 92.9 | 47 / 70 | 1.64 | 19.8% | 10150 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.8% | 47 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 15.2% | 17 |
| lxx.ConceptA 0.8 | 3.0 | 11.6% | 2 |
| vjik.UnViolation 1.1 | 4.5 | 9.8% | 0 |
| apc.botM 3.0 | 4.5 | 10.5% | 3 |
| bayen.UbaMicro 1.4 | 6.0 | 8.3% | 0 |
| panzer.Panzer 0.2 | 7.0 | 7.0% | 0 |
| conscience.Electron 1.3g | 8.5 | 6.5% | 0 |
| yk.JahMicro 1.0 | 8.5 | 6.4% | 1 |
| donjezza.Jezza 1.0 | 10.0 | 4.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 93.3 | 21 / 35 | 5352 |
| 2 | 1 | 69.6 | 92.4 | 26 / 35 | 4798 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 35 | 66% |
| apc.botM 3.0 | 9 | 78% |
| lxx.ConceptA 0.8 | 6 | 83% |
| vjik.UnViolation 1.1 | 4 | 100% |
| bayen.UbaMicro 1.4 | 3 | 100% |
| conscience.Electron 1.3g | 2 | 100% |
| panzer.Panzer 0.2 | 2 | 100% |
| donjezza.Jezza 1.0 | 1 | 100% |

Hadur died in 23 of 70 rounds, at a mean tick of 815. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 14 | 61% | 37 |
| lxx.ConceptA 0.8 | 4 | 17% | 8 |
| apc.botM 3.0 | 3 | 13% | 9 |
| vjik.UnViolation 1.1 | 1 | 4% | 9 |
| bayen.UbaMicro 1.4 | 1 | 4% | 2 |
| conscience.Electron 1.3g | 0 | 0% | 4 |
| yk.JahMicro 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 41370 melee ticks, 20447 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 47 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 47 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13858 sent, 12259 reached their opponent, 2102 virtual hits (17.1% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 211 over 2 battles (105.5 per battle, most in one battle 123). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.8 | 94.1 | 49 / 70 | 1.53 | 21.2% | 11632 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 21.2% | 49 |
| maribo.Quester 0.3 | 2.5 | 14.1% | 6 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 2.5 | 13.3% | 9 |
| gre.svman4.Leonidas 1.3.2 | 4.5 | 11.1% | 3 |
| labg.Cataclysm 2.05 | 4.5 | 10.2% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.5 | 7.6% | 1 |
| baal.nano.N 1.42 | 6.5 | 8.8% | 1 |
| zyx.micro.Ant 1.1 | 8.0 | 5.7% | 0 |
| sanja.First 0.1 | 9.0 | 5.1% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 10.0 | 3.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 94.6 | 26 / 35 | 6184 |
| 2 | 1 | 70.8 | 93.7 | 23 / 35 | 5448 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 18 | 100% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 17 | 59% |
| gre.svman4.Leonidas 1.3.2 | 12 | 83% |
| labg.Cataclysm 2.05 | 7 | 86% |
| baal.nano.N 1.42 | 3 | 67% |
| kinsen.melee.Angsaichmophobia 1.8c | 2 | 100% |
| zyx.micro.Ant 1.1 | 1 | 100% |

Hadur died in 21 of 70 rounds, at a mean tick of 1289. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| sheldor.melee.nano.NaturalScience 1.2.1 | 9 | 43% | 20 |
| maribo.Quester 0.3 | 4 | 19% | 21 |
| gre.svman4.Leonidas 1.3.2 | 3 | 14% | 11 |
| labg.Cataclysm 2.05 | 2 | 10% | 10 |
| baal.nano.N 1.42 | 1 | 5% | 3 |
| zyx.micro.Ant 1.1 | 1 | 5% | 2 |
| sanja.First 0.1 | 1 | 5% | 1 |
| kinsen.melee.Angsaichmophobia 1.8c | 0 | 0% | 1 |

Posture (Hadur's M records, 65 rounds): 57214 melee ticks, 22986 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (65 rounds): longest scan gap while four or more were alive 40 ticks (65 rounds over 8); rounds whose longest gap at any count was over 8: 65; robots dropped as dead without a death event: 0.

Targeting waves (65 rounds): 17439 sent, 15838 reached their opponent, 2301 virtual hits (14.5% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 162 over 2 battles (81.0 per battle, most in one battle 101). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.7 | 92.5 | 48 / 70 | 1.67 | 20.6% | 11521 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.6% | 48 |
| kid.Gladiator .7.2 | 2.0 | 16.1% | 9 |
| stelo.Spread 0.9 | 3.0 | 15.4% | 10 |
| tcf.Reach 3 | 4.5 | 10.5% | 0 |
| jcs.Seth 1.8 | 4.5 | 10.3% | 2 |
| cli.Dancer 1.1 | 6.0 | 9.3% | 1 |
| ratosh.Wesco 1.4 | 7.0 | 7.0% | 0 |
| amk.Punbot.Punbot 0.01 | 8.0 | 5.2% | 0 |
| sample.VelociRobot 1.0 | 9.0 | 3.0% | 0 |
| sample.RamFire 1.0 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 94.9 | 27 / 35 | 5720 |
| 2 | 1 | 71.2 | 90.2 | 21 / 35 | 5801 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 28 | 86% |
| kid.Gladiator .7.2 | 22 | 77% |
| jcs.Seth 1.8 | 6 | 67% |
| tcf.Reach 3 | 2 | 100% |
| cli.Dancer 1.1 | 1 | 100% |

Hadur died in 22 of 70 rounds, at a mean tick of 1105. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kid.Gladiator .7.2 | 10 | 45% | 30 |
| stelo.Spread 0.9 | 5 | 23% | 24 |
| jcs.Seth 1.8 | 4 | 18% | 8 |
| tcf.Reach 3 | 1 | 5% | 6 |
| amk.Punbot.Punbot 0.01 | 1 | 5% | 1 |
| cli.Dancer 1.1 | 1 | 5% | 1 |

Posture (Hadur's M records, 67 rounds): 57413 melee ticks, 30923 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 88 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 88 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 1.

Targeting waves (67 rounds): 17101 sent, 15453 reached their opponent, 2573 virtual hits (16.7% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 88 over 2 battles (44.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 84.9 | 22 / 70 | 2.36 | 16.9% | 8089 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.5 | 18.7% | 36 |
| hadur117.Hadur 3.27mc | 1.5 | 16.9% | 22 |
| gh.mini.Gruwel 0.9 | 3.0 | 12.8% | 7 |
| rz.HawkOnFire 0.1 | 4.5 | 11.9% | 1 |
| dmh.robocode.robot.BlackDeath 9.2 | 4.5 | 11.6% | 4 |
| myl.nano.KomoriNinja 1.1 | 6.5 | 6.5% | 0 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 7.0 | 6.1% | 0 |
| wit.Chuliath 1.0 | 7.5 | 6.0% | 0 |
| dans.Cinnamon 1.2 | 9.0 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 64.9 | 80.0 | 8 / 35 | 3885 |
| 2 | 1 | 67.8 | 89.8 | 14 / 35 | 4204 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 29 | 38% |
| gh.mini.Gruwel 0.9 | 12 | 50% |
| dmh.robocode.robot.BlackDeath 9.2 | 3 | 67% |
| rz.HawkOnFire 0.1 | 3 | 100% |

Hadur died in 48 of 70 rounds, at a mean tick of 1043. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 26 | 54% | 38 |
| gh.mini.Gruwel 0.9 | 8 | 17% | 11 |
| dmh.robocode.robot.BlackDeath 9.2 | 8 | 17% | 10 |
| rz.HawkOnFire 0.1 | 4 | 8% | 7 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 1 | 2% | 2 |
| stelo.MyAgileRobot 0.2 | 1 | 2% | 2 |

Posture (Hadur's M records, 67 rounds): 49326 melee ticks, 31220 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 24 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14673 sent, 13007 reached their opponent, 1879 virtual hits (14.4% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 131 over 2 battles (65.5 per battle, most in one battle 72). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.8 | 59 / 70 | 1.47 | 22.5% | 13022 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.5% | 59 |
| bzdp.Pansy 2.1 | 3.0 | 11.7% | 1 |
| alpha.RainingFire 1.0 | 3.0 | 11.6% | 3 |
| mz.Cork 0.1 | 4.0 | 11.2% | 2 |
| bvh.micro.Freya 0.3 | 4.5 | 10.9% | 3 |
| bvh.mini.Fenrir 0.39 | 5.5 | 10.7% | 0 |
| m3thos.Eva02 0.7.1 | 7.0 | 9.1% | 2 |
| dl.BetterWalls 1.0 | 8.5 | 4.8% | 0 |
| squidM.TentalceMeleeNano 1.1 | 8.5 | 4.3% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 92.7 | 28 / 35 | 6386 |
| 2 | 1 | 73.8 | 96.8 | 31 / 35 | 6636 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bzdp.Pansy 2.1 | 14 | 100% |
| mz.Cork 0.1 | 13 | 92% |
| bvh.micro.Freya 0.3 | 12 | 92% |
| m3thos.Eva02 0.7.1 | 8 | 100% |
| alpha.RainingFire 1.0 | 7 | 86% |
| bvh.mini.Fenrir 0.39 | 7 | 100% |
| sample.MyFirstRobot 1.0 | 1 | 100% |

Hadur died in 11 of 70 rounds, at a mean tick of 727. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| alpha.RainingFire 1.0 | 5 | 45% | 16 |
| bvh.micro.Freya 0.3 | 3 | 27% | 11 |
| m3thos.Eva02 0.7.1 | 2 | 18% | 8 |
| bzdp.Pansy 2.1 | 1 | 9% | 12 |
| mz.Cork 0.1 | 0 | 0% | 15 |
| bvh.mini.Fenrir 0.39 | 0 | 0% | 4 |
| sample.MyFirstRobot 1.0 | 0 | 0% | 1 |
| dl.BetterWalls 1.0 | 0 | 0% | 1 |
| squidM.TentalceMeleeNano 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 46214 melee ticks, 13790 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 48 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 48 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 1.

Targeting waves (66 rounds): 15494 sent, 13952 reached their opponent, 2936 virtual hits (21.0% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 123 over 2 battles (61.5 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.5 | 88.6 | 53 / 70 | 2.03 | 19.4% | 11333 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.4% | 53 |
| germ.TheMind .2 | 3.0 | 10.3% | 2 |
| EBBU.Sim2 1.02 | 3.5 | 10.0% | 3 |
| agrach.Dalek 1.0 | 3.5 | 10.4% | 3 |
| com.syncleus.robocode.Dreadnaught 0.1 | 4.0 | 10.2% | 3 |
| mb.Beast 0.1 | 7.0 | 8.5% | 2 |
| lmk.ACPFinal 0.1 | 7.0 | 8.2% | 2 |
| stelo.UntouchableNano 1.3 | 7.5 | 8.4% | 2 |
| mn.nano.perceptual.Impact 1.3.0 | 8.5 | 7.8% | 0 |
| skm.Ryubot 1.0 | 10.0 | 6.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 89.5 | 28 / 35 | 5677 |
| 2 | 1 | 68.2 | 87.6 | 25 / 35 | 5656 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| agrach.Dalek 1.0 | 15 | 93% |
| germ.TheMind .2 | 10 | 100% |
| stelo.UntouchableNano 1.3 | 7 | 86% |
| mb.Beast 0.1 | 6 | 100% |
| com.syncleus.robocode.Dreadnaught 0.1 | 5 | 100% |
| skm.Ryubot 1.0 | 5 | 100% |
| EBBU.Sim2 1.02 | 4 | 100% |
| lmk.ACPFinal 0.1 | 3 | 100% |

Hadur died in 17 of 70 rounds, at a mean tick of 390. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 4 | 24% | 9 |
| mn.nano.perceptual.Impact 1.3.0 | 4 | 24% | 6 |
| agrach.Dalek 1.0 | 2 | 12% | 15 |
| germ.TheMind .2 | 2 | 12% | 8 |
| stelo.UntouchableNano 1.3 | 2 | 12% | 8 |
| EBBU.Sim2 1.02 | 1 | 6% | 6 |
| lmk.ACPFinal 0.1 | 1 | 6% | 5 |
| skm.Ryubot 1.0 | 1 | 6% | 4 |
| mb.Beast 0.1 | 0 | 0% | 7 |

Posture (Hadur's M records, 66 rounds): 31230 melee ticks, 8125 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 42 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 10524 sent, 9010 reached their opponent, 2513 virtual hits (27.9% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 113 over 2 battles (56.5 per battle, most in one battle 59). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.5 | 51 / 70 | 1.67 | 20.7% | 11561 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.7% | 51 |
| justin.Mallais 14.0 | 2.0 | 14.6% | 10 |
| bvh.mini.Freya 0.55 | 3.5 | 13.2% | 2 |
| bts.mega.Gnarly 1.4 | 4.0 | 11.5% | 3 |
| kdf.KoulDestroyer 1.0 | 5.5 | 10.3% | 2 |
| cs.Wren 1.0 | 5.5 | 9.5% | 1 |
| davidalves.net.DuelistNanoMelee 1.01 | 6.5 | 7.6% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 4.9% | 1 |
| matt.UnderDark3 2.4.34 | 9.0 | 4.3% | 0 |
| bzdp.BoxCar 2.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.8 | 92.4 | 26 / 35 | 5467 |
| 2 | 1 | 71.9 | 92.7 | 25 / 35 | 6094 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 22 | 91% |
| bvh.mini.Freya 0.55 | 11 | 91% |
| bts.mega.Gnarly 1.4 | 11 | 100% |
| kdf.KoulDestroyer 1.0 | 5 | 80% |
| cs.Wren 1.0 | 5 | 100% |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 100% |

Hadur died in 19 of 70 rounds, at a mean tick of 757. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 8 | 42% | 31 |
| kdf.KoulDestroyer 1.0 | 5 | 26% | 8 |
| bvh.mini.Freya 0.55 | 3 | 16% | 7 |
| bts.mega.Gnarly 1.4 | 2 | 11% | 11 |
| kawigi.spare.SpareParts 0.7.6nosnd | 1 | 5% | 4 |
| cs.Wren 1.0 | 0 | 0% | 7 |
| davidalves.net.DuelistNanoMelee 1.01 | 0 | 0% | 1 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 1 |

Posture (Hadur's M records, 68 rounds): 46635 melee ticks, 15128 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 471 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 277 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 14952 sent, 13166 reached their opponent, 2776 virtual hits (21.1% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27mc against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 102 over 2 battles (51.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.4 | 92.1 | 46 / 70 | 1.63 | 23.0% | 12356 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 23.0% | 46 |
| bvh.fry.Freya 0.82 | 2.0 | 16.6% | 5 |
| az.Ololobot 0.2.4 | 3.0 | 14.6% | 18 |
| winamp32.micro.MicroMacro 1.0 | 4.0 | 9.9% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.5 | 8.0% | 0 |
| gimp.GimpBot 0.1 | 6.0 | 8.7% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 6.5 | 7.7% | 1 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.5% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.5 | 5.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.6 | 24 / 35 | 6160 |
| 2 | 1 | 71.1 | 90.7 | 22 / 35 | 6196 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 31 | 90% |
| az.Ololobot 0.2.4 | 22 | 45% |
| winamp32.micro.MicroMacro 1.0 | 4 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 2 | 100% |
| dcs.Eater_of_Worlds 1.1.3-A | 1 | 100% |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 100% |

Hadur died in 24 of 70 rounds, at a mean tick of 1009. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 14 | 58% | 28 |
| bvh.fry.Freya 0.82 | 7 | 29% | 29 |
| stelo.SoRobotNanoMelee 1.2 | 2 | 8% | 3 |
| apollokidd.ApolloKidd 0.9 | 1 | 4% | 5 |
| winamp32.micro.MicroMacro 1.0 | 0 | 0% | 3 |
| gimp.GimpBot 0.1 | 0 | 0% | 1 |
| whitesquare.robots.SkynetAdvanced 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 50143 melee ticks, 19708 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 24 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 1.

Targeting waves (66 rounds): 14463 sent, 13042 reached their opponent, 2472 virtual hits (19.0% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 119 over 2 battles (59.5 per battle, most in one battle 64). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.5 | 91.6 | 47 / 70 | 1.76 | 20.7% | 11389 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 20.7% | 47 |
| kawigi.mini.Coriantumr 1.1 | 2.0 | 14.7% | 11 |
| kano.gamma.KanoGamma 1.8 | 3.0 | 14.2% | 6 |
| mz.AntiGrav 1.0 | 4.5 | 10.4% | 2 |
| Polkwane.SmashMelee 1.0 | 5.0 | 9.9% | 1 |
| stelo.Randomness 1.0 | 6.0 | 8.9% | 3 |
| alpha.BlackIce 1.0 | 6.5 | 9.0% | 0 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 5.8% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 3.5% | 0 |
| sample.Corners 1.0 | 10.0 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.4 | 90.8 | 23 / 35 | 5603 |
| 2 | 1 | 71.6 | 92.4 | 24 / 35 | 5786 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kano.gamma.KanoGamma 1.8 | 21 | 81% |
| kawigi.mini.Coriantumr 1.1 | 18 | 78% |
| stelo.Randomness 1.0 | 7 | 86% |
| mz.AntiGrav 1.0 | 6 | 100% |
| Polkwane.SmashMelee 1.0 | 3 | 67% |
| alpha.BlackIce 1.0 | 2 | 100% |

Hadur died in 23 of 70 rounds, at a mean tick of 834. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 7 | 30% | 24 |
| kawigi.mini.Coriantumr 1.1 | 5 | 22% | 15 |
| Polkwane.SmashMelee 1.0 | 4 | 17% | 9 |
| stelo.Randomness 1.0 | 3 | 13% | 8 |
| mz.AntiGrav 1.0 | 1 | 4% | 7 |
| amk.superstrike.SuperStrike 0.3 | 1 | 4% | 3 |
| alpha.BlackIce 1.0 | 1 | 4% | 2 |
| testantiswapgun.AntiSwap 1.0 | 1 | 4% | 1 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 47884 melee ticks, 16091 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 39 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15400 sent, 13676 reached their opponent, 2832 virtual hits (20.7% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 79 over 2 battles (39.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.3 | 90.2 | 48 / 70 | 1.89 | 19.7% | 9938 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 19.7% | 48 |
| eem.EvBotNG v12.8 | 2.0 | 14.7% | 9 |
| lessonz.robocode.Oz 0.5.0 | 3.0 | 12.4% | 4 |
| ary.Swarm 1.1 | 4.5 | 12.0% | 3 |
| simonton.nano.MeleeSeed 1.8 | 4.5 | 12.1% | 4 |
| shrub.Silver v048 | 6.0 | 9.2% | 1 |
| zyx.nano.Ant 1.1 | 7.0 | 7.5% | 0 |
| stelo.Mirror 1.1 | 8.5 | 5.2% | 1 |
| jsal.Jsalbot 1.0 | 8.5 | 5.1% | 0 |
| acogdev.alpha 0.2 | 10.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.5 | 90.2 | 25 / 35 | 5139 |
| 2 | 1 | 70.1 | 90.2 | 23 / 35 | 4799 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 28 | 86% |
| lessonz.robocode.Oz 0.5.0 | 10 | 100% |
| simonton.nano.MeleeSeed 1.8 | 10 | 80% |
| ary.Swarm 1.1 | 6 | 100% |
| stelo.Mirror 1.1 | 1 | 0% |

Hadur died in 22 of 70 rounds, at a mean tick of 889. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 8 | 36% | 32 |
| simonton.nano.MeleeSeed 1.8 | 4 | 18% | 14 |
| lessonz.robocode.Oz 0.5.0 | 4 | 18% | 9 |
| ary.Swarm 1.1 | 3 | 14% | 5 |
| zyx.nano.Ant 1.1 | 2 | 9% | 4 |
| stelo.Mirror 1.1 | 1 | 5% | 3 |
| shrub.Silver v048 | 0 | 0% | 2 |

Posture (Hadur's M records, 67 rounds): 47929 melee ticks, 28532 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 33 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15928 sent, 14210 reached their opponent, 2332 virtual hits (16.4% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 109 over 2 battles (54.5 per battle, most in one battle 57). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 94.8 | 54 / 70 | 1.47 | 22.3% | 14050 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.3% | 54 |
| wompi.Wallaby 5.1 | 2.5 | 15.0% | 5 |
| maribo.mini.MiniQuester 0.1 | 2.5 | 13.5% | 3 |
| ara.Shera 0.88 | 4.0 | 11.6% | 6 |
| amz.NanoClone 1.41 | 5.0 | 9.5% | 1 |
| dsw.StaticD 1.0 | 6.5 | 6.5% | 1 |
| maribo.IotaCT 1.1 | 7.0 | 6.7% | 0 |
| stelo.MirrorMicro 1.0 | 7.5 | 5.9% | 0 |
| mme.NikeEnhanced 2.0 | 9.0 | 5.2% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 94.3 | 26 / 35 | 6539 |
| 2 | 1 | 73.9 | 95.2 | 28 / 35 | 7511 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 36 | 100% |
| maribo.mini.MiniQuester 0.1 | 15 | 100% |
| ara.Shera 0.88 | 7 | 43% |

Hadur died in 16 of 70 rounds, at a mean tick of 964. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 8 | 50% | 15 |
| wompi.Wallaby 5.1 | 5 | 31% | 33 |
| maribo.mini.MiniQuester 0.1 | 1 | 6% | 13 |
| amz.NanoClone 1.41 | 1 | 6% | 4 |
| dsw.StaticD 1.0 | 1 | 6% | 3 |
| mme.NikeEnhanced 2.0 | 0 | 0% | 1 |
| maribo.IotaCT 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 50780 melee ticks, 17333 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 25 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 25 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16019 sent, 14394 reached their opponent, 3103 virtual hits (21.6% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 1 other Robocode JVM running (hadur.bench.MeleeRunner x1), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 88 over 2 battles (44.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.2 | 83.2 | 25 / 70 | 2.51 | 17.4% | 9250 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 19.9% | 38 |
| hadur117.Hadur 3.27mc | 2.0 | 17.4% | 25 |
| brainfade.melee.Dusk 0.44 | 3.0 | 12.9% | 6 |
| dummy.micro.Sparrow 2.5 | 4.0 | 10.9% | 0 |
| wcsv.melee.EngineerMelee 0.1 | 5.5 | 9.9% | 0 |
| Krabb.akim2.Akim2 1.1b | 5.5 | 9.6% | 0 |
| jab.DiamondStealer 5 | 7.0 | 8.5% | 1 |
| mz.NanoGod 2.02 | 8.0 | 6.9% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.6% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.4 | 86.0 | 14 / 35 | 4911 |
| 2 | 2 | 67.0 | 80.3 | 11 / 35 | 4339 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 37 | 54% |
| brainfade.melee.Dusk 0.44 | 3 | 67% |
| wcsv.melee.EngineerMelee 0.1 | 1 | 100% |
| dummy.micro.Sparrow 2.5 | 1 | 100% |
| cvt.Firsty 1.0 | 1 | 100% |

Hadur died in 45 of 70 rounds, at a mean tick of 1230. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 29 | 64% | 49 |
| dummy.micro.Sparrow 2.5 | 7 | 16% | 8 |
| brainfade.melee.Dusk 0.44 | 4 | 9% | 5 |
| wcsv.melee.EngineerMelee 0.1 | 3 | 7% | 4 |
| jab.DiamondStealer 5 | 2 | 4% | 3 |
| cvt.Firsty 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 50402 melee ticks, 42346 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 23 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15702 sent, 14023 reached their opponent, 2331 virtual hits (16.6% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 123 over 2 battles (61.5 per battle, most in one battle 71). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 96.3 | 58 / 70 | 1.33 | 22.4% | 12756 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.4% | 58 |
| stelo.Liblix 0.3.1 | 2.0 | 15.9% | 9 |
| tzu.TheArtOfWar 1.2 | 3.0 | 14.8% | 3 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.0 | 9.2% | 0 |
| jwirde.Gort 2.0 | 5.5 | 7.6% | 0 |
| disan.Chair 2.2.0 | 6.0 | 7.5% | 0 |
| stf.PanzerGeneral 0.1 | 6.5 | 7.3% | 0 |
| wompi.Quokka 1.6 | 8.0 | 7.0% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.5 | 4.5% | 0 |
| sample.Crazy 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.9 | 95.2 | 28 / 35 | 6354 |
| 2 | 1 | 73.7 | 97.5 | 30 / 35 | 6402 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 30 | 87% |
| tzu.TheArtOfWar 1.2 | 26 | 92% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 3 | 100% |
| jwirde.Gort 2.0 | 2 | 100% |
| disan.Chair 2.2.0 | 2 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |

Hadur died in 12 of 70 rounds, at a mean tick of 1056. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 8 | 67% | 39 |
| tzu.TheArtOfWar 1.2 | 2 | 17% | 19 |
| disan.Chair 2.2.0 | 1 | 8% | 4 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 1 | 8% | 3 |
| jwirde.Gort 2.0 | 0 | 0% | 3 |
| wompi.Quokka 1.6 | 0 | 0% | 1 |
| stf.PanzerGeneral 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 51293 melee ticks, 21803 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 40 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16750 sent, 15126 reached their opponent, 2978 virtual hits (19.7% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 115 over 2 battles (57.5 per battle, most in one battle 65). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.3 | 93.2 | 56 / 70 | 1.61 | 22.0% | 12676 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 22.0% | 56 |
| sul.Lunar 1.1 | 2.5 | 11.3% | 1 |
| jje.BagPuss 1.2 | 3.0 | 11.7% | 1 |
| myl.nano.Graviton 1.10 | 3.5 | 11.0% | 0 |
| eem.IWillFireNoBullet v2.8 | 5.0 | 10.1% | 11 |
| fm.claire 1.7 | 6.5 | 8.2% | 0 |
| pez.mini.ChironexFleckeri 0.5 | 7.0 | 8.6% | 1 |
| hvilela.HVilela 0.9 | 7.5 | 7.5% | 0 |
| wit.Deep7 2.0 | 9.0 | 5.6% | 0 |
| abud.ThirdRobo 1.0 | 10.0 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 92.4 | 28 / 35 | 5901 |
| 2 | 1 | 72.8 | 94.0 | 28 / 35 | 6775 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 21 | 76% |
| jje.BagPuss 1.2 | 15 | 100% |
| myl.nano.Graviton 1.10 | 14 | 100% |
| sul.Lunar 1.1 | 6 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 3 | 100% |
| fm.claire 1.7 | 1 | 100% |
| wit.Deep7 2.0 | 1 | 100% |

Hadur died in 14 of 70 rounds, at a mean tick of 1300. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 6 | 43% | 0 |
| jje.BagPuss 1.2 | 3 | 21% | 20 |
| sul.Lunar 1.1 | 3 | 21% | 18 |
| myl.nano.Graviton 1.10 | 1 | 7% | 13 |
| pez.mini.ChironexFleckeri 0.5 | 1 | 7% | 7 |
| wit.Deep7 2.0 | 0 | 0% | 5 |
| hvilela.HVilela 0.9 | 0 | 0% | 3 |
| fm.claire 1.7 | 0 | 0% | 2 |
| abud.ThirdRobo 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 57679 melee ticks, 33765 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 31 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 31 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 18263 sent, 16666 reached their opponent, 2674 virtual hits (16.0% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27mc against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 75 over 2 battles (37.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.7 | 88.3 | 36 / 70 | 2.06 | 18.4% | 9447 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27mc | 1.0 | 18.4% | 36 |
| kc.mini.Mirage 0.2 | 2.0 | 16.7% | 16 |
| rsalesc.melee.Medina 0.4.5 | 3.0 | 15.6% | 15 |
| mz.MicroSheep 1.0 | 4.0 | 10.4% | 0 |
| cx.Princess 1.0 | 5.0 | 9.4% | 3 |
| sadoner.killer 0.2 | 6.5 | 8.3% | 0 |
| arthord.NanoSatanMelee Beta | 6.5 | 7.7% | 0 |
| jeremyreeder.collective.Prophet 5 | 8.5 | 5.8% | 0 |
| kurios.DOSexe .9a | 8.5 | 5.1% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 88.9 | 20 / 35 | 4666 |
| 2 | 1 | 68.5 | 87.6 | 16 / 35 | 4781 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 30 | 77% |
| rsalesc.melee.Medina 0.4.5 | 16 | 56% |
| cx.Princess 1.0 | 4 | 100% |

Hadur died in 34 of 70 rounds, at a mean tick of 939. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kc.mini.Mirage 0.2 | 15 | 44% | 29 |
| rsalesc.melee.Medina 0.4.5 | 11 | 32% | 26 |
| cx.Princess 1.0 | 2 | 6% | 6 |
| sadoner.killer 0.2 | 2 | 6% | 3 |
| mz.MicroSheep 1.0 | 2 | 6% | 3 |
| arthord.NanoSatanMelee Beta | 2 | 6% | 2 |
| kurios.DOSexe .9a | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 50921 melee ticks, 23774 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 40 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14210 sent, 12540 reached their opponent, 1773 virtual hits (14.1% of those reached).

