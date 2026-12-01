# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| aa | 56 | 56 | 96.17% | 0 | 3.4 |
| c | 56 | 56 | 96.31% | 0 | 3.3 |
| fq | 56 | 56 | 95.70% | 0 | 3.5 |
| pk | 56 | 56 | 92.20% | 0 | 5.1 |
| rp | 56 | 56 | 96.56% | 0 | 3.7 |
| sb | 56 | 56 | 95.83% | 0 | 3.8 |
| vj | 56 | 56 | 94.86% | 0 | 3.7 |
| x0 | 56 | 56 | 95.97% | 0 | 2.7 |
| zl | 56 | 56 | 96.36% | 0 | 3.3 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v1045, no other Robocode JVMs running, parallel 2. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 8 seed(s) an arm.
