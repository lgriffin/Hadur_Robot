# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 96 | 96 | 97.78% | 0 | 3.3 |
| c | 96 | 96 | 97.95% | 0 | 2.9 |
| hf | 96 | 96 | 97.64% | 2 | 3.1 |
| rp | 96 | 96 | 97.61% | 0 | 4.0 |
| x5 | 96 | 96 | 97.87% | 0 | 2.7 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v1045, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 8 seed(s) an arm.
