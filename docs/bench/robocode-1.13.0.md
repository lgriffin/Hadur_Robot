# Robocode 1.13.0 on the bench

The bench default engine moved from 1.12.0 to 1.13.0 (Maven Central, `hadur-bench/pom.xml`). 1.13.0 carries bug fixes
for robots under load. `Report.RUMBLE_ENGINES` lists 1.13.0 and 1.12.0 as releases the rumble takes uploads from; the
broken-robot list for 1.13.0 is `broken-1.12.0.txt`.

Load check on 1.13.0 (cloud, Java 21, 1 round each, the 27 robots of `load-check-112.txt` with `--keep-broken`): the same 7 robots fail
as on 1.12.0 (Lambda 0.017 and 0.024, Matcha, Theta, MorbidPriest, MyFirstRobot, UnderDog) and 20 load, so the list is unchanged.

Checked on the cloud box (Java 21): `HarnessGapsTest`, `BrokenTest` and `KeepBrokenScriptTest` pass, and a 5-round
cold battle against DrussGT 3.1.18 and Kowari 1.6 ran on `robocode.host` 1.13.0.

Pin an older engine with `--engine 1.12.0` (scripts) or `-Drobocode.version=1.12.0`. Cards that name `--engine 1.12.0`
(for example pc-rc-confirm) keep running on it.

Open: 1.13 can replay chosen rounds of a battle, which may help diagnostics; not wired in.
