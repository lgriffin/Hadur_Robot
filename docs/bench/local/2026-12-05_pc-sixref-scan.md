# Multi-arm run

| Arm | Battles | Finished | Mean score share | Engine disables | Skipped turns a battle |
|---|---|---|---|---|---|
| bb | 1362 | 1360 | 91.99% | 0 | 1.4 |
| c | 1362 | 1362 | 90.70% | 625 | 40.0 |
| dg | 1362 | 1362 | 89.86% | 0 | 0.1 |
| ic | 1362 | 1362 | 89.06% | 0 | 1.0 |
| ns | 1362 | 1362 | 92.17% | 0 | 0.5 |
| ru | 1362 | 1362 | 90.24% | 0 | 0.0 |
| sg | 1362 | 1362 | 89.12% | 68 | 17.3 |

Paired comparisons, the A/A band and factorial effects: `python3 data/tools/multiarm.py arms.tsv`.

Conditions: robocode.cpu.constant=3272413 (pinned with --cpu-constant). Host: AMD Ryzen Threadripper PRO 9965WX 24-Cores, 48 logical cores, Windows 11 10.0, no other Robocode JVMs running, parallel 16. Battle JVM flags: -XX:ActiveProcessorCount=2 -Xmx2G -Dhadur.bench.truth=false. Rounds 35, field 800x600, 2 seed(s) an arm.

## Failed battles

- suh.micro.WallPM 1.00 seed 2 suh.micro.WallPM_1.00-2-bb: failed after 2 attempts (timed out)
- suh.micro.WallPM 1.00 seed 1 suh.micro.WallPM_1.00-1-bb: failed after 2 attempts (timed out)

Retried and then finished: robin.ScalpBotC 1.0 seed 2 robin.ScalpBotC_1.0-2-bb (2 attempts).
