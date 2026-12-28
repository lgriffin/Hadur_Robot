# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 36 | 36 | 93.33% | 0 | 0.7 |
| c | 36 | 36 | 93.06% | 0 | 0.5 |
| tr | 36 | 36 | 94.20% | 0 | 3.5 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G -Dhadur.bench.truth=false. Rounds 35, field 800x600, 12 seed(s) an arm.
