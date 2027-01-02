# Turn log: what the skipped turns are, per arm

> Correction, 2 January 2027: arm `hk` used Hadak only on robots that have a settings line, which is 29 of the 30 here. On MagicD3 0.41, which has none, it was a copy of master. Robots with no line are read by `pc-hadak-3` (BENCH-686).

| arm | battles | mean turn us | turns over 3 ms a battle | skips a battle | first skips | our turn long in the core call | our turn long outside the core call | no long turn of ours (stall outside our code) |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| aa | 360 | 414 | 7.1 | 17.9 | 1108 | 38% | 0% | 62% |
| c | 360 | 419 | 7.9 | 18.4 | 1086 | 37% | 0% | 63% |
| hk | 360 | 410 | 7.9 | 20.7 | 1109 | 39% | 0% | 61% |

## Mean turn by robot, us

| robot | c | aa | hk | hk v the slower |
|---|---:|---:|---:|---:|
| fnh.mega.DumDum 2.0 | 525 | 525 | 540 | +2.7% |
| ur4n0.UR4NO 1.0 | 324 | 322 | 329 | +1.3% |
| oog.micro.MagicD3 0.41 | 118 | 119 | 120 | +1.1% |
| mahrgell.mahrram 1.3 | 344 | 342 | 347 | +1.0% |
| jdw.Hornet 1.0 | 271 | 271 | 273 | +1.0% |
| rsalesc.roborio.Roborio 1.2.4 | 286 | 281 | 288 | +0.8% |
| doka.KillerRabbit 1.0 | 312 | 318 | 319 | +0.5% |
| Fenix.FenixTrack 1.0 | 275 | 273 | 277 | +0.5% |
| axeBots.SilverSurfer 2.53.33fix | 340 | 341 | 343 | +0.4% |
| spinnercat.mega.Tardis 1.2 | 173 | 162 | 174 | +0.3% |
| abc.Shadow 3.83c | 290 | 298 | 299 | +0.2% |
| apv.TheBrainPi 0.5fix | 336 | 336 | 335 | -0.3% |
| eem.zapper v6.06 | 415 | 418 | 416 | -0.4% |
| tad.Dalek98 0.98 | 339 | 334 | 337 | -0.4% |
| bts.mega.Gnarly 1.4 | 296 | 301 | 300 | -0.4% |
| voidious.Diamond 1.8.22 | 274 | 274 | 273 | -0.5% |
| myl.micro.Troodon 1.10 | 281 | 279 | 280 | -0.5% |
| cb.fire.Firestarter 2.0f | 517 | 503 | 513 | -0.7% |
| justin.DemonicRage 3.20 | 353 | 356 | 354 | -0.7% |
| csm.NthGeneration 0.04 | 295 | 293 | 292 | -1.1% |
| eem.EvBotNG v12.8 | 462 | 460 | 457 | -1.1% |
| ar.QuantumChromodynamics 1.2.1 | 299 | 294 | 295 | -1.3% |
| nn.PokerFace 1.9.1 | 299 | 289 | 294 | -1.7% |
| florent.XSeries.X2 0.17 | 271 | 265 | 266 | -1.9% |
| damij.mega.Boque aaah | 420 | 421 | 412 | -2.2% |
| xander.cat.XanderCat 12.9 | 199 | 204 | 198 | -3.2% |
| lxx.Tomcat 3.68 | 478 | 481 | 461 | -4.1% |
| rsalesc.mega.Knight 0.6.28 | 472 | 464 | 449 | -4.8% |
| oog.mega.saguaro.Saguaro 1.1.4 | 457 | 458 | 432 | -5.7% |
| stelo.NeuroVortex 2.5 | 319 | 302 | 261 | -18.1% |
