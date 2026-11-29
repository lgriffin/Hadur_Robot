# The `pc-team-family2` card (BENCH-303)

The bench shall carry the `pc-team-family2` card, which confirms the droid family of pc-team-family (BENCH-301, PR #1145) on fresh seeds: `fd` (two radar members, three Droids) and `f4` (`FAMILY=droids4`: the leader as the only radar, four Droids) built with the `tmfamily` ablation (TMODE-65) beside an aa baseline and a bb A/A copy. It pilots f4 on the top eight teams of `plans/team-family-pilot-set.txt` at 8 fresh seeds from 45800, stopping it under -0.30 projected APS, then runs bb, fd and f4 if it cleared on the whole field (`team-census46.txt`) at 12 fresh seeds from 45900, paired with aa and gated by `tools/team_modes.py gate` at +0.10 APS with the 95% low end above zero over 47 pairings. Every battle step shall stop on 10 failed battles, on no battle in 30 minutes, or on 60 or more skipped turns a battle over the last 200, and the card shall end in a results PR on `claude/pc-team-family2-results`.

Stage or check: T7
