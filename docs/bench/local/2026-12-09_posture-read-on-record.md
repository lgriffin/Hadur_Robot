# Posture read of the tables on record: 131 of the 227 placed, no battle fought

227 opponents master scores under 90 against. Read from: trace 131. A row is read from the last source that has it.

Damage is bullet damage taken a round. The exemplar is the reference that takes the least, and the edge is master's damage less the exemplar's, split into the bullets the enemy fires, the bullets shot down, the hit rate and the damage a hit.

| Posture | Robots | Shield line | Edge a round, summed | Fired | Shot down | Hit rate | Damage a hit |
|---|---:|---:|---:|---:|---:|---:|---:|
| RAIL | 22 | 2 | +67.4 | -14.5 | -2.6 | +50.9 | +33.5 |
| TEMPO | 57 | 1 | +264.4 | +20.7 | -7.7 | +246.8 | +4.5 |
| KEEP-OUT | 11 | 0 | +74.9 | -2.9 | +7.4 | +90.6 | -20.2 |
| SHIELD | 16 | 9 | +89.0 | -13.6 | +164.0 | -62.9 | +1.5 |
| FIRE | 5 | 0 | +10.6 | +10.3 | -0.3 | -0.5 | +1.1 |
| hold | 20 | 9 | -104.5 | -17.5 | -224.5 | +119.3 | +18.3 |
| unread | 94 | 8 | - | - | - | - | - |
| reference | 2 | 0 | - | - | - | - | - |

The four parts are summed over the robots whose edge could be split, so they can fall short of the edge column. Shield line counts the robots whose ledger status is shield: they keep that line, and the posture is the fall-back when the shield bails.

## Anchors

Medians over each posture's robots: master, then the exemplar.

| Posture | Robots | Range, px | Bullets met from 450 px or more | Bullets met inside 30 px of a wall | Ticks within 100 px of a wall | Mean speed, px a tick | Reversals a flight | Flight ticks stopped |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| RAIL | 22 | 448, 486 | 0.54, 0.68 | 0.04, 0.42 | 0.50, 0.79 | 4.86, 5.00 | 1.22, 1.52 | -, - |
| TEMPO | 57 | 472, 496 | 0.61, 0.69 | 0.05, 0.37 | 0.54, 0.76 | 4.87, 5.10 | 1.23, 1.53 | -, - |
| KEEP-OUT | 11 | 339, 310 | 0.06, 0.04 | 0.10, 0.17 | 0.75, 0.68 | 5.22, 5.54 | 1.04, 1.24 | -, - |

## Notes

- Not read (no source has it): aaa.r.ScalarR 0.005h.053-noshield, cs.Nene 1.1.0, oog.mega.saguaro.Saguaro 1.1.4, cs.s2.Seraphim 2.4.0, cz.libors.Ogi v1, florent.test.Toad 0.14t, cb.fire.Firestarter 2.0f, abc.Shadow 3.83c, jkong.JKHydra 1.4, jk.melee.Neuromancer 7.12, pc.Wavelet 1.5, zyx.mega.YersiniaPestis 3.0, dsekercioglu.mega.Raven 3.56j8, hope.mad.HadMatter .varBullSF, mue.Ascendant 1.2.27, voidious.Diamond 1.8.22, rsalesc.mega.Knight 0.6.28, darkcanuck.Pris 0.92, zen.Mirage 0.9.5, lxx.Tomcat 3.68, mn.Combat 3.25.0, Krabb.sliNk.Garm 0.9u, axeBots.SilverSurfer 2.53.33fix, voidious.Dookious 1.573c, abc.tron3.Tron 3.11, dsekercioglu.mega.WhiteFang 2.8.1, eem.EvBotNG v12.8, fnh.mega.DumDum 1.0.1, gh.GresSuffurd 0.4.13, sheldor.mini.Foilist 1.3.1, damij.mega.Boque aaah, apv.TheBrainPi 0.5fix, hope.Identity .pope69, kc.micro.rammer.MaxRisk 0.6, cb.Domogled 1.2, rsalesc.roborio.Roborio 1.2.4, gh.micro.GrubbmThree 1.01, fromHell.C4H10O 1.5.1, dcs.PM.Eater_of_Worlds_PM 1.2, cs.PumpkinPie 1.0, benhorner.PureAggression 0.2.6, apv.ScruchiPu 1.0, sheldor.nano.SabreuseNano 1.1, cb.mega.RandomBot 1.0, jab.micro.Sanguijuela 0.8, cx.Princess 1.0, sheldor.nano.Sabreur 1.1.2, arthord.MannyPacquiao Delta2, sul.Bicephal 1.2, mn.nano.perceptual.Impact 1.3.0, demetrix.nano.SledgeHammer 0.22, jk.nano.Machete 2.0, whind.Wisdom 0.5.1, wompi.Kowari 1.6, sheldor.micro.Epeeist 3.7, pez.mini.ChironexFleckeri 0.5, synnalagma.NeuralPremier 0.51, test.Podgy 4.0, doka.KillerRabbit 1.0, bts.mega.Gnarly 1.4, ers.micro.speusippus.Speusippus 0.3, alk.lap.LoudAndProud 2.23, jp.Perpy 16.0, myl.nano.Kakuru 1.20, oog.nano.Caligula 1.15, suh.mega.WaveSurferPG 1.06, exauge.Leopard 1.1.019, mz.NanoDeath 2.56, as.xbots 1.0, simonton.nano.WeekendObsession_S 1.7, bayen.UbaRamLT 1.0, fushi.PvP1.PvP1 2004-02-16, SHAM.WOW 1.4, lrem.micro.FalseProphet Alpha, staticline.whiskey.Whiskey 0.6, suzushin7.nano.Galaxy03 1.01, robar.nano.Assertive 0.3, timmit.micro.TimXJ 0.22, aw.Gilgalad 1.99.5c, rampancy.Durandal 2.2d, maribo.FollowFire 1.11, shrub.Vapour v159, hadur117.mini.JayLexi 0.6, kinsen.nano.Senticous 1.0, muf.CrazyKitten 0.9, kenran.mega.Pantheist 1.1, xander.cat.Fiona 1.4, ne.Chimera 1.2, pez.mini.VertiLeach 0.4.0, sadoner.killer 0.2, slugzilla.ButtHead 2.0, shu.nitro.LENIN .T34, kenran.Bakko v1.0.1, cx.micro.Blur 0.2.
- References, not read against themselves: kc.mega.BeepBoop 2.0, jk.mega.DrussGT 3.1.20.
- No speed table was given, so the stopped column is empty.

## The rule

By the first that applies: a reference robot is not read; hold where master takes no more damage a round than either reference; KEEP-OUT where the ledger classes the robot close or it is on the charger panel; then by the largest part of the edge: SHIELD for bullets shot down, FIRE for bullets fired, RAIL for the damage a hit, and for the hit rate RAIL where at least 0.5 of the hit-rate gap is where the exemplar stood (the larger of path_compare's wall and distance position effects) and TEMPO where it is not.
