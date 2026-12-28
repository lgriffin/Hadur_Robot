# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| q1 | 10 | 10 | 79.30% | 0 | 27.7 |
| rm15 | 10 | 10 | 78.78% | 0 | 23.9 |
| rm6 | 10 | 10 | 80.12% | 0 | 25.5 |
| rp15 | 10 | 10 | 78.92% | 0 | 26.5 |
| rp6 | 10 | 10 | 80.66% | 0 | 18.2 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: Intel(R) Xeon(R) Processor @ 2.10GHz, 4 logical cores, Linux 6.18.44-fc-v5796, no other Robocode JVMs running, parallel 3. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G. Rounds 35, field 800x600, 2 seed(s) an arm.
