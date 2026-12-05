package hadur117.manual;

import hadur.bench.LogHarvester;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import robocode.BattleResults;
import robocode.control.BattleSpecification;
import robocode.control.BattlefieldSpecification;
import robocode.control.RobocodeEngine;
import robocode.control.RobotSpecification;
import robocode.control.events.BattleAdaptor;
import robocode.control.events.BattleCompletedEvent;

/**
 * Opens the Robocode battle window with {@link hadur117.Manual} against one opponent, so a person
 * can drive by hand, and records the battle the way the bench does ({@code truth.log.gz} with both
 * robots' true state and every bullet, and {@code hadur.log} holding the {@code K} key lines).
 *
 * <pre>
 * --opponent NAME_OR_JAR   an opponent jar, or its name (e.g. abc.Shadow_3.83c) found under --jars
 * --jars DIR               where opponent jars live (default hadur-bench/opponents, where fetch-opponents puts them)
 * --manual-jar JAR         the Manual robot jar (default: the newest manual/target/hadur117.Manual_*-robot.jar)
 * --out DIR                where the recording goes (default manual-recordings/STAMP-opponent)
 * --rounds N               rounds (default 10)
 * --pilot true            let a scripted pilot press the keys instead of a person
 * --fire true             with --pilot, hold space so the robot fires back at its set power (default off)
 * --blind true            with --pilot, plan against each shot's head-on line, not its true heading
 * --tps N                  turns per second the window starts at (default 20, the engine's own is 30)
 * </pre>
 */
public final class ManualPlay {

    private ManualPlay() {}

    public static void main(String[] argv) throws Exception {
        Map<String, String> a = parse(argv);
        String opponent = a.get("opponent");
        if (opponent == null) {
            System.err.println("usage: ManualPlay --opponent NAME_OR_JAR [--jars DIR] [--rounds N] [--tps N]"
                + " [--out DIR] [--manual-jar JAR]");
            System.exit(2);
        }
        Path jars = Path.of(a.getOrDefault("jars", "hadur-bench/opponents"));
        Path oppJar = findOpponent(opponent, jars);
        Path manualJar = a.containsKey("manual-jar") ? Path.of(a.get("manual-jar")) : newestManualJar();
        String stamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS"));
        String oppName = oppJar.getFileName().toString().replaceFirst("\\.jar$", "");
        Path out = Path.of(a.getOrDefault("out", "manual-recordings/" + stamp + "-" + oppName));
        int rounds = Integer.parseInt(a.getOrDefault("rounds", "10"));
        int tps = Integer.parseInt(a.getOrDefault("tps", "20"));

        if (Files.exists(out.resolve("home"))) {
            System.err.println(out + " already holds a recording; pick another --out");
            System.exit(2);
        }
        Path home = out.resolve("home");
        Files.createDirectories(home.resolve("robots"));
        Files.createDirectories(home.resolve("config"));
        Files.copy(manualJar, home.resolve("robots").resolve(manualJar.getFileName().toString().replace("-robot.jar", ".jar")),
            StandardCopyOption.REPLACE_EXISTING);
        Files.copy(oppJar, home.resolve("robots").resolve(oppJar.getFileName()), StandardCopyOption.REPLACE_EXISTING);
        // The window starts at this speed; the slider in the window changes it during play.
        Files.writeString(home.resolve("config/robocode.properties"),
            "robocode.options.battle.desiredTPS=" + tps + "\n");

        RobocodeEngine.setLogMessagesEnabled(false);
        RobocodeEngine engine = new RobocodeEngine(home.toFile());
        RobotSpecification manual = null, theirs = null;
        for (RobotSpecification s : engine.getLocalRepository()) {
            if (s.getName().startsWith("hadur117.Manual")) manual = s;
            else if (theirs == null) theirs = s; // the home holds only these two jars
        }
        if (manual == null || theirs == null) {
            System.err.println("could not load both robots (manual=" + manual + ", opponent=" + theirs + ")");
            System.exit(3);
        }
        LogHarvester harvester = new LogHarvester(out, manual.getName() + " " + manual.getVersion(), true);
        engine.addBattleListener(harvester);
        BattleResults[] results = new BattleResults[2];
        engine.addBattleListener(new BattleAdaptor() {
            @Override
            public void onBattleCompleted(BattleCompletedEvent e) {
                BattleResults[] r = e.getSortedResults();
                System.arraycopy(r, 0, results, 0, Math.min(2, r.length));
            }
        });
        Pilot pilot = null;
        if ("true".equals(a.get("pilot"))) {
            pilot = new Pilot(manual.getName(), "true".equals(a.get("fire")), "true".equals(a.get("blind")));
            engine.addBattleListener(pilot);
        }
        engine.setVisible(true);
        System.out.println("Driving " + manual.getNameAndVersion() + " against " + theirs.getNameAndVersion()
            + " for " + rounds + " rounds. Click the battlefield, then use W A S D, space, 1 2 3 (M switches"
            + " between car and screen steering). Recording to " + out.toAbsolutePath());
        engine.runBattle(new BattleSpecification(rounds, new BattlefieldSpecification(800, 600),
            new RobotSpecification[] {manual, theirs}), true);
        if (pilot != null) pilot.release();
        harvester.awaitDrain(5000, 250);
        harvester.close();
        for (BattleResults r : results) {
            if (r != null) System.out.println(r.getTeamLeaderName() + " score " + r.getScore() + " firsts " + r.getFirsts());
        }
        engine.close();
        System.exit(0);
    }

    static Map<String, String> parse(String[] argv) {
        Map<String, String> m = new HashMap<>();
        for (int i = 0; i + 1 < argv.length; i += 2) {
            if (!argv[i].startsWith("--")) throw new IllegalArgumentException("expected --option, got " + argv[i]);
            m.put(argv[i].substring(2), argv[i + 1]);
        }
        return m;
    }

    /** A path to a jar, or a jar name found in the jars folder (with or without .jar). */
    static Path findOpponent(String opponent, Path jars) throws IOException {
        Path direct = Path.of(opponent);
        if (Files.isRegularFile(direct)) return direct;
        String stem = opponent.replaceFirst("\\.jar$", "");
        if (Files.isRegularFile(jars.resolve(stem + ".jar"))) return jars.resolve(stem + ".jar");
        List<Path> hits = new ArrayList<>();
        if (Files.isDirectory(jars)) {
            try (Stream<Path> s = Files.list(jars)) {
                s.filter(p -> p.getFileName().toString().startsWith(stem)
                    && p.getFileName().toString().endsWith(".jar")).sorted().forEach(hits::add);
            }
        }
        if (hits.isEmpty()) throw new IOException("no opponent jar for " + opponent + " in " + jars);
        return hits.get(hits.size() - 1);
    }

    private static Path newestManualJar() throws IOException {
        Path dir = Path.of("manual/target");
        try (Stream<Path> s = Files.isDirectory(dir) ? Files.list(dir) : Stream.<Path>empty()) {
            return s.filter(p -> p.getFileName().toString().matches("hadur117\\.Manual_.*-robot\\.jar"))
                .max((x, y) -> x.getFileName().toString().compareTo(y.getFileName().toString()))
                .orElseThrow(() -> new IOException("no manual/target/hadur117.Manual_*-robot.jar; run mvn -pl manual -am package"));
        }
    }
}
