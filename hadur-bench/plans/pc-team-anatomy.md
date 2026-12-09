# The `pc-team-anatomy` card (BENCH-365)

The bench shall carry the `pc-team-anatomy` card, a read that ships nothing and changes no robot code: it builds master (aa) and plays HadurTeam as the subject against the 45 teams of `team-census46.txt` and OgiTeam as the subject against the 44 without itself, at the same 12 seeds from 47100, 12 rounds and `--cpu-constant live` with no baseline, declares its stop rules on both battle steps (20 failed battles, no battle in 30 minutes, 60+ skipped turns a battle over the last 200), and reads the battles with `tools/team_tempo.py` (damage factors, kill order, first shot), `tools/team_gun.py` (hit rate by range, power and speed for each side) and `tools/team_phases.py` (by enemies alive); the card shall end in a results PR.

Stage or check: T7
