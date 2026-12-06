# Six-reference field read (BENCH-323)

681 opponents, master arm `c`, references bb, dg, ic, ns, ru, sg. Gaps are points of 100 per pairing, reference minus master; APS at stake = shrunk best lead / 1213.

## Whole field, each reference alone

| ref | mean gap to master | APS vs master | opponents it beats master on |
|---|---:|---:|---:|
| bb | +1.29 | +0.727 | 409 of 680 |
| dg | -0.84 | -0.474 | 322 of 681 |
| ic | -1.64 | -0.923 | 279 of 681 |
| ns | +1.47 | +0.824 | 440 of 681 |
| ru | -0.46 | -0.256 | 299 of 681 |
| sg | -1.58 | -0.888 | 288 of 681 |

Best reference per opponent (oracle, biased upward by picking the max): +2.125 APS. Shrunk by one standard error: +1.391 APS. Second-best reference only (robust, two references agree): +1.573 APS.

## Top opponents by APS at stake

| # | opponent | master | best ref | lead | se | 2nd lead | refs ahead | APS at stake |
|---:|---|---:|---|---:|---:|---:|---:|---:|
| 1 | barontrozo.BaronTrozo 1.7.6 | 71.5 | ru | +27.9 | 2.8 | +26.2 | 5 | 0.0207 |
| 2 | cx.CigaretBH 1.03 | 68.7 | sg | +29.3 | 5.4 | +27.9 | 6 | 0.0197 |
| 3 | rh.Intra 2.1DomoKN | 71.3 | ru | +22.0 | 0.1 | +13.7 | 6 | 0.0180 |
| 4 | stelo.MatchupMini 1.1 | 73.6 | ic | +22.4 | 0.7 | +22.1 | 6 | 0.0178 |
| 5 | aw.Gilgalad 1.99.5c | 62.9 | ru | +23.6 | 2.2 | +16.8 | 5 | 0.0177 |
| 6 | zyx.mega.YersiniaPestis 3.0 | 53.2 | bb | +23.0 | 2.8 | +18.1 | 6 | 0.0167 |
| 7 | jk.melee.Neuromancer 7.12 | 59.5 | bb | +21.5 | 3.1 | +21.1 | 6 | 0.0152 |
| 8 | cs.s2.Seraphim 2.4.0 | 58.3 | ns | +22.8 | 5.0 | +19.8 | 6 | 0.0146 |
| 9 | cx.micro.Spark 0.6 | 77.0 | bb | +19.6 | 2.3 | +18.3 | 6 | 0.0143 |
| 10 | abc.Shadow 3.83c | 57.6 | bb | +19.5 | 2.8 | +15.6 | 5 | 0.0138 |
| 11 | abc.tron3.Tron 3.11 | 66.8 | bb | +18.4 | 3.2 | +14.7 | 6 | 0.0125 |
| 12 | damij.mega.Boque aaah | 66.6 | bb | +17.5 | 3.8 | +16.7 | 5 | 0.0113 |
| 13 | jk.precise.Wintermute 0.8 | 67.2 | ns | +15.5 | 2.3 | +11.7 | 6 | 0.0109 |
| 14 | jkong.JKHydra 1.4 | 62.1 | ns | +16.6 | 3.7 | +14.9 | 4 | 0.0107 |
| 15 | gh.GresSuffurd 0.4.13 | 64.6 | bb | +13.1 | 0.2 | +9.0 | 4 | 0.0106 |
| 16 | davidalves.PhoenixOS 1.1 | 69.8 | ns | +15.5 | 2.8 | +12.2 | 4 | 0.0105 |
| 17 | ur4n0.UR4NO 1.0 | 74.0 | bb | +14.6 | 2.1 | +13.9 | 6 | 0.0103 |
| 18 | axeBots.SilverSurfer 2.53.33fix | 67.5 | ns | +13.5 | 1.4 | +13.5 | 5 | 0.0100 |
| 19 | suh.mega.WaveSurferPG 1.06 | 82.2 | sg | +13.3 | 1.4 | +9.0 | 5 | 0.0098 |
| 20 | synnalagma.NeuralPremier 0.51 | 79.7 | ns | +12.7 | 0.9 | +11.2 | 5 | 0.0097 |
| 21 | ags.rougedc.RougeDC willow | 67.1 | ns | +15.2 | 3.5 | +14.6 | 4 | 0.0097 |
| 22 | kawigi.sbf.Teancum 1.3 | 76.3 | bb | +12.7 | 1.0 | +10.9 | 6 | 0.0097 |
| 23 | kc.micro.rammer.MaxRisk 0.6 | 76.9 | bb | +13.6 | 2.8 | +13.5 | 3 | 0.0089 |
| 24 | zen.Mirage 0.9.5 | 71.0 | bb | +14.2 | 3.5 | +13.9 | 5 | 0.0088 |
| 25 | aaa.r.ScalarR 0.005h.053-noshield | 47.1 | bb | +13.4 | 2.8 | +9.0 | 2 | 0.0088 |
| 26 | nat.Samekh 0.4 | 78.4 | sg | +10.9 | 0.4 | +1.5 | 2 | 0.0087 |
| 27 | ad.Quest 0.10 | 82.5 | ru | +15.2 | 4.9 | +14.0 | 6 | 0.0085 |
| 28 | cw.megas.Blade 0.8 | 78.7 | ic | +15.5 | 5.5 | +13.9 | 6 | 0.0082 |
| 29 | mue.Ascendant 1.2.27 | 63.5 | ic | +11.5 | 1.8 | +11.1 | 4 | 0.0080 |
| 30 | dft.Cardigan 1.09 | 67.4 | bb | +15.4 | 5.8 | +14.8 | 6 | 0.0079 |
| 31 | dsekercioglu.mega.Raven 3.56j8 | 65.6 | ns | +17.0 | 7.4 | +15.5 | 4 | 0.0079 |
| 32 | synapse.Geomancy 15 | 75.0 | ru | +10.0 | 0.5 | +6.3 | 5 | 0.0078 |
| 33 | rsalesc.mega.Knight 0.6.28 | 66.6 | bb | +14.9 | 5.4 | +14.6 | 4 | 0.0078 |
| 34 | EFD.AdvancedEFD 0.4.5a | 68.8 | bb | +14.6 | 5.2 | +12.8 | 5 | 0.0077 |
| 35 | ara.Shera 0.88 | 78.1 | bb | +10.3 | 1.0 | +9.2 | 5 | 0.0077 |
| 36 | tm.Yuugao 1.0 | 80.8 | sg | +12.0 | 2.7 | +6.3 | 4 | 0.0077 |
| 37 | Krabb.sliNk.Garm 0.9u | 70.3 | ns | +13.7 | 4.5 | +6.0 | 4 | 0.0076 |
| 38 | stelo.MatchupWS 1.2c | 87.7 | dg | +11.4 | 2.2 | +10.8 | 4 | 0.0075 |
| 39 | bayen.nut.Squirrel 1.621 | 86.9 | ru | +9.7 | 0.7 | +8.7 | 6 | 0.0075 |
| 40 | slugzilla.Parallax 0.1 | 88.8 | sg | +10.9 | 1.9 | +4.7 | 6 | 0.0074 |
| 41 | lrem.micro.FalseProphet Alpha | 87.7 | sg | +10.1 | 1.2 | +10.1 | 5 | 0.0073 |
| 42 | ags.Midboss 1q.fast | 75.8 | ns | +10.7 | 2.0 | +7.8 | 4 | 0.0072 |
| 43 | davidalves.net.DuelistMicro 1.22 | 85.3 | sg | +10.9 | 2.2 | +3.9 | 6 | 0.0072 |
| 44 | pulsar.PulsarMax 0.8.9 | 66.3 | ns | +12.9 | 4.2 | +10.6 | 6 | 0.0071 |
| 45 | ers.micro.speusippus.Speusippus 0.3 | 83.1 | ru | +16.9 | 8.4 | +15.7 | 6 | 0.0070 |
| 46 | stelo.Chord 1.0 | 91.4 | ic | +8.6 | 0.2 | +8.1 | 6 | 0.0069 |
| 47 | stelo.MatchupAGF 1.1 | 79.0 | ru | +9.7 | 1.4 | +6.3 | 5 | 0.0069 |
| 48 | as.xbots 1.0 | 84.9 | bb | +8.3 | 0.1 | +7.4 | 3 | 0.0068 |
| 49 | spinnercat.CopyKat 1.2.3 | 87.4 | bb | +12.6 | 4.5 | +12.2 | 6 | 0.0067 |
| 50 | jab.micro.Sanguijuela 0.8 | 81.1 | ns | +8.1 | 0.3 | +6.6 | 3 | 0.0064 |
| 51 | apv.TheBrainPi 0.5fix | 76.7 | ru | +9.6 | 1.9 | +8.0 | 4 | 0.0064 |
| 52 | cs.Nene 1.1.0 | 64.8 | bb | +13.8 | 6.1 | +11.5 | 5 | 0.0063 |
| 53 | stelo.MatchupMicro 1.2 | 88.1 | ns | +9.5 | 1.9 | +9.0 | 5 | 0.0063 |
| 54 | cx.mini.Cigaret 1.31 | 74.5 | sg | +18.7 | 11.2 | +15.9 | 6 | 0.0062 |
| 55 | hope.Identity .pope69 | 70.4 | bb | +10.9 | 3.5 | +10.2 | 5 | 0.0061 |
| 56 | sheldor.micro.Continuation 1.1 | 70.6 | ns | +12.2 | 4.8 | +6.4 | 4 | 0.0061 |
| 57 | shrub.Vapour v159 | 86.3 | bb | +8.1 | 0.7 | +7.4 | 6 | 0.0061 |
| 58 | alpha.BlackIce 1.0 | 91.2 | ns | +7.7 | 0.4 | +7.0 | 3 | 0.0060 |
| 59 | voidious.Dookious 1.573c | 69.1 | ns | +8.7 | 1.5 | +8.7 | 4 | 0.0060 |
| 60 | myl.nano.Kakuru 1.20 | 78.2 | ns | +8.6 | 1.4 | +8.5 | 6 | 0.0060 |
| 61 | ary.nano.ColorNanoP 1.1 | 91.3 | bb | +7.8 | 0.6 | +7.3 | 4 | 0.0059 |
| 62 | hope.mad.HadMatter .varBullSF | 77.3 | ns | +7.2 | 0.0 | +5.9 | 2 | 0.0059 |
| 63 | mcb.Audace 1.3 | 91.2 | ru | +7.7 | 0.6 | +7.6 | 6 | 0.0059 |
| 64 | sheldor.mini.FoilistMC 1.0 | 82.1 | ns | +8.4 | 1.3 | +5.5 | 3 | 0.0059 |
| 65 | cx.Lacrimas 1.36 | 80.1 | ns | +7.3 | 0.3 | +4.6 | 2 | 0.0058 |
| 66 | kc.serpent.WaveSerpent 2.11 | 65.6 | ns | +11.9 | 4.9 | +10.7 | 4 | 0.0058 |
| 67 | suh.micro.MirrorPM 1.00 | 88.3 | sg | +7.1 | 0.1 | +5.7 | 6 | 0.0058 |
| 68 | bayen.UbaRamLT 1.0 | 85.7 | bb | +7.0 | 0.1 | +4.3 | 3 | 0.0057 |
| 69 | ebo.Tahoe 1.1.79 | 72.5 | bb | +10.5 | 3.6 | +8.7 | 5 | 0.0057 |
| 70 | whind.StrengthBee 0.6.4 | 75.7 | ns | +8.0 | 1.2 | +6.1 | 3 | 0.0056 |
| 71 | positive.Portia 1.26e | 68.2 | ns | +12.9 | 6.0 | +12.1 | 5 | 0.0056 |
| 72 | cs.PumpkinPie 1.0 | 78.7 | ns | +8.6 | 1.8 | +6.4 | 5 | 0.0056 |
| 73 | cx.micro.Blur 0.2 | 90.3 | sg | +8.9 | 2.1 | +3.4 | 4 | 0.0056 |
| 74 | eem.zapper v6.03 | 71.8 | ns | +9.9 | 3.2 | +9.8 | 5 | 0.0055 |
| 75 | ers.nano.sunderer.Sunderer 1.23a | 82.9 | ns | +7.4 | 0.8 | +6.7 | 3 | 0.0055 |
| 76 | rz.SmallDevil 1.502 | 92.0 | ns | +7.6 | 1.1 | +7.3 | 6 | 0.0054 |
| 77 | non.mega.NoName 0.0 | 81.4 | ns | +8.9 | 2.3 | +8.0 | 6 | 0.0054 |
| 78 | cre.Karolos 0.32 | 90.6 | bb | +6.9 | 0.3 | +6.7 | 6 | 0.0054 |
| 79 | cz.libors.Ogi v1 | 59.2 | bb | +10.9 | 4.4 | +8.3 | 2 | 0.0053 |
| 80 | mn.Combat 3.25.0 | 77.7 | bb | +7.7 | 1.3 | +4.4 | 2 | 0.0053 |
