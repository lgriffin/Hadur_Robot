package hadur117;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.shieldmode.ShieldList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * SHIELD-5: Hadur's own shield list ships as a class of the robot jar, {@link ShieldListData},
 * because Robocode's sandbox denies a robot the read of a resource in its own jar (found by
 * the bench's smoke run). Whatever names are on it, every entry must be a robot name the core
 * can match, and the list holds the 14 robots the BENCH-11 probe (docs/bench/d5-probe.md) chose,
 * the 83 the 3.10 shield sweep (docs/bench/local/2026-10-08_shield-sweep.md) admitted and the 103
 * the 3.13 sweep of Nullstride's list admitted (SHIELD-13,
 * docs/bench/local/2026-10-12_plan90-pc-read.md).
 */
@Tag("SHIELD-5")
class ShieldListResourceTest {

    @Test
    @DisplayName("every entry is a comment, a blank or a robot name the core can match")
    void everyEntryParses() {
        List<String> lines = Arrays.asList(ShieldListData.lines());
        int robots = 0;
        for (String line : lines) {
            String t = line.trim();
            if (t.isEmpty() || t.startsWith("#")) continue;
            robots++;
            // "package.Class" or "package.Class version": a dotted class name, then at most a version.
            assertTrue(t.matches("[\\w$]+(\\.[\\w$]+)+( \\S+)?"), "not a robot name: " + t);
        }
        ShieldList list = ShieldList.parse(lines);
        assertEquals(robots, list.size(), "one list entry per robot entry");
        for (String line : lines) {
            String t = line.trim();
            if (!t.isEmpty() && !t.startsWith("#")) assertTrue(list.matches(t), t);
        }
    }

    @Test
    @DisplayName("the list holds the 14 robots of the D5 probe and nobody the probe lost against since")
    void listHoldsTheProbedRobots() {
        ShieldList list = ShieldList.parse(Arrays.asList(ShieldListData.lines()));
        // BENCH-126 (PR #376): Wolverine, Hikari and Melody moved to stop-and-go, off the list.
        // SHIELD-21 (pc-shield-still2, PR #515): 7 of BeepBoop's shield robots join with still plans.
        // pc-rival-confirm (PR #537): claire, TestNano and GlowBlowMelee join with still plans; DuelistMicroMkII and
        // Vanessa03 leave for their stop-and-go lines. pc-shield-audit (PR #697): Princess joins with still and exit off.
        // pc-ala-shield (PR #733): Ala joins with a still line. pc-shield-rescreen (PR #739): Saturn and OperatorZeze.
        // pc-still-field (PR #746): X2, Che and Aardvark. pc-shield-floor (PR #781): CassiusClay.
        // Seraphim leaves: its lines lost on 2.4.0 (docs/bench/local/2026-11-13_vr.md). pc-class-1 (PR #803): Eveimear. pc-class-2 (PR #806): Gouldingi.
        // pc-r31 (PR #817): Musashi. pc-locks (PR #843): GlowBlow, MostlyHarmless and DuelistMicro.
        // pc-shards (PR #840): BlackSwans, Manta, LostLion and AralR.
        // pc-locks round 6 (PR #890): Recrimpo. pc-locks round 8 (PR #905): Omicron, Sobieski and SmallDevil. pc-locks round 9 (PR #913): JayLexi. pc-locks round 10 (PR #922): ThnikkaBot.
        // pc-locks round 13 (PR #951): RedShift. pc-locks round 28 (PR #1057): RainbowBot leaves (surfed, +3.2).
        // pc-locks round 35 (PR #1095): YellowBird joins with SHIELD-33 tiny-shot waves. pc-locks round 39 (PR #1116): NeophytePRAL. pc-locks round 43 (PR #1156): Calypso.
        // pc-lines-zt (PR #3008): Dark joins with the crossing shield and the shield fire.
        // pc-new-form-screen2 (PR #3059): GoofyBot and LittleBlackBook join with the new form.
        // pc-new-form (PR #3052): MogBot, SpaceKees, PatrollerBot and PineappleBot join with the new form.
        // pc-new-form-screen (PR #3026): KurtBot 0.3, ForceMajeure 0.75 and Sanara 0.2 join with the new form.
        // pc-glide-3 (PR #3588): Exterminator leaves for the wall glide.
        assertEquals(14 + 83 + 103 + 49 + 16 + 11 - 3 + 7 + 3 - 2 + 3 - 3 + 1 + 1 + 2 + 3 + 1 - 1 + 1 + 1 + 1 + 3 + 4 + 1 + 3 + 1 + 1 + 1 - 1 + 1 + 1 + 1 + 1 + 4 + 4 + 2 + 2 + 1 - 1 + 1 + 3 + 4 + 2 + 1 - 2 - 1, list.size());
        for (String name : new String[] {
            "apv.test.Virus 0.6.1", "kcn.unnamed.Unnamed 1.21", "simonton.mega.SniperFrog 1.0.fix2",
            "vic.Locke 0.7.5.5", "cx.micro.Smoke 0.96", "dft.Virgin 1.25", "kid.Gladiator .7.2",
            "nkn.mini.Jskr0 0.1", "ej.ChocolateBar 1.1", "jam.micro.RaikoMicro 1.44",
            "ph.musketeer.Musketeer 0.6", "suh.micro.MirrorPM 1.00", "pez.gloom.GloomyDark 0.9.2",
            "reaper.Reaper 1.1"}) {
            assertTrue(list.matches(name), name);
        }
        for (String name : new String[] {
            // Hubris, RSK1 and ThroxBot lost to 3.12's shield and joined in 3.13 (SHIELD-13).
            "timmit.nano.TimCat 0.13", "gh.nano.Grofvuil 0.2", "sample.Fire", "suh.nano.OscillatorL 1.00"}) {
            assertTrue(!list.matches(name), name);
        }
    }

    @Test
    @DisplayName("the list holds the sweep's admitted robots and none of the robots shield mode lost to")
    void listHoldsTheSweptRobots() {
        ShieldList list = ShieldList.parse(Arrays.asList(ShieldListData.lines()));
        // The sweep's largest gains in each group: the #140 thirty, ranks 51-400, ranks 401-700.
        for (String name : new String[] {
            "dft.Cyanide 1.90", "cf.proto.Shiva 2.2", "simonton.beta.LifelongObsession 0.5.1",
            "simonton.mini.WeeksOnEnd 1.10.4", "pez.clean.Swiffer 0.2.9", "vuen.Fractal 0.55",
            "zen.Lindada 0.2"}) {
            assertTrue(list.matches(name), name);
        }
        // Robots whose interval lay below 0: shield mode costs points on them.
        for (String name : new String[] {
            // dz.Caedo 1.4 lost here and joined in 3.16 with SHIELD-16 (mode table v1).
            "sqTank.waveSurfing.LionWWSVMvoid 0.01", "suh.mega.WaveSurferGF 1.04",
            // rz.Artist 0.2 lost here and joined with still plans in pc-rival-near (PR #545).
            // rjw.RabidWombat 0.71 lost here and joined with shield part 2 (PR #256).
            "ratosh.Nobo 0.21", "dy.LevelOne 2.0"}) {
            assertTrue(!list.matches(name), name);
        }
        // An entry's version is the one it was benched on; it carries over to the next (SHIELD-26).
        assertTrue(list.matches("dft.Cyanide 1.91"));
    }

    @Test
    @Tag("SHIELD-13")
    @DisplayName("the list holds the 3.13 sweep's admitted robots, and none it left out")
    void listHoldsTheNullstrideSweep() {
        ShieldList list = ShieldList.parse(Arrays.asList(ShieldListData.lines()));
        // The largest gains of the 8-seed sweep, and robots 3.12's shield lost to that 3.13's wins.
        for (String name : new String[] {
            "davidalves.Phoenix 1.02", "kc.serpent.Hydra 0.21", "cjm.chalk.Chalk 2.6.Be",
            "wcsv.PowerHouse.PowerHouse 1.7e3", "pez.rumble.Ali 0.4.9", "css.Delitioner 0.11",
            "pedersen.Hubris 2.4", "rsk1.RSK1 4.0"}) {
            assertTrue(list.matches(name), name);
        }
        // Robots of Nullstride's list the sweep found worse or open with a small mean. BlackSwans joined later with a
        // still line (pc-shards, PR #840: +21.3 on 12 fresh PC seeds).
        for (String name : new String[] {
            "aaa.r.ScalarR 0.005h.053-noshield"}) {
            assertTrue(!list.matches(name), name);
        }
    }

    @Test
    @Tag("SHIELD-16")
    @DisplayName("the list holds mode table v1's 49 confirmed robots, and none the confirm dropped")
    void listHoldsModeTableV1() {
        ShieldList list = ShieldList.parse(Arrays.asList(ShieldListData.lines()));
        // The largest confirmed gains (PR #244), and Saguaro shield bots that lost to SHIELD-16 before.
        for (String name : new String[] {
            "slugzilla.ButtHead 2.0", "jk.micro.Cotillion 0.8",
            "ers.nano.gokdeniz.Gokdeniz 1.5b", "oog.micro.SavantMicro 1.1", "exauge.GateKeeper 1.1.121g",
            "dz.Caedo 1.4", "cuoq.Kakera 1.0"}) {
            assertTrue(list.matches(name), name);
        }
        // Seraphim 2.3.1 was confirmed here; its lines lost on 2.4.0 (-5.0 over 16 cloud seeds,
        // docs/bench/local/2026-11-13_vr.md) and left the tables.
        assertTrue(!list.matches("cs.s2.Seraphim 2.4.0"));
        // Locked on the first pick, dropped on the 8 fresh seeds of the confirm. TJ.Exupery 1.39 was
        // too, and joined with shield part 2's opening drive (PR #256). X2 joined later with a still line
        // (pc-still-field, PR #746).
        for (String name : new String[] {
            "ar.horizon.Horizon 1.2.2", "stelo.Spread 0.9"}) {
            assertTrue(!list.matches(name), name);
        }
    }

    @Test
    @Tag("SHIELD-17")
    @Tag("SHIELD-18")
    @DisplayName("shield parts 2 and 3 (PRs #256, #276): 16 + 11 list adds, 31 + 8 opening drives, 221 + 11 shipped aims")
    void listHoldsShieldPartTwo() {
        List<String> lines = new java.util.ArrayList<>(Arrays.asList(ShieldListData.lines()));
        for (String name : ShieldTableData.moves()) lines.add(ShieldList.MOVE_PREFIX + " " + name);
        for (String aim : ShieldTableData.aims()) lines.add(ShieldList.AIM_PREFIX + " " + aim);
        ShieldList list = ShieldList.parse(lines);
        for (String name : new String[] {"CharlieN.Omega.Omega 1.03", "SHAM.WOW 1.4", "voidious.micro.Jen 1.11"}) {
            assertTrue(list.matches(name), name);
        }
        // pc-shelf (PR #636): 6 more opening drives held on the confirm's fresh seeds. pc-locks round 2 (PR #845): 3 more.
        assertEquals(31 + 8 + 6 + 3 + 13 + 1 + 1 + 1 - 1 - 1 - 1, ShieldTableData.moves().length); // + pc-locks round 25 (PR #1036); RainbowBot left (round 28, PR #1057); FlowerBot left (pc-flower-pair, PR #2341); Exterminator left (pc-glide-3, PR #3588)
        for (String name : ShieldTableData.moves()) {
            assertTrue(list.moves(name) && list.matches(name), "an opening drive is for a shielded robot: " + name);
        }
        assertEquals(221 + 11 - 1 - 1 - 1 - 1, ShieldTableData.aims().length, "Seraphim's, RainbowBot's, FlowerBot's and Exterminator's aims left with their entries");
        for (String aim : ShieldTableData.aims()) {
            String name = aim.split(" ", 3)[2];
            assertTrue(list.aimFor(name) != null && list.matches(name), "a shipped aim is for a shielded robot: " + name);
        }
        assertTrue(!list.moves("dft.Cyanide 1.90") && list.aimFor("sample.Fire") == null);
    }

    @Test
    @Tag("POISON-2")
    @DisplayName("stop-and-go entries, mode table v2, pass 2 and the gap-to-2nd re-pick (PRs #263, #276, #376): 18 + 8 + 1 + 3 variant 1, 35 + 12 + 2 + 2 + 1 variant 2 (pc-rival-confirm, PR #537; pc-rival-near, PR #545)")
    void listHoldsModeTableV2() {
        List<String> lines = new java.util.ArrayList<>(Arrays.asList(ShieldListData.lines()));
        for (String name : ShieldTableData.stopGos()) lines.add(ShieldList.STOP_GO_PREFIX + " " + name);
        for (String name : ShieldTableData.stopGoShifts()) lines.add(ShieldList.STOP_GO_SHIFT_PREFIX + " " + name);
        ShieldList list = ShieldList.parse(lines);
        assertEquals(18 + 8 + 1 + 3 + 1 + 2, ShieldTableData.stopGos().length);
        // - 1: the 18 Nov line audit removed AntiRebel (interval wholly below 0 on 12 fresh seeds).
        // - 1: pc-locks round 42 (PR #1148) dropped serenityFire (line-drop held).
        assertEquals(35 + 12 + 2 + 2 + 1 + 3 + 4 - 1 - 1, ShieldTableData.stopGoShifts().length);
        assertEquals(18 + 8 + 1 + 3 + 1 + 2, new java.util.HashSet<>(Arrays.asList(ShieldTableData.stopGos())).size(), "no duplicates");
        assertEquals(35 + 12 + 2 + 2 + 1 + 3 + 4 - 1 - 1, new java.util.HashSet<>(Arrays.asList(ShieldTableData.stopGoShifts())).size(), "no duplicates");
        // DuelistMicroMkII (PR #263) and Vanessa03 (PR #276) were on both; pc-rival-confirm (PR #537) measured
        // them off the shield list, so stop-and-go now drives. The set stays as a guard.
        // pc-tailor-field (BENCH-197, PR #686) banked two stop-and-go picks on shielded robots as measured: they act
        // whenever the shield is not driving (Shiva +7.2 on the fresh-seed confirm).
        java.util.Set<String> tailored = java.util.Set.of("cf.proto.Shiva 2.2", "wompi.Numbat 1.9", "bvh.mini.Mjolnir 0.3", "ry.LightningBug 1.0",
            "aw.Gilgalad 1.99.5c", "stelo.MatchupMini 1.1", "stelo.MatchupAGF 1.1");
        java.util.Set<String> both = java.util.Set.of("davidalves.net.DuelistMicroMkII 1.1", "rcb.Vanessa03 0");
        for (String name : ShieldTableData.stopGos()) {
            assertEquals(1, list.stopGo(name), name);
            assertTrue(!list.matches(name) || both.contains(name) || tailored.contains(name), "a stop-and-go robot is not shielded: " + name);
        }
        for (String name : ShieldTableData.stopGoShifts()) {
            assertEquals(2, list.stopGo(name), name);
            assertTrue(!list.matches(name) || both.contains(name) || tailored.contains(name), "a stop-and-go robot is not shielded: " + name);
        }
        assertEquals(0, list.stopGo("dft.Cyanide 1.90"));
        // pc-rival-confirm (PR #537): these two were measured off the shield list, so stop-and-go drives.
        for (String name : both) {
            assertTrue(!list.matches(name), name + " is off the shield list");
            assertEquals(1, list.stopGo(name), name);
        }
        // and three joined it with still lines.
        for (String name : new String[] {"fm.claire 1.7", "projectx.TestNano 1.0", "rz.GlowBlowMelee 1.4"}) {
            assertTrue(list.matches(name), name + " is shielded");
        }
        // pc-rival-near (PR #545): three left the list for stop-and-go, three joined it with still lines.
        for (String name : new String[] {"EE.LittleBig 1.0", "theo.Hydrogen 2.1r", "wiki.Wolverine 2.1"}) {
            assertTrue(!list.matches(name), name + " is off the shield list");
            assertEquals(1, list.stopGo(name), name);
        }
        for (String name : new String[] {"dmp.micro.Aurora 1.41", "rz.Artist 0.2", "sL300.Mozart life"}) {
            assertTrue(list.matches(name), name + " is shielded");
        }
        assertEquals(2, list.stopGo("divineomega.DivineBot 1.9.5"));
    }

    @Test
    @DisplayName("the robot never reads a resource of its own jar: Robocode's sandbox kills it for that")
    void noResourceReads() throws java.io.IOException {
        java.nio.file.Path src = java.nio.file.Path.of("src/main/java/hadur117/Hadur.java");
        String text = java.nio.file.Files.readString(src);
        assertTrue(!text.contains("getResourceAsStream") && !text.contains("getResource("),
            "Robocode denies the robot a read of its own jar");
    }

    @Test
    @Tag("SHIELD-21")
    @DisplayName("the 17 still picks of pc-shield-still2 carry shield-still lines, and the 7 from BeepBoop's list are shielded")
    void stillPicks() {
        java.util.List<String> lines = new java.util.ArrayList<>(Arrays.asList(ShieldListData.lines()));
        for (String n : ShieldTableData.stills()) lines.add(ShieldList.STILL_PREFIX + " " + n);
        ShieldList list = ShieldList.parse(lines);
        // pc-rival-confirm (PR #537): 9 more, 5 of them with exit off. pc-rival-near (PR #545): 5 more, 2 with
        // exit off; Hydrogen's line goes, since it left the list for stop-and-go and a still line reads only shielded.
        // pc-shelf (PR #636): Entangled. pc-shield-audit (PR #697): Princess, with exit off.
        // pc-ala-shield (PR #733): Ala. pc-shield-rescreen (PR #739): Saturn and OperatorZeze.
        // pc-still-field (PR #746): X2, Che and Aardvark. pc-shield-floor (PR #781): CassiusClay. pc-class-1 (PR #803): Eveimear. pc-class-2 (PR #806): Gouldingi. pc-r31 (PR #817): Musashi.
        // pc-locks (PR #843): GlowBlow, MostlyHarmless, DuelistMicro and Devil. pc-shards (PR #840): BlackSwans, Manta, LostLion, AralR.
        // pc-locks round 42 (PR #1148): Firebird. pc-locks round 47 (PR #1181): NekoNinja. pc-locks round 48 (PR #1193): Frankie.
        assertEquals(17 + 9 + 5 - 1 + 1 + 1 + 1 + 2 + 3 + 1 + 1 + 1 + 1 + 4 + 4 + 1 + 1 + 1 + 1 + 1, ShieldTableData.stills().length);
        assertTrue(list.matches("lechu.Ala 0.0.4") && list.still("lechu.Ala 0.0.4"));
        assertTrue(list.matches("cx.Princess 1.0") && Arrays.asList(ShieldTableData.exitOffs()).contains("cx.Princess 1.0"));
        for (String n : ShieldTableData.stills()) {
            assertTrue(list.matches(n), n + " is shielded");
            assertTrue(list.still(n), n + " plans still");
        }
        // 3.13's sweep found Hydrogen worse to shield with the step and the still plans won it (+13.9 points);
        // pc-rival-near (PR #545) found stop-and-go better still (+5.6 PC, +10.3 cloud), so it left the list.
        assertTrue(!list.still("theo.Hydrogen 2.1r"));
        assertTrue(!list.still("rsk1.RSK1 4.0"), "RSK1 lost with the still plans (-7.7)");
    }

    @Test
    @Tag("SKEY-2")
    @DisplayName("the 175 surf keys of pc-surf-key (BENCH-160) all parse, one robot each")
    void surfKeysShip() {
        java.util.List<String> lines = new java.util.ArrayList<>();
        for (String key : ShieldTableData.surfKeys()) lines.add(ShieldList.SURF_KEY_PREFIX + " " + key);
        ShieldList list = ShieldList.parse(lines);
        assertEquals(176, ShieldTableData.surfKeys().length);
        for (String key : ShieldTableData.surfKeys()) {
            String name = key.split(" ", ShieldList.SURF_KEY_VALUES + 1)[ShieldList.SURF_KEY_VALUES];
            double[] k = list.surfKeyFor(name);
            assertTrue(k != null && k.length == ShieldList.SURF_KEY_VALUES, name + " has a key");
            for (double v : k) assertTrue(v > 0 && v <= 8, name + " multipliers in the fit's range");
        }
        assertTrue(list.surfKeyFor("voidious.Diamond 1.8.22") != null);
        assertTrue(list.surfKeyFor("jk.mega.DrussGT 3.1.7") == null, "robots off the panel keep master's weights");
    }

    @Test
    @Tag("MOVE-32")
    @DisplayName("the two pc-flat-on picks carry flat-on lines and are not shielded")
    void flatOnPicks() {
        java.util.List<String> lines = new java.util.ArrayList<>(Arrays.asList(ShieldListData.lines()));
        for (String n : ShieldTableData.flatOns()) lines.add(ShieldList.FLAT_ON_PREFIX + " " + n);
        ShieldList list = ShieldList.parse(lines);
        assertEquals(2 + 4 + 2 + 1 + 1, ShieldTableData.flatOns().length, "pc-flat-on, pc-tailor-field (BENCH-197), pc-tailor-near (BENCH-207), pc-r31 (BENCH-244) and pc-locks74 (BENCH-403) picks");
        for (String n : ShieldTableData.flatOns()) {
            assertTrue(list.flatOn(n), n + " surfs with the flatteners on");
            // pc-tailor-field (BENCH-197) banked two flat-on picks on shielded robots, acting when the shield is not driving.
            assertTrue(!list.matches(n) || java.util.Set.of("apv.NanoLauLectrikTheCannibal 1.1", "nz.jdc.micro.HedgehogP 1.2").contains(n),
                n + " is surfed, not shielded");
        }
        assertTrue(!list.flatOn("lxx.Tomcat 3.68"), "Tomcat lost on the confirm (-3.9)");
    }
    @Test
    @Tag("MIR-2")
    @DisplayName("the 3 pc-mirror-off picks carry mirror-off lines and no other robot does")
    void mirrorOffPicks() {
        assertEquals(java.util.Set.of("janm.Jammy 1.0", "suh.nano.MirrorH 1.01", "suh.nano.MirrorL 1.00"),
            java.util.Set.of(ShieldTableData.mirrorOffs()), "MIR-2 lines held by pc-mirror-off (BENCH-224, PR #750)");
    }

    @Test
    @Tag("SHIELD-25")
    @DisplayName("CassiusClay, the one pc-shield-floor pick, is shielded with a still line and the 0.4 floor; no other robot is floored")
    void shieldFloorPick() {
        assertEquals(java.util.Set.of("pez.rumble.CassiusClay 2rho.02no"), java.util.Set.of(ShieldTableData.shieldFloors()),
            "SHIELD-25 line held by pc-shield-floor (BENCH-235, PR #781)");
        assertTrue(Arrays.asList(ShieldTableData.stills()).contains("pez.rumble.CassiusClay 2rho.02no"));
        assertTrue(Arrays.asList(ShieldListData.lines()).contains("pez.rumble.CassiusClay 2rho.02no"));
    }

    @Test
    @Tag("POW-18")
    @DisplayName("the 7 pc-power-cap picks and pc-lines' JKHydra carry power-cap lines (six at 0.2, plus IWillFireNoBullet at 0.2 from round 46, two at 0.5, plus Saguaro at 0.5 from round 38) and no other robot does")
    void powerCapPicks() {
        assertEquals(java.util.Set.of("rsalesc.roborio.Roborio 1.2.4", "cb.fire.Firestarter 2.0f", "aw.Gilgalad 1.99.5c",
            "catcat20.Rabbit 0.001", "cb.Domogled 1.2", "jkong.JKHydra 1.4", "eem.IWillFireNoBullet v2.4"), java.util.Set.of(ShieldTableData.powerCaps()),
            "POW-18 0.2 caps held by pc-power-cap (BENCH-236, PR #784), pc-lines (BENCH-238, PR #798) and pc-locks round 46 (PR #1173)");
        assertEquals(java.util.Set.of("suh.mega.WaveSurferPG 1.06", "stelo.MatchupAGF 1.1", "oog.mega.saguaro.Saguaro 1.1.4"),
            java.util.Set.of(ShieldTableData.powerCapHalves()), "POW-18 0.5 caps held by pc-power-cap (BENCH-236, PR #784) and pc-locks round 38 (PR #1113)");
    }

    @Test
    @Tag("POW-17")
    @DisplayName("the 8 pc-race-power picks carry race-power lines and no other robot does")
    void racePowerPicks() {
        java.util.List<String> lines = new java.util.ArrayList<>(Arrays.asList(ShieldListData.lines()));
        for (String n : ShieldTableData.racePowers()) lines.add(ShieldList.RACE_POWER_PREFIX + " " + n);
        ShieldList list = ShieldList.parse(lines);
        assertEquals(8 + 1 + 2 + 1 + 1 + 1 + 4 + 1 + 1 + 7 + 2 + 1 + 1, ShieldTableData.racePowers().length, "pc-race-power (BENCH-206, PR #695) confirm picks and pc-r31 (BENCH-244, PR #817) and pc-locks rounds 3 (PR #860), 6 (PR #890), 8 (PR #905), 10 (PR #922), 11 (PR #929), 25 (PR #1036), 27 (PR #1050), 37 (PR #1109), 38 (PR #1113) and 39 (PR #1116), and pc-nv21 (PR #2913)");
        for (String n : ShieldTableData.racePowers()) assertTrue(list.racePower(n), n);
        assertTrue(!list.racePower("jk.mega.DrussGT 3.1.20"), "a robot whose race-power arms all failed");
    }

    @Test
    @Tag("RAM-11")
    @DisplayName("RAM-11: ram-circ lines parse per opponent; the shipped table names the rammers its PC cards locked")
    void ramCircLines() {
        assertEquals(3 + 1, ShieldTableData.ramCircs().length, "pc-ram11 (BENCH-248, PR #827) and pc-ram11b (BENCH-249, PR #828)");
        java.util.List<String> lines = new java.util.ArrayList<>();
        for (String n : ShieldTableData.ramCircs()) lines.add(ShieldList.RAM_CIRC_PREFIX + " " + n);
        ShieldList list = ShieldList.parse(lines);
        for (String n : ShieldTableData.ramCircs()) assertTrue(list.ramCirc(n), n);
        assertTrue(!list.ramCirc("EH.Bolt 0.1"), "a robot with no ram-circ line");
    }

    @Test
    @Tag("CONF-1")
    @DisplayName("CONF-1: the shipped config table holds exactly the lines the reference-machine cards locked, card by card")
    void shippedConfigs() {
        assertEquals(415, ShieldTableData.configs().length, "pc-locks round 49 (BENCH-316, PR #1224): doka.Test and Robbo; round 50 (BENCH-319, PR #1227): Recrimpo; round 55 (BENCH-334, PR #1270): MatchupMicro, LightningBug, Mjolnir and Snow; round 56 (BENCH-336, PR #1271): Gilgalad, MatchupMini, MatchupAGF and Yuugao; round 57 (BENCH-342, PR #1285): Quest, Blade, MoojukNano, botM and Spark; rounds 58 to 60 (BENCH-344, 346, 350; PRs #1299, #1300, #1302): BaronTrozo, Crisis, Centaur and MagicD3; round 61 (BENCH-351, PR #1310): CopyKat, Speusippus and Knight; round 62 (BENCH-352, PR #1312): sixteen small robots, reversal-timed aim prior; round 63 (BENCH-354, PR #1317): MiniNeural; round 64 (BENCH-359, PR #1324): RamTrackSurfer; round 65 (BENCH-371, PR #1381): Phoenix and Kakera; round 66 (BENCH-372, PR #1354): Holden; rounds 67 to 69 (PRs #1405, #1407, #1408): DuelistMicro, Bakko, Grande, Exterminator, Mako, ButtHead and PaulV3; pc-cigaret (PR #1406): CigaretBH and Cigaret; round 70 (PR #1411): Avipes, Calypso, Rabbit2 and LENIN; round 71 (PR #1414): twelve more shield-listed robots with the crossing shield; pc-ghost (PR #1420): the wall-bump drive on BeepBoop 2.0; pc-peak-k (PRs #1546, #1547): gun.peak-k=5 on DrussGT and Incognito; pc-peak-k7 (PR #1579): gun.peak-k=7 on Dookious and ScalarR; pc-locks round 76 (PR #1583): mov.head-on=1 on Ares; pc-ram-rule (PR #1601): the timed charger escape on six chargers; pc-peak-k-pulsar (PR #1610): gun.peak-k=5 on PulsarMax; pc-ramrod (PR #1631): the timed charger escape on RamRod; pc-nanodeath (PR #1640): the same rule to 250 px on NanoDeath; pc-sabreur (PR #1695): the same rule on Sabreur and SabreuseNano; pc-cover-pk (PR #1729): cover with the peak pick on Raven and Tomcat; pc-locks78 (PR #1731): the shield aim bail on Toad; pc-locks79 (PR #1757): the late-shot step on Cigaret; pc-cover-tinypk (PR #1760): tiny-shot cover with the peak pick on Knight; pc-nearmiss (PR #1832): cover with the peak pick on Nene and Pris, tiny-shot cover on Saguaro; pc-cover-rob (PR #1845): the peak pick alone on Roborio; pc-cover and pc-cover-b (PRs #1627, #1657): gun.cover=3 with gun.cover-keep=0.5 on ScalarR, DrussGT, JKHydra and Diamond; REF-1: mov.ref=1 on fifteen chargers and seven learners; pc-pool-rebuild (PR #2110): the reference aim pair on 88 more pool learners, five of them over an earlier mov.ref=1 line; pc-gun-pass (PR #2090): gun.pass=1 on AdvancedEFD, Boque, Foilist, HadMatter and WaveSurferPG, and on the Incognito line; pc-transplant-2 (PR #2115): mov.ref=1 on sixteen more robots where the reference mover under our gun held; pc-inc-cap (PR #2125): pow.cap=0.1 on Incognito; pc-fire-late2 (PR #2226): shd.fire-late=2 on Yuugao and DuelistMicro; pc-locks91 (PR #2236): the ported bullet power on JKHydra; pc-lines85 (PR #2239): the aim pair on Solveit, Pasta, MirrorMicro and Mer; pc-lines97 (PR #2242): the aim pair on seven robots scoring 95 to 97; pc-lines85b and pc-lines97b (PRs #2244, #2248): the aim pair laid over the existing lines of sixteen robots; pc-lines98 (PR #2252) and pc-pair4 (PR #2254): the aim pair on seven robots scoring 97 to 98 and on Wodan; pc-lines-c (PR #2259): a reference line on six robots; pc-lines-d (PR #2272): the aim pair on three robots; pc-lines-e (PR #2278): the aim pair on five robots; pc-lines-g (PR #2288): the aim pair on three robots at 97 to 98; pc-lines-f (PR #2299): the aim pair on five robots at 95 to 98; pc-x2-yield (PR #2300): the yield pair on X2; pc-lines-h (PR #2307): the aim pair on eight mover-only robots; pc-lines-i (PR #2310): power and gun lines on Parakeet, MirrorMicro and ManuelGallegus; pc-preaim (PR #2312): shield pre-aim on GrubbmGrb; pc-lines-j, k, l (PRs #2326 to #2328): ported power on Ogi, PhoenixOS and AdvancedEFD, the aim pair on Dookious; pc-lines-m (PR #2331): ported power on Tahoe; pc-squirrel-idle (PR #2329): shield fire on the idle path on Squirrel; pc-fire-idle2 (PR #2343): idle-path shield fire on Cigaret; pc-flower-pair (PR #2341): the aim pair on FlowerBot, off the shield list; pc-lines-n (PR #2347): ported power on Neuromancer and the 0.1 cap on DrussGT; pc-lines-p (PR #2420): ported power over the pair on FlowerBot; pc-lines-q (PR #2432): the pair with ported power on six robots; pc-lines-r (PR #2436): the same on six more; pc-lines-s (PR #2446): the same on five more; pc-lines-t (PR #2494): the same on five more; pc-lines-u (PR #2502): the same on five more; pc-lines-v (PR #2504): on two more; pc-lines-w (PR #2507): on twelve more; pc-lines-x (PR #2512): on thirteen more; pc-lines-y (PR #2514): on fourteen more; pc-lines-z (PR #2517): on eight more; pc-lines-za (PR #2521): on six more; pc-grande (PR #2526): the aim pair on Grande 1.8; pc-lines2-a (PR #2524): the pair with ported power on six robots at 99.5 and above; DumDum 1.7: the reference pair off (cloud lock; its PC card is pending); pc-lines-zc to pc-lines-zf (PRs #2590, #2592, #2594, #2596): on eight more; pc-lines3-a (PR #2588): the same on LittleBlackBook; pc-yield-dh (PR #2649): the close yield at 90 / 160 px on DarkHallow; pc-pair-bs (PR #2674): the aim pair on BlackSwans; pc-lines-zh (PR #2701): the aim pair on PineappleBot; pc-late-aim (PR #2704): the late-shot aim on Musashi; pc-lines-zb (PR #2706): the pair with ported power on five robots; pc-lines-zg (PR #2713): the aim pair alone on Rabbit and JakeTheTestingRobot; pc-lines-zi (PR #2719): the pair with ported power on PokerFace; pc-dd17-cap (PR #2732): the 0.5 power cap on DumDum; pc-late-exit-bh (PR #2770): the late exit on CigaretBH; pc-lines-zn (PR #2791): the pair with ported power on GoofyBot; pc-lines-zk (PR #2827): the same on TimVA; pc-lines-zl (PR #2832): the shipped starting set on PokerFace; pc-lines-zm (PR #2834): the aim pair with the ported power on Sparse, SavantWS and Beta_2_0; pc-lines-zo (PR #2876): the same on Aspid; pc-lines-zp (PR #2890): the same on Whiskey and NoName; pc-lines-zq (PR #2922): the same on ChipmunkDuelist; pc-lines-zt (PR #3008): the idle aim on Claudius and the crossing shield on Dark; pc-room (PR #3006): the flattened aim key on Cinnamon and Swim; pc-new-form-screen (PR #3026): the new form on KurtBot, ForceMajeure and Sanara; pc-lines-zu (PR #3037): the flattened aim key on Vlad, MannyPacquiao Delta2, Kabuto and EscherichiaColi; pc-lines-zs (PR #3044): the reverse prior on Smilee, AceSurf, Refrigerator, UberBot, UnterBot, Bugstard and Zealot; pc-new-form (PR #3052): the new form on MogBot, SpaceKees, PatrollerBot and PineappleBot, the close shot and long stay on PointInLineRRAL 1.0.0 and Yoda, the crossing shield on Aurora, GlowBlowMelee, MatchupWS and ChumbaMini; pc-shield-yield (PR #3053): the step-aside pair on Mjolnir (with the lean switch) and Recrimpo; pc-three-fire (PR #3056): the crossing shield on Princess; pc-new-form-screen2 (PR #3059): the new form on GoofyBot and LittleBlackBook; pc-late-exit-cg (PR #3061): the late exit on Cigaret 1.31; pc-lines-zv (PR #3113): the aim pair on Weak, the pair with ported power on GrubbmThree and Gadsky, the reverse prior on ManOwaR; pc-inc-lift (PR #3118): the cap lifted at a 20-point lead on Incognito; pc-lines-zy (PR #3135): the stop-and-go go length on Geomancy, PulsarMax, RaikoMX and Epeeist; pc-lines-zz (PR #3140): stop-and-go with the drawn go length on Lechu; pc-yield-open (PR #3146): the close yield at 90 / 160 px on Saturn, WeekendObsession_S, BlackDestroyer and Virgin; pc-yield-close (PR #3157): the same on FhqwhgadsMicro, TormentedAngel, Archer, Prestige and Krabby; pc-removal-lines (PR #3205): our own shield with the crossing shield on FlowerBot, the reverse prior on md.Pasta; pc-counter-moves (PR #3284): go-to surfing on PinkPanther, the visit view on Wavelet and Seraphim, the second cruise speed with the visit view on Nene, Wintermute, Midboss and WaveSerpent; pc-span-aim (BENCH-657, PR #3298): the span gun (gun.span=1) on FoilistMC, Knight and RougeDC; pc-pair (BENCH-660, PR #3318): the danger crowd with the reference table and the span gun on fourteen robots; pc-dodge (BENCH-661, PR #3363): the path mover on twenty-two robots, four of them in place of their earlier line; pc-charge (BENCH-666, PR #3399): the near drive on thirteen chargers, over their earlier lines; pc-strong (BENCH-664, PR #3422): the path mover or the danger crowd with the reference table on fourteen strong robots; TripHammer removal: the span gun on eleven robots that fired the removed gun; pc-holders (BENCH-668, PR #3510): the path mover with the reference table on Neuromancer, DrussGT and Shera; pc-glide and pc-glide-2 (BENCH-673, 674, PRs #3514, #3516): the wall glide on fifty-eight robots; pc-older-surf (BENCH-670, PR #3517): the path mover with the wall rule on twelve robots; pc-lines-jan1 (BENCH-677, PR #3540): one-tick stop-and-go on HadMatter and the path mover with the wall rule on HedgehogP; pc-glide-wall (BENCH-678, PR #3544): the wall glide leaving its wall for a safer one on thirty-two robots; pc-wall-rule (BENCH-669, PR #3548): the wall rule over the lines of thirty-two path-mover robots, the group robots having it in their group's line; pc-touch (BENCH-684, PR #3583): the wall glide on GeneralPatton 1.54 and on BeepBoop 2.0, one line in place of its two; pc-glide-3 (BENCH-687, PR #3588): the wall glide with the choice of wall on five more robots and JKHydra's power cap lifted; pc-open-lines (BENCH-681, PR #3601): the wall glide with the choice of wall on ten more robots and the path mover with the wall rule on MailManX");
        java.util.List<String> lines = new java.util.ArrayList<>();
        for (String c : ShieldTableData.configs()) lines.add(ShieldList.CONFIG_PREFIX + " " + c);
        ShieldList list = ShieldList.parse(lines);
        assertNotSame(hadur117.core.shieldmode.OpponentConfig.NONE, list.configFor("doka.Test 1.0"), "doka.Test line parses whole");
        assertNotSame(hadur117.core.shieldmode.OpponentConfig.NONE, list.configFor("krzysiek.robbo2.Robbo 1.0.0"), "Robbo line parses whole");
        assertNotSame(hadur117.core.shieldmode.OpponentConfig.NONE, list.configFor("tango.Recrimpo 2.51"), "Recrimpo line parses whole");
        // pc-removal-lines (PR #3205): Pasta gets reverse prior 8 and is not shield-listed.
        // pc-glide-2 (PR #3516) and pc-glide-3 (PR #3588): FlowerBot, Toad and Exterminator left the shield list for the wall glide, which a listed robot never plays.
        for (String left : java.util.List.of("deo.FlowerBot 1.0", "florent.test.Toad 0.14t", "tw.Exterminator 1.0")) {
            assertTrue(!ShieldList.parse(Arrays.asList(ShieldListData.lines())).matches(left), left + " is off the shield list");
            assertTrue(list.configFor(left).on(hadur117.core.shieldmode.Knob.MOV_GLIDE, false), left + " plays the wall glide");
        }
        // pc-glide-wall (PR #3544): the switch lies over the robot's glide line and changes nothing else in it.
        int choosing = 0;
        for (String c : ShieldTableData.configs()) {
            if (!c.startsWith("mov.glide-wall=80 ")) continue;
            String name = c.substring(c.indexOf(' ') + 1);
            choosing++;
            assertEquals(80.0, list.configFor(name).get(hadur117.core.shieldmode.Knob.MOV_GLIDE_WALL, 0.0), 1e-9, name);
            assertTrue(list.configFor(name).on(hadur117.core.shieldmode.Knob.MOV_GLIDE, false) && list.configFor(name).on(hadur117.core.shieldmode.Knob.MOV_SEARCH, false), name + " keeps its glide line");
        }
        assertEquals(32, choosing, "the robots that held on the card");
        for (String kept : java.util.List.of("nn.PokerFace 1.9.1", "cz.libors.Ogi v1", "cx.Lacrimas 1.36", "florent.test.Toad 0.14t", "lrem.micro.FalseProphet Alpha")) {
            assertTrue(list.configFor(kept).on(hadur117.core.shieldmode.Knob.MOV_GLIDE, false) && !list.configFor(kept).on(hadur117.core.shieldmode.Knob.MOV_GLIDE_WALL, false), kept + " did not hold and keeps the plain glide");
        }
        // pc-wall-rule (PR #3548): every robot on the path mover plays the wall rule but Shera, which its card left alone, and HadMatter, whose stop-and-go keeps the mover out.
        int ruled = 0;
        for (String c : ShieldTableData.configs()) {
            String name = c.substring(c.indexOf(' ') + 1);
            hadur117.core.shieldmode.OpponentConfig got = list.configFor(name);
            if (c.startsWith("mov.search=1 ")) {
                ruled++;
                assertEquals(2.0, got.get(hadur117.core.shieldmode.Knob.MOV_ENGINE, 0.0), 1e-9, name + " keeps the path mover");
            }
            if (got.get(hadur117.core.shieldmode.Knob.MOV_ENGINE, 0.0) != 2.0) continue;
            boolean out = name.equals("ara.Shera 0.88") || name.equals("hope.mad.HadMatter .varBullSF");
            assertEquals(!out, got.on(hadur117.core.shieldmode.Knob.MOV_SEARCH, false), name + " and the wall rule");
        }
        assertEquals(32, ruled, "the path-mover robots with a line of their own");
        assertEquals(8.0, list.configFor("md.Pasta 1.1").get(hadur117.core.shieldmode.Knob.MOV_REV_PRIOR, 0.0), 1e-9, "Pasta plays reverse prior 8");
        assertTrue(!list.configFor("md.Pasta 1.1").on(hadur117.core.shieldmode.Knob.SHD_CROSS, false), "Pasta does not play the crossing shield");
        assertTrue(!list.configFor("deo.FlowerBot 1.0").on(hadur117.core.shieldmode.Knob.MOV_REV_PRIOR, false), "FlowerBot does not play reverse prior");
        // pc-touch (PR #3583): the wall glide with the choice of wall, every other group setting kept; GHOST-1's wall-bump drive is on for no robot the table names.
        for (String touch : java.util.List.of("kc.mega.BeepBoop 2.0", "pl.Patton.GeneralPatton 1.54")) {
            hadur117.core.shieldmode.OpponentConfig got = list.configFor(touch);
            assertTrue(got.on(hadur117.core.shieldmode.Knob.MOV_GLIDE, false) && got.on(hadur117.core.shieldmode.Knob.MOV_SEARCH, false), touch + " plays the wall glide");
            assertEquals(80.0, got.get(hadur117.core.shieldmode.Knob.MOV_GLIDE_WALL, 0.0), 1e-9, touch);
        }
        // pc-glide-3 (PR #3588): the same glide on five more robots; JKHydra's 0.2 power cap is lifted to full power.
        // pc-open-lines (PR #3601): the glide's choice of wall at the setting read on each robot, every other group setting kept; MailManX takes the path mover alone.
        java.util.Map<String, Double> wallFrom = new java.util.TreeMap<>();
        for (String n : java.util.List.of("cb.Domogled 1.2", "cb.fire.Firestarter 2.0f", "rh.Intra 2.1DomoKN", "wiki.WaveRammer 1.0", "jp.Perpy 16.0")) wallFrom.put(n, 50.0);
        for (String n : java.util.List.of("infovk.s_schwarzm16.silverbird 1.0", "cw.megas.Polar 3.2", "satan.R0 0.2", "oog.micro.Maui 1.2")) wallFrom.put(n, 80.0);
        wallFrom.put("md.November 1.0", 150.0);
        wallFrom.put("kjc.MailManX 2.0", 0.0);
        for (var w : wallFrom.entrySet()) {
            hadur117.core.shieldmode.OpponentConfig got = list.configFor(w.getKey());
            assertEquals(w.getValue() > 0, got.on(hadur117.core.shieldmode.Knob.MOV_GLIDE, false), w.getKey() + " on the wall glide");
            assertEquals(w.getValue(), got.get(hadur117.core.shieldmode.Knob.MOV_GLIDE_WALL, 0.0), 1e-9, w.getKey());
            assertEquals(2.0, got.get(hadur117.core.shieldmode.Knob.MOV_ENGINE, 0.0), 1e-9, w.getKey() + " on the path mover");
            assertEquals(3.0, got.get(hadur117.core.shieldmode.Knob.GUN_SPAN, 0.0), 1e-9, w.getKey() + " fires the span gun");
            assertTrue(got.on(hadur117.core.shieldmode.Knob.MOV_SEARCH, false) && got.get(hadur117.core.shieldmode.Knob.MOV_CROWD_COPY, 0.0) == 4.0, w.getKey() + " keeps the group's settings");
        }
        for (String slide : java.util.List.of("rsalesc.mega.Knight 0.6.28", "jk.melee.Neuromancer 7.12", "whind.Wisdom 0.5.1", "jk.precise.Wintermute 0.8", "tw.Exterminator 1.0")) {
            hadur117.core.shieldmode.OpponentConfig got = list.configFor(slide);
            assertTrue(got.on(hadur117.core.shieldmode.Knob.MOV_GLIDE, false) && got.on(hadur117.core.shieldmode.Knob.MOV_SEARCH, false), slide + " plays the wall glide");
            assertTrue(!got.on(hadur117.core.shieldmode.Knob.MOV_STOP_GO, true), slide + " plays no stop-and-go");
            assertEquals(80.0, got.get(hadur117.core.shieldmode.Knob.MOV_GLIDE_WALL, 0.0), 1e-9, slide);
        }
        assertEquals(3.0, list.configFor("jkong.JKHydra 1.4").get(hadur117.core.shieldmode.Knob.POW_CAP, 0.0), 1e-9, "JKHydra's shots are not capped");
        assertEquals(12.0, list.configFor("kc.mega.BeepBoop 2.0").get(hadur117.core.shieldmode.Knob.POW_GAP, 0.0), 1e-9, "the glide's shots are not held by the old fire gap");
        assertTrue(!list.configFor("stelo.NeuroVortex 1.3").on(hadur117.core.shieldmode.Knob.MOV_GHOST, false), "NeuroVortex does not play the drive");
                assertTrue(list.configFor("stelo.NeuroVortex 1.4").on(hadur117.core.shieldmode.Knob.GUN_BAIT, false), "NeuroVortex is baited first (GUN-44)");
        for (String c : ShieldTableData.configs()) {
            String name = c.substring(c.indexOf(' ') + 1);
            assertTrue(!list.configFor(name).on(hadur117.core.shieldmode.Knob.MOV_GHOST, false), name + " does not play the drive");
        }
        for (String other : new String[] {"frst.Incognito 1.1", "aaa.r.ScalarR 0.005h.053-noshield", "jk.mega.DrussGT 3.1.20"}) {
            assertTrue(!list.configFor(other).on(hadur117.core.shieldmode.Knob.MOV_GHOST, false), other + " does not play the drive");
        }
    }

    @Test
    @Tag("RAM-17")
    @DisplayName("RAM-17: ram-fan lines parse per opponent; the shipped table names the rammers pc-locks round 11 locked")
    void ramFanLines() {
        assertEquals(2, ShieldTableData.ramFans().length, "pc-locks round 11 (BENCH-253, PR #929)");
        java.util.List<String> lines = new java.util.ArrayList<>();
        for (String n : ShieldTableData.ramFans()) lines.add(ShieldList.RAM_FAN_PREFIX + " " + n);
        ShieldList list = ShieldList.parse(lines);
        for (String n : ShieldTableData.ramFans()) assertTrue(list.ramFan(n), n);
        assertTrue(!list.ramFan("bayen.UbaRamLT 1.0"), "a rammer the cloud screen dropped");
    }
}
