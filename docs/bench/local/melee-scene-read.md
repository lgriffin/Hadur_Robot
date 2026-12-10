# Where Hadur loses its melee rounds (BENCH-362)

92 traces, 3220 rounds read. Damage is inferred from the trace (a bullet gone within 40 px of Hadur while its energy fell by the bullet's damage). The trace has no scan ages or gun data.

## Fate of the round

| Fate | Rounds | Share |
|---|---:|---:|
| won | 2031 | 63.1% |
| died with 3+ opponents left | 403 | 12.5% |
| died with 2 left | 292 | 9.1% |
| lost the final duel | 494 | 15.3% |
| ended with Hadur and others alive (inactivity limit or a cut recording) | 0 | 0.0% |

## Two left: the angle between the enemies

| Angle between the two enemies | Ticks | Damage taken | Damage a tick |
|---|---:|---:|---:|
| under 45 | 149624 | 4976 | 0.0333 |
| 45-90 | 326611 | 11470 | 0.0351 |
| over 90 | 54488 | 4073 | 0.0748 |

Premise for the line-up (damage a tick over 90 degrees at least 1.3 times under 45): **MET** (ratio 2.25).

## Crowd deaths: the robot that landed most of the last 120 ticks of damage (a plurality, not necessarily the last hitter)

Crowd deaths with a hit in the window: 403 of 403.

| Robot landing most of the last 120 ticks | Crowd deaths |
|---|---:|
| wompi.Numbat | 8 |
| justin.DemonicRage | 8 |
| axeBots.HataMoto | 6 |
| pfvicm.Sobieski | 6 |
| mn.nano.perceptual.Impact | 6 |
| lorneswork.Predator | 5 |
| cb.nano.Insomnia | 5 |
| ahf.NanoAndrew | 5 |
| justin.Mallais | 5 |
| dummy.micro.Sparrow | 5 |
| mc2.enemy.Original | 4 |
| yagami.Tidus | 4 |
| kc.micro.Figment | 4 |
| cx.mini.Nimrod | 4 |
| gh.micro.Gruweltje | 4 |

## The final duel, by survivor

| Survivor | Duels | Hadur energy at the hand-off | Survivor energy | Hadur wins |
|---|---:|---:|---:|---:|
| eem.EvBot | 40 | 42.1 | 63.9 | 75% |
| pe.SandboxLump | 39 | 82.8 | 54.2 | 92% |
| davidalves.net.DuelistMiniMelee | 38 | 78.4 | 42.1 | 100% |
| voidious.Diamond | 37 | 65.8 | 66.8 | 70% |
| aaa.r.ScalarR | 36 | 45.9 | 55.1 | 42% |
| simonton.micro.Sprout | 36 | 78.1 | 46.0 | 86% |
| mk.Alpha | 36 | 59.3 | 48.0 | 89% |
| cz.libors.Ogi | 33 | 48.5 | 51.8 | 45% |
| gh.Griezel | 32 | 51.0 | 48.7 | 88% |
| stelo.Spread | 30 | 44.1 | 41.0 | 70% |
| az.Ololobot | 30 | 41.9 | 54.5 | 67% |
| trm.Wrekt | 29 | 72.9 | 47.9 | 83% |
| kawigi.sbf.FloodHT | 29 | 57.2 | 40.3 | 86% |
| rtk.Tachikoma | 28 | 48.2 | 49.7 | 64% |
| wompi.Wallaby | 28 | 53.7 | 53.6 | 89% |
| stelo.Liblix | 28 | 55.8 | 35.7 | 86% |
| nat.PallasHawk | 27 | 48.6 | 36.6 | 85% |
| vuen.Cake | 26 | 74.1 | 58.7 | 92% |
| bvh.fry.Freya | 26 | 75.5 | 33.6 | 100% |
| jk.melee.Neuromancer | 26 | 48.8 | 51.4 | 54% |
| kc.mini.Mirage | 26 | 38.6 | 42.4 | 81% |
| radnor.DoctorBob | 25 | 79.2 | 46.6 | 100% |
| eem.IWillFireNoBullet | 25 | 42.0 | 52.1 | 48% |
| pulsar.PulsarMax | 24 | 36.4 | 39.2 | 54% |
| rz.Aleph | 24 | 30.4 | 41.4 | 58% |
