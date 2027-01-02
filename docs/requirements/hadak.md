# Requirements: Hadak, the nearest-neighbour engine

The engine in `hadak-core` and its bench in `hadak-bench`: ownership, purity, the store, the distance and the exact scan. Rows of later stages (the learning kit, the block directory, release) are added when their stage is built.

EARS requirements, one row each; [README](README.md) gives the rules. A test names a row with a tag.

| ID | Pattern | Requirement | Stage |
|---|---|---|---|
| OWN-1 | Ubiquitous | The repository shall contain no file, and no part of a file, copied or ported from another robot or library. | K0 |
| OWN-2 | Ubiquitous | Every source file shall carry the project notice and have a row in `docs/hadak/PROVENANCE.md` naming its author, its date and the published sources it was written from. | K0 |
| OWN-3 | Unwanted | If a shipped source file shares a run of 30 or more tokens as written, or 60 or more with identifiers blanked, with a file of the sealed corpus, then the build shall fail. | K0 |
| OWN-4 | Ubiquitous | Baseline implementations shall be reachable only from `hadak-bench`, and no release artifact shall contain them. | K0 |
| PURE-1 | Ubiquitous | `hadak-core` shall import nothing outside `hadak` and `java.util.Arrays`. | K0 |
| PURE-2 | Ubiquitous | The shipped modules shall use no clock, no randomness, no threads, no reflection and no I/O. | K0 |
| PURE-3 | Ubiquitous | For the same sequence of calls, the engine shall return the same results bit for bit. | K1 |
| STORE-1 | Ubiquitous | A store shall hold at most its configured capacity and shall take storage only as it fills, never for more than that capacity. | K1 |
| STORE-2 | Event | When a sample is added where the ring holds a live sample, the store shall evict that sample, which is the oldest, and reuse its slot; a removed sample's slot stays empty until the ring comes round to it. | K1 |
| STORE-3 | Ubiquitous | Every sample shall have a slot and a sequence number, and a (slot, sequence) pair shall never name two samples. | K1 |
| STORE-4 | Unwanted | If an added sample has a NaN or infinite coordinate and the missing policy is reject, then the store shall refuse it and count a fault. | K1 |
| STORE-5 | Ubiquitous | The store shall round each coordinate once, on entry, to its configured precision. | K1 |
| STORE-6 | Optional | Where the missing policy is skip-axis, the store shall accept NaN coordinates, and the distance shall add nothing for an axis where the sample's or the query's coordinate is NaN. | K2 |
| NORM-1 | Ubiquitous | The distance shall be the sum over axes, in axis order, of (scale × difference)² or of scale × the absolute difference, computed in the store's precision. | K1 |
| NORM-2 | Ubiquitous | The engine shall accept a different set of scales on every query. | K1 |
| NORM-3 | Ubiquitous | Results shall be ordered by distance, then by slot, ascending. | K1 |
| NORM-4 | Unwanted | If a query supplies a negative, NaN or infinite scale, then the engine shall return no neighbours and count a fault. | K1 |
| SCAN-1 | Ubiquitous | The scan shall return exactly the neighbours the oracle returns, in the same order, with bit-identical distances. | K1 |
| SCAN-2 | Event | When fewer than k samples are live, the search shall return them all and flag the result as short. | K1 |
| LOAD-1 | Ubiquitous | A search shall allocate no memory once its result has been sized. | K1 |
| LOAD-2 | Ubiquitous | On each reference JVM the accumulate kernel shall run at least 1.6 times as fast as its scalar reference. | K1 |
| LOAD-3 | Ubiquitous | Every search shall report the points it evaluated and the blocks it visited. | K1 |
| API-1 | Ubiquitous | The engine shall keep no reference to any array passed to it. | K1 |
| API-2 | Unwanted | If a fault occurs while the fault mode is count, then the engine shall return a neutral result, count the fault and not throw. | K1 |
| API-3 | Ubiquitous | Slots in a result shall stay valid until the next add, remove, clear or maintain. | K1 |
| PROOF-1 | Ubiquitous | Every active requirement shall be named by at least one test. | K0 |
| PROOF-2 | Ubiquitous | The self-check shall run on a plain JDK, without Maven or any library. | K0 |
| PROOF-3 | Ubiquitous | A benchmark shall compare implementations on the same samples, queries, scales and neighbour counts, and shall check that their answers agree before it times them. | K1 |
| KNN-1 | Optional | Where `knn.engine` is 1 (read for every opponent, with a settings line or without), every view of the guns and the surf that holds 4,000 points or fewer shall answer with Hadak, and where it is 2 every view shall, and for the same points and query an answer shall list the same neighbours in the same order as the tree it replaces, up to ties at the k-th place. | K2 |
| PURE-4 | Ubiquitous | In exact mode, a result shall depend only on the live samples and the query, never on the index or on how it came about. | K4 |
| BLOCK-1 | Ubiquitous | The block directory shall return exactly what the scan returns for the same store and query. | K4 |
| BLOCK-2 | Ubiquitous | The search shall skip a block only when its bound is strictly greater than the current k-th distance. | K4 |
| BLOCK-3 | Ubiquitous | A block's bound shall never exceed the distance of any sample in the block. | K4 |
| BLOCK-4 | Event | When an indexed sample has been evicted, the search shall not return it. | K4 |
| BLOCK-5 | Ubiquitous | The partition shall choose pivots by position, so that the same sequence of calls always gives the same blocks. | K4 |
| BLOCK-6 | Ubiquitous | The block directory shall take in and let go of samples one at a time, and shall be rebuilt whole only when it has run out of blocks. | K4 |
