# Hadak

A nearest-neighbour engine for Robocode robots: a bounded column store with an exact scan that
allocates nothing, and a bench that proves it against a plain oracle. It is Hadur's own code, written
from its specification and published algorithms (docs/hadak/REFERENCES.md), and it depends on the JDK
and nothing else. It replaced the public kd-tree that Hadur carried until January 2027.

Hadúr is short for *Hadak Ura*, "lord of the armies"; Hadak is the host Hadur commands.

| Path | Holds | Ships |
|---|---|---|
| `hadak-core/` | package `hadak`: store, kernel, scan, query and result | yes, inside the robot jar |
| `hadak-bench/` | package `hadak.bench`: oracle, self-check, benchmarks | never |
| `docs/requirements/hadak.md` | the EARS rows every test names | |
| `docs/hadak/PROVENANCE.md` | who wrote each file, when, and from what | |
| `scripts/hadak-check.sh` | the whole check on a plain JDK | |
| `tools/hadak-fingerprint.py` | the token-run measure against the sealed corpus | |

```sh
./scripts/hadak-sealed.sh   # gathers the sealed corpus into target/ (read by the fingerprint tool only)
./scripts/hadak-check.sh    # plain JDK 17 or later: compile at release 11, purity, fingerprint, self-check
mvn -B verify               # the same, with the JUnit, jqwik and ArchUnit tests
```

## Rules of the house

1. No file, and no part of one, comes from another robot or library (OWN-1).
2. The code it replaced is never opened by whoever writes the engine; only the fingerprint tool reads it.
3. Any baseline is a black box in `hadak-bench` and never enters a release (OWN-4).
4. What ships imports nothing but `java.util.Arrays`, and has no clock, randomness, threads, reflection or I/O.
5. Every file carries the notice and has a row in `docs/hadak/PROVENANCE.md`.
