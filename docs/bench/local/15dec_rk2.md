# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 96 | 96 | 84.20% | 11 | 6.2 |
| c | 96 | 96 | 84.65% | 4 | 6.2 |
| cp15 | 96 | 96 | 83.80% | 4 | 6.3 |
| cv | 96 | 96 | 84.43% | 5 | 5.9 |
| d48 | 96 | 96 | 83.92% | 8 | 6.0 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v1782, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 8 seed(s) an arm.
