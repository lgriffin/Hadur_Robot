# How pc-dodge and pc-dodge-wide will be read

Written on 31 Dec 2026, before any row of either card was read. `pc-dodge` (BENCH-661) was in its first stage at the
time. Its progress log prints running averages, and those had been seen: at 70% of the stage, the arm with the
ordinary gun was +2.15 share and the arm with the span gun +2.29, copy -0.28. No robot's result had been seen, and
nothing of `pc-dodge-wide` had been. The script is `hadur-bench/tools/dodge_read.py` (BENCH-665).

## 1. A robot's own line (pc-dodge)

- Stage 1 picks the robot and the better of the two guns. Because it does the picking, it counts for nothing here.
- Stage 2 plays the picked gun on 24 fresh seeds. The line is banked when the 95% low end is above zero against
  master and against its copy, with at most 60 skipped turns a battle and no faults. (Each card's queue stops before its results are written if a battle logged a fault, so the script does
  not look again.) The queue also asks for 22 of the 24 battles of each arm.
- The best-of-two pick needs no other correction, since the second gun is never tested on the fresh seeds. By luck
  alone at most 2.5% of the replayed robots would hold.

## 2. Robots that already have a line

- A robot's own line always wins over a group's line.
- The robots on the `pc-pair` line keep it, unless the new line's stage-2 gain beats the pair's stage-2 gain with
  the 95% low end of the difference above zero (Welch, since the two gains come from separate runs).
  This works because the card's master was built (before 08:26 UTC) ahead of the pair lines' merge (08:30 UTC), so
  its control plays those robots without the pair.
- Any other robot with a line was played with the new settings laid over its own, and its control plays its own
  line. If it holds, those settings are added to its line.

## 3. A whole group

The groups are `clear-losers` and `dodge-wide`. `clear-losers` is read from stage 1 of `pc-dodge`, arm `pg`, where
every robot plays and nobody is picked. `dodge-wide` is read from its card's one stage.

Only members that would really get the group's line are averaged, so robots with a line of their own are left out,
including those that earn one under part 1. A group goes on by default when all of these are true:

1. the mean gain has its 95% low end, over robots, above zero against master and, separately, against the copy;
2. the copy is level with master over the card's whole panel, inside the 1% band the card itself uses;
3. no battle logged a fault.

A member is kept out of a group that goes on when it clearly loses (95% high end below zero against both), when its
shrunk gain is below zero, or when it skips more than 60 turns a battle. FretNano, BottomUp, MogBot and RandomBot
stay out whatever the cards say: they lost in earlier reads. If a group stays off, only the lines of part 1 are
banked.

## 4. APS of each option

- Base 94.75. APS is share points summed over robots, divided by 1,217 pairings.
- Every gain is measured against the mean of master and its copy, then shrunk toward the average of the whole
  stage-1 panel (empirical Bayes: the noisier the reading, the harder it is pulled). A banked robot is shrunk from its
  stage-2 seeds alone. A group member uses every reading it has.
- Each robot counts once: robots that get a line are taken out of their group's sum. A pair robot that moves counts
  only its gain over the pair.
- Group members no card played count at the panel's average. There are 43 in `dodge-wide` at this date, most of them
  from the two random sets of 24 read earlier.
- The result is an estimate, not a measured APS. Only an APS check measures it.

## 5. Tried on a finished card

`pc-pair` has the same two stages, so the script was run on it as if it were `pc-dodge`:

- it returns the same 14 holders that were banked, worth +56.8 points shrunk (the lower readings sum to +54.7);
- on its 30 replayed robots, stage 1 said +4.98 a robot, shrinking cut that to +3.62, and the fresh seeds gave +2.71.
  So shrinking removes most of the picking error but not all of it, and a group sum that leaves out the robots that
  read badly may still be somewhat high.
