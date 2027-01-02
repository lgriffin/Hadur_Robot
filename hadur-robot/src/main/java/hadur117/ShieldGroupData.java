package hadur117;

/**
 * GROUP-1: one setting line for a whole list of robots, in place of one line a robot. A group is a name, one
 * settings line in the form of a {@link ShieldTableData#configs()} line (without the robot), a switch, and the
 * robots it covers by the rule of {@link ShieldListData} (name, with or without its version). A group that is
 * off adds nothing, so a robot plays as it does without this class.
 *
 * <p>A robot's own banked line always wins: a robot that has any line in {@link ShieldTableData#configs()} is
 * left out of every group whole, so it resolves to exactly the settings it has today, never to a mix of its
 * own line and the group's keys. A robot named in two groups takes the first. A robot outside every group is
 * not touched.</p>
 *
 * <p>A class, not a resource, for the reason {@link ShieldListData} gives: Robocode's sandbox refuses a robot
 * the read of its own jar. Keep the shape: a final class with package-private static methods
 * {@code groups()} and {@code configLines()}.</p>
 *
 * <p>A group's settings carry {@code mov.bank=1}, which has the path mover price danger from the bank the jar
 * carries (PR #3297): the settings Kevin Clark fitted for BeepBoop 2.0, used with credit.</p>
 */
final class ShieldGroupData {

    private ShieldGroupData() {
    }

    /** One group: a name, the settings line, the switch and the robots. */
    static final class Group {
        final String name;
        final String settings;
        final boolean on;
        final String[] members;

        Group(String name, String settings, boolean on, String[] members) {
            this.name = name;
            this.settings = settings;
            this.on = on;
            this.members = members;
        }
    }

    /**
     * GROUP-1: the shipped groups, all on: the first since pc-dodge-wide (BENCH-663), the second since pc-dodge
     * (BENCH-661), the third since pc-wall-group (BENCH-671, PR #3534). The first two carry the wall
     * rule ({@code mov.search=1}) since pc-wall-rule (BENCH-669, PR #3548).
     *
     * @return a fresh array of groups
     */
    static Group[] groups() {
        return new Group[] {
            new Group("dodge-wide", "mov.bank=1,mov.engine=2,mov.heat-wave=4,mov.shape=1,mov.shape-far=560,gun.span=3,mov.crowd-copy=4,mov.search=1", true, dodgeWide()),
            new Group("clear-losers", "mov.bank=1,mov.engine=2,mov.heat-wave=4,mov.shape=1,mov.shape-far=560,gun.span=3,mov.crowd-copy=4,mov.search=1", true, clearLosers()),
            new Group("wall-rule", "mov.bank=1,mov.engine=2,mov.heat-wave=4,mov.shape=1,mov.shape-far=560,gun.span=3,mov.crowd-copy=4,mov.search=1", true, wallRule()),
        };
    }

    /**
     * GROUP-1: the lines the groups add to the config table, one {@code "settings name"} line a covered robot
     * that has no line of its own.
     *
     * @return a fresh array of lines, empty while every group is off
     */
    static String[] configLines() {
        return configLines(groups(), ShieldTableData.configs());
    }

    /**
     * GROUP-1: {@link #configLines()} over any groups and any own lines (the tests lay switched-on groups over
     * the shipped table).
     *
     * @param groups the groups, in order
     * @param own the robots' own {@code "settings name"} lines
     * @return a fresh array of lines
     */
    static String[] configLines(Group[] groups, String[] own) {
        java.util.List<String> lines = new java.util.ArrayList<>();
        for (String c : own) lines.add(hadur117.core.shieldmode.ShieldList.CONFIG_PREFIX + " " + c);
        hadur117.core.shieldmode.ShieldList ownList = hadur117.core.shieldmode.ShieldList.parse(lines);
        java.util.Set<String> seen = new java.util.HashSet<>();
        java.util.List<String> out = new java.util.ArrayList<>();
        for (Group g : groups) {
            if (!g.on) continue;
            for (String m : g.members) {
                String bare = m.indexOf(' ') < 0 ? m : m.substring(0, m.indexOf(' '));
                if (!ownList.configFor(m).isEmpty() || !seen.add(bare)) continue;
                out.add(g.settings + " " + m);
            }
        }
        return out.toArray(new String[0]);
    }

    /**
     * GROUP-1: the dodge-wide group: the robots that lost their lines with the removed code and sit outside the
     * 129 of pc-removal-sweep and outside every mover, aim and bank test so far, less one the early read named
     * (BENCH-663; the pool held 199).
     *
     * @return a fresh array of names
     */
    private static String[] dodgeWide() {
        return new String[] {
            "EBBU.Sim2 1.02",
            "EH.Fusion 0.32",
            "EH.nano.NightBird M",
            "Fenix.FenixTrack 1.0",
            "GarmBox.Oranges 1.0.1",
            "Legend.BoulderZY 1.4.9",
            "PSW.Relentless 0.1",
            "Polkwane.Piyane 0.7b",
            "TCMI.Enyo 0.4",
            "TCMI.nano.Copper 0.2",
            "acid.Bl4ck 1.0",
            "acid.Syzygy 1.0.4",
            "agrach.RobotSlayer 1.0",
            "alpha.BlackIce 1.0",
            "amc.ROBv203 1.0",
            "amc.ROBv300 1.1",
            "amc.ROBv301 1.1",
            "amc.ROBv400 1.0",
            "amk.ShizzleStiX.ShizzleStiX 0.6",
            "amk.jointstrike.JointStrike 0.2",
            "amk.superstrike.SuperStrike 0.3",
            "ao.T100 0.9",
            "ar.QuantumChromodynamics 1.2.1",
            "ar.TheoryOfEverything 1.2.1",
            "as.xbots 1.0",
            "asd.Cthulhu 1.2",
            "awesomeness.Elite 1.0",
            "bayen.UbaRamLT 1.0",
            "benhorner.PureAggression 0.2.6",
            "bjl.LoneDragon 0.5",
            "blir.micro.blixi.Blixi 1.2",
            "blir.mini.oops.Splooshlu 2.0",
            "boe.Minerva 0.80",
            "braaropolis.Abot 1.0",
            "bvh.loki.Loki 0.5",
            "bvh.tyr.Tyr 1.74",
            "bzdp.BoxCar 2.0",
            "catcat20.atom.Atom 0.51",
            "com.arsenic.NewTest 1.0",
            "cre.Karolos 0.32",
            "csm.NthGeneration 0.04",
            "cx.mini.BlackSwans 0.60",
            "dcs.Eater_of_Worlds 1.1.3-A",
            "dcs.Eater_of_Worlds_Mini 1.0",
            "deo.virtual.RainbowBot 1.0",
            "dev.kurtw.KurtBot 0.2",
            "dft.Calliope 5.6",
            "dft.Krazy 1.5",
            "dittman.BlindSquirl Retired",
            "dk.stable.Gorgatron 1.1",
            "dks.MicroDanMK2 1.0",
            "dmh.robocode.robot.BlueBerry 0.5",
            "dmh.robocode.robot.GreenDragon 1.0",
            "doka.KillerRabbit 1.0",
            "dsx724.VSAB_EP3_ATR 1.1",
            "dsx724.VSAB_EP3a 1.0",
            "dy.LevelOne 2.0",
            "e32.Omni 0.06",
            "ebo.Sparse 0.02",
            "eem.zapper v6.03",
            "eld.Hmm 1.0",
            "ers.nano.sunderer.Sunderer 1.23a",
            "ethdsy.Malacka 2.4",
            "fire219.cymba.Cymba 1.8",
            "florent.XSeries.X2 0.17",
            "froh.micro.Aversari 0.31",
            "fullsail.LaxativeTeaTwo 1.0",
            "geep.mini.GPBotA 1.0",
            "gg.Wolverine 2.0",
            "gh.micro.GrubbmThree 1.01",
            "gh.nano.Grofvuil 0.2",
            "ghent.ArthurPanzergon 1.0.0",
            "gjr.Cephalosporin 0.2",
            "gtf.robocode.Strafer 2.1.1",
            "ha2.T2b 0.2b",
            "hapiel.Spiral 0.1",
            "hp.Athena 0.1",
            "hvilela.HVilela 0.9",
            "is.fon.rs.Kamikaza 1.0",
            "jcs.Seth 1.8",
            "jcz.linio.Linio 2.0.H",
            "jdw.Hornet 1.0",
            "jeremyreeder.Vincent 2011.12.09",
            "jje.BagPuss 1.2",
            "jk.nano.Machete 2.0",
            "jmcd.BeoWulf 2.8",
            "joe.ADinosaur 1.0",
            "josago.Jorgito 0.16",
            "js.PinBall 1.6",
            "jw.Booring 1.11",
            "kano.gamma.KanoGamma 1.8",
            "kawam.kmBot9 1.0",
            "kawigi.micro.Shiz 1.1",
            "kb.PingPong 1.0",
            "kc.nano.Splinter 1.2",
            "kinsen.melee.Angsaichmophobia 1.8c",
            "kjc.etc.Dharok 1.0",
            "kms.Royal 0.15M",
            "kneels.ToNoone 0.2",
            "krillr.mega.Psyche 0.0.3",
            "krzysiek.robbo2.Robbo 1.0.0",
            "lrem.micro.MoggFanatic 0.2",
            "lunchie.Lunchbox 0.93",
            "lundal.Mark8 2012.09.15",
            "maribo.IotaCT 1.0",
            "maribo.melee.BMV 0.1",
            "matt.BlueMind 0.8.00",
            "matt.UnderDark4 0.4.00",
            "maye.SlashBot 1.0",
            "mb.Monte 0.1.0",
            "mc2.enemy.Original 0.9",
            "md.Pasta 1.1",
            "mme.NikeEnhanced 2.0",
            "mn.nano.perceptual.Impact 1.3.0",
            "ms.Ares 0.19",
            "muf.CrazyKitten 0.9",
            "myl.micro.Troodon 1.10",
            "mz.NanoDeath 2.56",
            "mz.NanoGod 2.02",
            "nan.Ihivatar_Mk_1 1.0",
            "ndn.DyslexicMonkey 1.1",
            "nic.Nicator 2.4",
            "nosteel.Welby 0.0.3",
            "ntc.Evader 1.2",
            "nz.jdc.nano.AralT 1.1",
            "nz.jdc.nano.NeophytePRAL 1.4",
            "oa.weak.FlyMk1 0.1",
            "oog.nano.Caligula 1.15",
            "oog.nano.SavantWS 0.1",
            "pa.Improved 1.1",
            "pa3k.Viper 5.03",
            "pak.JakeTheTestingRobot .1b",
            "panzer.Panzer 0.2",
            "ph.Thinker 0.2.5",
            "pl.Drum 0.1",
            "pl.Patton.GeneralPatton 1.54",
            "pmc.SniperBot 1.0",
            "projectx.ProjectNano 2.0",
            "rapture.Rapture 2.13",
            "ratosh.Wesco 1.4",
            "rcp.Kuramatron 1.0",
            "rdt.AgentSmith.AgentSmithRedux 0.02",
            "rdt.Wraith.Wraith 0.3",
            "robar.nano.Assertive 0.3",
            "robar.nano.Mosquito 1.1",
            "robar.nano.Scytodes 0.3",
            "robots.Lucky 1.2",
            "romz.robot.Test 0.1.0",
            "romz.robot.guessfactor.TeasingFox 0.2",
            "rus.vv.Snezhok 1.1",
            "sam.ChipmunkDuelist 1.0",
            "sample.Crazy 1.0",
            "sample.RamFire 1.0",
            "scheronimus.AntiRebel 1.1",
            "scheronimus.ScheroBot 2.3",
            "seed.Weed 3.0.2",
            "serenity.serenityFire 1.29",
            "sheldor.nano.Sabreur 1.1.2",
            "slugzilla.SquirmyToad 3.9",
            "sos.SOS 1.0",
            "sp.AstherNano 1.0",
            "stelo.MirrorMicro 1.1",
            "step.NanoBidu 1.0",
            "strider.Mer 1.1.0",
            "suh.mega.WaveSurferPG 1.06",
            "suh.nano.AngularMirrorC 1.00",
            "suh.nano.CornerRL 1.00",
            "suh.nano.RammingC 1.00",
            "supersample.SuperRamFire 1.0",
            "supersample.SuperSpinBot 1.0",
            "suzushin7.nano.Galaxy03 1.01",
            "tad.Dalek98 0.98",
            "tango.Recrimpo 2.51",
            "test.Podgy 4.0",
            "testantiswapgun.AntiSwap 1.0",
            "tlp.ThreeLeggedPig 1",
            "tobe.mini.Charon 0.9",
            "tornyil.Lajcsi2.Lajcsi2sm 1.0",
            "traker.Eraser 1",
            "uccc.Dorito 1.12",
            "ultra.Defender 1.2",
            "unarmedlad.nano.VirginSteele 2.2",
            "velas.Beta_2_0 2.0",
            "whitesquare.robots.SkynetAdvanced 1.1",
            "winamp32.micro.MicroMacro 1.0",
            "xander.cat.Fiona 1.4",
            "xiongan.Xiongan 1.1",
        };
    }

    /**
     * GROUP-1: the clear-losers group: the 129 robots that clearly lose to the removal of the ported code (the
     * panel of pc-removal-sweep, BENCH-650), less three that the 48-robot reads kept out: BottomUp (behind on
     * every seed), MogBot (collapses without a store cap) and RandomBot (behind on every pair), then Saguaro (it has its own line) and the five that pc-dodge read below zero (Union, RipCurl,
     * Samekh, NoName, Pugilist).
     *
     * @return a fresh array of names
     */
    private static String[] clearLosers() {
        return new String[] {
            "DM.mega.Regicide 2.0rrr",
            "DTF.Kludgy 1.2b",
            "EFD.AdvancedEFD 0.4.5a",
            "Krabb.sliNk.Garm 0.9u",
            "aaa.r.ScalarR 0.005h.053-noshield",
            "abc.Shadow 3.83c",
            "abc.tron3.Tron 3.11",
            "ags.Glacier 0.3.2",
            "ags.Midboss 1q.fast",
            "ags.rougedc.RougeDC willow",
            "alk.lap.LoudAndProud 2.23",
            "alpha.RainingFire 1.0",
            "apc.LeeroyJenkins2 1.0",
            "apv.Aspid 1.7",
            "apv.ScruchiPu 1.0",
            "apv.TheBrainPi 0.5fix",
            "ara.Shera 0.88",
            "arthord.MannyPacquiao Delta2",
            "ary.micro.Weak 1.2",
            "axeBots.Okami 1.04",
            "axeBots.SilverSurfer 2.53.33fix",
            "bts.mega.Gnarly 1.4",
            "bvh.mini.Mjolnir 0.3",
            "bvh.mini.Wodan 0.50",
            "bwbaugh.nano.Tirunculus 0.0.0a",
            "catcat20.helios.Helios 1.5",
            "cb.Domogled 1.2",
            "cb.fire.Firestarter 2.0f",
            "cbot.cbot.CBot 0.8",
            "cs.Nene 1.1.0",
            "cs.PumpkinPie 1.0",
            "cs.s2.Seraphim 2.4.0",
            "cx.BlestPain 1.41",
            "cx.Lacrimas 1.36",
            "cz.libors.Ogi v1",
            "damij.mega.Boque aaah",
            "darkcanuck.Gaff 1.50",
            "darkcanuck.Pris 0.92",
            "davidalves.PhoenixOS 1.1",
            "dcs.PM.Eater_of_Worlds_PM 1.2",
            "deo.FlowerBot 1.0",
            "dft.Cardigan 1.09",
            "dft.Immortal 1.40",
            "dmh.robocode.robot.PinkPanther 1.1",
            "drm.CobraBora 1.12",
            "drm.Magazine 0.39",
            "ds.Versatile RB1.0.1",
            "dsekercioglu.mega.Raven 3.56j8",
            "dsekercioglu.mega.WhiteFang 2.8.1",
            "dz.GalbaMini 0.121",
            "dz.OthoMicro 0.12",
            "dz.OthoMini 0.15",
            "ebo.Tahoe 1.1.79",
            "eem.EvBotNG v12.8",
            "emp.Yngwie 1.11",
            "florent.FloatingTadpole 1.2.6",
            "fromHell.BlackBox 0.0.2",
            "fromHell.C4H10O 1.5.1",
            "fromHell.CHCl3 1.4.2",
            "fushi.PvP1.PvP1 2004-02-16",
            "gf.Centaur.Centaur 0.6.7",
            "gh.GresSuffurd 0.4.13",
            "gre.svman4.Morfeas 1.4.3",
            "hlavko.micro.Flex 1.5",
            "hope.Identity .pope69",
            "hope.mad.HadMatter .varBullSF",
            "jab.DiamondStealer 5",
            "jab.micro.Sanguijuela 0.8",
            "jk.melee.Neuromancer 7.12",
            "jk.precise.Wintermute 0.8",
            "jkong.JKHydra 1.4",
            "jp.Perpy 16.0",
            "justin.DemonicRage 3.20",
            "kawigi.sbf.Teancum 1.3",
            "kc.mega.BeepBoop 2.0",
            "kc.micro.Needle 0.101",
            "kc.micro.rammer.MaxRisk 0.6",
            "kc.serpent.WaveSerpent 2.11",
            "kinsen.nano.Senticous 1.0",
            "lancel.Lynx 1.09",
            "lazarecki.mega.PinkerStinker 0.7",
            "lj.Dapps 0.2",
            "lxx.Tomcat 3.68",
            "mn.Combat 3.25.0",
            "mue.Ascendant 1.2.27",
            "myl.nano.Kakuru 1.20",
            "oog.PricklyPear 1.0.6",
            "oog.micro.Claudius 1.11",
            "paulk.PaulV3 1.7",
            "pc.Wavelet 1.5",
            "pe.SandboxDT 3.02",
            "pedersen.Ugluk 1.0",
            "penguin.MrFreeze 1.0a",
            "positive.Portia 1.26e",
            "qohnil.blot.BlotBot 3.61",
            "radnor.RamRod 1.0",
            "rampancy.Durandal 2.2d",
            "rh.Intra 2.1DomoKN",
            "robar.micro.Topaz 0.25",
            "rsalesc.mega.Knight 0.6.28",
            "rsalesc.roborio.Roborio 1.2.4",
            "sgp.JollyNinja 3.53",
            "sheldor.micro.Continuation 1.1",
            "sheldor.mini.Foilist 1.3.1",
            "sheldor.mini.FoilistMC 1.0",
            "sheldor.nano.SabreuseNano 1.1",
            "simonton.micro.WeeklongObsession 3.4.1",
            "spinnercat.mega.Tardis 1.2",
            "staticline.whiskey.Whiskey 0.6",
            "timmit.mini.TimVA 0.43",
            "ur4n0.UR4NO 1.0",
            "voidious.Diamond 1.8.22",
            "voidious.Dookious 1.573c",
            "wcsv.Stampede 1.3.3",
            "wcsv.Stampede2.Stampede2 1.1.0",
            "whind.StrengthBee 0.6.4",
            "wiki.WaveRammer 1.0",
            "zen.Mirage 0.9.5",
            "zen.Ronin 1.0.0",
            "zyx.mega.YersiniaPestis 3.0",
        };
    }

    /**
     * GROUP-1: the wall-rule group: robots that had no line, on the path mover with the wall rule. The 64 of
     * pc-wall-group (BENCH-671, PR #3534) less the three that card left out.
     *
     * @return a fresh array of names
     */
    private static String[] wallRule() {
        return new String[] {
            "Grystrion.RandomTrackerNOREV 1.0",
            "Grystrion.TrackerWO 1.0",
            "ags.polished.PolishedRuby 1",
            "ajs.Solveit 1.3",
            "alex.Diabolo5 1.1",
            "ary.nano.ColorNanoP 1.1",
            "axeBots.HataMoto 3.09",
            "az.Ololobot 0.2.4",
            "bayen.nano.Squirrel 0.2",
            "blir.nano.Bruce R1.0.0",
            "bts.wiki.RipCurl 0.9b",
            "bumblebee.Bumblebee 1.0",
            "bvh.fry.Freya 0.82",
            "cf.OldMan.OldManXP 0.1",
            "davidalves.net.Duelist 0.1.6src",
            "deith.Czolgzilla 0.11",
            "dggp.haiku.gpBot_0 1.1",
            "divineomega.TrialBot 0.003",
            "doka.Shinigami 2.2",
            "dummy.micro.HummingBird 2.14",
            "dummy.mini.Parakeet 2.40",
            "dz.GalbaMicro 0.11",
            "eat.HumblePieLite 1.0",
            "eem.EvBot v4.6.4",
            "fullsail.TimbotNoPrediction 1.0",
            "gadsky.Gadsky 1.01",
            "geep.mini.GPBotB 1.1",
            "hamilton.Hamilton 1.0",
            "jaara.LambdaBot 1.1",
            "jgap.JGAP6139 1.0",
            "jgap.JGAP7958 1.0",
            "krillr.mini.JointStrike 2.0.0",
            "kvk.HebusLeTroll 0.41",
            "labg.Cataclysm 2.05",
            "leb.ShootAnArrow 0.1",
            "lrem.Spectre 0.4.4",
            "ne.Chimera 1.2",
            "non.mega.NaN 0.1",
            "non.mega.NoName 0.0",
            "ntc.Knowledge 1.1",
            "ntc.Lasers.Lasers 0.9",
            "ntw.Sighup 1.5",
            "oog.nano.MagicD2 2.4",
            "patson.PatsonTestBot 1.0",
            "penguin.Ivy 1.1r",
            "rfj.Sunburn 1.1",
            "robar.nano.Breeze 0.3",
            "sadoner.killer 0.2",
            "satan.R0 0.2",
            "sheldor.micro.PointInLineRRAL 1.0",
            "stelo.Lifestealer 1.0",
            "stelo.Mirror 1.1",
            "stelo.MirrorNano 1.4",
            "stf.PanzerGeneral 0.1",
            "taqho.taqbot 1.0",
            "tjk.AFlatNatural 1.0",
            "tobe.Fusion 1.0",
            "tornyil.bottomup.BottomUp 1.05",
            "vft.Hrist 1.0",
            "vft.Valkyrie 1.0",
            "yk.JahRoslav 1.1",
        };
    }
}
