# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 96 | 96 | 83.61% | 8 | 5.8 |
| c | 96 | 96 | 83.82% | 8 | 5.4 |
| d42 | 96 | 96 | 83.09% | 15 | 5.2 |
| d56 | 96 | 96 | 83.22% | 13 | 5.5 |
| pc2 | 96 | 96 | 84.21% | 10 | 5.5 |
| sg0 | 96 | 96 | 80.49% | 13 | 5.3 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v1782, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 8 seed(s) an arm.
