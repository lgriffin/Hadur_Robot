# Gauntlet read (BENCH-610)

Share = score share a battle, paired by seed; interval 90% (one-sided 95% t); low end = mean - t x se.
Skips are the mean over every finished battle of the arm; battles with 150+ skips are left out of the share pairing and counted below.

| Opponent | n | control | A/A | controller | v control | low | v A/A | low | plain line v controller | skips c / aa / ctl (plain lines) |
|---|---|---|---|---|---|---|---|---|---|---|
| fnh.mega.DumDum_1.7 | 16 | 57.5 | 53.7 | 60.5 | +3.0 | +0.5 | +6.8 | +3.2 | pc-gauntlet-hb -2.7 (n 16) | 10 / 8 / 11 (pc-gauntlet-rc -) (pc-gauntlet-hb 12) |
| fnh.mega.DumDum_1.8 | 16 | 51.4 | 50.8 | 57.7 | +6.3 | +2.4 | +6.9 | +2.7 | pc-gauntlet-hb +0.4 (n 16) | 7 / 9 / 10 (pc-gauntlet-rc -) (pc-gauntlet-hb 11) |
| fnh.mega.DumDum_1.9 | 16 | 46.8 | 48.1 | 59.0 | +12.3 | +7.2 | +10.9 | +5.4 | pc-gauntlet-hb +2.8 (n 16) | 8 / 8 / 10 (pc-gauntlet-rc -) (pc-gauntlet-hb 12) |
| stelo.NeuroVortex_1.8 | 16 | 32.1 | 34.2 | 60.2 | +28.1 | +25.6 | +25.9 | +23.9 | pc-gauntlet-rc -1.1 (n 16) | 15 / 15 / 22 (pc-gauntlet-rc 20) (pc-gauntlet-hb -) |
| stelo.NeuroVortex_1.9 | 16 | 34.4 | 34.3 | 60.9 | +26.5 | +23.7 | +26.6 | +23.6 | pc-gauntlet-rc -3.8 (n 16) | 15 / 15 / 21 (pc-gauntlet-rc 21) (pc-gauntlet-hb -) |
| stelo.NeuroVortex_2.0 | 16 | 36.5 | 37.5 | 59.7 | +23.2 | +19.7 | +22.2 | +19.4 | pc-gauntlet-rc -2.1 (n 16) | 16 / 16 / 18 (pc-gauntlet-rc 20) (pc-gauntlet-hb -) |
| stelo.NeuroVortex_2.1 | 16 | 36.6 | 37.9 | 53.2 | +16.5 | +12.7 | +15.3 | +11.7 | pc-gauntlet-rc +0.5 (n 16) | 17 / 16 / 19 (pc-gauntlet-rc 18) (pc-gauntlet-hb -) |

Battles left out for 150+ skipped turns: control 0, aa 0, controller 0, pc-gauntlet-rc 0, pc-gauntlet-hb 0

| Family | Versions | Pass (controller low end over control and A/A above 0 on every version) |
|---|---|---|
| fnh.mega.DumDum | 3 | PASS |
| stelo.NeuroVortex | 4 | PASS |
