# Agent instructions

## Findings ledger (read before diagnosing)

`docs/findings-ledger.md` records every known cause of lost 1v1 points, each lever tried against
it with its result, and the next untried design. It exists because the same causes were found,
reported and re-diagnosed more than once without anything new being built.

1. **Before diagnosing or reporting a cause**, read its entry. If the cause is listed, do not
   present it as a finding.
2. **A report of a known cause** cites its ledger entry (for example C1) and says which new design is
   being tried and why it is not one of the levers already in the table. If there is no such design, say that instead of restating the cause.
3. **Before building a lever**, check its entry's table. A closed lever is rebuilt only with a
   stated reason the earlier result does not apply (different robots, a changed mechanism).
4. **Update the ledger with every result**, in the same PR that reports it or the next: a row in
   the lever table (PR, n = robots x seeds, result v master and v its A/A copy) and the entry's
   status. A cause not in the ledger gets a new entry before it is built on.
5. **Credit rule.** APS is credited only when a battle run beats master and its A/A copy with the
   low end above zero. Offline reads, correlations and single-seed leads are evidence for a cause, not for a lever.
6. Keep the ledger public-safe: no names of people, no process talk, no other robots' source.
