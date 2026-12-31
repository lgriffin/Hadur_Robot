# A second space fitted on shots the span gun itself fired (not held in replay, not played)

Cloud, 31 Dec, live constant, 35 rounds, two battles at a time, free power.

Why again: the second space of the note `2026-12-31_own-span-second-space.md` was fitted on battles our older gun fired
in, so the enemy movement it learned from had never met the span aim. Here the shots are recorded with the span gun firing.

Recording: 25 robots we hit 15% or less x seeds 5725001-2 x 2 arms (`gun.span=3`, `gun.span=1`), 100 battles with truth
logs. PinkPanther 1.1, RougeDC willow, Knight 0.6.28 and FoilistMC 1.0 were kept out of both parts to judge a table in
battle. Our hit rate over the 25 robots in the recording: 11.6 with either bank.

Fit: `data/tools/span_fit/train.py --hold 8 --split 11`, 17 robots to fit on, 8 whole robots held out, 2,500 steps, falloff
-1, 5 a wave. Four forms: 200 nearest without the hit and met readings, 200 with them, 60 nearest, 400 nearest.

Bar, named before the fit: a table goes to battle against `gun.span=1` and `gun.span=3` on the four judges only if it
beats the first space (GUN-64) in replay on the held-out robots.

Replay hit rate, every shot of the 8 held-out robots:

| robot | first space | published first space | 200 | 200 + hit, met | 400 |
|---|---|---|---|---|---|
| Tron 3.11 | 17.50 | 16.20 | 16.48 | 16.73 | 16.17 |
| Domogled 1.2 | 15.86 | 16.00 | 16.00 | 15.85 | 16.22 |
| PhoenixOS 1.1 | 16.60 | 16.54 | 16.97 | 17.25 | 16.49 |
| Raven 3.56j8 | 15.77 | 15.92 | 16.10 | 16.45 | 16.04 |
| Neuromancer 7.12 | 15.17 | 15.36 | 15.11 | 15.24 | 15.09 |
| Wavelet 1.5 | 17.31 | 16.99 | 17.53 | 17.70 | 17.19 |
| PulsarMax 0.8.9 | 15.83 | 15.06 | 16.02 | 15.68 | 16.44 |
| Roborio 1.2.4 | 17.65 | 17.99 | 17.74 | 17.46 | 17.64 |
| mean | 16.46 | 16.26 | 16.49 | 16.54 | 16.41 |
| v first space (standard error) | | -0.20 (0.20) | +0.03 (0.16) | +0.08 (0.17) | -0.05 (0.21) |

The 60-nearest form scored below these on the held-out robots at every checkpoint. Even weights score 16.04.

Result: no fit beats the first space; the best is +0.08 with a standard error of 0.17. Not played, closed. On shots the
span gun fired, every table lands within half a point of the others, where on the older gun's shots the same tables stood
1.3 apart: these robots have already moved off what the span aim reads, whatever the numbers.
