# Turn log: what the skipped turns are, per arm

> Correction, 2 January 2027: arm `hk` used Hadak only on robots that have a settings line, which is 29 of the 30 here. On MagicD3 0.41, which has none, it was a copy of master. Robots with no line are read by `pc-hadak-3` (BENCH-684).

| arm | battles | mean turn us | turns over 3 ms a battle | skips a battle | first skips | our turn long in the core call | our turn long outside the core call | no long turn of ours (stall outside our code) |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| aa | 360 | 418 | 7.3 | 13.7 | 1065 | 35% | 0% | 65% |
| c | 360 | 409 | 7.4 | 14.2 | 1058 | 34% | 0% | 66% |
| hk | 360 | 408 | 7.3 | 14.3 | 1054 | 34% | 0% | 66% |

## Skips a battle by when they fell

A run of skips counts whole where it starts.

| arm | first 30 turns | rest of round 1 | later, runs of 1 to 4 | later, runs of 5 or more | median battle |
|---|---:|---:|---:|---:|---:|
| aa | 1.9 | 5.3 | 0.2 | 6.3 | 14 |
| c | 1.9 | 5.4 | 0.2 | 6.7 | 14 |
| hk | 1.9 | 5.3 | 0.2 | 6.9 | 14 |

## Mean turn by robot, us

| robot | c | aa | hk | hk v the slower |
|---|---:|---:|---:|---:|
| xander.cat.XanderCat 12.9 | 195 | 196 | 198 | +1.1% |
| voidious.Diamond 1.8.22 | 261 | 265 | 267 | +1.1% |
| bts.mega.Gnarly 1.4 | 291 | 293 | 295 | +0.6% |
| axeBots.SilverSurfer 2.53.33fix | 341 | 342 | 344 | +0.5% |
| oog.micro.MagicD3 0.41 | 118 | 119 | 120 | +0.5% |
| apv.TheBrainPi 0.5fix | 330 | 331 | 332 | +0.4% |
| csm.NthGeneration 0.04 | 286 | 283 | 287 | +0.4% |
| doka.KillerRabbit 1.0 | 313 | 313 | 312 | -0.5% |
| ur4n0.UR4NO 1.0 | 329 | 327 | 327 | -0.5% |
| eem.zapper v6.06 | 417 | 425 | 423 | -0.5% |
| rsalesc.roborio.Roborio 1.2.4 | 274 | 271 | 273 | -0.5% |
| nn.PokerFace 1.9.1 | 298 | 297 | 296 | -0.6% |
| Fenix.FenixTrack 1.0 | 281 | 277 | 278 | -0.8% |
| mahrgell.mahrram 1.3 | 343 | 346 | 343 | -0.8% |
| jdw.Hornet 1.0 | 271 | 274 | 272 | -0.9% |
| damij.mega.Boque aaah | 421 | 420 | 415 | -1.3% |
| ar.QuantumChromodynamics 1.2.1 | 302 | 302 | 298 | -1.4% |
| myl.micro.Troodon 1.10 | 284 | 291 | 286 | -1.7% |
| justin.DemonicRage 3.20 | 355 | 351 | 349 | -1.9% |
| cb.fire.Firestarter 2.0f | 540 | 537 | 530 | -1.9% |
| eem.EvBotNG v12.8 | 457 | 458 | 449 | -2.0% |
| florent.XSeries.X2 0.17 | 270 | 262 | 264 | -2.2% |
| tad.Dalek98 0.98 | 333 | 342 | 333 | -2.4% |
| abc.Shadow 3.83c | 285 | 292 | 285 | -2.7% |
| rsalesc.mega.Knight 0.6.28 | 447 | 460 | 446 | -2.9% |
| spinnercat.mega.Tardis 1.2 | 164 | 163 | 159 | -3.5% |
| oog.mega.saguaro.Saguaro 1.1.4 | 445 | 448 | 429 | -4.2% |
| lxx.Tomcat 3.68 | 485 | 482 | 464 | -4.3% |
| fnh.mega.DumDum 2.0 | 505 | 537 | 509 | -5.1% |
| stelo.NeuroVortex 2.5 | 291 | 285 | 269 | -7.3% |
