package hadur117;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** A5, TMODE-65: the team jar's team file names the leader and four family members, at the solo robot's version. */
class HadurTeamFileTest {

    @Test
    @Tag("TMODE-65")
    @DisplayName("the team is the leader, one radar member and three Droids, all at the robot's version, which the team carries")
    void teamMatchesTheRobot() throws IOException {
        Properties robot = new Properties();
        try (InputStream in = Hadur.class.getResourceAsStream("/hadur117/Hadur.properties")) {
            robot.load(in);
        }
        String version = robot.getProperty("robot.version");
        Properties team = new Properties();
        try (Reader in = Files.newBufferedReader(Path.of("src/team/HadurTeam.team"), StandardCharsets.ISO_8859_1)) {
            team.load(in);
        }
        assertEquals(version, team.getProperty("team.version"));
        assertEquals(String.join(",", "hadur117.Hadur " + version, "hadur117.HadurB " + version,
            "hadur117.HadurDroidC " + version, "hadur117.HadurDroidD " + version, "hadur117.HadurDroidE " + version),
            team.getProperty("team.members"));
    }

    @Test
    @Tag("TMODE-65")
    @DisplayName("each member class has its properties at the robot's version, the Droids implement Droid, and the leader is first")
    void membersMatchTheRobot() throws Exception {
        Properties robot = new Properties();
        try (InputStream in = Hadur.class.getResourceAsStream("/hadur117/Hadur.properties")) {
            robot.load(in);
        }
        for (String m : new String[] {"HadurB", "HadurDroidC", "HadurDroidD", "HadurDroidE"}) {
            Properties p = new Properties();
            try (InputStream in = Hadur.class.getResourceAsStream("/hadur117/" + m + ".properties")) {
                assertTrue(in != null, m + ".properties");
                p.load(in);
            }
            assertEquals("hadur117." + m, p.getProperty("robot.classname"));
            assertEquals(robot.getProperty("robot.version"), p.getProperty("robot.version"), m);
            Class<?> c = Class.forName("hadur117." + m);
            assertEquals(Hadur.class, c.getSuperclass(), m);
            assertEquals(m.startsWith("HadurDroid"), robocode.Droid.class.isAssignableFrom(c), m);
        }
        assertTrue(!robocode.Droid.class.isAssignableFrom(Hadur.class), "the leader keeps its radar");
    }

    @Test
    @DisplayName("both jars are named for the robot's version: the pom's robot.release is robot.version")
    void jarsNamedForTheRobot() throws IOException {
        Properties robot = new Properties();
        try (InputStream in = Hadur.class.getResourceAsStream("/hadur117/Hadur.properties")) {
            robot.load(in);
        }
        String pom = Files.readString(Path.of("pom.xml"));
        Matcher m = Pattern.compile("<robot.release>([^<]+)</robot.release>").matcher(pom);
        assertTrue(m.find(), "the pom sets robot.release");
        assertEquals(robot.getProperty("robot.version"), m.group(1));
        assertTrue(pom.contains("<finalName>hadur117.Hadur_${robot.release}</finalName>"), "the solo jar's name");
        assertTrue(pom.contains("/hadur117.HadurTeam_${robot.release}.jar</outputFile>"), "the team jar's name");
    }
}
