# The `pc-team-moves` card (BENCH-308)

The bench shall carry the `pc-team-moves` card, which builds two per-member movement teams with the `tmmoves` ablation (TMODE-66) beside an aa baseline and a bb A/A copy: `mv`, five members on one range playing five styles, and `mr`, five members playing five places in the fight. It pilots each arm on the top eight teams of `plans/team-moves-pilot-set.txt` at 8 fresh seeds from 46000, 12 rounds, stopping an arm whose projected change is under -0.30 APS, then screens bb and each arm that cleared on the whole field (`team-census46.txt`) at 12 fresh seeds from 46100, paired with aa and gated by `tools/team_modes.py gate` at +0.10 APS with the 95% low end above zero over 47 pairings. Every battle step shall stop on 10 failed battles, on no battle in 30 minutes, or on 60 or more skipped turns a battle over the last 200, and the card shall end in a results PR on `claude/pc-team-moves-results`.

Stage or check: T7
