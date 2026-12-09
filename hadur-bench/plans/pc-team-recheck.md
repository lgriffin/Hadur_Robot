# The `pc-team-recheck` card (BENCH-364)

The bench shall carry the `pc-team-recheck` card and the `tmnotable` ablation of `build-ablation.sh`, a read that ships nothing: it builds master (aa), its A/A copy (bb) and `nt` (master with the team mode table emptied and the fitted aims off, so every team plays the default modes), fights bb and nt against the 18 teams of `plans/team-recheck-set.txt` (the 14 teams the table names and the four only the fitted aims name) at 24 fresh seeds from 47500 and 12 rounds at `--cpu-constant live`, each paired with master, declares its stop rules on every battle step (10 failed battles, no battle in 30 minutes, 60+ skipped turns a battle over the last 200), and gates nt with `tools/team_modes.py gate` at +0.0 APS against both baselines over the 47 pairings, where a positive change means the shipped lines cost on the droid roster; the card shall end in a results PR.

Stage or check: T7
