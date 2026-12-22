# Bench suite: melee-census-317.txt

## Melee bench: F01

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 134 over 2 battles (67.0 per battle, most in one battle 76). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 92.2 | 44 / 70 | 1.70 | 20.1% | 11936 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.1% | 44 |
| voidious.Diamond 1.8.28 | 2.0 | 18.2% | 19 |
| sgp.JollyNinja 3.53 | 3.5 | 10.7% | 4 |
| simonton.nano.WeekendObsession_Melee 1.0 | 3.5 | 11.4% | 3 |
| lorneswork.Predator 1.0 | 5.0 | 9.8% | 1 |
| mz.MicroGodMelee 1 | 6.0 | 9.1% | 0 |
| adt.Ar2 1.0 | 7.0 | 7.7% | 0 |
| kawigi.sbf.FloodSonnet 0.9 | 8.0 | 5.2% | 0 |
| skm.butterfly 1.0 | 9.0 | 4.2% | 0 |
| mym.EdgeStalker 1.0 | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 91.1 | 22 / 35 | 5710 |
| 2 | 1 | 71.3 | 93.3 | 22 / 35 | 6226 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.Diamond 1.8.28 | 45 | 76% |
| sgp.JollyNinja 3.53 | 5 | 60% |
| mz.MicroGodMelee 1 | 3 | 100% |
| simonton.nano.WeekendObsession_Melee 1.0 | 3 | 33% |
| lorneswork.Predator 1.0 | 3 | 100% |

Hadur died in 28 of 70 rounds, at a mean tick of 1422. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| voidious.Diamond 1.8.28 | 14 | 50% | 46 |
| simonton.nano.WeekendObsession_Melee 1.0 | 6 | 21% | 8 |
| sgp.JollyNinja 3.53 | 3 | 11% | 6 |
| lorneswork.Predator 1.0 | 3 | 11% | 5 |
| adt.Ar2 1.0 | 1 | 4% | 1 |
| mz.MicroGodMelee 1 | 0 | 0% | 3 |
| kawigi.sbf.FloodSonnet 0.9 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 67 rounds): 45763 melee ticks, 97585 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 49 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 49 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14446 sent, 12761 reached their opponent, 2394 virtual hits (18.8% of those reached).

## Melee bench: F02

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 121 over 2 battles (60.5 per battle, most in one battle 68). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.8 | 88.3 | 43 / 70 | 2.06 | 19.7% | 10914 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.7% | 43 |
| pulsar.PulsarMax 0.8.9 | 2.0 | 14.5% | 12 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 3.0 | 12.8% | 7 |
| lrem.micro.SpikeSoldier 0.4 | 4.0 | 10.6% | 1 |
| fnc.bandit.Bandit 5.2.0 | 6.0 | 8.2% | 2 |
| com.cohesiva.robocode.ManOwaR 1.0 | 6.0 | 9.3% | 2 |
| sch.Simone 0.3d | 7.0 | 7.8% | 1 |
| Noran.BitchingElk 0.054 | 7.0 | 8.1% | 1 |
| stelo.PatternRobot 1.0 | 9.0 | 5.3% | 1 |
| fullsail.SweetTea 1.1 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 87.6 | 21 / 35 | 5369 |
| 2 | 1 | 70.3 | 88.9 | 22 / 35 | 5545 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pulsar.PulsarMax 0.8.9 | 23 | 83% |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 10 | 60% |
| com.cohesiva.robocode.ManOwaR 1.0 | 7 | 86% |
| Noran.BitchingElk 0.054 | 5 | 100% |
| lrem.micro.SpikeSoldier 0.4 | 2 | 100% |
| fullsail.SweetTea 1.1 | 2 | 100% |
| stelo.PatternRobot 1.0 | 2 | 100% |
| sch.Simone 0.3d | 1 | 100% |

Hadur died in 27 of 70 rounds, at a mean tick of 822. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pulsar.PulsarMax 0.8.9 | 9 | 33% | 26 |
| rsalesc.roborio.RoborioPorradeiro 1.1b | 6 | 22% | 11 |
| lrem.micro.SpikeSoldier 0.4 | 5 | 19% | 7 |
| com.cohesiva.robocode.ManOwaR 1.0 | 3 | 11% | 9 |
| fnc.bandit.Bandit 5.2.0 | 3 | 11% | 4 |
| stelo.PatternRobot 1.0 | 1 | 4% | 1 |
| Noran.BitchingElk 0.054 | 0 | 0% | 8 |
| sch.Simone 0.3d | 0 | 0% | 2 |
| fullsail.SweetTea 1.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 52724 melee ticks, 19973 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 39 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 18612 sent, 17055 reached their opponent, 2694 virtual hits (15.8% of those reached).

## Melee bench: F03

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 87 over 2 battles (43.5 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.9 | 91.7 | 54 / 70 | 1.74 | 20.7% | 12939 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.7% | 54 |
| radnor.DoctorBob 1.42 | 2.0 | 14.4% | 9 |
| vuen.Cake 2.51 | 3.0 | 12.8% | 5 |
| kawigi.nano.Lib 1.0 | 4.0 | 11.7% | 2 |
| urdos.URDOS 1.3 | 5.5 | 9.0% | 0 |
| adt.Ar1 2.1 | 5.5 | 8.6% | 0 |
| ghent.ArthurPanzergon 1.0.0 | 7.5 | 6.3% | 0 |
| oa.weak.FlyMk1 0.1 | 7.5 | 6.6% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 9.5 | 4.8% | 0 |
| bwbaugh.nano.Tirunculus 0.0.0a | 9.5 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.2 | 90.2 | 26 / 35 | 6233 |
| 2 | 1 | 71.7 | 93.3 | 28 / 35 | 6706 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| vuen.Cake 2.51 | 24 | 92% |
| radnor.DoctorBob 1.42 | 21 | 95% |
| kawigi.nano.Lib 1.0 | 9 | 100% |
| de.simpleworks.robocode.bots.swiBot 1.0 | 1 | 100% |
| adt.Ar1 2.1 | 1 | 100% |
| oa.weak.FlyMk1 0.1 | 1 | 100% |

Hadur died in 16 of 70 rounds, at a mean tick of 625. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| radnor.DoctorBob 1.42 | 5 | 31% | 24 |
| vuen.Cake 2.51 | 4 | 25% | 25 |
| kawigi.nano.Lib 1.0 | 3 | 19% | 11 |
| bwbaugh.nano.Tirunculus 0.0.0a | 2 | 13% | 2 |
| ghent.ArthurPanzergon 1.0.0 | 1 | 6% | 1 |
| urdos.URDOS 1.3 | 1 | 6% | 1 |
| oa.weak.FlyMk1 0.1 | 0 | 0% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.0 | 0 | 0% | 2 |
| adt.Ar1 2.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 40691 melee ticks, 14919 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 24 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 12234 sent, 10666 reached their opponent, 2560 virtual hits (24.0% of those reached).

## Melee bench: F04

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 86 over 2 battles (43.0 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.4 | 87.8 | 23 / 70 | 2.10 | 18.6% | 11571 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 1.0 | 21.0% | 43 |
| hadur117.Hadur 3.27aa | 2.0 | 18.6% | 23 |
| apc.LeeroyJenkins2 1.0 | 3.0 | 14.1% | 4 |
| TNT.TNT 0.99.1 | 4.0 | 10.1% | 0 |
| josago.Jorgito 0.16 | 5.0 | 9.0% | 0 |
| css.Delitioner 0.11 | 6.0 | 7.5% | 0 |
| rampancy.Durandal 2.1d | 7.5 | 5.9% | 0 |
| tj.zombie1n 1.0.1 | 7.5 | 6.6% | 0 |
| sp.Nanos.Ember 1.1 | 9.0 | 3.9% | 0 |
| spin.Bugstard 0.012b | 10.0 | 3.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 69.8 | 88.9 | 14 / 35 | 5929 |
| 2 | 2 | 69.0 | 86.7 | 9 / 35 | 5642 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 43 | 33% |
| apc.LeeroyJenkins2 1.0 | 5 | 60% |
| TNT.TNT 0.99.1 | 4 | 100% |
| tj.zombie1n 1.0.1 | 1 | 100% |
| css.Delitioner 0.11 | 1 | 100% |

Hadur died in 47 of 70 rounds, at a mean tick of 2061. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| aaa.r.ScalarR 0.005g.047 | 32 | 68% | 46 |
| apc.LeeroyJenkins2 1.0 | 10 | 21% | 13 |
| josago.Jorgito 0.16 | 4 | 9% | 4 |
| TNT.TNT 0.99.1 | 1 | 2% | 5 |
| css.Delitioner 0.11 | 0 | 0% | 2 |

Posture (Hadur's M records, 67 rounds): 62686 melee ticks, 85890 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 56 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 56 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 18830 sent, 17138 reached their opponent, 2273 virtual hits (13.3% of those reached).

## Melee bench: F05

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 88 over 2 battles (44.0 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.8 | 80.3 | 17 / 70 | 2.77 | 16.2% | 8975 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 2.0 | 16.2% | 17 |
| justin.DemonicRage 3.4 | 2.0 | 17.2% | 21 |
| cb.fire.Firestarter 2.0f | 2.0 | 17.5% | 28 |
| wompi.Numbat 2.1 | 4.0 | 11.9% | 2 |
| ms.Ares 0.19 | 5.0 | 9.2% | 0 |
| axeBots.HataMoto 3.09 | 6.0 | 8.6% | 2 |
| supersample.SuperBoxBot 1.0 | 7.0 | 6.0% | 0 |
| davidalves.net.DuelistMicroMelee 1.4 | 8.0 | 5.5% | 0 |
| GarmBox.Oranges 1.0 | 9.0 | 4.0% | 0 |
| Queens_teamrobot.UltraRazor 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 83.8 | 14 / 35 | 4451 |
| 2 | 3 | 64.4 | 76.8 | 3 / 35 | 4524 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.DemonicRage 3.4 | 13 | 62% |
| cb.fire.Firestarter 2.0f | 11 | 18% |
| wompi.Numbat 2.1 | 5 | 80% |
| ms.Ares 0.19 | 1 | 100% |
| axeBots.HataMoto 3.09 | 1 | 100% |
| supersample.SuperBoxBot 1.0 | 1 | 100% |

Hadur died in 53 of 70 rounds, at a mean tick of 950. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cb.fire.Firestarter 2.0f | 23 | 43% | 25 |
| justin.DemonicRage 3.4 | 17 | 32% | 23 |
| wompi.Numbat 2.1 | 8 | 15% | 12 |
| axeBots.HataMoto 3.09 | 4 | 8% | 6 |
| davidalves.net.DuelistMicroMelee 1.4 | 1 | 2% | 2 |
| ms.Ares 0.19 | 0 | 0% | 2 |

Posture (Hadur's M records, 68 rounds): 51921 melee ticks, 18228 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 33 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 15616 sent, 13859 reached their opponent, 2197 virtual hits (15.9% of those reached).

## Melee bench: F06

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 84 over 2 battles (42.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 94.3 | 57 / 70 | 1.51 | 21.4% | 11922 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.4% | 57 |
| jekl.StoneGhost 0.7 | 2.5 | 14.4% | 4 |
| origin.SleepSiphon 1.7b | 2.5 | 13.7% | 5 |
| pe.minimelee.SandboxMiniMelee 1.1 | 4.0 | 12.0% | 2 |
| gg.Wolverine 2.0 | 5.5 | 8.6% | 1 |
| mld.Wisdom 1.0 | 5.5 | 8.6% | 0 |
| ers.nano.hawk.HawkLA 3.0m | 7.0 | 7.2% | 1 |
| DBall.NUKE 0.1 | 8.5 | 5.9% | 0 |
| spinnercat.Omen 1.0 | 8.5 | 5.9% | 0 |
| sample.Fire 1.0 | 10.0 | 2.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.4 | 95.6 | 29 / 35 | 5780 |
| 2 | 1 | 72.0 | 93.0 | 28 / 35 | 6142 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| origin.SleepSiphon 1.7b | 23 | 96% |
| jekl.StoneGhost 0.7 | 23 | 100% |
| pe.minimelee.SandboxMiniMelee 1.1 | 9 | 100% |
| gg.Wolverine 2.0 | 2 | 100% |
| ers.nano.hawk.HawkLA 3.0m | 1 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 708. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jekl.StoneGhost 0.7 | 6 | 46% | 16 |
| origin.SleepSiphon 1.7b | 4 | 31% | 26 |
| ers.nano.hawk.HawkLA 3.0m | 2 | 15% | 7 |
| mld.Wisdom 1.0 | 1 | 8% | 3 |
| pe.minimelee.SandboxMiniMelee 1.1 | 0 | 0% | 15 |
| DBall.NUKE 0.1 | 0 | 0% | 2 |
| gg.Wolverine 2.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 50745 melee ticks, 17572 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 26 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14814 sent, 13256 reached their opponent, 2717 virtual hits (20.5% of those reached).

## Melee bench: F07

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 68 over 2 battles (34.0 per battle, most in one battle 34). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.3 | 94.0 | 49 / 70 | 1.54 | 21.5% | 13555 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.5% | 49 |
| rsalesc.melee.Monk 0.3.6c | 2.0 | 17.0% | 9 |
| rtk.Tachikoma 1.0 | 3.0 | 16.0% | 5 |
| oog.melee.CapuletDroid 1.1 | 4.0 | 11.1% | 5 |
| franzor.Lizt 1.3.1 | 5.0 | 10.4% | 2 |
| exauge.GateKeeper 1.1.121g | 6.5 | 7.5% | 0 |
| lrem.micro.MoggFanatic 0.2 | 6.5 | 7.6% | 0 |
| skm.PateranBotlock2 1.0 | 8.0 | 4.8% | 0 |
| sample.Target 1.0 | 9.0 | 2.3% | 0 |
| drd.Dreadknoght 0.9 | 10.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.2 | 92.7 | 24 / 35 | 6662 |
| 2 | 1 | 73.4 | 95.2 | 25 / 35 | 6893 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rtk.Tachikoma 1.0 | 24 | 83% |
| rsalesc.melee.Monk 0.3.6c | 20 | 75% |
| oog.melee.CapuletDroid 1.1 | 12 | 75% |
| franzor.Lizt 1.3.1 | 7 | 71% |

Hadur died in 21 of 70 rounds, at a mean tick of 1554. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rtk.Tachikoma 1.0 | 7 | 33% | 29 |
| rsalesc.melee.Monk 0.3.6c | 6 | 29% | 24 |
| oog.melee.CapuletDroid 1.1 | 4 | 19% | 11 |
| franzor.Lizt 1.3.1 | 3 | 14% | 1 |
| lrem.micro.MoggFanatic 0.2 | 1 | 5% | 2 |
| exauge.GateKeeper 1.1.121g | 0 | 0% | 1 |
| skm.PateranBotlock2 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 58858 melee ticks, 49844 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 32 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 32 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 17530 sent, 15897 reached their opponent, 2972 virtual hits (18.7% of those reached).

## Melee bench: F08

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 152 over 2 battles (76.0 per battle, most in one battle 94). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.1 | 91.1 | 50 / 70 | 1.80 | 20.2% | 10524 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.2% | 50 |
| tm.Yuugao 1.0 | 2.0 | 13.6% | 10 |
| shrub.Vapour v159 | 3.0 | 11.8% | 3 |
| com.spp.robocode.MostlyHarmless 010 | 4.5 | 9.0% | 1 |
| Krabb.sliNk.Garm 0.9u | 4.5 | 10.1% | 4 |
| jwst.DAD.DarkAndDarker 1.1 | 6.0 | 8.8% | 1 |
| m3thos.Eva00 1.1 | 7.0 | 8.4% | 1 |
| qualidafial.MajorDick 1.0.1 | 8.0 | 6.8% | 0 |
| zyx.nano.BacillusComma 1.0 | 9.0 | 6.2% | 0 |
| SHAM.WOW 1.4 | 10.0 | 5.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.6 | 91.1 | 25 / 35 | 5079 |
| 2 | 1 | 70.6 | 91.1 | 25 / 35 | 5445 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| tm.Yuugao 1.0 | 20 | 85% |
| shrub.Vapour v159 | 10 | 100% |
| Krabb.sliNk.Garm 0.9u | 8 | 88% |
| jwst.DAD.DarkAndDarker 1.1 | 7 | 86% |
| com.spp.robocode.MostlyHarmless 010 | 5 | 100% |
| m3thos.Eva00 1.1 | 3 | 100% |
| qualidafial.MajorDick 1.0.1 | 2 | 100% |

Hadur died in 21 of 70 rounds, at a mean tick of 808. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| tm.Yuugao 1.0 | 8 | 38% | 23 |
| com.spp.robocode.MostlyHarmless 010 | 4 | 19% | 11 |
| shrub.Vapour v159 | 3 | 14% | 17 |
| jwst.DAD.DarkAndDarker 1.1 | 2 | 10% | 6 |
| Krabb.sliNk.Garm 0.9u | 2 | 10% | 6 |
| m3thos.Eva00 1.1 | 2 | 10% | 3 |
| zyx.nano.BacillusComma 1.0 | 0 | 0% | 2 |
| SHAM.WOW 1.4 | 0 | 0% | 1 |
| qualidafial.MajorDick 1.0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 47413 melee ticks, 15914 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 57 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 57 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15443 sent, 13895 reached their opponent, 2533 virtual hits (18.2% of those reached).

## Melee bench: F09

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 103 over 2 battles (51.5 per battle, most in one battle 52). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.7 | 80.3 | 27 / 70 | 2.77 | 16.5% | 7766 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.5 | 16.5% | 27 |
| positive.Portia 1.26e | 1.5 | 16.8% | 25 |
| kc.micro.Figment 1.0 | 3.0 | 14.7% | 8 |
| yagami.Tidus 0.11 | 4.0 | 11.3% | 2 |
| mc2.enemy.Original 0.9 | 5.5 | 9.6% | 3 |
| pedersen.Grishnakh 1.0 | 5.5 | 10.0% | 5 |
| dft.Calliope 5.6 | 7.0 | 6.7% | 0 |
| step.nanoPri 1.0 | 9.0 | 4.9% | 0 |
| rdm.Dueler 0.4x | 9.0 | 4.7% | 0 |
| robar.nano.Assertive_Melee 0.2 | 9.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 65.8 | 81.0 | 15 / 35 | 3747 |
| 2 | 2 | 65.6 | 79.7 | 12 / 35 | 4019 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| positive.Portia 1.26e | 21 | 57% |
| kc.micro.Figment 1.0 | 10 | 90% |
| pedersen.Grishnakh 1.0 | 3 | 67% |
| mc2.enemy.Original 0.9 | 3 | 100% |
| yagami.Tidus 0.11 | 2 | 50% |

Hadur died in 43 of 70 rounds, at a mean tick of 773. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| positive.Portia 1.26e | 15 | 35% | 29 |
| yagami.Tidus 0.11 | 9 | 21% | 10 |
| mc2.enemy.Original 0.9 | 7 | 16% | 9 |
| kc.micro.Figment 1.0 | 6 | 14% | 15 |
| pedersen.Grishnakh 1.0 | 4 | 9% | 4 |
| dft.Calliope 5.6 | 1 | 2% | 1 |
| rdm.Dueler 0.4x | 1 | 2% | 1 |
| step.nanoPri 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 49127 melee ticks, 16010 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 39 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15526 sent, 13968 reached their opponent, 1973 virtual hits (14.1% of those reached).

## Melee bench: F10

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 4 other Robocode JVMs running (hadur.bench.MeleeRunner x4), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 96 over 2 battles (48.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.2 | 96.2 | 58 / 70 | 1.34 | 21.5% | 12428 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.5% | 58 |
| DTF.Kludgy 1.2b | 2.5 | 13.5% | 4 |
| ejb.Polaris 1.0.1 | 3.0 | 13.2% | 6 |
| ne.Chimera 1.2 | 3.5 | 13.1% | 2 |
| vStar.RAFzilla 2.15 | 5.0 | 9.5% | 0 |
| tvv.micro.Antares 1.1.1 | 6.0 | 9.1% | 0 |
| Grystrion.RandomTrackerNOREV 1.0 | 7.0 | 6.1% | 0 |
| kurios.DOSexe .9b | 8.0 | 5.2% | 0 |
| sam.Samspin 1.0 | 9.0 | 5.0% | 0 |
| donjezza.Muncho 1.0 | 10.0 | 3.8% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.6 | 96.8 | 30 / 35 | 6315 |
| 2 | 1 | 71.8 | 95.6 | 28 / 35 | 6113 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| DTF.Kludgy 1.2b | 20 | 90% |
| ejb.Polaris 1.0.1 | 19 | 84% |
| ne.Chimera 1.2 | 16 | 94% |
| vStar.RAFzilla 2.15 | 5 | 100% |
| tvv.micro.Antares 1.1.1 | 4 | 100% |

Hadur died in 12 of 70 rounds, at a mean tick of 998. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| DTF.Kludgy 1.2b | 5 | 42% | 21 |
| ejb.Polaris 1.0.1 | 5 | 42% | 19 |
| ne.Chimera 1.2 | 2 | 17% | 14 |
| vStar.RAFzilla 2.15 | 0 | 0% | 10 |
| tvv.micro.Antares 1.1.1 | 0 | 0% | 4 |
| Grystrion.RandomTrackerNOREV 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 45763 melee ticks, 21948 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 82 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 82 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14658 sent, 13049 reached their opponent, 2234 virtual hits (17.1% of those reached).

## Melee bench: F11

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 130 over 2 battles (65.0 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.4 | 84.1 | 34 / 70 | 2.43 | 17.3% | 7962 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 17.3% | 34 |
| rz.Aleph 0.34 | 2.0 | 17.0% | 21 |
| cx.mini.Nimrod 0.55 | 3.0 | 12.5% | 5 |
| djc.DynaBot 0.1.1 | 4.0 | 10.5% | 3 |
| rdt199.Warlord 0.73 | 5.0 | 9.8% | 6 |
| br2.MobyDickBot 1.6 | 6.5 | 8.1% | 1 |
| uji.YellohFellah 1.0 | 7.0 | 7.3% | 0 |
| KiraNL.Chupacabra 0.4 | 7.5 | 6.7% | 0 |
| jeremyreeder.Vincent 2011.12.09 | 9.0 | 5.6% | 0 |
| stelo.MirrorNano 1.3 | 10.0 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 66.0 | 82.5 | 17 / 35 | 4045 |
| 2 | 1 | 66.7 | 85.7 | 17 / 35 | 3917 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| rz.Aleph 0.34 | 18 | 72% |
| uji.YellohFellah 1.0 | 7 | 100% |
| rdt199.Warlord 0.73 | 6 | 67% |
| djc.DynaBot 0.1.1 | 5 | 100% |
| cx.mini.Nimrod 0.55 | 4 | 100% |
| br2.MobyDickBot 1.6 | 2 | 50% |

Hadur died in 36 of 70 rounds, at a mean tick of 794. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rz.Aleph 0.34 | 17 | 47% | 33 |
| rdt199.Warlord 0.73 | 8 | 22% | 15 |
| cx.mini.Nimrod 0.55 | 7 | 19% | 10 |
| uji.YellohFellah 1.0 | 1 | 3% | 4 |
| djc.DynaBot 0.1.1 | 1 | 3% | 3 |
| br2.MobyDickBot 1.6 | 1 | 3% | 3 |
| jeremyreeder.Vincent 2011.12.09 | 1 | 3% | 1 |
| stelo.MirrorNano 1.3 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 50344 melee ticks, 16465 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 34 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15911 sent, 14238 reached their opponent, 1946 virtual hits (13.7% of those reached).

## Melee bench: F12

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 90 over 2 battles (45.0 per battle, most in one battle 46). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.8 | 85.7 | 43 / 70 | 2.29 | 18.3% | 8335 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.3% | 43 |
| nat.PallasHawk 1.0 | 2.5 | 13.1% | 7 |
| bts.wiki.RipCurl 0.9b | 3.5 | 13.0% | 6 |
| darkcanuck.Leon 1.01 | 3.5 | 12.1% | 6 |
| brainfade.melee.Genghis 0.36 | 5.0 | 10.4% | 6 |
| cs.sheldor.Talon 1.1 | 6.0 | 8.1% | 0 |
| jrm.Test0 1.0 | 6.5 | 8.9% | 1 |
| jp.Perpy 16.0 | 8.0 | 5.9% | 0 |
| stuff.Vlad 0.1 | 9.0 | 5.4% | 0 |
| jaybot.bots.Oddball 4.0 | 10.0 | 4.8% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.2 | 83.8 | 21 / 35 | 4001 |
| 2 | 1 | 68.3 | 87.6 | 22 / 35 | 4334 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| nat.PallasHawk 1.0 | 17 | 76% |
| bts.wiki.RipCurl 0.9b | 13 | 100% |
| darkcanuck.Leon 1.01 | 10 | 100% |
| brainfade.melee.Genghis 0.36 | 6 | 83% |
| cs.sheldor.Talon 1.1 | 2 | 100% |

Hadur died in 27 of 70 rounds, at a mean tick of 628. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| nat.PallasHawk 1.0 | 8 | 30% | 21 |
| darkcanuck.Leon 1.01 | 5 | 19% | 16 |
| bts.wiki.RipCurl 0.9b | 4 | 15% | 14 |
| brainfade.melee.Genghis 0.36 | 4 | 15% | 10 |
| jrm.Test0 1.0 | 3 | 11% | 5 |
| jaybot.bots.Oddball 4.0 | 2 | 7% | 2 |
| cs.sheldor.Talon 1.1 | 1 | 4% | 2 |

Posture (Hadur's M records, 66 rounds): 40808 melee ticks, 12044 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 33 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14190 sent, 12510 reached their opponent, 1883 virtual hits (15.1% of those reached).

## Melee bench: F13

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 76 over 2 battles (38.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.3 | 82.1 | 25 / 70 | 2.61 | 16.5% | 8711 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| mn.Combat 3.25.0 | 2.0 | 16.2% | 25 |
| ags.Glacier 0.2.11 | 2.0 | 16.6% | 10 |
| hadur117.Hadur 3.27aa | 2.0 | 16.5% | 25 |
| shinh.Entangled 0.3 | 4.0 | 12.8% | 8 |
| gh.micro.Gruweltje 0.7 | 5.0 | 11.2% | 2 |
| apc.Colossus2 0.17 | 6.0 | 7.8% | 0 |
| stelo.Wang 1.0 | 7.0 | 7.0% | 0 |
| maribo.FollowFire 1 | 8.0 | 4.8% | 0 |
| sample.Tracker 1.0 | 9.5 | 3.2% | 0 |
| ayk.WallHugger 1.0 | 9.5 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 3 | 66.0 | 82.5 | 12 / 35 | 4233 |
| 2 | 1 | 66.6 | 81.6 | 13 / 35 | 4478 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ags.Glacier 0.2.11 | 17 | 71% |
| mn.Combat 3.25.0 | 14 | 43% |
| shinh.Entangled 0.3 | 8 | 75% |
| gh.micro.Gruweltje 0.7 | 2 | 50% |

Hadur died in 45 of 70 rounds, at a mean tick of 906. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ags.Glacier 0.2.11 | 16 | 36% | 25 |
| mn.Combat 3.25.0 | 14 | 31% | 23 |
| shinh.Entangled 0.3 | 6 | 13% | 12 |
| apc.Colossus2 0.17 | 3 | 7% | 3 |
| maribo.FollowFire 1 | 3 | 7% | 3 |
| gh.micro.Gruweltje 0.7 | 2 | 4% | 3 |
| stelo.Wang 1.0 | 1 | 2% | 1 |

Posture (Hadur's M records, 68 rounds): 50177 melee ticks, 19433 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 42 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 42 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 14254 sent, 12444 reached their opponent, 1833 virtual hits (14.7% of those reached).

## Melee bench: F14

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 90 over 2 battles (45.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.1 | 99.8 | 69 / 70 | 1.01 | 25.3% | 12949 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 25.3% | 69 |
| simonton.micro.Sprout 1.1.3 | 2.0 | 17.1% | 1 |
| sanyi.mikrobi.Roberto 1.0 | 3.0 | 11.4% | 0 |
| Lo_Ian.Gandalf_V4 4.0 | 4.0 | 10.7% | 0 |
| dmh.robocode.robot.RedDwarf 0.4 | 5.5 | 9.5% | 0 |
| co.edu.usb.rc.LidisTron 1.0 | 5.5 | 9.5% | 0 |
| sheldor.micro.PointInLineRRAL 1.0 | 7.0 | 8.5% | 0 |
| pa.Improved 1.0 | 8.0 | 6.3% | 0 |
| sample.TrackFire 1.0 | 9.0 | 1.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 73.9 | 100.0 | 35 / 35 | 6378 |
| 2 | 1 | 74.2 | 99.6 | 34 / 35 | 6571 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| simonton.micro.Sprout 1.1.3 | 46 | 98% |
| sanyi.mikrobi.Roberto 1.0 | 11 | 100% |
| sheldor.micro.PointInLineRRAL 1.0 | 6 | 100% |
| Lo_Ian.Gandalf_V4 4.0 | 3 | 100% |
| co.edu.usb.rc.LidisTron 1.0 | 2 | 100% |
| pa.Improved 1.0 | 2 | 100% |

Hadur died in 1 of 70 rounds, at a mean tick of 895. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| simonton.micro.Sprout 1.1.3 | 1 | 100% | 42 |
| sanyi.mikrobi.Roberto 1.0 | 0 | 0% | 13 |
| sheldor.micro.PointInLineRRAL 1.0 | 0 | 0% | 4 |
| Lo_Ian.Gandalf_V4 4.0 | 0 | 0% | 4 |
| dmh.robocode.robot.RedDwarf 0.4 | 0 | 0% | 2 |
| co.edu.usb.rc.LidisTron 1.0 | 0 | 0% | 2 |
| pa.Improved 1.0 | 0 | 0% | 2 |
| sample.TrackFire 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 41777 melee ticks, 18765 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 23 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 11959 sent, 10544 reached their opponent, 2451 virtual hits (23.2% of those reached).

## Melee bench: F15

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 111 over 2 battles (55.5 per battle, most in one battle 67). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.7 | 90.0 | 50 / 70 | 1.90 | 20.5% | 11465 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.5% | 50 |
| emp.Yngwie 1.11 | 2.5 | 12.9% | 12 |
| kawigi.micro.Shiz 1.1 | 2.5 | 13.1% | 1 |
| mld.DustBunny 3.8 | 4.5 | 11.1% | 0 |
| cb.nano.Insomnia 1.0 | 4.5 | 10.5% | 2 |
| Grystrion.TrackerWO 1.0 | 6.5 | 8.1% | 0 |
| kawigi.robot.Girl 1.2 | 6.5 | 8.8% | 5 |
| lambdaxy.TBot 0.1 | 8.0 | 6.6% | 0 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 9.5 | 4.4% | 0 |
| divineomega.TrialBot 0.003 | 9.5 | 4.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.7 | 91.7 | 26 / 35 | 6096 |
| 2 | 1 | 69.8 | 88.3 | 24 / 35 | 5369 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| emp.Yngwie 1.11 | 18 | 78% |
| kawigi.micro.Shiz 1.1 | 16 | 100% |
| mld.DustBunny 3.8 | 8 | 100% |
| kawigi.robot.Girl 1.2 | 7 | 86% |
| cb.nano.Insomnia 1.0 | 4 | 100% |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 1 | 100% |
| Grystrion.TrackerWO 1.0 | 1 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 855. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| emp.Yngwie 1.11 | 10 | 50% | 31 |
| kawigi.robot.Girl 1.2 | 5 | 25% | 6 |
| cb.nano.Insomnia 1.0 | 4 | 20% | 6 |
| Grystrion.TrackerWO 1.0 | 1 | 5% | 4 |
| kawigi.micro.Shiz 1.1 | 0 | 0% | 12 |
| mld.DustBunny 3.8 | 0 | 0% | 7 |
| lambdaxy.TBot 0.1 | 0 | 0% | 2 |
| com.cgarias.rc.AdvancedTrackerII 1.0 | 0 | 0% | 1 |
| divineomega.TrialBot 0.003 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 51567 melee ticks, 20815 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 34 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16722 sent, 15118 reached their opponent, 2329 virtual hits (15.4% of those reached).

## Melee bench: F16

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 106 over 2 battles (53.0 per battle, most in one battle 61). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.9 | 92.5 | 53 / 70 | 1.67 | 21.2% | 12119 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.2% | 53 |
| gh.Griezel 0.5.2 | 2.0 | 15.5% | 6 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3.5 | 13.0% | 2 |
| techdude.forest.FlamingForest 1.1 | 3.5 | 10.9% | 6 |
| bvh.fnr.Fenrir 0.36l | 5.5 | 9.5% | 1 |
| tvv.nano.Polaris 1.2 | 5.5 | 9.1% | 1 |
| stelo.IntrinsicVolatility 1.4 | 7.0 | 7.6% | 1 |
| asd.Cthulhu 1.3 | 8.5 | 5.2% | 0 |
| repositorio.NanoStep 1.0 | 8.5 | 4.8% | 0 |
| divineomega.DivineBot 1.9.4.5 | 10.0 | 3.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 93.3 | 28 / 35 | 6261 |
| 2 | 1 | 71.3 | 91.7 | 25 / 35 | 5858 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| gh.Griezel 0.5.2 | 35 | 97% |
| techdude.forest.FlamingForest 1.1 | 10 | 90% |
| bvh.fnr.Fenrir 0.36l | 4 | 75% |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 3 | 100% |
| stelo.IntrinsicVolatility 1.4 | 2 | 50% |
| tvv.nano.Polaris 1.2 | 2 | 100% |
| asd.Cthulhu 1.3 | 1 | 100% |

Hadur died in 17 of 70 rounds, at a mean tick of 948. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.fnr.Fenrir 0.36l | 5 | 29% | 6 |
| techdude.forest.FlamingForest 1.1 | 4 | 24% | 12 |
| ags.surreptitious.MiniSurreptitious 0.0.1 | 4 | 24% | 8 |
| gh.Griezel 0.5.2 | 2 | 12% | 31 |
| stelo.IntrinsicVolatility 1.4 | 1 | 6% | 5 |
| tvv.nano.Polaris 1.2 | 1 | 6% | 3 |
| asd.Cthulhu 1.3 | 0 | 0% | 3 |
| divineomega.DivineBot 1.9.4.5 | 0 | 0% | 1 |
| repositorio.NanoStep 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 68 rounds): 58962 melee ticks, 26572 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 38 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 38 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 18710 sent, 17080 reached their opponent, 2766 virtual hits (16.2% of those reached).

## Melee bench: F17

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 87 over 2 battles (43.5 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.1 | 93.0 | 50 / 70 | 1.63 | 21.4% | 12702 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.4% | 50 |
| et.Predator 1.8 | 2.0 | 14.5% | 6 |
| oog.melee.Mercutio 1.0 | 3.5 | 12.4% | 7 |
| cx.BlestPain 1.41 | 3.5 | 12.0% | 6 |
| ahf.NanoAndrew .4 | 5.0 | 9.8% | 1 |
| maribo.melee.BMV 0.1 | 6.5 | 8.3% | 0 |
| nic.Nicator 2.4 | 6.5 | 8.3% | 0 |
| edu.otg.spr.TheTeacher 1.2 | 8.5 | 5.2% | 0 |
| tex.Longbot 0.4 | 8.5 | 5.4% | 0 |
| goblin.Bender 2.4 | 10.0 | 2.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.0 | 25 / 35 | 6518 |
| 2 | 1 | 72.1 | 93.0 | 25 / 35 | 6184 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| et.Predator 1.8 | 30 | 87% |
| oog.melee.Mercutio 1.0 | 17 | 71% |
| cx.BlestPain 1.41 | 9 | 78% |
| ahf.NanoAndrew .4 | 2 | 100% |
| nic.Nicator 2.4 | 2 | 100% |
| maribo.melee.BMV 0.1 | 1 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 1032. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| oog.melee.Mercutio 1.0 | 8 | 40% | 25 |
| et.Predator 1.8 | 6 | 30% | 21 |
| cx.BlestPain 1.41 | 2 | 10% | 13 |
| ahf.NanoAndrew .4 | 2 | 10% | 3 |
| nic.Nicator 2.4 | 1 | 5% | 5 |
| maribo.melee.BMV 0.1 | 1 | 5% | 3 |

Posture (Hadur's M records, 66 rounds): 52626 melee ticks, 29164 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 33 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16938 sent, 15347 reached their opponent, 2981 virtual hits (19.4% of those reached).

## Melee bench: F18

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 134 over 2 battles (67.0 per battle, most in one battle 69). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.5 | 93.9 | 53 / 70 | 1.49 | 22.6% | 9823 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.6% | 53 |
| agd.Mooserwirt2 2.7 | 2.5 | 13.2% | 7 |
| uji.DBH 1.1 | 2.5 | 13.1% | 6 |
| sigterm.Sigterm 1.0 | 5.0 | 10.0% | 2 |
| ratosh.Nobo 0.21 | 5.0 | 9.8% | 0 |
| spinnercat.Robovirus 2.718 | 5.5 | 10.0% | 1 |
| kawigi.mini.Fhqwhgads 1.1 | 6.5 | 8.6% | 2 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 8.0 | 7.1% | 0 |
| stelo.WangRobot 1.0 | 9.0 | 5.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.7 | 92.9 | 28 / 35 | 5031 |
| 2 | 1 | 70.3 | 95.0 | 25 / 35 | 4792 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| uji.DBH 1.1 | 23 | 87% |
| agd.Mooserwirt2 2.7 | 16 | 69% |
| sigterm.Sigterm 1.0 | 12 | 100% |
| ratosh.Nobo 0.21 | 4 | 100% |
| stelo.WangRobot 1.0 | 3 | 100% |
| spinnercat.Robovirus 2.718 | 3 | 100% |
| kawigi.mini.Fhqwhgads 1.1 | 2 | 0% |

Hadur died in 18 of 70 rounds, at a mean tick of 972. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| agd.Mooserwirt2 2.7 | 8 | 44% | 17 |
| uji.DBH 1.1 | 4 | 22% | 25 |
| kawigi.mini.Fhqwhgads 1.1 | 2 | 11% | 5 |
| ratosh.Nobo 0.21 | 1 | 6% | 7 |
| sigterm.Sigterm 1.0 | 1 | 6% | 7 |
| spinnercat.Robovirus 2.718 | 1 | 6% | 6 |
| WarfaJibril.Jibril_Warfa_Andromeda 1.11 | 0 | 0% | 2 |
| stelo.WangRobot 1.0 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 66 rounds): 43134 melee ticks, 23065 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 39 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 39 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13001 sent, 11548 reached their opponent, 2461 virtual hits (21.3% of those reached).

## Melee bench: F19

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 80 over 2 battles (40.0 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 74.2 | 98.6 | 65 / 70 | 1.13 | 23.3% | 13787 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 23.3% | 65 |
| davidalves.net.DuelistMiniMelee 1.2 | 2.0 | 13.8% | 1 |
| mld.Infinity 2.2 | 3.5 | 11.6% | 1 |
| krillr.mini.JointStrike 2.0.0 | 3.5 | 11.3% | 0 |
| patson.PatsonTestBot 1.0 | 5.5 | 9.5% | 1 |
| erdnis.Rover 0.3 | 5.5 | 9.4% | 2 |
| pac.ABC 2.1 | 8.0 | 6.7% | 0 |
| pbg.R2D2 1.0 | 8.0 | 6.5% | 0 |
| mbh.Mbh 0.1 | 8.0 | 6.8% | 0 |
| pedersen.Moron 2.0 | 10.0 | 1.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.3 | 98.4 | 31 / 35 | 6917 |
| 2 | 1 | 74.1 | 98.7 | 34 / 35 | 6870 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 39 | 97% |
| mld.Infinity 2.2 | 8 | 88% |
| krillr.mini.JointStrike 2.0.0 | 7 | 100% |
| patson.PatsonTestBot 1.0 | 6 | 100% |
| erdnis.Rover 0.3 | 6 | 83% |
| pac.ABC 2.1 | 1 | 100% |
| pbg.R2D2 1.0 | 1 | 100% |

Hadur died in 5 of 70 rounds, at a mean tick of 869. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| davidalves.net.DuelistMiniMelee 1.2 | 2 | 40% | 17 |
| erdnis.Rover 0.3 | 2 | 40% | 7 |
| mld.Infinity 2.2 | 1 | 20% | 13 |
| krillr.mini.JointStrike 2.0.0 | 0 | 0% | 12 |
| pbg.R2D2 1.0 | 0 | 0% | 7 |
| patson.PatsonTestBot 1.0 | 0 | 0% | 6 |
| pac.ABC 2.1 | 0 | 0% | 4 |

Posture (Hadur's M records, 66 rounds): 40900 melee ticks, 12568 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 18 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 18 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13786 sent, 12244 reached their opponent, 2763 virtual hits (22.6% of those reached).

## Melee bench: F20

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 104 over 2 battles (52.0 per battle, most in one battle 55). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.1 | 95.9 | 57 / 70 | 1.37 | 22.4% | 13147 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.4% | 57 |
| trm.Wrekt 1.1.6.f | 2.0 | 15.7% | 9 |
| fwb.Nine 1.0.1 | 3.0 | 11.3% | 2 |
| nz.jdc.nano.GridFu 1.0 | 4.0 | 10.9% | 0 |
| catcat20.Rabbit 0.001 | 5.0 | 10.1% | 2 |
| m3thos.mini.Eva01 0.5.5 | 6.0 | 8.1% | 0 |
| bayen.nut.Squirrel 1.615 | 7.5 | 6.1% | 0 |
| djdjdj.NanoSkunk10 1.0 | 8.0 | 6.2% | 0 |
| ntc.ControlledChaos 1.1.4 | 8.5 | 5.8% | 0 |
| sample.MyFirstJuniorRobot 1.0 | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 93.7 | 26 / 35 | 6258 |
| 2 | 1 | 73.9 | 98.1 | 31 / 35 | 6889 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| trm.Wrekt 1.1.6.f | 34 | 94% |
| fwb.Nine 1.0.1 | 12 | 100% |
| catcat20.Rabbit 0.001 | 10 | 80% |
| bayen.nut.Squirrel 1.615 | 2 | 100% |
| m3thos.mini.Eva01 0.5.5 | 2 | 100% |
| nz.jdc.nano.GridFu 1.0 | 1 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 1053. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| trm.Wrekt 1.1.6.f | 8 | 62% | 35 |
| fwb.Nine 1.0.1 | 3 | 23% | 10 |
| catcat20.Rabbit 0.001 | 1 | 8% | 14 |
| ntc.ControlledChaos 1.1.4 | 1 | 8% | 1 |
| m3thos.mini.Eva01 0.5.5 | 0 | 0% | 6 |
| bayen.nut.Squirrel 1.615 | 0 | 0% | 2 |
| nz.jdc.nano.GridFu 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 54734 melee ticks, 22928 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 40 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16519 sent, 14895 reached their opponent, 3062 virtual hits (20.6% of those reached).

## Melee bench: F21

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 77 over 2 battles (38.5 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.6 | 93.5 | 56 / 70 | 1.59 | 21.8% | 12757 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.8% | 56 |
| eem.EvBot v4.6.16 | 2.0 | 15.6% | 10 |
| dummy.mini.Scimitar 1.01 | 3.0 | 13.7% | 3 |
| cf.RiO.RiOx 4.2.1 | 4.0 | 11.3% | 1 |
| eld.Hmm 1.0 | 5.0 | 9.3% | 1 |
| oa.weak.BotherBot 0.1 | 6.0 | 7.1% | 0 |
| fire219.CatBot 1.0 | 7.5 | 6.0% | 0 |
| el.JumpShoot 0.2 | 8.0 | 5.9% | 0 |
| PSW.Relentless 0.1 | 8.5 | 5.8% | 0 |
| arthord.MannyPacquiao Beta | 10.0 | 3.5% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.3 | 91.1 | 26 / 35 | 6362 |
| 2 | 1 | 73.0 | 95.9 | 30 / 35 | 6395 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBot v4.6.16 | 42 | 90% |
| dummy.mini.Scimitar 1.01 | 9 | 100% |
| cf.RiO.RiOx 4.2.1 | 5 | 100% |
| eld.Hmm 1.0 | 3 | 100% |
| oa.weak.BotherBot 0.1 | 1 | 100% |

Hadur died in 14 of 70 rounds, at a mean tick of 944. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBot v4.6.16 | 8 | 57% | 33 |
| PSW.Relentless 0.1 | 3 | 21% | 3 |
| dummy.mini.Scimitar 1.01 | 1 | 7% | 14 |
| eld.Hmm 1.0 | 1 | 7% | 10 |
| cf.RiO.RiOx 4.2.1 | 1 | 7% | 8 |
| oa.weak.BotherBot 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 55145 melee ticks, 35965 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 55 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15956 sent, 14409 reached their opponent, 2355 virtual hits (16.3% of those reached).

## Melee bench: F22

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 70 over 2 battles (35.0 per battle, most in one battle 36). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 91.3 | 46 / 70 | 1.70 | 21.6% | 9458 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.6% | 46 |
| kvk.HebusLeTroll 0.35 | 2.5 | 15.0% | 9 |
| pe.SandboxDT 2.71m | 2.5 | 16.8% | 10 |
| jlm.javaDisturbance 0.59 | 4.5 | 12.4% | 2 |
| bigpete.Stewie 1.0 | 4.5 | 11.9% | 3 |
| yk.JahRoslav 1.1 | 6.5 | 6.8% | 0 |
| tad.Dalek98 0.98 | 6.5 | 6.4% | 0 |
| gg.Squaraus 0.6 | 8.0 | 5.1% | 0 |
| pbg.NinjaX 1.2 | 9.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.0 | 89.6 | 21 / 35 | 4828 |
| 2 | 1 | 70.4 | 92.9 | 25 / 35 | 4630 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxDT 2.71m | 25 | 84% |
| kvk.HebusLeTroll 0.35 | 15 | 80% |
| jlm.javaDisturbance 0.59 | 10 | 90% |
| bigpete.Stewie 1.0 | 3 | 33% |
| yk.JahRoslav 1.1 | 1 | 100% |
| gg.Squaraus 0.6 | 1 | 100% |
| tad.Dalek98 0.98 | 1 | 100% |

Hadur died in 24 of 70 rounds, at a mean tick of 860. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxDT 2.71m | 10 | 42% | 34 |
| kvk.HebusLeTroll 0.35 | 6 | 25% | 15 |
| jlm.javaDisturbance 0.59 | 5 | 21% | 14 |
| bigpete.Stewie 1.0 | 2 | 8% | 4 |
| yk.JahRoslav 1.1 | 1 | 4% | 2 |
| tad.Dalek98 0.98 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 50131 melee ticks, 19288 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 24 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14735 sent, 13330 reached their opponent, 1728 virtual hits (13.0% of those reached).

## Melee bench: F23

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 69 over 2 battles (34.5 per battle, most in one battle 37). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 73.9 | 96.5 | 56 / 70 | 1.31 | 22.5% | 13533 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.5% | 56 |
| pe.SandboxLump 1.52 | 2.0 | 17.0% | 8 |
| cre.Karolos 0.32 | 3.0 | 13.3% | 5 |
| stelo.RamTrackSurfer 1.2 | 4.5 | 9.6% | 1 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 5.0 | 9.0% | 0 |
| stelo.AreaTargetingBot 1.1 | 6.0 | 9.1% | 0 |
| cw.megas.Blade 0.8 | 6.5 | 8.4% | 0 |
| sample.Walls 1.0 | 8.0 | 6.8% | 0 |
| cli.WasteOfAmmo 1.0 | 9.0 | 2.4% | 0 |
| rrh.Iwillfindyou 2.0 | 10.0 | 1.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 74.7 | 98.1 | 31 / 35 | 7176 |
| 2 | 1 | 73.1 | 94.9 | 25 / 35 | 6357 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| pe.SandboxLump 1.52 | 41 | 85% |
| cre.Karolos 0.32 | 14 | 86% |
| stelo.RamTrackSurfer 1.2 | 5 | 100% |
| sample.Walls 1.0 | 2 | 100% |
| cw.megas.Blade 0.8 | 1 | 100% |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 1 | 100% |

Hadur died in 14 of 70 rounds, at a mean tick of 914. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| pe.SandboxLump 1.52 | 7 | 50% | 38 |
| cre.Karolos 0.32 | 6 | 43% | 19 |
| stelo.RamTrackSurfer 1.2 | 1 | 7% | 8 |
| sample.Walls 1.0 | 0 | 0% | 2 |
| stelo.AreaTargetingBot 1.1 | 0 | 0% | 2 |
| darwinsnightmare.DNGEN474UI85390C20S0R528 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 42243 melee ticks, 16743 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 368 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 32 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 12564 sent, 10938 reached their opponent, 2973 virtual hits (27.2% of those reached).

## Melee bench: F24

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 76 over 2 battles (38.0 per battle, most in one battle 39). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.6 | 85.4 | 32 / 70 | 2.31 | 18.0% | 9227 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 18.0% | 32 |
| florent.XSeries.X2 0.12 | 3.0 | 13.6% | 12 |
| rz.GlowBlowMelee 1.4 | 3.0 | 13.0% | 5 |
| davidalves.Phoenix 0.54 | 3.0 | 13.2% | 11 |
| pedersen.Ugluk 1.1.1 | 5.5 | 10.4% | 7 |
| oog.melee.Corsair 1.0 | 5.5 | 10.2% | 3 |
| lunchie.Lunchbox 0.93 | 7.0 | 6.5% | 0 |
| stelo.SoJNanoMelee 1.1 | 8.5 | 5.6% | 0 |
| as.FrankTheTank 1.3 | 8.5 | 5.7% | 0 |
| evd.X1 0.01 | 10.0 | 3.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.5 | 85.1 | 16 / 35 | 4691 |
| 2 | 1 | 67.7 | 85.7 | 16 / 35 | 4536 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| davidalves.Phoenix 0.54 | 19 | 79% |
| florent.XSeries.X2 0.12 | 10 | 50% |
| rz.GlowBlowMelee 1.4 | 9 | 67% |
| pedersen.Ugluk 1.1.1 | 8 | 50% |
| oog.melee.Corsair 1.0 | 3 | 67% |

Hadur died in 38 of 70 rounds, at a mean tick of 771. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| florent.XSeries.X2 0.12 | 14 | 37% | 18 |
| rz.GlowBlowMelee 1.4 | 8 | 21% | 14 |
| davidalves.Phoenix 0.54 | 6 | 16% | 18 |
| pedersen.Ugluk 1.1.1 | 5 | 13% | 8 |
| oog.melee.Corsair 1.0 | 3 | 8% | 9 |
| stelo.SoJNanoMelee 1.1 | 1 | 3% | 1 |
| evd.X1 0.01 | 1 | 3% | 1 |
| lunchie.Lunchbox 0.93 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 45502 melee ticks, 17553 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 55 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 55 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14832 sent, 13199 reached their opponent, 2370 virtual hits (18.0% of those reached).

## Melee bench: F25

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 104 over 2 battles (52.0 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.5 | 89.5 | 49 / 70 | 1.94 | 19.7% | 9272 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.7% | 49 |
| voidious.micro.BlitzBat 1.05 | 3.0 | 12.2% | 4 |
| voidious.mini.BrokenSword 2.0.3 | 3.0 | 12.5% | 3 |
| jdw.Hurricane 1.4 | 3.0 | 12.4% | 4 |
| gre.svman4.Morfeas 1.4.1 | 5.0 | 9.6% | 3 |
| ds.Oo 2.2 | 6.5 | 8.0% | 1 |
| awesomeness.Elite 1.0 | 7.0 | 8.0% | 2 |
| adt.Ar2 1.1 | 8.5 | 6.3% | 1 |
| gjr.Cephalosporin 0.1 | 8.5 | 6.1% | 2 |
| amk.ChumbaMini 0.2 | 9.5 | 5.1% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.6 | 91.7 | 27 / 35 | 4773 |
| 2 | 1 | 68.4 | 87.3 | 22 / 35 | 4499 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| voidious.mini.BrokenSword 2.0.3 | 17 | 94% |
| jdw.Hurricane 1.4 | 15 | 87% |
| voidious.micro.BlitzBat 1.05 | 8 | 100% |
| ds.Oo 2.2 | 5 | 80% |
| awesomeness.Elite 1.0 | 4 | 75% |
| gre.svman4.Morfeas 1.4.1 | 3 | 100% |
| amk.ChumbaMini 0.2 | 1 | 0% |
| adt.Ar2 1.1 | 1 | 100% |

Hadur died in 21 of 70 rounds, at a mean tick of 627. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| awesomeness.Elite 1.0 | 6 | 29% | 12 |
| jdw.Hurricane 1.4 | 5 | 24% | 14 |
| voidious.mini.BrokenSword 2.0.3 | 4 | 19% | 17 |
| voidious.micro.BlitzBat 1.05 | 2 | 10% | 11 |
| ds.Oo 2.2 | 1 | 5% | 5 |
| gre.svman4.Morfeas 1.4.1 | 1 | 5% | 5 |
| amk.ChumbaMini 0.2 | 1 | 5% | 1 |
| adt.Ar2 1.1 | 1 | 5% | 1 |
| gjr.Cephalosporin 0.1 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 40189 melee ticks, 10328 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 33 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13998 sent, 12515 reached their opponent, 1936 virtual hits (15.5% of those reached).

## Melee bench: F26

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 81 over 2 battles (40.5 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.2 | 50 / 70 | 1.43 | 21.7% | 13494 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.7% | 50 |
| ak.Fermat 2.0 | 2.0 | 14.3% | 8 |
| shu.nitro.LENIN .T34 | 3.5 | 12.0% | 2 |
| lrem.Spectre 0.4.4 | 3.5 | 13.0% | 8 |
| js.PinBall 1.6 | 5.0 | 11.0% | 1 |
| jaybot.adv.bots.JayBot 2.0 | 6.0 | 9.1% | 0 |
| fullsail.LaxativeTeaTwo 1.0 | 7.5 | 6.6% | 0 |
| gh.mini.GrubbmOne 1.0 | 7.5 | 7.2% | 1 |
| sample.SpinBot 1.0 | 9.0 | 3.8% | 0 |
| logiblocs.SittingDroid 1.0 | 10.0 | 1.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.5 | 94.9 | 25 / 35 | 6704 |
| 2 | 1 | 73.2 | 95.6 | 25 / 35 | 6790 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| ak.Fermat 2.0 | 26 | 69% |
| lrem.Spectre 0.4.4 | 17 | 76% |
| shu.nitro.LENIN .T34 | 12 | 100% |
| js.PinBall 1.6 | 5 | 100% |
| fullsail.LaxativeTeaTwo 1.0 | 1 | 100% |
| gh.mini.GrubbmOne 1.0 | 1 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 1102. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ak.Fermat 2.0 | 10 | 50% | 25 |
| lrem.Spectre 0.4.4 | 5 | 25% | 16 |
| js.PinBall 1.6 | 4 | 20% | 9 |
| shu.nitro.LENIN .T34 | 1 | 5% | 15 |
| gh.mini.GrubbmOne 1.0 | 0 | 0% | 3 |
| fullsail.LaxativeTeaTwo 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 66 rounds): 52645 melee ticks, 17030 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 23 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16520 sent, 14914 reached their opponent, 3459 virtual hits (23.2% of those reached).

## Melee bench: F27

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 98 over 2 battles (49.0 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.6 | 89.7 | 50 / 70 | 1.93 | 20.0% | 10761 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.0% | 50 |
| EH.Eagle 1.0.6 | 2.5 | 11.3% | 3 |
| mk.Alpha 0.2.1 | 3.5 | 11.5% | 9 |
| techdude.kombat.FlamingKombat 1.5 | 4.0 | 10.5% | 3 |
| joe.ADinosaur 1.0 | 6.0 | 9.3% | 1 |
| wee.Gem 1.8.4 | 6.0 | 8.4% | 1 |
| sheldor.melee.nano.TestMelee 0.1 | 6.5 | 9.2% | 2 |
| throxbot.ThroxBot 0.1 | 7.0 | 8.8% | 0 |
| caimano.Furia_Ceca 0.22 | 8.5 | 6.4% | 1 |
| cs.Grudge 1.0 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.4 | 86.7 | 25 / 35 | 4866 |
| 2 | 1 | 70.7 | 92.7 | 25 / 35 | 5895 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| mk.Alpha 0.2.1 | 20 | 90% |
| EH.Eagle 1.0.6 | 10 | 100% |
| throxbot.ThroxBot 0.1 | 5 | 100% |
| wee.Gem 1.8.4 | 5 | 100% |
| joe.ADinosaur 1.0 | 4 | 100% |
| techdude.kombat.FlamingKombat 1.5 | 3 | 100% |
| sheldor.melee.nano.TestMelee 0.1 | 3 | 100% |
| caimano.Furia_Ceca 0.22 | 3 | 67% |

Hadur died in 20 of 70 rounds, at a mean tick of 594. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mk.Alpha 0.2.1 | 4 | 20% | 20 |
| joe.ADinosaur 1.0 | 4 | 20% | 5 |
| EH.Eagle 1.0.6 | 2 | 10% | 15 |
| sheldor.melee.nano.TestMelee 0.1 | 2 | 10% | 6 |
| caimano.Furia_Ceca 0.22 | 2 | 10% | 5 |
| techdude.kombat.FlamingKombat 1.5 | 2 | 10% | 5 |
| cs.Grudge 1.0 | 2 | 10% | 2 |
| wee.Gem 1.8.4 | 1 | 5% | 7 |
| throxbot.ThroxBot 0.1 | 1 | 5% | 5 |

Posture (Hadur's M records, 66 rounds): 41173 melee ticks, 9825 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 23 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 23 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13537 sent, 11875 reached their opponent, 2823 virtual hits (23.8% of those reached).

## Melee bench: F28

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 76 over 2 battles (38.0 per battle, most in one battle 42). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.2 | 91.4 | 52 / 70 | 1.77 | 19.4% | 8653 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.4% | 52 |
| kid.test.NightFox .2 | 2.0 | 15.1% | 9 |
| uji.Antique 1.0 | 3.0 | 11.9% | 6 |
| qohnil.blot.BlotBot 3.61 | 4.0 | 10.7% | 2 |
| pfvicm.Sobieski 7.2.3b | 5.0 | 10.4% | 1 |
| ahr.ice.Ice 1.0.2 | 6.0 | 8.3% | 0 |
| amk.ChumbaWumba 0.3 | 7.0 | 7.5% | 0 |
| stelo.Lifestealer 1.0 | 8.5 | 5.8% | 0 |
| matt.advanced.Katana 1.0 | 8.5 | 5.6% | 0 |
| stelo.PianistNano 1.2 | 10.0 | 5.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.9 | 90.5 | 24 / 35 | 4394 |
| 2 | 1 | 69.6 | 92.4 | 28 / 35 | 4259 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kid.test.NightFox .2 | 26 | 92% |
| uji.Antique 1.0 | 20 | 85% |
| qohnil.blot.BlotBot 3.61 | 4 | 100% |
| ahr.ice.Ice 1.0.2 | 3 | 100% |
| amk.ChumbaWumba 0.3 | 2 | 100% |
| pfvicm.Sobieski 7.2.3b | 2 | 100% |

Hadur died in 19 of 70 rounds, at a mean tick of 705. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| uji.Antique 1.0 | 6 | 32% | 21 |
| pfvicm.Sobieski 7.2.3b | 4 | 21% | 8 |
| qohnil.blot.BlotBot 3.61 | 3 | 16% | 11 |
| kid.test.NightFox .2 | 3 | 16% | 9 |
| amk.ChumbaWumba 0.3 | 2 | 11% | 8 |
| ahr.ice.Ice 1.0.2 | 1 | 5% | 8 |
| matt.advanced.Katana 1.0 | 0 | 0% | 2 |
| stelo.Lifestealer 1.0 | 0 | 0% | 1 |
| stelo.PianistNano 1.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 41978 melee ticks, 13696 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 26 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13987 sent, 12376 reached their opponent, 1719 virtual hits (13.9% of those reached).

## Melee bench: F29

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 58 over 2 battles (29.0 per battle, most in one battle 31). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.8 | 89.4 | 41 / 70 | 1.96 | 20.1% | 10732 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.1% | 41 |
| deewiant.Anomaly 0.2 | 2.0 | 16.0% | 14 |
| zyx.mega.YersiniaPestis 3.1 | 3.0 | 14.2% | 9 |
| myl.micro.Troodon 1.10 | 4.0 | 12.4% | 3 |
| jok.PheonixM 0.1.2 | 5.5 | 10.0% | 3 |
| ph.melee.ArcherME 0.3 | 5.5 | 8.7% | 0 |
| DBall.Anarchy 0.1 | 7.0 | 6.1% | 0 |
| fullsail.TimbotNoPrediction 1.0 | 8.0 | 5.0% | 0 |
| ap.Frederick 1.1 | 9.0 | 4.1% | 0 |
| jangs.ns51 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.9 | 85.1 | 18 / 35 | 5411 |
| 2 | 1 | 71.8 | 93.7 | 23 / 35 | 5321 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| deewiant.Anomaly 0.2 | 29 | 76% |
| zyx.mega.YersiniaPestis 3.1 | 13 | 77% |
| myl.micro.Troodon 1.10 | 6 | 83% |
| jok.PheonixM 0.1.2 | 4 | 75% |
| ph.melee.ArcherME 0.3 | 1 | 100% |

Hadur died in 29 of 70 rounds, at a mean tick of 881. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| deewiant.Anomaly 0.2 | 12 | 41% | 28 |
| zyx.mega.YersiniaPestis 3.1 | 8 | 28% | 20 |
| jok.PheonixM 0.1.2 | 4 | 14% | 9 |
| myl.micro.Troodon 1.10 | 3 | 10% | 9 |
| ph.melee.ArcherME 0.3 | 2 | 7% | 3 |
| DBall.Anarchy 0.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 52180 melee ticks, 23784 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 18 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 18 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16689 sent, 15119 reached their opponent, 2196 virtual hits (14.5% of those reached).

## Melee bench: F30

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 75 over 2 battles (37.5 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.0 | 82.1 | 36 / 70 | 2.43 | 19.3% | 8710 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.3% | 36 |
| darkcanuck.B26354 1.06 | 2.0 | 15.4% | 15 |
| oog.melee.Capulet 1.2 | 3.5 | 13.2% | 6 |
| stelo.PastFuture 2.3.2 | 3.5 | 14.4% | 8 |
| intruder.PrairieWolf 2.61 | 5.0 | 10.6% | 3 |
| tripphippy.Alice 1.1 | 6.0 | 8.6% | 1 |
| fowl3628800.LightningBolt 2.6.0 | 7.0 | 8.2% | 1 |
| ntc.Opposite 1.5 | 8.0 | 7.5% | 0 |
| GarmBox.Anger 1.0 | 9.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.1 | 81.4 | 19 / 35 | 4322 |
| 2 | 1 | 66.9 | 82.9 | 17 / 35 | 4388 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| darkcanuck.B26354 1.06 | 18 | 89% |
| stelo.PastFuture 2.3.2 | 7 | 86% |
| intruder.PrairieWolf 2.61 | 6 | 100% |
| oog.melee.Capulet 1.2 | 4 | 75% |
| fowl3628800.LightningBolt 2.6.0 | 3 | 100% |
| tripphippy.Alice 1.1 | 3 | 67% |

Hadur died in 34 of 70 rounds, at a mean tick of 825. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| darkcanuck.B26354 1.06 | 8 | 24% | 24 |
| stelo.PastFuture 2.3.2 | 8 | 24% | 14 |
| oog.melee.Capulet 1.2 | 7 | 21% | 9 |
| tripphippy.Alice 1.1 | 5 | 15% | 7 |
| fowl3628800.LightningBolt 2.6.0 | 3 | 9% | 7 |
| intruder.PrairieWolf 2.61 | 2 | 6% | 8 |
| ntc.Opposite 1.5 | 1 | 3% | 1 |

Posture (Hadur's M records, 66 rounds): 52833 melee ticks, 15327 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 40 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15176 sent, 13765 reached their opponent, 2321 virtual hits (16.9% of those reached).

## Melee bench: F31

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 84 over 2 battles (42.0 per battle, most in one battle 50). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 65.3 | 79.8 | 21 / 70 | 2.81 | 16.2% | 7978 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| abc.Shadow 3.84i | 1.0 | 18.2% | 33 |
| hadur117.Hadur 3.27aa | 2.0 | 16.2% | 21 |
| gh.mini.Griezel 0.2 | 3.0 | 13.6% | 13 |
| d414.nano.Quantum 1.0.0 | 4.0 | 11.9% | 2 |
| spinnercat.micro.Tyger 0.1 | 5.0 | 10.6% | 1 |
| gh.nano.Grofvuil 0.2 | 6.0 | 7.7% | 1 |
| timmit.nano.TimDog 0.33 | 7.0 | 7.1% | 0 |
| fm.mammillarias 1.3 | 8.0 | 5.7% | 0 |
| Gecko.ultimateGeckoBot 1.0 | 9.0 | 4.9% | 0 |
| tlp.ThreeLeggedPig 1 | 10.0 | 4.1% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.6 | 83.2 | 13 / 35 | 4221 |
| 2 | 2 | 63.9 | 76.5 | 8 / 35 | 3757 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| abc.Shadow 3.84i | 19 | 42% |
| gh.mini.Griezel 0.2 | 8 | 63% |
| d414.nano.Quantum 1.0.0 | 4 | 100% |
| spinnercat.micro.Tyger 0.1 | 3 | 100% |
| gh.nano.Grofvuil 0.2 | 1 | 100% |

Hadur died in 49 of 70 rounds, at a mean tick of 823. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| abc.Shadow 3.84i | 24 | 49% | 30 |
| gh.mini.Griezel 0.2 | 11 | 22% | 17 |
| d414.nano.Quantum 1.0.0 | 6 | 12% | 8 |
| spinnercat.micro.Tyger 0.1 | 3 | 6% | 6 |
| gh.nano.Grofvuil 0.2 | 2 | 4% | 3 |
| timmit.nano.TimDog 0.33 | 2 | 4% | 3 |
| fm.mammillarias 1.3 | 1 | 2% | 1 |
| Gecko.ultimateGeckoBot 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 49695 melee ticks, 9216 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 21 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 21 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15759 sent, 14057 reached their opponent, 2190 virtual hits (15.6% of those reached).

## Melee bench: F32

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 96 over 2 battles (48.0 per battle, most in one battle 49). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.7 | 91.1 | 51 / 70 | 1.80 | 19.9% | 10390 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.9% | 51 |
| kawigi.sbf.FloodHT 0.9.2 | 2.0 | 13.9% | 8 |
| apc.botM 3.0 | 3.0 | 12.3% | 4 |
| bayen.UbaMicro 1.4 | 5.0 | 9.2% | 1 |
| vjik.UnViolation 1.1 | 5.0 | 9.4% | 1 |
| lxx.ConceptA 0.8 | 5.0 | 9.8% | 0 |
| yk.JahMicro 1.0 | 7.0 | 7.8% | 5 |
| panzer.Panzer 0.2 | 8.0 | 7.2% | 0 |
| conscience.Electron 1.3g | 9.0 | 5.7% | 0 |
| donjezza.Jezza 1.0 | 10.0 | 4.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 68.8 | 87.9 | 24 / 35 | 5071 |
| 2 | 1 | 70.7 | 94.3 | 27 / 35 | 5319 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 22 | 86% |
| apc.botM 3.0 | 17 | 88% |
| yk.JahMicro 1.0 | 5 | 80% |
| lxx.ConceptA 0.8 | 4 | 100% |
| bayen.UbaMicro 1.4 | 3 | 100% |
| donjezza.Jezza 1.0 | 3 | 100% |
| vjik.UnViolation 1.1 | 3 | 67% |
| panzer.Panzer 0.2 | 1 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 676. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kawigi.sbf.FloodHT 0.9.2 | 4 | 20% | 22 |
| apc.botM 3.0 | 4 | 20% | 20 |
| yk.JahMicro 1.0 | 4 | 20% | 7 |
| lxx.ConceptA 0.8 | 4 | 20% | 6 |
| bayen.UbaMicro 1.4 | 2 | 10% | 5 |
| vjik.UnViolation 1.1 | 1 | 5% | 6 |
| conscience.Electron 1.3g | 1 | 5% | 1 |
| donjezza.Jezza 1.0 | 0 | 0% | 2 |
| panzer.Panzer 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 40166 melee ticks, 16897 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 34 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 34 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 13434 sent, 11784 reached their opponent, 2071 virtual hits (17.6% of those reached).

## Melee bench: F33

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 110 over 2 battles (55.0 per battle, most in one battle 58). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.3 | 88.1 | 38 / 70 | 2.07 | 19.3% | 10193 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.3% | 38 |
| maribo.Quester 0.3 | 2.0 | 15.3% | 16 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 3.5 | 12.3% | 4 |
| gre.svman4.Leonidas 1.3.2 | 3.5 | 12.2% | 8 |
| labg.Cataclysm 2.05 | 5.0 | 9.2% | 2 |
| kinsen.melee.Angsaichmophobia 1.8c | 6.5 | 8.5% | 2 |
| baal.nano.N 1.42 | 6.5 | 8.3% | 0 |
| zyx.micro.Ant 1.1 | 8.0 | 6.3% | 0 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 9.5 | 4.1% | 0 |
| sanja.First 0.1 | 9.5 | 4.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.8 | 23 / 35 | 5180 |
| 2 | 1 | 68.3 | 85.4 | 15 / 35 | 5013 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| maribo.Quester 0.3 | 22 | 64% |
| sheldor.melee.nano.NaturalScience 1.2.1 | 11 | 91% |
| gre.svman4.Leonidas 1.3.2 | 10 | 80% |
| labg.Cataclysm 2.05 | 2 | 100% |
| kinsen.melee.Angsaichmophobia 1.8c | 2 | 50% |
| baal.nano.N 1.42 | 1 | 100% |
| sanja.First 0.1 | 1 | 100% |

Hadur died in 32 of 70 rounds, at a mean tick of 1018. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| maribo.Quester 0.3 | 14 | 44% | 29 |
| gre.svman4.Leonidas 1.3.2 | 7 | 22% | 15 |
| kinsen.melee.Angsaichmophobia 1.8c | 3 | 9% | 4 |
| sheldor.melee.nano.NaturalScience 1.2.1 | 2 | 6% | 12 |
| labg.Cataclysm 2.05 | 2 | 6% | 3 |
| zyx.micro.Ant 1.1 | 1 | 3% | 3 |
| baal.nano.N 1.42 | 1 | 3% | 2 |
| sanja.First 0.1 | 1 | 3% | 1 |
| com.blogspot.malinkody.DestrobotMalin 1.0 | 1 | 3% | 1 |

Posture (Hadur's M records, 66 rounds): 59529 melee ticks, 19266 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 50 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 50 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 17938 sent, 16273 reached their opponent, 2272 virtual hits (14.0% of those reached).

## Melee bench: F34

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 10 other Robocode JVMs running (hadur.bench.MeleeRunner x10), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 56 over 2 battles (28.0 per battle, most in one battle 29). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 86.7 | 36 / 70 | 2.20 | 19.1% | 11178 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.1% | 36 |
| stelo.Spread 0.9 | 2.0 | 16.7% | 14 |
| kid.Gladiator .7.2 | 3.0 | 16.3% | 15 |
| tcf.Reach 3 | 4.5 | 11.3% | 1 |
| jcs.Seth 1.8 | 4.5 | 11.5% | 4 |
| cli.Dancer 1.1 | 6.0 | 8.6% | 0 |
| ratosh.Wesco 1.4 | 7.0 | 7.0% | 1 |
| amk.Punbot.Punbot 0.01 | 8.0 | 3.9% | 0 |
| sample.RamFire 1.0 | 9.5 | 2.8% | 0 |
| sample.VelociRobot 1.0 | 9.5 | 2.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 87.0 | 18 / 35 | 5722 |
| 2 | 1 | 70.0 | 86.3 | 18 / 35 | 5456 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Spread 0.9 | 26 | 81% |
| kid.Gladiator .7.2 | 16 | 63% |
| jcs.Seth 1.8 | 7 | 71% |

Hadur died in 35 of 70 rounds, at a mean tick of 999. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Spread 0.9 | 12 | 34% | 31 |
| kid.Gladiator .7.2 | 12 | 34% | 21 |
| jcs.Seth 1.8 | 6 | 17% | 10 |
| tcf.Reach 3 | 3 | 9% | 5 |
| ratosh.Wesco 1.4 | 1 | 3% | 1 |
| cli.Dancer 1.1 | 0 | 0% | 1 |
| amk.Punbot.Punbot 0.01 | 0 | 0% | 1 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 67 rounds): 54115 melee ticks, 26945 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 58 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 58 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16553 sent, 14908 reached their opponent, 2411 virtual hits (16.2% of those reached).

## Melee bench: F35

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 82 over 2 battles (41.0 per battle, most in one battle 47). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.1 | 83.2 | 23 / 70 | 2.51 | 16.7% | 8116 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| cz.libors.Ogi v1 | 1.0 | 18.3% | 34 |
| hadur117.Hadur 3.27aa | 2.0 | 16.7% | 23 |
| rz.HawkOnFire 0.1 | 3.5 | 12.6% | 1 |
| gh.mini.Gruwel 0.9 | 3.5 | 12.6% | 8 |
| dmh.robocode.robot.BlackDeath 9.2 | 5.0 | 11.3% | 4 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 6.5 | 6.6% | 0 |
| wit.Chuliath 1.0 | 6.5 | 6.9% | 0 |
| myl.nano.KomoriNinja 1.1 | 8.0 | 5.9% | 0 |
| dans.Cinnamon 1.2 | 9.0 | 4.9% | 0 |
| stelo.MyAgileRobot 0.2 | 10.0 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 66.9 | 84.8 | 13 / 35 | 4113 |
| 2 | 2 | 65.4 | 81.6 | 10 / 35 | 4003 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| cz.libors.Ogi v1 | 23 | 48% |
| dmh.robocode.robot.BlackDeath 9.2 | 8 | 63% |
| rz.HawkOnFire 0.1 | 7 | 86% |
| gh.mini.Gruwel 0.9 | 6 | 0% |
| wit.Chuliath 1.0 | 1 | 100% |

Hadur died in 47 of 70 rounds, at a mean tick of 1025. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| cz.libors.Ogi v1 | 22 | 47% | 34 |
| gh.mini.Gruwel 0.9 | 11 | 23% | 12 |
| dmh.robocode.robot.BlackDeath 9.2 | 6 | 13% | 11 |
| rz.HawkOnFire 0.1 | 4 | 9% | 7 |
| amk.ShizzleStiX.ShizzleStiX 0.6 | 4 | 9% | 4 |
| wit.Chuliath 1.0 | 0 | 0% | 1 |
| myl.nano.KomoriNinja 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 48728 melee ticks, 28895 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 40 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14533 sent, 12852 reached their opponent, 1863 virtual hits (14.5% of those reached).

## Melee bench: F36

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 8 other Robocode JVMs running (hadur.bench.MeleeRunner x8), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 101 over 2 battles (50.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.4 | 94.6 | 61 / 70 | 1.49 | 21.9% | 11720 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.9% | 61 |
| alpha.RainingFire 1.0 | 2.5 | 11.9% | 1 |
| bzdp.Pansy 2.1 | 3.5 | 11.7% | 1 |
| mz.Cork 0.1 | 4.0 | 11.3% | 2 |
| bvh.micro.Freya 0.3 | 5.0 | 10.3% | 3 |
| bvh.mini.Fenrir 0.39 | 5.5 | 9.6% | 0 |
| m3thos.Eva02 0.7.1 | 6.5 | 9.5% | 2 |
| squidM.TentalceMeleeNano 1.1 | 8.5 | 5.2% | 0 |
| dl.BetterWalls 1.0 | 8.5 | 5.0% | 0 |
| sample.MyFirstRobot 1.0 | 10.0 | 3.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.8 | 95.2 | 32 / 35 | 6113 |
| 2 | 1 | 71.9 | 94.0 | 29 / 35 | 5607 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| alpha.RainingFire 1.0 | 13 | 100% |
| bzdp.Pansy 2.1 | 13 | 100% |
| bvh.micro.Freya 0.3 | 12 | 92% |
| bvh.mini.Fenrir 0.39 | 11 | 100% |
| mz.Cork 0.1 | 9 | 100% |
| m3thos.Eva02 0.7.1 | 2 | 100% |
| squidM.TentalceMeleeNano 1.1 | 1 | 100% |
| dl.BetterWalls 1.0 | 1 | 100% |

Hadur died in 9 of 70 rounds, at a mean tick of 673. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| bvh.micro.Freya 0.3 | 3 | 33% | 11 |
| alpha.RainingFire 1.0 | 2 | 22% | 12 |
| m3thos.Eva02 0.7.1 | 2 | 22% | 8 |
| mz.Cork 0.1 | 1 | 11% | 15 |
| bzdp.Pansy 2.1 | 1 | 11% | 14 |
| bvh.mini.Fenrir 0.39 | 0 | 0% | 7 |
| dl.BetterWalls 1.0 | 0 | 0% | 3 |

Posture (Hadur's M records, 66 rounds): 46173 melee ticks, 16811 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 45 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 45 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 15602 sent, 14048 reached their opponent, 2660 virtual hits (18.9% of those reached).

## Melee bench: F37

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 109 over 2 battles (54.5 per battle, most in one battle 56). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 68.6 | 87.1 | 53 / 70 | 2.16 | 19.4% | 11803 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.4% | 53 |
| germ.TheMind .2 | 4.0 | 9.6% | 5 |
| com.syncleus.robocode.Dreadnaught 0.1 | 4.0 | 10.8% | 2 |
| EBBU.Sim2 1.02 | 5.0 | 9.5% | 1 |
| stelo.UntouchableNano 1.3 | 6.0 | 8.8% | 3 |
| mb.Beast 0.1 | 6.0 | 9.1% | 2 |
| agrach.Dalek 1.0 | 6.0 | 9.0% | 2 |
| mn.nano.perceptual.Impact 1.3.0 | 6.5 | 8.7% | 1 |
| lmk.ACPFinal 0.1 | 6.5 | 8.6% | 1 |
| skm.Ryubot 1.0 | 10.0 | 6.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.7 | 84.1 | 25 / 35 | 5780 |
| 2 | 1 | 69.5 | 90.2 | 28 / 35 | 6023 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| com.syncleus.robocode.Dreadnaught 0.1 | 13 | 100% |
| agrach.Dalek 1.0 | 9 | 100% |
| stelo.UntouchableNano 1.3 | 9 | 89% |
| mb.Beast 0.1 | 7 | 100% |
| EBBU.Sim2 1.02 | 5 | 100% |
| germ.TheMind .2 | 4 | 100% |
| lmk.ACPFinal 0.1 | 4 | 100% |
| skm.Ryubot 1.0 | 3 | 100% |

Hadur died in 18 of 70 rounds, at a mean tick of 355. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| mn.nano.perceptual.Impact 1.3.0 | 6 | 33% | 11 |
| com.syncleus.robocode.Dreadnaught 0.1 | 3 | 17% | 12 |
| agrach.Dalek 1.0 | 2 | 11% | 10 |
| stelo.UntouchableNano 1.3 | 2 | 11% | 7 |
| lmk.ACPFinal 0.1 | 2 | 11% | 6 |
| EBBU.Sim2 1.02 | 2 | 11% | 6 |
| mb.Beast 0.1 | 1 | 6% | 7 |
| germ.TheMind .2 | 0 | 0% | 7 |
| skm.Ryubot 1.0 | 0 | 0% | 2 |

Posture (Hadur's M records, 67 rounds): 29690 melee ticks, 7653 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 43 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 43 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 10168 sent, 8575 reached their opponent, 2267 virtual hits (26.4% of those reached).

## Melee bench: F38

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 69 over 2 battles (34.5 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.2 | 91.9 | 50 / 70 | 1.73 | 19.9% | 9899 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.9% | 50 |
| justin.Mallais 14.0 | 2.0 | 15.7% | 12 |
| bvh.mini.Freya 0.55 | 3.5 | 12.8% | 2 |
| bts.mega.Gnarly 1.4 | 4.5 | 10.8% | 3 |
| cs.Wren 1.0 | 5.0 | 9.9% | 2 |
| kdf.KoulDestroyer 1.0 | 5.0 | 8.6% | 0 |
| davidalves.net.DuelistNanoMelee 1.01 | 7.0 | 7.4% | 0 |
| kawigi.spare.SpareParts 0.7.6nosnd | 8.0 | 7.1% | 1 |
| bzdp.BoxCar 2.0 | 9.5 | 3.6% | 0 |
| matt.UnderDark3 2.4.34 | 9.5 | 4.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 69.3 | 87.9 | 22 / 35 | 4886 |
| 2 | 1 | 71.2 | 95.9 | 28 / 35 | 5013 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| justin.Mallais 14.0 | 28 | 93% |
| bts.mega.Gnarly 1.4 | 9 | 78% |
| bvh.mini.Freya 0.55 | 9 | 100% |
| kdf.KoulDestroyer 1.0 | 5 | 100% |
| cs.Wren 1.0 | 3 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 690. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| justin.Mallais 14.0 | 8 | 40% | 27 |
| bts.mega.Gnarly 1.4 | 5 | 25% | 19 |
| bvh.mini.Freya 0.55 | 2 | 10% | 11 |
| kdf.KoulDestroyer 1.0 | 2 | 10% | 5 |
| davidalves.net.DuelistNanoMelee 1.01 | 2 | 10% | 2 |
| bzdp.BoxCar 2.0 | 1 | 5% | 1 |
| cs.Wren 1.0 | 0 | 0% | 3 |
| matt.UnderDark3 2.4.34 | 0 | 0% | 1 |
| kawigi.spare.SpareParts 0.7.6nosnd | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 43629 melee ticks, 14229 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 17 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 17 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 14469 sent, 12788 reached their opponent, 2574 virtual hits (20.1% of those reached).

## Melee bench: F39

hadur117.Hadur 3.27aa against 8 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 78 over 2 battles (39.0 per battle, most in one battle 41). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 70.6 | 90.9 | 48 / 70 | 1.73 | 22.4% | 11253 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.4% | 48 |
| bvh.fry.Freya 0.82 | 2.0 | 16.6% | 3 |
| az.Ololobot 0.2.4 | 3.0 | 14.0% | 19 |
| winamp32.micro.MicroMacro 1.0 | 4.0 | 10.4% | 0 |
| apollokidd.ApolloKidd 0.9 | 5.5 | 8.8% | 1 |
| gimp.GimpBot 0.1 | 5.5 | 8.9% | 0 |
| stelo.SoRobotNanoMelee 1.2 | 7.0 | 7.2% | 0 |
| dcs.Eater_of_Worlds 1.1.3-A | 8.5 | 5.8% | 0 |
| whitesquare.robots.SkynetAdvanced 1.1 | 8.5 | 5.9% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.5 | 93.9 | 26 / 35 | 5832 |
| 2 | 1 | 69.6 | 87.9 | 22 / 35 | 5421 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| bvh.fry.Freya 0.82 | 27 | 93% |
| az.Ololobot 0.2.4 | 22 | 77% |
| winamp32.micro.MicroMacro 1.0 | 2 | 100% |
| apollokidd.ApolloKidd 0.9 | 2 | 100% |
| stelo.SoRobotNanoMelee 1.2 | 2 | 100% |

Hadur died in 23 of 70 rounds, at a mean tick of 1002. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| az.Ololobot 0.2.4 | 13 | 57% | 35 |
| bvh.fry.Freya 0.82 | 6 | 26% | 21 |
| apollokidd.ApolloKidd 0.9 | 2 | 9% | 3 |
| whitesquare.robots.SkynetAdvanced 1.1 | 1 | 4% | 1 |
| gimp.GimpBot 0.1 | 0 | 0% | 4 |
| stelo.SoRobotNanoMelee 1.2 | 0 | 0% | 3 |
| winamp32.micro.MicroMacro 1.0 | 0 | 0% | 3 |
1 death(s) with no robot to name.

Posture (Hadur's M records, 67 rounds): 52091 melee ticks, 30229 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 24 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 14714 sent, 13299 reached their opponent, 2288 virtual hits (17.2% of those reached).

## Melee bench: F40

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 7 other Robocode JVMs running (hadur.bench.MeleeRunner x7), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 102 over 2 battles (51.0 per battle, most in one battle 54). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.0 | 92.1 | 47 / 70 | 1.71 | 20.6% | 11140 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.6% | 47 |
| kawigi.mini.Coriantumr 1.1 | 2.5 | 13.3% | 7 |
| kano.gamma.KanoGamma 1.8 | 3.5 | 12.4% | 7 |
| mz.AntiGrav 1.0 | 4.0 | 11.5% | 3 |
| Polkwane.SmashMelee 1.0 | 4.0 | 11.1% | 3 |
| alpha.BlackIce 1.0 | 6.5 | 8.4% | 0 |
| stelo.Randomness 1.0 | 6.5 | 8.4% | 3 |
| amk.superstrike.SuperStrike 0.3 | 8.0 | 6.4% | 0 |
| testantiswapgun.AntiSwap 1.0 | 9.0 | 4.5% | 0 |
| sample.Corners 1.0 | 10.0 | 3.3% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.3 | 93.3 | 23 / 35 | 5668 |
| 2 | 1 | 70.6 | 90.8 | 24 / 35 | 5472 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kano.gamma.KanoGamma 1.8 | 15 | 80% |
| kawigi.mini.Coriantumr 1.1 | 13 | 77% |
| mz.AntiGrav 1.0 | 11 | 100% |
| Polkwane.SmashMelee 1.0 | 6 | 83% |
| amk.superstrike.SuperStrike 0.3 | 4 | 100% |
| stelo.Randomness 1.0 | 4 | 50% |
| alpha.BlackIce 1.0 | 3 | 100% |

Hadur died in 23 of 70 rounds, at a mean tick of 883. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| kano.gamma.KanoGamma 1.8 | 8 | 35% | 20 |
| kawigi.mini.Coriantumr 1.1 | 5 | 22% | 16 |
| stelo.Randomness 1.0 | 3 | 13% | 10 |
| amk.superstrike.SuperStrike 0.3 | 2 | 9% | 8 |
| Polkwane.SmashMelee 1.0 | 2 | 9% | 6 |
| alpha.BlackIce 1.0 | 2 | 9% | 6 |
| testantiswapgun.AntiSwap 1.0 | 1 | 4% | 1 |
| mz.AntiGrav 1.0 | 0 | 0% | 2 |
| sample.Corners 1.0 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 49917 melee ticks, 14242 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 33 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15895 sent, 14236 reached their opponent, 2993 virtual hits (21.0% of those reached).

## Melee bench: F41

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 5 other Robocode JVMs running (hadur.bench.MeleeRunner x5), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 62 over 2 battles (31.0 per battle, most in one battle 35). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 69.9 | 90.3 | 45 / 70 | 1.87 | 19.2% | 9297 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 19.2% | 45 |
| eem.EvBotNG v12.8 | 2.5 | 14.7% | 14 |
| ary.Swarm 1.1 | 2.5 | 14.6% | 3 |
| lessonz.robocode.Oz 0.5.0 | 4.0 | 13.4% | 6 |
| simonton.nano.MeleeSeed 1.8 | 5.0 | 10.8% | 2 |
| shrub.Silver v048 | 6.0 | 8.4% | 0 |
| zyx.nano.Ant 1.1 | 7.0 | 7.1% | 0 |
| stelo.Mirror 1.1 | 8.5 | 4.9% | 0 |
| jsal.Jsalbot 1.0 | 8.5 | 5.0% | 0 |
| acogdev.alpha 0.2 | 10.0 | 2.0% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 70.3 | 90.8 | 23 / 35 | 4653 |
| 2 | 1 | 69.6 | 89.8 | 22 / 35 | 4644 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.EvBotNG v12.8 | 23 | 70% |
| lessonz.robocode.Oz 0.5.0 | 17 | 94% |
| ary.Swarm 1.1 | 10 | 90% |
| simonton.nano.MeleeSeed 1.8 | 4 | 100% |

Hadur died in 25 of 70 rounds, at a mean tick of 860. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.EvBotNG v12.8 | 12 | 48% | 32 |
| lessonz.robocode.Oz 0.5.0 | 7 | 28% | 20 |
| ary.Swarm 1.1 | 5 | 20% | 11 |
| zyx.nano.Ant 1.1 | 1 | 4% | 2 |
| simonton.nano.MeleeSeed 1.8 | 0 | 0% | 4 |
| shrub.Silver v048 | 0 | 0% | 1 |

Posture (Hadur's M records, 67 rounds): 50909 melee ticks, 22683 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 26 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 26 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 16510 sent, 14775 reached their opponent, 2052 virtual hits (13.9% of those reached).

## Melee bench: F42

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 9 other Robocode JVMs running (hadur.bench.MeleeRunner x9), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 62 over 2 battles (31.0 per battle, most in one battle 38). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.1 | 91.4 | 50 / 70 | 1.77 | 20.6% | 12034 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 20.6% | 50 |
| wompi.Wallaby 5.1 | 2.5 | 15.2% | 10 |
| ara.Shera 0.88 | 3.0 | 14.1% | 10 |
| maribo.mini.MiniQuester 0.1 | 3.5 | 12.8% | 0 |
| amz.NanoClone 1.41 | 5.5 | 8.0% | 0 |
| stelo.MirrorMicro 1.0 | 6.5 | 6.2% | 0 |
| maribo.IotaCT 1.1 | 7.0 | 6.5% | 0 |
| dsw.StaticD 1.0 | 7.5 | 6.2% | 0 |
| mme.NikeEnhanced 2.0 | 8.5 | 5.8% | 0 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 10.0 | 4.6% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.2 | 93.3 | 30 / 35 | 6239 |
| 2 | 1 | 70.1 | 89.5 | 20 / 35 | 5795 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| wompi.Wallaby 5.1 | 26 | 100% |
| maribo.mini.MiniQuester 0.1 | 14 | 100% |
| ara.Shera 0.88 | 12 | 67% |
| stelo.MirrorMicro 1.0 | 1 | 100% |
| amz.NanoClone 1.41 | 1 | 100% |

Hadur died in 20 of 70 rounds, at a mean tick of 910. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| ara.Shera 0.88 | 11 | 55% | 23 |
| wompi.Wallaby 5.1 | 4 | 20% | 31 |
| maribo.mini.MiniQuester 0.1 | 3 | 15% | 11 |
| mme.NikeEnhanced 2.0 | 1 | 5% | 3 |
| de.simpleworks.robocode.bots.swiBot 1.1 | 1 | 5% | 1 |
| maribo.IotaCT 1.1 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 53981 melee ticks, 18161 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 24 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16386 sent, 14778 reached their opponent, 2752 virtual hits (18.6% of those reached).

## Melee bench: F43

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 2 other Robocode JVMs running (hadur.bench.MeleeRunner x2), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 81 over 2 battles (40.5 per battle, most in one battle 45). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 66.9 | 81.4 | 15 / 70 | 2.67 | 16.4% | 8728 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 1.0 | 20.9% | 49 |
| hadur117.Hadur 3.27aa | 2.0 | 16.4% | 15 |
| brainfade.melee.Dusk 0.44 | 3.0 | 12.1% | 5 |
| dummy.micro.Sparrow 2.5 | 4.5 | 10.6% | 0 |
| wcsv.melee.EngineerMelee 0.1 | 5.0 | 10.2% | 0 |
| Krabb.akim2.Akim2 1.1b | 5.5 | 9.7% | 1 |
| mz.NanoGod 2.02 | 7.0 | 8.8% | 0 |
| jab.DiamondStealer 5 | 8.0 | 8.0% | 0 |
| cvt.Firsty 1.0 | 9.0 | 3.0% | 0 |
| sample.SittingDuck 1.0 | 10.0 | 0.2% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 2 | 67.1 | 81.3 | 9 / 35 | 4443 |
| 2 | 2 | 66.7 | 81.6 | 6 / 35 | 4285 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| jk.melee.Neuromancer 7.12 | 29 | 28% |
| brainfade.melee.Dusk 0.44 | 5 | 60% |
| Krabb.akim2.Akim2 1.1b | 3 | 67% |
| dummy.micro.Sparrow 2.5 | 2 | 100% |

Hadur died in 55 of 70 rounds, at a mean tick of 1227. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| jk.melee.Neuromancer 7.12 | 28 | 51% | 37 |
| brainfade.melee.Dusk 0.44 | 8 | 15% | 11 |
| wcsv.melee.EngineerMelee 0.1 | 6 | 11% | 6 |
| dummy.micro.Sparrow 2.5 | 5 | 9% | 7 |
| Krabb.akim2.Akim2 1.1b | 4 | 7% | 5 |
| mz.NanoGod 2.02 | 2 | 4% | 2 |
| jab.DiamondStealer 5 | 2 | 4% | 2 |

Posture (Hadur's M records, 67 rounds): 51027 melee ticks, 39594 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 90 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 90 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 15670 sent, 13989 reached their opponent, 2214 virtual hits (15.8% of those reached).

## Melee bench: F44

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 6 other Robocode JVMs running (hadur.bench.MeleeRunner x6), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 89 over 2 battles (44.5 per battle, most in one battle 51). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 72.8 | 95.6 | 57 / 70 | 1.40 | 22.3% | 12893 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 22.3% | 57 |
| stelo.Liblix 0.3.1 | 2.0 | 14.7% | 8 |
| tzu.TheArtOfWar 1.2 | 3.0 | 13.3% | 2 |
| jwirde.Gort 2.0 | 4.5 | 9.2% | 2 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 4.5 | 9.3% | 1 |
| stf.PanzerGeneral 0.1 | 6.5 | 7.3% | 0 |
| disan.Chair 2.2.0 | 7.0 | 7.3% | 0 |
| wompi.Quokka 1.6 | 8.0 | 6.4% | 0 |
| amk.jointstrike.JointStrike 0.2 | 9.0 | 4.8% | 0 |
| sample.Crazy 1.0 | 9.5 | 5.4% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 72.7 | 94.9 | 28 / 35 | 6409 |
| 2 | 1 | 73.0 | 96.2 | 29 / 35 | 6484 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| stelo.Liblix 0.3.1 | 31 | 90% |
| tzu.TheArtOfWar 1.2 | 15 | 100% |
| jwirde.Gort 2.0 | 8 | 75% |
| sample.Crazy 1.0 | 2 | 100% |
| disan.Chair 2.2.0 | 2 | 100% |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 2 | 100% |
| wompi.Quokka 1.6 | 1 | 100% |
| stf.PanzerGeneral 0.1 | 1 | 100% |

Hadur died in 13 of 70 rounds, at a mean tick of 954. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| stelo.Liblix 0.3.1 | 6 | 46% | 37 |
| jwirde.Gort 2.0 | 3 | 23% | 8 |
| tzu.TheArtOfWar 1.2 | 2 | 15% | 14 |
| wompi.Quokka 1.6 | 2 | 15% | 3 |
| disan.Chair 2.2.0 | 0 | 0% | 2 |
| ICS4U1.Patrick_White_Schrodinger 1.1 | 0 | 0% | 2 |
| sample.Crazy 1.0 | 0 | 0% | 2 |
| amk.jointstrike.JointStrike 0.2 | 0 | 0% | 1 |

Posture (Hadur's M records, 66 rounds): 47303 melee ticks, 19572 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 33 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (66 rounds): longest scan gap while four or more were alive 33 ticks (66 rounds over 8); rounds whose longest gap at any count was over 8: 66; robots dropped as dead without a death event: 0.

Targeting waves (66 rounds): 16296 sent, 14672 reached their opponent, 2829 virtual hits (19.3% of those reached).

## Melee bench: F45

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, 3 other Robocode JVMs running (hadur.bench.MeleeRunner x3), parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 82 over 2 battles (41.0 per battle, most in one battle 48). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 71.2 | 91.9 | 46 / 70 | 1.73 | 21.0% | 11793 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 21.0% | 46 |
| jje.BagPuss 1.2 | 2.0 | 13.0% | 3 |
| eem.IWillFireNoBullet v2.8 | 4.0 | 10.6% | 14 |
| myl.nano.Graviton 1.10 | 4.0 | 10.9% | 2 |
| sul.Lunar 1.1 | 4.5 | 10.3% | 3 |
| pez.mini.ChironexFleckeri 0.5 | 6.5 | 8.8% | 1 |
| hvilela.HVilela 0.9 | 7.0 | 8.5% | 0 |
| fm.claire 1.7 | 7.0 | 7.9% | 0 |
| abud.ThirdRobo 1.0 | 9.5 | 4.3% | 0 |
| wit.Deep7 2.0 | 9.5 | 4.5% | 1 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 71.8 | 93.7 | 24 / 35 | 5829 |
| 2 | 1 | 70.7 | 90.2 | 22 / 35 | 5964 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| eem.IWillFireNoBullet v2.8 | 22 | 68% |
| jje.BagPuss 1.2 | 12 | 92% |
| sul.Lunar 1.1 | 8 | 88% |
| myl.nano.Graviton 1.10 | 6 | 100% |
| pez.mini.ChironexFleckeri 0.5 | 5 | 80% |
| wit.Deep7 2.0 | 1 | 100% |
| fm.claire 1.7 | 1 | 100% |
| hvilela.HVilela 0.9 | 1 | 100% |

Hadur died in 24 of 70 rounds, at a mean tick of 1677. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| eem.IWillFireNoBullet v2.8 | 7 | 29% | 0 |
| myl.nano.Graviton 1.10 | 5 | 21% | 13 |
| sul.Lunar 1.1 | 3 | 13% | 19 |
| jje.BagPuss 1.2 | 3 | 13% | 16 |
| fm.claire 1.7 | 2 | 8% | 8 |
| pez.mini.ChironexFleckeri 0.5 | 2 | 8% | 6 |
| hvilela.HVilela 0.9 | 1 | 4% | 6 |
| wit.Deep7 2.0 | 1 | 4% | 2 |

Posture (Hadur's M records, 67 rounds): 61964 melee ticks, 29090 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 40 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (67 rounds): longest scan gap while four or more were alive 40 ticks (67 rounds over 8); rounds whose longest gap at any count was over 8: 67; robots dropped as dead without a death event: 0.

Targeting waves (67 rounds): 18823 sent, 17144 reached their opponent, 2337 virtual hits (13.6% of those reached).

## Melee bench: F46

hadur117.Hadur 3.27aa against 9 opponents at once, 35 rounds per battle, 2 battles, 1000x1000.

robocode.cpu.constant=1756609 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G.

Skipped turns: 56 over 2 battles (28.0 per battle, most in one battle 28). Issue #102 trusts a parallel run when the mean stays near the sequential run's.

Duress ticks: 0 over 2 battles (0.0 per battle, most in one battle 0).

| APS | Survival | Rounds won | Mean round place | Score share | Bullet damage |
|---|---|---|---|---|---|
| 67.7 | 86.0 | 30 / 70 | 2.26 | 17.7% | 9145 |

| Robot | Mean place | Mean score share | Firsts |
|---|---|---|---|
| hadur117.Hadur 3.27aa | 1.0 | 17.7% | 30 |
| kc.mini.Mirage 0.2 | 2.0 | 17.0% | 16 |
| rsalesc.melee.Medina 0.4.5 | 3.0 | 15.4% | 20 |
| mz.MicroSheep 1.0 | 4.5 | 10.0% | 1 |
| cx.Princess 1.0 | 4.5 | 9.7% | 2 |
| sadoner.killer 0.2 | 6.0 | 8.9% | 0 |
| jeremyreeder.collective.Prophet 5 | 7.5 | 6.2% | 0 |
| arthord.NanoSatanMelee Beta | 7.5 | 7.1% | 1 |
| kurios.DOSexe .9a | 9.0 | 5.3% | 0 |
| mbro.Detektor3 0.1.1 | 10.0 | 2.7% | 0 |

Hadur per battle:

| Battle | Place | APS | Survival | Rounds won | Bullet damage |
|---|---|---|---|---|---|
| 1 | 1 | 67.4 | 85.7 | 17 / 35 | 4335 |
| 2 | 1 | 68.0 | 86.3 | 13 / 35 | 4810 |

Rounds that ended as a duel (Hadur and one other left):

| Last opponent | Rounds | Hadur won |
|---|---|---|
| kc.mini.Mirage 0.2 | 26 | 65% |
| rsalesc.melee.Medina 0.4.5 | 14 | 64% |
| cx.Princess 1.0 | 3 | 67% |
| mz.MicroSheep 1.0 | 1 | 100% |
| sadoner.killer 0.2 | 1 | 100% |

Hadur died in 40 of 70 rounds, at a mean tick of 966. Killer: the owner of the bullet that last hit Hadur if it landed on the death turn or the one before, else the nearest fighter still alive (a rammer).

| Robot | Killed Hadur | Share of deaths | Last to hit Hadur (any round) |
|---|---|---|---|
| rsalesc.melee.Medina 0.4.5 | 18 | 45% | 26 |
| kc.mini.Mirage 0.2 | 12 | 30% | 32 |
| sadoner.killer 0.2 | 4 | 10% | 4 |
| arthord.NanoSatanMelee Beta | 3 | 8% | 3 |
| cx.Princess 1.0 | 2 | 5% | 2 |
| mz.MicroSheep 1.0 | 1 | 3% | 2 |
| kurios.DOSexe .9a | 0 | 0% | 1 |

Posture (Hadur's M records, 68 rounds): 53275 melee ticks, 28235 duel ticks, 0 focused-duel ticks; 0 rounds vetoed; 0 melee faults; longest scan gap 24 ticks; 0 ticks aimed at a dead robot; 0 shots at a sentry.

Sensing (68 rounds): longest scan gap while four or more were alive 24 ticks (68 rounds over 8); rounds whose longest gap at any count was over 8: 68; robots dropped as dead without a death event: 0.

Targeting waves (68 rounds): 15131 sent, 13418 reached their opponent, 2004 virtual hits (14.9% of those reached).

