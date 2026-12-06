# Manual

`hadur117.Manual` is a robot you drive from the keyboard, and `ManualPlay` is the launcher that opens the
Robocode battle window with it against one opponent and records the battle. It is a lab tool: it is not
entered in any rumble, and Hadur's play and jar are untouched.

```sh
mvn -pl manual -am package -DskipTests      # from the repo root
manual/play.sh --opponent abc.Shadow_3.83c  # Linux/macOS
.\manual\play.ps1 -Opponent abc.Shadow_3.83c   # Windows
```

Click the battlefield once so it has focus, then:

| Key | Action |
|---|---|
| W / S | drive forward / back (car mode) or up / down the screen (screen mode) |
| A / D | turn left / right (car mode) or drive left / right on the screen (screen mode) |
| M | switch between car and screen steering |
| Space | fire at the chosen power, every time the gun is cool |
| 1 / 2 / 3 | bullet power 1 / 2 / 3 |

`--pilot true` lets a scripted pilot press the keys (`--fire true` has it fire back); see the doc below. The gun and radar are automatic, so the attention goes on where to stand. The recording folder
(`manual-recordings/<stamp>-<opponent>/`) holds `truth.log.gz` (both robots' true state and every bullet, every
turn) and `hadur.log` (your key presses). [docs/manual-play.md](../docs/manual-play.md) says how a recording
becomes a movement setting for Hadur.
