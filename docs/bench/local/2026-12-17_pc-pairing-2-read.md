# Pairing bisect: which half of BeepBoop carries its lead

26 robots with every arm on the required seeds (planned 29).

## Pooled over robots (mean, 95% interval over robots)

| effect | share points | rounds won of 35 |
|---|---:|---:|
| mover (bm - c) | -1.58 (-4.07 to +0.92) | -0.06 (-0.52 to +0.40) |
| power (bp - bm) | +1.70 (+0.06 to +3.34) | +0.55 (-0.26 to +1.36) |
| aim (bq - bm) | +5.60 (+4.04 to +7.16) | +1.32 (+0.69 to +1.95) |
| whole (bb - c) | +6.31 (+4.47 to +8.14) | +2.28 (+1.48 to +3.08) |

## Arms pooled

| arm | share | rounds won |
|---|---:|---:|
| c | 75.32 | 31.1 |
| aa | 74.39 | 30.7 |
| bm | 73.74 | 31.0 |
| bp | 75.44 | 31.6 |
| bq | 79.34 | 32.3 |
| bb | 81.63 | 33.4 |

## Per robot (share points; held = low end above 0 against c and aa)

| robot | c | mover | power | aim | whole | bm | bp | bq | bb held |
|---|---:|---:|---:|---:|---:|---|---|---|---|
| EFD.AdvancedEFD 0.4.5a | 69.3 | +3.3 | +2.8 | +2.9 | +10.8 |  | yes | yes | yes |
| aaa.r.ScalarR 0.005h.053-noshield | 48.3 | +3.1 | -7.4 | +9.1 | +13.7 |  |  | yes | yes |
| abc.tron3.Tron 3.11 | 77.5 | +0.7 | +0.8 | +2.7 | +6.0 |  |  | yes | yes |
| ags.rougedc.RougeDC willow | 73.4 | +2.3 | -0.5 | +5.9 | +10.2 |  |  | yes | yes |
| aw.Gilgalad 1.99.5c | 88.1 | -20.7 | +3.5 | +2.9 | -8.5 |  |  |  |  |
| bvh.mini.Wodan 0.50 | 79.9 | +1.7 | +1.3 | +3.0 | +5.0 |  | yes | yes | yes |
| cb.fire.Firestarter 2.0f | 70.6 | +7.3 | -2.4 | +4.0 | +9.9 | yes | yes | yes | yes |
| cs.s2.Seraphim 2.4.0 | 69.9 | +0.2 | +3.8 | +9.8 | +10.7 |  | yes | yes | yes |
| davidalves.PhoenixOS 1.1 | 69.5 | -0.0 | +5.5 | +7.9 | +9.5 |  | yes | yes | yes |
| dft.Immortal 1.40 | 74.6 | +0.1 | +3.2 | +9.2 | +9.1 |  | yes | yes | yes |
| dummy.mini.Parakeet 2.40 | 85.9 | -1.2 | -2.4 | +3.9 | +4.5 |  |  | yes | yes |
| ebo.Tahoe 1.1.79 | 73.4 | +4.4 | -0.9 | -1.5 | +8.4 | yes | yes | yes | yes |
| fromHell.C4H10O 1.5.1 | 77.9 | -2.0 | +4.3 | +7.9 | +5.0 |  |  | yes | yes |
| jam.RaikoMX 0.32 | 85.2 | -10.1 | +3.2 | +5.9 | -3.0 |  |  |  |  |
| jk.precise.Wintermute 0.8 | 72.2 | -1.0 | +5.5 | +10.1 | +10.1 |  | yes | yes | yes |
| jkong.JKHydra 1.4 | 65.5 | +1.0 | +3.6 | +6.6 | +11.1 |  | yes | yes | yes |
| kenran.mega.Pantheist 1.1 | 94.0 | -15.3 | +11.3 | +1.4 | +0.3 |  |  |  |  |
| pc.Wavelet 1.5 | 70.4 | -3.9 | +2.5 | +8.6 | +7.8 |  |  | yes | yes |
| pe.SandboxDT 3.02 | 75.5 | +2.2 | +1.3 | +1.7 | +5.2 | yes | yes | yes | yes |
| pulsar.PulsarMax 0.8.9 | 77.9 | -12.9 | +8.8 | +14.6 | +3.0 |  |  |  |  |
| sheldor.micro.Continuation 1.1 | 72.1 | -0.8 | +5.7 | +7.0 | +8.9 |  | yes | yes | yes |
| sheldor.mini.Foilist 1.3.1 | 76.4 | +2.3 | -2.7 | +1.6 | +4.6 |  |  |  | yes |
| stelo.MatchupWS 1.2c | 89.6 | +3.8 | +1.2 | -1.4 | +2.5 | yes | yes |  |  |
| voidious.Diamond 1.8.22 | 72.6 | -5.6 | -7.2 | +12.7 | +6.3 |  |  | yes | yes |
| voidious.Dookious 1.573c | 74.0 | +1.5 | -2.3 | +2.4 | +6.1 |  |  |  | yes |
| zen.Ronin 1.0.0 | 74.7 | -1.2 | +1.6 | +6.9 | +6.6 |  |  | yes | yes |

## Robots left out: a hybrid arm skipped far more turns than c

Rule: hybrid skips above 2x c plus 40 a battle. Not read; their numbers measure lost turns, not the arm.

| robot | c skips | hybrid arm skips |
|---|---:|---|
| cb.Domogled 1.2 | 17 | bq 319 |
| rsalesc.mega.Knight 0.6.28 | 24 | bm 210, bp 133, bq 306 |
| rsalesc.roborio.Roborio 1.2.4 | 33 | bm 132, bp 147, bq 637 |
