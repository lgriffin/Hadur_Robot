# The `pc-team-cpu` card (BENCH-363)

The bench shall carry the `pc-team-cpu` card and `tools/team_cpu.py`, a read that ships nothing and changes no robot code: it builds master (aa), plays HadurTeam against the twelve teams of `plans/team-cpu-set.txt` at 12 seeds from 47000 and 12 rounds with no baseline at three turn times (`--cpu-constant auto`, which is what every team card runs today, `live` (3272413 ns) and 2660000 ns) and its A/A copy bb at `auto`, plays OgiTeam as the subject against the same teams without itself at `auto` and at `live`, declares its stop rules on every battle step (20 failed battles, no battle in 30 minutes, and no skips rule because the skipped turns are the measurement), and reads each team's score share and skipped turns a battle at each turn time, their paired differences against the `auto` arm and the mean over teams with its 95% interval; the card shall end in a results PR.

Stage or check: T7
