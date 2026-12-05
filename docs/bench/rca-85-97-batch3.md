# Root causes on the 85-97 band, batch 3 (48 robots), and two causes acted on

Written 4 Dec 2026. Same method as [batch 1](rca-85-97-batch1.md) and [batch 2](rca-85-97-batch2.md): master and
DrussGT 3.1.20 on the same 4 seeds per robot (seeds 368001-368004, 384 battles, truth logs), the lost share split by
cause, then config knobs screened against master (c) and its A/A copy (aa). Panel: the next 48 robots of the band by
the ledger's gap to the rivals' median, `hadur-bench/zz-panel-rca-b3.txt`.

This batch also tests fixes for the two causes batch 2 found: close-start shield death and the Ares energy race.

## Result

Pooled, master scores 95.63 and DrussGT 95.38.

| Root cause | Robots | What it is |
|---|---|---|
| Live gap does not reproduce | 26 | Master scores 96 to 100 on the bench and is within 1.3 points of DrussGT or ahead |
| Level with or ahead of DrussGT | 11 | Master under 96, within 1.3 points of DrussGT or ahead |
| Bullets taken while surfing | 6 | ChipmunkDuelist, AralT, ShiningBeetle, Podgy, Spike, SOS: 1.3-2.8x DrussGT's damage taken |
| Rounds lost that DrussGT does not lose | 2 | Kabuto, Girl: 0.8-1.0 lost rounds a battle against DrussGT's 0-0.2 |
| Our shield leaks | 2 | GloomyDark, Fhqwhgads: both robots shield; we take 90 a battle against DrussGT's 50-57 |
| Shielding starves our score | 1 | SHAM.WOW: we deal 394 a battle, DrussGT 2,523 |

### The surfing group

Across the six robots we take 2,104 bullet damage a battle against DrussGT's 1,365. The extra is spread over every
situation: split by wall distance (under 60 px) and time since our last reversal (under 12 ticks), their hit rate on
us is 1.3-1.6 times their hit rate on DrussGT in each of the four cells.

| Situation | Our share of their shots | Hit rate on us | On DrussGT | Damage a battle, us / DrussGT |
|---|---|---|---|---|
| Open field, no recent reversal | 59% | 5.2% | 3.6% | 235 / 165 |
| Just after our reversal | 21% | 4.2% | 3.3% | 60 / 45 |
| Near a wall | 15% (DrussGT 13%) | 5.4% | 3.9% | 63 / 28 |
| Near a wall, just after a reversal | 5% | 5.0% | 3.4% | 18 / 8 |

The wall cell is the largest excess for its size (we also spend a little more of the fight there), but the open field
holds most of the gap. 60-93% of the damage comes from learning-gun bullets: this is the diffuse learnability gap
seen on strong learners before, not one situation a per-robot knob can switch off.

### The shield group

- **SHAM.WOW**: we shield (stand still 79% of the time, shoot down 76%) and deal 394 a battle. DrussGT stands still
  34%, shoots down 37%, and deals 2,523. The shield costs us the damage points and 1.2 lost rounds a battle. Taking
  SHAM.WOW, Robovirus and Squirrel (the starved robots of batches 1-3) off the shield list so that we surf them cost
  9.5, 6.0 and 5.9 points against master on 10 seeds (370000+): the shield is still the better of our two modes there.
- **GloomyDark and Fhqwhgads**: both sides shield and shoot down 94-99%, but the bullets that get through hit us
  more often (Fhqwhgads: 5.6% of its shots against DrussGT's 0.35%), almost all of them head-on.

## Knob screens (cloud, 6 seeds, seeds 369000+)

One arm carries a knob per robot group: the surf robots get a movement knob, the shield robots a shield knob.

| Arm | Surf robots (8) | Shield robots (3) | PvP1 |
|---|---|---|---|
| a1 | `mov.wall-stick=200` | `shd.stay=50` | `pow.race=1` |
| a2 | `mov.reverse-share=0.35` | `shd.bail-hits=1` | `pow.gap=20` |
| a3 | `mov.flat-at=2` | `shd.step=0.3` | `mov.dist=450` |

No robot reads +2 or more over both c and aa. The best is Kabuto `mov.wall-stick=200` +3.0 / +1.0, with aa itself
2.1 above c on that robot. `shd.stay=50` and `shd.bail-hits=1` cost SHAM.WOW 7-8 points: leaving the shield earlier
loses more than it gains there. The 12 screened robots are marked `screened-none rca-b3-6seed` in the ledger.

## Close-start shield death: extending the break-off

SHIELD-27's close-start break-off ships for four robots. Batch 1 and 2 truth logs show the cause on the shield list:
rounds that start 0-100 px apart are lost 5.9% of the time (561 rounds) against 0.6% from 250 px or more (6,441
rounds); robots outside the shield list lose 0.4-1.1% at every start distance.

Pilot: the break-off for the 11 shield-listed robots that lost a close-start round in batches 1 and 2 (Squirrel,
PointInLineRRAL, WeekendObsession_S, Recrimpo, Robovirus, OperatorZeze, MirrorPM, Musketeer, Meroka, BlackIce,
C22H30N2O2S), arm `kb`, 10 seeds (367100+), 330 battles.

| Arm | Rounds starting under 150 px | Lost | Rounds starting 150 px or more | Lost |
|---|---|---|---|---|
| c | 547 | 3.1% | 3,303 | 1.3% |
| aa | 515 | 4.7% | 3,335 | 1.3% |
| kb | 560 | 6.6% | 3,290 | 1.0% |

The break-off loses more close-start rounds, not fewer, and costs BlackIce 10-11 points and PointInLineRRAL 4-6. No
robot reads +2 over both. Breaking off at close range against these robots is worse than staying in the shield, so
the cause stays open; the fix would have to move away first rather than break off where it stands.

## The Ares energy race

Ares fires about as often as we do, at 0.2-0.3 power. In the first 400 ticks of a round we spend 64 energy on fire
and DrussGT 49 for the same damage dealt (69 and 67). The rounds we lose run 1,600 to 4,500 ticks at our pinned
595 px and end with us at 0 and Ares at 4 to 24. DrussGT fights at 540-560 px, closes to about 390 px in its long
rounds, and lost no round in batch 2.

| Arm (Ares only) | Seeds | vs c | vs aa | Lost rounds a battle |
|---|---|---|---|---|
| `mov.dist=450` | 12 (367000+) | -2.9 | -2.7 | 1.17 (c 1.08) |
| `mov.dist=500,mov.dist-hard=0` | 12 | -0.1 | +0.1 | 0.67 |
| `mov.dist-hard=0` | 12 | +0.3 | +0.4 | 0.83 |
| `pow.gap=20` | 16 (367300+) | -0.6 | -0.3 | 0.88 (c 0.88, aa 1.31) |
| `pow.gap=40` | 16 | -1.5 | -1.2 | 1.00 |
| energy-race hold | 16 | -0.7 | -0.4 | 1.25 |

The energy-race hold was a new per-robot rule (off by default) that held our shot while we were behind on energy,
firing would empty us first at the round's fire rates and hit rates, and holding would empty the enemy first. It
held shots in 15 of 16 battles and did not help, so it is not merged. Only one other robot of the 144 read shares the
pattern (PvP1: 4 long lost rounds in 4 battles against 0.6-power fire), and the hold read -0.2 / -0.9 there. Ares
stays at 95.4 against DrussGT's 97.3; the gap is about 1 lost round a battle and no screened lever reaches it.

## What batch 3 adds to the field-wide list

1. **The live ledger overstates the band again**: 26 of 48 reproduce at 96 or more (batch 1: 18, batch 2: 21).
2. **The surfing group's gap is diffuse**: learning guns hit us 1.3-1.6 times as often as DrussGT in every situation,
   a little more near walls; the per-robot knobs (`mov.wall-stick`, `mov.reverse-share`, `mov.flat-at`) do not reach it
   on 6 seeds.
3. **Close-start shield death** needs a different fix: the break-off makes it worse on 11 robots.

## Robot by robot

`taken` and `dealt`: bullet damage a battle, master / DrussGT. `down`: % of enemy bullets shot down. `learn`: % of the
damage from learning-gun bullets.

| Robot | Cause | live | bench | dr | taken | dealt | down | learn | Best knob read (vs c / vs aa) |
|---|---|---|---|---|---|---|---|---|---|
| SHAM.WOW 1.4 | Shielding starves our score | 89.1 | 89.4 | 95.3 | 276 / 251 | 394 / 2523 | 76 / 37 | 56 | shd.step=0.3 -1.4 / -0.0 |
| pez.gloom.GloomyDark 0.9.2 | Our shield leaks | 94.7 | 93.7 | 97.3 | 90 / 50 | 0 / 103 | 99 / 96 | 0 | shd.step=0.3 -0.2 / +1.8 |
| kawigi.mini.Fhqwhgads 1.1 | Our shield leaks | 92.4 | 96.0 | 97.4 | 90 / 57 | 11 / 78 | 94 / 97 | 4 | shd.bail-hits=1 -0.4 / +0.1 |
| sam.ChipmunkDuelist 1.0 | Bullets taken while surfing | 92.6 | 94.2 | 97.8 | 288 / 104 | 2152 / 2070 | 8 / 13 | 60 | mov.wall-stick=200 +1.2 / +0.4 |
| nz.jdc.nano.AralT 1.1 | Bullets taken while surfing | 91.3 | 91.0 | 94.5 | 451 / 268 | 2058 / 2100 | 7 / 8 | 76 | mov.wall-stick=200 +1.2 / +1.1 |
| sgp.ShiningBeetle 1.1 | Bullets taken while surfing | 92.2 | 92.5 | 95.3 | 327 / 201 | 1762 / 1650 | 8 / 16 | 75 | mov.flat-at=2 +0.1 / -0.3 |
| test.Podgy 4.0 | Bullets taken while surfing | 86.3 | 88.3 | 90.5 | 495 / 412 | 1568 / 1524 | 6 / 9 | 84 | mov.flat-at=2 -0.6 / +1.0 |
| robar.haiku.Spike 1.0 | Bullets taken while surfing | 92.9 | 94.8 | 97.0 | 215 / 142 | 2012 / 2130 | 6 / 8 | 93 | mov.wall-stick=200 -0.8 / +0.8 |
| sos.SOS 1.0 | Bullets taken while surfing | 92.4 | 93.4 | 95.5 | 328 / 238 | 2516 / 2473 | 8 / 9 | 65 | mov.flat-at=2 +0.1 / +2.3 |
| elloco.Kabuto 0.2r | Rounds lost that DrussGT does not lose | 90.1 | 91.7 | 93.3 | 335 / 304 | 1904 / 1962 | 7 / 6 | 82 | mov.wall-stick=200 +3.0 / +1.0 |
| kawigi.robot.Girl 1.2 | Rounds lost that DrussGT does not lose | 92.5 | 95.0 | 96.6 | 209 / 169 | 2276 / 2224 | 9 / 21 | 87 | mov.flat-at=2 -0.2 / +0.2 |
| dk.stable.Gorgatron 1.1 | Level with or ahead of DrussGT | 89.6 | 91.0 | 91.6 | 442 / 417 | 2088 / 2062 | 8 / 13 | 60 | not screened |
| kano.gamma.KanoGamma 1.8 | Level with or ahead of DrussGT | 91.4 | 93.0 | 93.0 | 339 / 335 | 2100 / 1962 | 6 / 8 | 64 | not screened |
| dmh.robocode.robot.BlueBerry 0.5 | Level with or ahead of DrussGT | 93.6 | 95.1 | 95.1 | 237 / 226 | 2066 / 1885 | 8 / 12 | 61 | not screened |
| pmc.SniperBot 1.0 | Level with or ahead of DrussGT | 93.7 | 95.0 | 94.5 | 248 / 246 | 2927 / 2917 | 3 / 3 | 13 | not screened |
| urdos.URDOS 1.3 | Level with or ahead of DrussGT | 92.8 | 96.0 | 95.4 | 202 / 255 | 2574 / 2650 | 6 / 14 | 91 | not screened |
| exauge.Leopard 1.1.019 | Level with or ahead of DrussGT | 85.0 | 86.3 | 85.6 | 886 / 862 | 3358 / 3289 | 2 / 2 | 30 | not screened |
| bayen.UbaRamLT 1.0 | Level with or ahead of DrussGT | 86.2 | 86.8 | 85.9 | 801 / 734 | 3270 / 3156 | 4 / 1 | 1 | not screened |
| lion.Kresnanano 1.0 | Level with or ahead of DrussGT | 92.2 | 94.6 | 93.8 | 262 / 285 | 2118 / 2036 | 9 / 14 | 92 | not screened |
| GarmBox.Oranges 1.0.1 | Level with or ahead of DrussGT | 93.3 | 95.8 | 93.6 | 206 / 192 | 2232 / 2062 | 7 / 15 | 19 | not screened |
| davidalves.net.DuelistNano 1.0 | Level with or ahead of DrussGT | 88.4 | 94.2 | 91.9 | 240 / 326 | 1430 / 1496 | 7 / 6 | 88 | not screened |
| shinh.Entangled 0.3 | Level with or ahead of DrussGT | 88.7 | 93.8 | 87.9 | 122 / 416 | 6 / 828 | 99 / 82 | 0 | not screened |
| adt.Ar2 1.0 | Live gap does not reproduce | 93.1 | 96.1 | 96.7 | 201 / 168 | 2368 / 2372 | 8 / 10 | 78 | not screened |
| mme.NikeEnhanced 2.0 | Live gap does not reproduce | 96.6 | 98.8 | 99.3 | 61 / 37 | 2588 / 2696 | 7 / 5 | 8 | not screened |
| genprog.Zafaran 1.0 | Live gap does not reproduce | 95.3 | 97.8 | 98.3 | 105 / 78 | 2126 / 2143 | 6 / 6 | 73 | not screened |
| dcs.Eater of Worlds 1.1.3 A | Live gap does not reproduce | 95.5 | 97.1 | 97.5 | 152 / 125 | 2520 / 2377 | 5 / 6 | 74 | not screened |
| kawigi.mini.Coriantumr 1.1 | Live gap does not reproduce | 96.8 | 96.3 | 96.8 | 49 / 73 | 0 / 255 | 100 / 92 | 4 | not screened |
| acid.Bl4ck 1.0 | Live gap does not reproduce | 95.4 | 97.6 | 98.0 | 112 / 106 | 2538 / 2523 | 4 / 6 | 63 | not screened |
| rus.vv.Snezhok 1.1 | Live gap does not reproduce | 95.4 | 97.8 | 97.9 | 116 / 98 | 2522 / 2389 | 6 / 8 | 78 | not screened |
| gio.RealGioBot 1.0 | Live gap does not reproduce | 96.3 | 99.2 | 99.3 | 34 / 32 | 2224 / 2384 | 6 / 8 | 15 | not screened |
| eld.Hmm 1.0 | Live gap does not reproduce | 92.9 | 96.9 | 96.8 | 152 / 176 | 2678 / 2742 | 11 / 12 | 72 | not screened |
| mbro.BelajarBot 0.0.3 | Live gap does not reproduce | 96.5 | 99.7 | 99.5 | 18 / 26 | 2833 / 2811 | 6 / 30 | 5 | not screened |
| starpkg.StarViewerZ 1.26 | Live gap does not reproduce | 91.9 | 97.6 | 97.4 | 52 / 57 | 6 / 15 | 100 / 100 | 10 | not screened |
| qwaker00.Gandhi 1.2 | Live gap does not reproduce | 94.9 | 97.5 | 97.0 | 110 / 146 | 2282 / 2236 | 6 / 23 | 50 | not screened |
| suh.nano.MirrorL 1.00 | Live gap does not reproduce | 96.3 | 99.9 | 99.4 | 4 / 16 | 2144 / 643 | 7 / 85 | 14 | not screened |
| robin.SCALPBot 1.0 | Live gap does not reproduce | 94.7 | 98.0 | 97.5 | 88 / 124 | 2376 / 2525 | 7 / 5 | 74 | not screened |
| gg.Squaraus 0.6 | Live gap does not reproduce | 95.9 | 98.6 | 98.0 | 78 / 103 | 2678 / 2704 | 6 / 6 | 79 | not screened |
| oog.nano.SavantWS 0.1 | Live gap does not reproduce | 95.8 | 97.9 | 97.2 | 91 / 114 | 1724 / 1552 | 7 / 7 | 97 | not screened |
| kneels.ToNoone 0.2 | Live gap does not reproduce | 95.1 | 98.0 | 97.2 | 93 / 130 | 2108 / 2196 | 6 / 5 | 27 | not screened |
| vort.Chaser 0.0.3 | Live gap does not reproduce | 96.5 | 99.4 | 98.7 | 34 / 84 | 3270 / 3397 | 0 / 0 | 0 | not screened |
| squidM.SquidmanNano 1.0 | Live gap does not reproduce | 96.1 | 99.2 | 98.4 | 42 / 88 | 2544 / 2812 | 6 / 6 | 48 | not screened |
| populations.TrainStoopidbot 0.01 | Live gap does not reproduce | 95.4 | 99.4 | 98.5 | 32 / 82 | 2768 / 2888 | 5 / 12 | 6 | not screened |
| marcinek.TopGun 1.3 | Live gap does not reproduce | 94.5 | 98.8 | 97.7 | 52 / 94 | 1993 / 1912 | 6 / 11 | 34 | not screened |
| dft.Freddie 1.32 | Live gap does not reproduce | 92.6 | 96.9 | 94.9 | 151 / 204 | 2120 / 1684 | 5 / 16 | 71 | not screened |
| bvh.hdr.Hodur 0.4 | Live gap does not reproduce | 93.9 | 98.5 | 95.1 | 90 / 298 | 3092 / 3436 | 6 / 5 | 78 | not screened |
| test.Fuzzer 1.0.1 | Live gap does not reproduce | 92.1 | 98.0 | 93.2 | 110 / 329 | 2693 / 2013 | 10 / 9 | 81 | not screened |
| suh.micro.WallPM 1.00 | Live gap does not reproduce | 85.5 | 96.5 | 89.3 | 154 / 561 | 2155 / 2166 | 5 / 17 | 78 | not screened |
| theo.simple.Lucid 1.0 | Live gap does not reproduce | 87.5 | 97.6 | 89.5 | 53 / 346 | 2 / 400 | 100 / 78 | 0 | not screened |
