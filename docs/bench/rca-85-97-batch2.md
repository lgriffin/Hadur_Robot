# Root causes on the 85-97 band, batch 2 (48 robots)

Written 4 Dec 2026. Same method as [batch 1](rca-85-97-batch1.md): master and DrussGT 3.1.20 on the same 4 seeds per
robot (seeds 364001-364004, 384 battles, truth logs), the lost share split by cause, then config knobs screened against
master (c) and its A/A copy (aa). Panel: the next 48 robots of the band by the ledger's gap to the rivals' median,
`hadur-bench/zz-panel-rca-b2.txt` (0.14 APS to the median on the live page).

## Result

Pooled, master scores 95.11 and DrussGT 95.27.

| Root cause | Robots | What it is |
|---|---|---|
| Live gap does not reproduce | 21 | Master scores 96 to 100 on the bench |
| Level with or ahead of DrussGT | 13 | Same mode, share within 1 point of DrussGT's or ahead |
| Rounds lost that DrussGT does not lose | 7 | 1 to 2.5 lost rounds a battle against DrussGT's 0 to 0.2 |
| Learning guns hit us more | 2 | Sighup, SleepingGoat: 1.4-2.2x DrussGT's damage taken; DrussGT shoots down 21% |
| Our shield leaks | 1 | Meroka: 235 damage a battle against DrussGT's 56 |
| Shield fights at par | 3 | Bakko, AralR, Tardis: we shield and match or beat DrussGT |
| Shielding starves our score | 1 | Robovirus: we deal 36 a battle, DrussGT surfs and deals 1,772 (94.6 against 96.2) |

## The round losses

The new class in this batch. What the truth logs show, robot by robot:

- **Ares**: in the rounds we lose we take only 5 to 14 bullet damage and deal 25 to 68. We run out of energy: in one
  lost round our energy falls from 100 to 56 in the first 250 ticks while Ares is still at 97, and we are at 0 by tick
  2,250. Ares fires about as often as we do, but at 0.2 to 0.3 power, and we lose the energy race over rounds of 1,600
  to 4,500 ticks. Capping our power (1.5 and 1.0) did not fix it on 6 seeds (+0.6 and +0.8 over c). Batch 3 tests
  the distance, the fire gap and a rule for the race ([batch 3](rca-85-97-batch3.md)); none of them fixes it.
- **Musketeer and Meroka** (both shield-listed): each lost one whole round in under 300 ticks, taking 100 damage
  and dealing none. Both rounds started with the robots 49 px apart. Shield mode never moved and never fired back:
  every shot at that range hit, and we were disabled by tick 140. This is the close-start shield death found on
  16 Nov; SHIELD-27's break-off ships for four robots only. It is rare (2 of about 1,400 shield-listed rounds here),
  but each costs a whole round.
- **DivineBot**: 7 of its 8 lost rounds came in one battle, rounds 2 to 11, each lost in 365 to 620 ticks while taking
  60 to 99 damage. The other three seeds lost one round between them.
- **PvP1, Blur, CrazyKitten, Karolos**: steady losses of 1 to 2.5 rounds a battle with high learning-gun damage (hit
  rate 3.9-8.5%); two of Blur's four lost rounds are round 0.

## Knob screens (cloud, 6 seeds pow, 8 seeds shield)

| Panel | Knobs | Robots | Best read |
|---|---|---|---|
| Round losses and learning guns | `pow.cap=1.5`, `pow.cap=1.0` | Ares, Karolos, PvP1, DivineBot, Blur, CrazyKitten, Sighup, SleepingGoat | none at +2 over both; `pow.cap=1.0` hurt 5 of 8 |
| Shield | `shd.stay=50`, `shd.bail-hits=1` | Musketeer, Meroka, Robovirus, Bakko | none; `shd.stay=50` cost 5-9 points on three of four |

No lead, so nothing goes to a cloud lock. The 12 screened robots are marked `screened-none rca-b2-6seed` in the ledger.

## Robot by robot

`taken` and `dealt`: bullet damage a battle, master / DrussGT. `down`: % of enemy bullets shot down. `learn`: % of the
damage from learning-gun bullets.

| Robot | Cause | live | bench | dr | taken | dealt | down | learn | Best knob read (vs c / vs aa) | Next |
|---|---|---|---|---|---|---|---|---|---|---|
| ntw.Sighup 1.5 | Learning gun hits us more | 90.9 | 93.8 | 95.7 | 296 / 204 | 2021 / 2032 | 5 / 22 | 83 | pow.cap=1.5 -2.6 / -2.1 | Learning-gun dodge (candidate 2) |
| sgp.SleepingGoat 1.1 | Learning gun hits us more | 91.5 | 92.8 | 96.4 | 340 / 155 | 1902 / 1711 | 7 / 21 | 74 | pow.cap=1.5 +0.1 / +0.4 | Learning-gun dodge (candidate 2) |
| Grystrion.RandomTrackerNOREV 1.0 | Live gap does not reproduce | 91.8 | 96.5 | 96.5 | 172 / 169 | 2313 / 2141 | 7 / 31 | 61 | not screened | None: re-measure live; no lever |
| Grystrion.TrackerWO 1.0 | Live gap does not reproduce | 93.3 | 96.8 | 97.2 | 164 / 144 | 2411 / 2506 | 8 / 22 | 71 | not screened | None: re-measure live; no lever |
| Krabb.fe4r.Fe4r 0.4 | Live gap does not reproduce | 91.5 | 96.3 | 94.1 | 136 / 227 | 1166 / 1453 | 11 / 14 | 70 | not screened | None: re-measure live; no lever |
| Polkwane.Piyane 0.7b | Live gap does not reproduce | 92.3 | 97.8 | 92.1 | 81 / 187 | 1246 / 302 | 9 / 83 | 26 | not screened | None: re-measure live; no lever |
| ahf.Acero 1.0 | Live gap does not reproduce | 95.2 | 99.5 | 97.3 | 18 / 105 | 1401 / 1438 | 7 / 11 | 29 | not screened | None: re-measure live; no lever |
| apc.Colossus2 0.12 | Live gap does not reproduce | 93.4 | 98.2 | 98.3 | 109 / 96 | 3128 / 3064 | 3 / 10 | 6 | not screened | None: re-measure live; no lever |
| com.syncleus.robocode.Dreadnaught 0.1 | Live gap does not reproduce | 90.7 | 97.7 | 95.7 | 130 / 253 | 2810 / 2920 | 4 / 13 | 42 | not screened | None: re-measure live; no lever |
| de.erdega.robocode.Polyphemos 0.4 | Live gap does not reproduce | 94.4 | 99.3 | 99.7 | 16 / 12 | 2 / 764 | 98 / 79 | 0 | not screened | None: re-measure live; no lever |
| dz.Caedo 1.4 | Live gap does not reproduce | 91.9 | 97.1 | 91.8 | 62 / 244 | 11 / 564 | 100 / 86 | 13 | not screened | None: re-measure live; no lever |
| elloco.Flower 0.1r1 | Live gap does not reproduce | 94.5 | 98.1 | 98.2 | 96 / 88 | 2292 / 2245 | 5 / 9 | 8 | not screened | None: re-measure live; no lever |
| fw.Number1 1.0b | Live gap does not reproduce | 95.1 | 99.2 | 98.6 | 46 / 78 | 2896 / 2990 | 6 / 9 | 54 | not screened | None: re-measure live; no lever |
| genprog.Gajeel 1.0 | Live gap does not reproduce | 94.2 | 98.2 | 98.4 | 85 / 66 | 2180 / 2150 | 6 / 6 | 69 | not screened | None: re-measure live; no lever |
| jep.nano.Hawkwing 0.4.1 | Live gap does not reproduce | 95.2 | 99.3 | 98.8 | 28 / 37 | 1740 / 1142 | 6 / 65 | 33 | not screened | None: re-measure live; no lever |
| kjc.etc.Dharok 1.0 | Live gap does not reproduce | 94.2 | 97.2 | 97.1 | 120 / 132 | 1764 / 2061 | 6 / 6 | 62 | not screened | None: re-measure live; no lever |
| knackibot.KnackOnOne 0.8.1 | Live gap does not reproduce | 95.7 | 99.4 | 98.1 | 26 / 75 | 1800 / 1496 | 6 / 47 | 0 | not screened | None: re-measure live; no lever |
| lk.nano.Avesnar 1.1 | Live gap does not reproduce | 94.8 | 98.7 | 97.2 | 50 / 108 | 1405 / 1229 | 10 / 46 | 75 | not screened | None: re-measure live; no lever |
| nkn.mini.Jskr0 0.1 | Live gap does not reproduce | 94.8 | 98.5 | 96.8 | 32 / 109 | 0 / 301 | 100 / 88 | 6 | not screened | None: re-measure live; no lever |
| ntc.Knowledge 1.1 | Live gap does not reproduce | 90.4 | 96.8 | 97.8 | 157 / 101 | 2153 / 2046 | 8 / 24 | 79 | not screened | None: re-measure live; no lever |
| rz.SmallDevil 1.502 | Live gap does not reproduce | 95.1 | 96.4 | 95.4 | 63 / 70 | 2 / 11 | 93 / 100 | 0 | not screened | None: re-measure live; no lever |
| stranger.nano.TestBot 1.0 | Live gap does not reproduce | 93.4 | 97.7 | 96.0 | 93 / 174 | 1996 / 2084 | 10 / 17 | 60 | not screened | None: re-measure live; no lever |
| suh.nano.MirrorH 1.01 | Live gap does not reproduce | 96.3 | 100.0 | 98.5 | 0 / 24 | 2772 / 1925 | 8 / 78 | 0 | not screened | None: re-measure live; no lever |
| bzdp.BoxCar 2.0 | Level with or ahead of DrussGT; mostly simple-gun hits | 92.2 | 95.9 | 95.2 | 220 / 244 | 2529 / 2430 | 8 / 17 | 19 | not screened | None at this depth |
| com.arsenic.NewTest 1.0 | Level with or ahead of DrussGT; mostly simple-gun hits | 92.3 | 95.4 | 96.1 | 219 / 172 | 2050 / 1795 | 5 / 22 | 6 | not screened | None at this depth |
| krzysiek.robbo2.Robbo 1.0.0 | Level with or ahead of DrussGT; learning-gun hits | 89.2 | 92.5 | 93.5 | 349 / 283 | 2168 / 1408 | 6 / 64 | 79 | not screened | Learning-gun dodge (candidate 2) |
| oog.nano.MagicD2 2.4 | Level with or ahead of DrussGT; learning-gun hits | 91.4 | 94.2 | 95.0 | 286 / 262 | 2357 / 2432 | 11 / 11 | 68 | not screened | Learning-gun dodge (candidate 2) |
| ph.Thinker 0.2.5 | Level with or ahead of DrussGT; learning-gun hits | 93.7 | 95.8 | 96.4 | 169 / 172 | 1710 / 2135 | 7 / 5 | 67 | not screened | Learning-gun dodge (candidate 2) |
| rcp.Kuramatron 1.0 | Level with or ahead of DrussGT; mostly simple-gun hits | 89.0 | 92.7 | 88.0 | 382 / 632 | 2974 / 3070 | 3 / 2 | 1 | not screened | None at this depth |
| seed.Anastasia 1.0 | Level with or ahead of DrussGT; learning-gun hits | 91.5 | 94.9 | 95.4 | 257 / 246 | 2221 / 2464 | 6 / 6 | 86 | not screened | Learning-gun dodge (candidate 2) |
| spinnercat.haiku.Refrigerator 1.1 | Level with or ahead of DrussGT; learning-gun hits | 87.8 | 92.2 | 92.9 | 310 / 281 | 1298 / 1309 | 7 / 7 | 85 | not screened | Learning-gun dodge (candidate 2) |
| strider.Festis 1.2.1 | Level with or ahead of DrussGT; learning-gun hits | 92.0 | 94.5 | 91.8 | 211 / 208 | 1448 / 309 | 11 / 86 | 79 | not screened | Learning-gun dodge (candidate 2) |
| supersample.SuperSpinBot 1.0 | Level with or ahead of DrussGT; learning-gun hits | 92.0 | 95.0 | 94.7 | 227 / 232 | 1845 / 1705 | 6 / 11 | 78 | not screened | Learning-gun dodge (candidate 2) |
| synnalagma.test.MiniNeural 1.1 | Level with or ahead of DrussGT; learning-gun hits | 89.2 | 93.3 | 93.0 | 290 / 310 | 1597 / 1662 | 8 / 9 | 69 | not screened | Learning-gun dodge (candidate 2) |
| tobe.calypso.Calypso 4.1 | Level with or ahead of DrussGT; learning-gun hits | 87.7 | 91.5 | 91.5 | 321 / 226 | 1198 / 537 | 30 / 58 | 78 | not screened | Learning-gun dodge (candidate 2) |
| tornyil.Lajcsi2.Lajcsi2sm 1.0 | Level with or ahead of DrussGT; learning-gun hits | 89.7 | 92.3 | 93.1 | 381 / 341 | 2333 / 2126 | 10 / 15 | 79 | not screened | Learning-gun dodge (candidate 2) |
| cre.Karolos 0.32 | Rounds lost that DrussGT does not lose | 93.1 | 93.7 | 97.8 | 287 / 125 | 2595 / 2816 | 8 / 13 | 74 | pow.cap=1.5 -1.5 / -0.3 | See the round-loss notes |
| cx.micro.Blur 0.2 | Rounds lost that DrussGT does not lose | 86.7 | 88.1 | 90.2 | 454 / 389 | 1405 / 1255 | 9 / 15 | 81 | pow.cap=1.5 -1.9 / -0.6 | See the round-loss notes |
| divineomega.DivineBot 1.9.5 | Rounds lost that DrussGT does not lose | 90.9 | 91.6 | 94.8 | 333 / 280 | 2156 / 2704 | 5 / 10 | 92 | pow.cap=1.5 +1.0 / -1.1 | See the round-loss notes |
| fushi.PvP1.PvP1 2004 02 16 | Rounds lost that DrussGT does not lose | ? | 86.7 | 90.5 | 564 / 508 | 2288 / 2320 | 9 / 10 | 85 | pow.cap=1.5 +1.3 / -0.2 | See the round-loss notes |
| ms.Ares 0.19 | Rounds lost that DrussGT does not lose | 92.8 | 95.2 | 97.3 | 170 / 152 | 2940 / 2715 | 7 / 22 | 42 | pow.cap=1.0 +0.8 / +0.7 | See the round-loss notes |
| muf.CrazyKitten 0.9 | Rounds lost that DrussGT does not lose | 86.2 | 88.2 | 89.8 | 464 / 419 | 1583 / 1466 | 8 / 16 | 68 | pow.cap=1.5 -1.2 / -2.0 | See the round-loss notes |
| ph.musketeer.Musketeer 0.6 | Rounds lost that DrussGT does not lose | 95.8 | 90.7 | 99.2 | 265 / 17 | 241 / 7 | 86 / 100 | 59 | shd.bail-hits=1 -4.9 / -4.4 | See the round-loss notes |
| ers.nano.meroka.Meroka 1.8a | Our shield leaks | 85.0 | 89.0 | 97.4 | 235 / 56 | 34 / 11 | 95 / 100 | 51 | shd.bail-hits=1 -5.8 / -6.3 | Shield-leak study: close-range and non-head-on hits |
| kenran.Bakko v1.0.1 | Shield fight at par | 86.0 | 92.5 | 92.1 | 254 / 272 | 900 / 1395 | 89 / 84 | 36 | shd.bail-hits=1 +1.2 / +1.7 | None at this depth |
| nz.jdc.nano.AralR 1.1 | Shield fight at par | 89.2 | 93.9 | 92.9 | 105 / 372 | 31 / 2320 | 98 / 16 | 17 | not screened | None at this depth |
| spinnercat.mega.Tardis 1.2 | Shield fight at par | 90.1 | 95.6 | 92.3 | 71 / 348 | 20 / 2167 | 95 / 28 | 0 | not screened | None at this depth |
| spinnercat.Robovirus 2.718 | Shielding starves our score | 91.3 | 94.6 | 96.2 | 92 / 178 | 36 / 1772 | 99 / 53 | 7 | shd.stay=50 +0.0 / +1.7 | Leave shield earlier (shd.stay) or surf |

## What batch 2 adds to the field-wide list

1. **The live ledger overstates the band again**: 21 of 48 reproduce at 96 or more (batch 1: 18 of 48).
2. **Energy-race losses against a cheap, steady fire** (Ares). Our firing drains us; a flat power cap does not fix
   it. Batch 3 built and tested a rule that reads the enemy's fire rate and both hit rates: it did not help.
3. **Close-start shield death** (Musketeer, Meroka): known, and SHIELD-27 is only per robot. The field-wide version
   was costed at up to 0.07 APS on 16 Nov; its first build lost 1.5 points across the field through the shield's stay
   budget, and that cascade was fixed in the second build.
4. **Learning-gun shooting down** shows again: DrussGT shoots down 21-86% on Sighup, SleepingGoat, Robbo, Festis and
   Calypso.
