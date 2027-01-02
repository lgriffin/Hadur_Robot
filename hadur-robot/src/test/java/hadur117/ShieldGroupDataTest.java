package hadur117;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.shieldmode.Knob;
import hadur117.core.shieldmode.OpponentConfig;
import hadur117.core.shieldmode.ShieldList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * GROUP-1: a group gives one settings line to a list of robots; a robot with a line of its own, and a robot in no
 * group, resolve to exactly the settings they have without groups.
 */
@Tag("GROUP-1")
class ShieldGroupDataTest {

    private static ShieldList list(String[] groupLines, String[] own) {
        List<String> lines = new ArrayList<>();
        for (String c : own) lines.add(ShieldList.CONFIG_PREFIX + " " + c);
        for (String c : groupLines) lines.add(ShieldList.CONFIG_PREFIX + " " + c);
        return ShieldList.parse(lines);
    }

    private static boolean same(OpponentConfig a, OpponentConfig b) {
        for (Knob k : Knob.values()) {
            if (a.has(k) != b.has(k)) return false;
            if (a.has(k) && a.get(k, 0.0) != b.get(k, 0.0)) return false;
        }
        return true;
    }

    private static ShieldGroupData.Group[] switchedOn() {
        ShieldGroupData.Group[] shipped = ShieldGroupData.groups();
        ShieldGroupData.Group[] on = new ShieldGroupData.Group[shipped.length];
        for (int i = 0; i < shipped.length; i++) {
            on[i] = new ShieldGroupData.Group(shipped[i].name, shipped[i].settings, true, shipped[i].members);
        }
        return on;
    }

    @Test
    @DisplayName("GROUP-1: every group ships on; a member with no line plays its group's settings, everyone else resolves to its own line")
    void shippedSwitches() {
        ShieldGroupData.Group[] groups = ShieldGroupData.groups();
        assertEquals("dodge-wide", groups[0].name);
        assertEquals("clear-losers", groups[1].name);
        assertEquals("wall-rule", groups[2].name);
        String[] own = ShieldTableData.configs();
        ShieldList withGroups = ShieldList.parse(Hadur.shieldListLines());
        ShieldList ownOnly = list(new String[0], own);
        int reached = 0;
        for (ShieldGroupData.Group g : groups) {
            assertTrue(g.on, g.name + " is on");
            OpponentConfig groupSettings = OpponentConfig.parse(g.settings);
            assertTrue(groupSettings.has(Knob.MOV_CROWD_COPY), "the group line carries the learned-copy switch");
            assertTrue(groupSettings.on(Knob.MOV_SEARCH, false), g.name + " carries the wall rule (pc-wall-rule, PR #3548)");
            for (String m : g.members) {
                if (ownOnly.configFor(m).isEmpty()) {
                    reached++;
                    assertTrue(same(groupSettings, withGroups.configFor(m)), m + " plays the group's settings");
                } else {
                    assertTrue(same(ownOnly.configFor(m), withGroups.configFor(m)), m + " keeps exactly its own line");
                }
            }
        }
        assertEquals(reached, ShieldGroupData.configLines().length, "one line a member with no line of its own");
    }

    @Test
    @DisplayName("GROUP-1: the dodge-wide group names 187 distinct robots, FretNano and every robot with a line of its own aside")
    void dodgeWideMembers() {
        ShieldGroupData.Group g = ShieldGroupData.groups()[0];
        assertEquals("dodge-wide", g.name);
        assertEquals(187, g.members.length, "the 199 of the pool less FretNano, the six pc-dodge-wide left out and the five the never-played read left out");
        for (String out : new String[] {"maribo.FollowFire", "am.Miedzix", "doka.Shinigami", "ender.EnderRobot", "pez.mini.ChironexFleckeri", "sul.Bicephal", "test.Fuzzer", "demetrix.nano.SledgeHammer", "blir.nano.Bruce", "pb.Oscillator", "hamilton.Hamilton"}) assertTrue(java.util.Arrays.stream(g.members).noneMatch(m -> m.startsWith(out + " ")), out + " is left out");
        Set<String> bare = new HashSet<>();
        for (String m : g.members) assertTrue(bare.add(m.substring(0, m.indexOf(' '))), m + " is named once");
        assertFalse(bare.contains("stelo.FretNano"), "FretNano is left out");
        OpponentConfig c = OpponentConfig.parse(g.settings);
        assertTrue(c != null, "the settings line parses whole");
        assertTrue(c.has(Knob.MOV_ENGINE) && c.has(Knob.GUN_SPAN) && c.has(Knob.MOV_SHAPE_FAR), "mover, span gun and shape reach");
    }

    @Test
    @DisplayName("GROUP-1: switched on, a member with no line gets its group's settings; a member with a line, and a robot outside every group, resolve to what they have today")
    void switchedOnLeavesOthersAlone() {
        String[] own = ShieldTableData.configs();
        ShieldGroupData.Group[] on = switchedOn();
        String[] groupLines = ShieldGroupData.configLines(on, own);
        ShieldList ownOnly = list(new String[0], own);
        ShieldList both = list(groupLines, own);
        Set<String> members = new HashSet<>();
        int given = 0;
        for (ShieldGroupData.Group g : on) {
            OpponentConfig groupSettings = OpponentConfig.parse(g.settings);
            for (String m : g.members) {
                if (!members.add(m.substring(0, m.indexOf(' ')))) continue;
                if (ownOnly.configFor(m).isEmpty()) {
                    given++;
                    assertTrue(same(groupSettings, both.configFor(m)), m + " plays its group's settings");
                } else {
                    assertTrue(same(ownOnly.configFor(m), both.configFor(m)), m + " keeps exactly its own line");
                }
            }
        }
        assertEquals(given, groupLines.length, "one line a member with no line of its own");
        // Every robot of the shipped table, member or not, and strangers: nothing outside the groups moves.
        List<String> others = new ArrayList<>(Arrays.asList("stelo.FretNano 1.1", "nobody.AtAll 1.0", "kc.mega.BeepBoop 2.0", "frst.Incognito 1.1",
            "tornyil.bottomup.BottomUp 1.05", "dam.MogBot 2.9", "cb.mega.RandomBot 1.0"));
        for (String c : own) others.add(c.substring(c.indexOf(' ') + 1));
        for (String name : others) {
            if (members.contains(name.substring(0, name.indexOf(' ')))) continue;
            assertTrue(same(ownOnly.configFor(name), both.configFor(name)), name + " is outside the groups and unchanged");
        }
        assertFalse(members.contains("stelo.FretNano"));
    }

    @Test
    @DisplayName("GROUP-1: the clear-losers group names 120 distinct robots, on, with the three the sweep and the six the card kept out left out")
    void clearLosersMembers() {
        ShieldGroupData.Group g = ShieldGroupData.groups()[1];
        assertEquals("clear-losers", g.name);
        assertTrue(g.on);
        assertEquals(120, g.members.length, "the 129 of pc-removal-sweep less BottomUp, MogBot, RandomBot, Saguaro (own line) and the five pc-dodge left out");
        Set<String> bare = new HashSet<>();
        for (String m : g.members) assertTrue(bare.add(m.substring(0, m.indexOf(' '))), m + " is named once");
        for (String out : new String[] {"tornyil.bottomup.BottomUp", "dam.MogBot", "cb.mega.RandomBot", "areb.Union", "bts.wiki.RipCurl", "nat.Samekh", "non.mega.NoName", "pez.mini2.Pugilist", "oog.mega.saguaro.Saguaro"}) assertFalse(bare.contains(out), out + " is left out");
        for (String m : ShieldGroupData.groups()[0].members) assertFalse(bare.contains(m.substring(0, m.indexOf(' '))), m + " is in one group only");
    }

    @Test
    @DisplayName("GROUP-1: the wall-rule group names 60 distinct robots with no line of their own, in no other group, with the three its card left out left out")
    void wallRuleMembers() {
        ShieldGroupData.Group g = ShieldGroupData.groups()[2];
        assertEquals("wall-rule", g.name);
        assertEquals(60, g.members.length, "the 64 of pc-wall-group (PR #3534) less NanoSatanMelee, RandomBot and AutoBot, and R0, which has the wall glide on a line of its own (PR #3601)");
        Set<String> bare = new HashSet<>();
        for (String m : g.members) assertTrue(bare.add(m.substring(0, m.indexOf(' '))), m + " is named once");
        for (String out : new String[] {"arthord.NanoSatanMelee", "cb.mega.RandomBot", "jcs.AutoBot", "satan.R0"}) assertFalse(bare.contains(out), out + " is left out");
        for (int i = 0; i < 2; i++) {
            for (String m : ShieldGroupData.groups()[i].members) assertFalse(bare.contains(m.substring(0, m.indexOf(' '))), m + " is in one group only");
        }
        ShieldList own = list(new String[0], ShieldTableData.configs());
        ShieldList shipped = ShieldList.parse(Hadur.shieldListLines());
        for (String m : g.members) {
            assertTrue(own.configFor(m).isEmpty(), m + " has no line of its own");
            assertTrue(shipped.configFor(m).on(Knob.MOV_SEARCH, false), m + " plays the wall rule");
        }
    }

    @Test
    @DisplayName("GROUP-1: a robot named in two groups takes the first, and a group that is off adds nothing")
    void firstGroupWinsAndOffAddsNothing() {
        String[] members = {"zz.One 1.0", "zz.Two 1.0"};
        ShieldGroupData.Group a = new ShieldGroupData.Group("a", "mov.dist=300", true, members);
        ShieldGroupData.Group b = new ShieldGroupData.Group("b", "mov.dist=400", true, new String[] {"zz.Two 1.0"});
        ShieldGroupData.Group off = new ShieldGroupData.Group("c", "mov.dist=500", false, new String[] {"zz.Three 1.0"});
        String[] lines = ShieldGroupData.configLines(new ShieldGroupData.Group[] {a, b, off}, new String[0]);
        assertEquals(Arrays.asList("mov.dist=300 zz.One 1.0", "mov.dist=300 zz.Two 1.0"), Arrays.asList(lines));
        String[] own = {"mov.dist=250 zz.One 1.0"};
        assertEquals(Arrays.asList("mov.dist=300 zz.Two 1.0"), Arrays.asList(ShieldGroupData.configLines(new ShieldGroupData.Group[] {a}, own)));
    }
}
