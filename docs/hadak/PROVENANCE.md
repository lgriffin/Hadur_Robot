# Provenance

One row for each file. "Written from" names the specification section and the published sources used;
it never names another implementation. A row is added in the pull request that adds the file.

| File | Author | Date | Written from | Reviewed by |
|---|---|---|---|---|
| `pom.xml`, `hadak-*/pom.xml` | Claude, for Leigh Griffin | 2026-12-31 | Build instructions, K0; versions as pinned in Hadur's own pom | |
| `scripts/hadak-check.sh`, `scripts/hadak-sealed.sh` | Claude, for Leigh Griffin | 2026-12-31 | Build instructions, K0; requirements PURE-1, PURE-2, PROOF-2 | |
| `tools/hadak-fingerprint.py` | Claude, for Leigh Griffin | 2026-12-31 | The measure described in Hadur's README; Schleimer, Wilkerson and Aiken (2003) for the family | |
| `hadak-bench/src/main/java/hadak/bench/SelfCheck.java` | Claude, for Leigh Griffin | 2026-12-31 | Build instructions, K0 (an empty shell) | |
| `hadak-core/src/main/java/hadak/Norm.java`, `Precision.java`, `FaultMode.java`, `MissingPolicy.java`, `StoreConfig.java`, `Query.java`, `Result.java`, `Kernel.java`, `Store.java` | Claude, for Leigh Griffin | 2026-12-31 | Specification: Sample store, Distance and exactness, Backends (scan), API and contracts; Weber, Schek and Blott (1998) for why a scan; the result heap is a binary heap, standard | |
| `hadak-core/src/main/java/hadak/Directory.java` | Claude, for Leigh Griffin | 2027-01-01 | Specification: Backends (block index); Friedman, Bentley and Finkel (1977) for median cuts; Bentley (1975) for a tree grown one sample at a time; Hoare (1961) for selection; Roussopoulos, Kelley and Vincent (1995) for the bound from a box | |
| `hadak-bench/src/main/java/hadak/bench/Oracle.java`, `SelfCheck.java` (K1), `Backend.java`, `HadakBackend.java`, `Bench.java`, `KernelCanary.java`, `DumpBench.java`, `IndexCompare.java` | Claude, for Leigh Griffin | 2026-12-31 | Specification: Distance and exactness, Measurements and experiments, Benchmark protocol | |
| `hadak-bench/src/main/java/hadak/bench/baseline/KdTreeBackend.java` | Claude, for Leigh Griffin | 2026-12-31 | The public calls of the current tree as listed in the port's user list; the tree's own source was not read | |
| `hadak-bench/src/test/java/hadak/bench/StoreTest.java`, `ScanOracleTest.java` | Claude, for Leigh Griffin | 2026-12-31 | Requirements STORE-1 to STORE-5, NORM-1 to NORM-4, SCAN-1, SCAN-2, LOAD-1 to LOAD-3, API-1 to API-3, PURE-3, PROOF-3 | |
| `hadak-bench/src/test/java/hadak/bench/DirectoryTest.java` | Claude, for Leigh Griffin | 2027-01-01 | Requirements BLOCK-1 to BLOCK-6, PURE-4 | |
| `hadak-core/src/main/java/hadak/package-info.java` | Claude, for Leigh Griffin | 2026-12-31 | Specification, Architecture | |
| `hadak-bench/src/test/java/hadak/bench/RepositoryRulesTest.java`, `TraceabilityTest.java`, `SelfCheckTest.java` | Claude, for Leigh Griffin | 2026-12-31 | Requirements OWN-1 to OWN-4, PURE-1, PURE-2, PROOF-1, PROOF-2 | |
| `docs/requirements/hadak.md`, `docs/hadak/REFERENCES.md`, `docs/hadak/README.md` | Claude, for Leigh Griffin | 2026-12-31 | Specification | |

## The sealed corpus

What the fingerprint gate compares against, gathered by `scripts/hadak-sealed.sh` into `target/hadak-sealed/`.
Nobody opens these files while engine code is being written, and no file from them is ever copied into the tree.

- Hadur's `KdTree.java`, an altered copy of Rednaxela's tree. `mvn verify` compares against it on every build (test `OWN-3`).
- The source blocks of Rednaxela's kD-Tree page on the RoboWiki, fetched when the network allows.

Not yet gathered, so not yet compared: the other trees published on RoboWiki and open-source kd-tree libraries.
