# Hybrid reference robots (bench only)

Measuring sticks, not contenders. Each hybrid runs one robot's movement with another robot's gun,
so the bench can say what the best movement and the best gun are worth together, and which half
of a gap is movement and which is gun. **Never release, upload or enter these in any rumble.**
They live outside the `hadur117` robots and the release jars; their jars are built locally by the
scripts here and are never committed. Donor code is taken unchanged from the donors' own rumble
jars at build time; none of it is copied into this repository.

## MiniRumble (`mini/`, package `hybridmini`)

`mini/build-mini-hybrid.sh` writes `hadur-bench/kitlab/jars/hybridmini.<Class>_1.0.jar` for each
line of `mini/hybrids.txt`. Each donor runs its own, unchanged class inside a thin wrapper
(`mini/part-template.java`): it reads the host robot's state and sees every event, and only the
orders of the channel it owns reach the body. The movement donor owns body and radar; the gun donor
owns gun turn and fire (fire power is part of the gun). The donors' statics stay theirs, so each
donor keeps all of its own state. Codesize is not limited: these are not legal MiniRumble robots.

| Class | Movement | Gun |
|---|---|---|
| FoilistMoveCunobelinGun | FoilistMC 1.0 | CunobelinDC 1.2 |
| CunobelinMoveFoilistGun | CunobelinDC 1.2 | FoilistMC 1.0 |
| FoilistMoveJayLexiGun | FoilistMC 1.0 | JayLexi (this checkout) |
| JayLexiMoveFoilistGun | JayLexi | FoilistMC 1.0 |
| JayLexiMoveCunobelinGun | JayLexi | CunobelinDC 1.2 |
| FoilistControl | FoilistMC 1.0 alone, through the wrapper | (same) |
| JayLexiControl | JayLexi alone, through the wrapper | (same) |

The controls check the wrapper itself: each should score as its donor's own jar does.

Known differences from the donors as they ship: JayLexi's surf and gun share one stats array and
its gun waves count 4 times when a real bullet went with them; as the movement donor its own gun
never fires, so its gun waves keep weight 0.

## 1v1 (`build-hybrid.sh`, package `hybrid`)

Hadur's shell and core with BeepBoop 2.0's subsystems beside it: `BeepMoveHadurGun` (BeepBoop's
movement and shield, Hadur's gun, power and radar), `HadurMoveBeepGun` (Hadur's movement, shield and
lines, BeepBoop's gun and power) and `HadurPlain` (control). The script copies Hadur's sources to a
scratch directory and patches a seam in (`patch/`); master is not changed. One call in BeepBoop's own
Aimer is also routed through `hybrid.PowerHook` at build time (it returns BeepBoop's own power unless an
arm turns it on). Started before the
MiniRumble ask; it compiles but has not been run on the bench. In `HadurMoveBeepGun` Hadur's
gun still aims and learns but never fires; validate against `HadurPlain` before reading results.

### Arms (16 Dec)

| Class | Movement | Aim | Bullet power | Note |
|---|---|---|---|---|
| `HadurPlain` | Hadur | Hadur | Hadur | control |
| `BeepMoveHadurGun` | BeepBoop | Hadur | Hadur | BeepBoop's Mover runs, so its waves and enemy hit rate are fed |
| `HadurMoveBeepGun` | Hadur | BeepBoop | BeepBoop | **void**: BeepBoop's enemy hit rate counts a shot only inside `Mover.move`, which never ran, so its power selector read a near-certain hit and fired full power |
| `HadurMoveBeepGunW` | Hadur | BeepBoop | BeepBoop | correct, `Mover.move` also runs (about 100 skipped turns a battle) |
| `HadurMoveBeepGunV` | Hadur | BeepBoop | BeepBoop | correct, only BeepBoop's enemy-wave bookkeeping runs, no surf (skips about 3x master) |
| `BeepMoveBeepPowerHadurAim` | BeepBoop | Hadur | BeepBoop | Hadur's power is replaced by BeepBoop's selector (state one tick old) before the gun wave and aim use it |
| `BeepMoveAimHadurPower` | BeepBoop | BeepBoop | Hadur | BeepBoop whole, firing at the power Hadur's policy chose that scan (Hadur's core runs beside it, silent); wire-check: power follows Hadur's policy, skips about 30 a battle |
| `HadurMoveBeepAimHadurPower` | Hadur | BeepBoop | Hadur | BeepBoop's aim fires at the power Hadur's policy chose that scan; wave bookkeeping as in V |

Wire-check every new arm by reading the bullet power distribution from the truth logs against the arm it
should match (BeepBoop's own: about 0 to 1% of shots at 2.5 and above) before reading a result.

## Credits

- **FoilistMC 1.0** by Sheldor, released under the RoboWiki Public Code License (RWPCL) 1.1,
  https://robowiki.net/wiki/RWPCL. Its own credits: CunobelinDC, WeeksOnEnd, WaveShark, BeepBoop,
  Hydra (movement); Needle, WaveShark, Cotillion, HedgehogGF, Pugilist (targeting).
- **CunobelinDC 1.2** by Skilgannon (Julian Kent), open source in its rumble jar; its credits:
  Apollon's mini predictor (rozu), Kawigi's iterative wall smoothing, PEZ's CassiusClay project.
- **BeepBoop 2.0** by Kevin Clark (Kev), https://robowiki.net/wiki/BeepBoop, open source in its
  rumble jar; it ships Rednaxela's KdTree (`ags.utils`) compiled and Skilgannon's FastTrig.
- **JayLexi** and **Hadur** are this repository's own.
