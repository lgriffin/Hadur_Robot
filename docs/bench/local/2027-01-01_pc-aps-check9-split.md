# pc-aps-check9: expected APS, PWIN, the changed-robot split and the borrowed tables

m built from commit 92fe230bfaa729e2e5f5886cfa06000c76f21d15.

Changed set: robots whose resolved settings differ between v3.27.3 and 92fe230bfaa7 (379 robot names in the source).

Robots read in every arm: 1219 (field 1219). Changed since the release: 338 on an own or group line now, 40 that lost their line and have none; 841 unchanged.

## Expected APS and PWIN

| Arm | APS (mean share) | PWIN | Robots under 50 |
|---|---:|---:|---:|
| c | 95.59 | 99.84 | 2 |
| aa | 95.61 | 99.84 | 2 |
| m | 95.25 | 99.67 | 4 |

## Differences against c, in points a robot (the All robots column is the change in APS)

| Arm | All robots | Changed, own or group line now | Changed, line lost | Everyone else |
|---|---:|---:|---:|---:|
| aa - c | +0.020 ± 0.103 (1219) | +0.076 ± 0.234 (338) | +0.364 ± 0.617 (40) | -0.019 ± 0.112 (841) |
| m - c | -0.335 ± 0.154 (1219) | -0.944 ± 0.384 (338) | -3.341 ± 1.773 (40) | +0.053 ± 0.126 (841) |
| m - aa | -0.355 ± 0.156 (1219) | | | |

Each column is points a robot averaged over that column's robots. Its share of the APS change is that mean times its robots over all robots.

Against check 8: m - c now -0.335 ± 0.154; check 8 read -0.86 (master with the reference package removed, against v3.27.3 built twice from its tag and pooled). Change: +0.525.

## Robots under 50 in any arm (mean share)

| Robot | c | aa | m | Changed |
|---|---:|---:|---:|---|
| jk.mega.DrussGT 4.0.2 | 47.6 | 47.8 | 22.9 | line |
| nn.PokerFace 1.9.1 | 59.3 | 62.7 | 24.8 | lost |
| stelo.NeuroVortex 2.5 | 25.6 | 27.3 | 42.1 | line |
| fnh.mega.DumDum 2.0 | 57.5 | 58.9 | 48.2 | line |

## Borrowed tables: m minus the own-tables arm

The own-tables arm is master with every borrowed table swapped for ours (mov.bank=1 -> 0, gun.span=1 -> 3) on the 282 robots that use one (tools/own_tables_cfg.py); on the other 937 it is master itself and adds nothing.

**Borrowed data = +0.236 ± 0.054 APS** over the field of 1219 (95%; +1.02 points a robot on the 282 read, m pooled over both steps, m and o paired on the own step's seeds).

Largest per robot (points; battles m / arm):

- dz.OthoMini 0.15: -4.1 (4 / 2)
- kc.micro.Needle 0.101: -3.9 (4 / 2)
- fromHell.C4H10O 1.5.1: -3.1 (4 / 2)
- ags.Glacier 0.3.2: -3.0 (4 / 2)
- ags.rougedc.RougeDC willow: -2.6 (4 / 2)
- mn.Combat 3.25.0: +8.7 (4 / 2)
- fnh.mega.DumDum 2.0: +10.6 (4 / 2)
- cz.libors.Ogi v1: +10.8 (4 / 2)
- legrande.Grande 1.8: +12.5 (4 / 2)
- rsalesc.mega.Knight 0.6.28: +13.1 (4 / 2)
