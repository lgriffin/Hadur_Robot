# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 40 | 40 | 85.43% | 0 | 4.1 |
| c | 40 | 40 | 86.81% | 0 | 3.4 |
| np | 40 | 40 | 81.59% | 0 | 1.1 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G -Dhadur.bench.truth=false. Rounds 35, field 800x600, 4 seed(s) an arm.
