# Turn log: what the skipped turns are, per arm

| arm | battles | mean turn us | turns over 3 ms a battle | skips a battle | first skips | our turn long in the core call | our turn long outside the core call | no long turn of ours (stall outside our code) |
|---|---:|---:|---:|---:|---:|---:|---:|---:|
| aa | 360 | 185 | 6.8 | 20.2 | 1122 | 38% | 0% | 62% |
| c | 360 | 186 | 6.8 | 22.3 | 1114 | 37% | 0% | 63% |
| hk | 360 | 167 | 5.1 | 22.1 | 1114 | 37% | 0% | 63% |

## Skips a battle by when they fell

A run of skips counts whole where it starts.

| arm | first 30 turns | rest of round 1 | later, runs of 1 to 4 | later, runs of 5 or more | median battle |
|---|---:|---:|---:|---:|---:|
| aa | 2.4 | 8.1 | 0.1 | 9.7 | 18 |
| c | 2.5 | 10.0 | 0.1 | 9.8 | 18 |
| hk | 2.4 | 8.7 | 0.1 | 10.9 | 18 |

## Mean turn by robot, us

| robot | c | aa | hk | hk v the slower |
|---|---:|---:|---:|---:|
| step.nanoPri 1.0 | 263 | 261 | 267 | +1.8% |
| maribo.FollowFire 1.11 | 259 | 263 | 262 | -0.5% |
| exauge.Leopard 1.1.019 | 276 | 275 | 274 | -0.6% |
| sample.MyFirstRobot 1.0 | 155 | 155 | 148 | -4.7% |
| stelo.EtudeNano 1.0 | 318 | 317 | 301 | -5.3% |
| suh.nano.TargetC 1.00 | 178 | 180 | 170 | -5.5% |
| mn.micro.perceptual.Mimic 1.0.0 | 182 | 183 | 173 | -5.6% |
| nz.jdc.nano.PralDeGuerre 1.2 | 147 | 149 | 137 | -7.7% |
| paket.MojRobot 1.0 | 162 | 159 | 148 | -8.6% |
| oog.micro.MagicD3 0.41 | 137 | 132 | 125 | -8.7% |
| casey.Flump 1.0 | 142 | 145 | 132 | -8.7% |
| dukie.Ambassador 1.0 | 199 | 201 | 183 | -8.9% |
| demetrix.nano.Neutrino 0.27 | 142 | 145 | 132 | -9.0% |
| amarok.Rookie 1.1 | 255 | 250 | 231 | -9.2% |
| arthord.micro.Apoptygma 0.4 | 150 | 145 | 134 | -10.4% |
| germ.TheMind .2 | 221 | 217 | 197 | -10.5% |
| cw.megas.Polar 3.2 | 266 | 262 | 237 | -10.7% |
| whind.Wisdom 0.5.1 | 146 | 142 | 130 | -10.8% |
| knackibot.KnackOnOne 0.8.1 | 222 | 217 | 196 | -11.7% |
| nz.jdc.nano.PatternAdept 1.0 | 147 | 149 | 131 | -12.0% |
| trab.Crusader 0.1.7 | 181 | 184 | 161 | -12.5% |
| kawigi.sbf.FloodNano 1.2 | 244 | 243 | 213 | -12.5% |
| cw.megas.Gridd 0.4 | 269 | 264 | 236 | -12.6% |
| gh.mini.Grimmig 0.3.6 | 155 | 152 | 135 | -13.1% |
| pez.mini.Tityus 0.9.1 | 146 | 147 | 128 | -13.1% |
| pez.mini.VertiLeach 0.4.0 | 157 | 164 | 142 | -13.5% |
| rh.abs.Xwing 2.1 | 155 | 154 | 134 | -13.6% |
| pez.mini2.Pugilist 2.5.15 | 155 | 150 | 132 | -14.7% |
| voidious.micro.Jen 1.11 | 152 | 144 | 125 | -17.6% |
| bvh.fnr.Fenrir 0.36l | 198 | 204 | 160 | -21.7% |
