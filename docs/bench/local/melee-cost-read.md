# Melee skipped turns by round and slow ticks

Per battle: skips (rounds.csv), skips per completed round in rounds 0-4 / 5-14 / 15-24 / 25+, skips in a round's first 10 turns, and TIME-1 budget raises (the start of each run of ticks over 70% of the 3 ms allowance).

| Arm | Battles | Skips | Skips a round by rounds | Start skips | Budget raises |
|---|---|---|---|---|---|
| aa-now | 92 | 44.9 | 4.84 / 1.10 / 0.58 / 0.39 | 2.7 | 22.1 |
| mc-now | 92 | 58.2 | 4.97 / 1.35 / 0.96 / 1.03 | 2.9 | 24.0 |
| aa-before | 92 | 38.8 | 4.55 / 0.79 / 0.43 / 0.38 | 3.0 | 19.9 |
| mc-before | 92 | 219.7 | 5.24 / 4.03 / 6.42 / 8.90 | 6.2 | 120.5 |
