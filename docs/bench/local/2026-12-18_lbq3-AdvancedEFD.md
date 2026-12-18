# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 12 | 12 | 67.93% | 1 | 6.6 |
| bq | 12 | 12 | 76.95% | 3 | 20.1 |
| c | 12 | 12 | 67.63% | 1 | 2.3 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v2836, no other Robocode JVMs running, parallel 1. Battle JVM flags: -Xmx2G -Dhadur.bench.truth=false. Rounds 35, field 800x600, 12 seed(s) an arm.
