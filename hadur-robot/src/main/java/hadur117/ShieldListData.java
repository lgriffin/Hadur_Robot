package hadur117;

/**
 * Hadur's own shield list (SHIELD-5): the opponents on which each round opens in shield mode,
 * sitting still and shooting the enemy's bullets down (docs/bullet-shielding.md, D5 in
 * docs/druss-route-plan.md).
 *
 * <p>One robot per entry, as Robocode names it. An entry matches every version of its robot
 * (SHIELD-26): the version an entry carries is the one it was benched on, and the entry
 * carries over when the robot ships a new version. Exact and
 * case-sensitive, never a prefix. Blank entries and entries starting with {@code #} are
 * ignored.</p>
 *
 * <p>A name goes on this list only after the paired bench shows shield mode beats normal mode
 * for that robot (BENCH-11: {@code mvn exec:java -Dexec.args="--shield-probe FILE ..."}, which
 * prints the lines to paste below). The first 14 come from the BENCH-11 probe recorded in
 * docs/bench/d5-probe.md (gate in docs/bench/d5-gate.md): the robots shield mode wins against,
 * and those it is expected to gain against. The other 83 (3.10) come from the shield sweep of
 * DrussGT's list, ranks 51 to 700 (docs/bench/local/2026-10-08_shield-sweep.md), by the same
 * rule. The next 103 (3.13) are the robots on Nullstride 2.3.3's list that shield mode with
 * SHIELD-8 to SHIELD-11 beats normal mode against, by the same rule
 * (docs/bench/local/2026-10-12_plan90-pc-read.md). The last 49 (3.16) are mode table v1's shield
 * entries, confirmed on fresh seeds and passed through the census gate (PR #244). SHIELD-6 still bounds the cost for a listed
 * robot: shield mode is left for the rest of a battle once the enemy's bullet damage would
 * hold our score share below 85%.</p>
 *
 * <p>This is a class so that it reaches the robot at all: Robocode's sandbox denies a robot
 * the read of its own jar, so a text resource in it cannot be opened, while a class loads.
 * The bench's shield probe replaces this class in the jars it repacks, so keep the shape: a
 * final class with one package-private static method {@code lines()}.</p>
 */
final class ShieldListData {

    private ShieldListData() {
    }

    /**
     * The list, one robot per element.
     *
     * @return a fresh array of entries
     */
    static String[] lines() {
        return new String[] {
            // The probe's "wins": the paired difference's interval lies above 0 (3 seeds each).
            "apv.test.Virus 0.6.1",
            "kcn.unnamed.Unnamed 1.21",
            "simonton.mega.SniperFrog 1.0.fix2",
            "vic.Locke 0.7.5.5",
            "cx.micro.Smoke 0.96",
            "dft.Virgin 1.25",
            "kid.Gladiator .7.2",
            "nkn.mini.Jskr0 0.1",
            // The probe's "open" ones with a mean gain of 9 points or more: APS is the objective,
            // so a positive expected value counts even where the interval spans 0.
            "ej.ChocolateBar 1.1",
            "jam.micro.RaikoMicro 1.44",
            "ph.musketeer.Musketeer 0.6",
            "suh.micro.MirrorPM 1.00",
            "pez.gloom.GloomyDark 0.9.2",
            "reaper.Reaper 1.1",
            // 3.10, the shield sweep (docs/bench/local/2026-10-08_shield-sweep.md): every runnable robot of
            // DrussGT's shield list ranked 51st to 700th on 2026-10-07 and not above, benched at 8 seeds with
            // shield mode on against off (3.9sa against 3.9), by the same rule: interval above 0, or open
            // with a mean gain of 9 points or more. Ranks 51 to 400, the 30 of the #140 mid-table run
            // (docs/bench/local/2026-10-07_nullstride-mid-results.md).
            "dft.Cyanide 1.90",
            "cf.proto.Shiva 2.2",
            "brainfade.Fallen 0.63",
            "theo.avenge.Pequod 1.0",
            "theo.real.Ahab 1.0",
            "ary.mini.Nimi 1.0",
            "ph.micro.Pikeman 0.4.5",
            "wiki.mini.Sedan 1.0",
            "ary.SMG 1.01",
            "mladjo.Grrrrr 0.9",
            "KiraNL.ChupaLite 0.4",
            "trab.Crusader 0.1.7",
            "kid.Toa .0.5",
            "kawigi.mini.Fhqwhgads 1.1",
            "kms.Golden 0.10",
            "mk.Alpha 0.2.1",
            "lucasslf.Dodger 1.0",
            "cf.mini.Chiva 1.0",
            // Ranks 51 to 400, the sweep's other 109.
            "simonton.beta.LifelongObsession 0.5.1",
            "simonton.mini.WeeksOnEnd 1.10.4",
            "rdt.AgentSmith.AgentSmith 0.5",
            "jam.mini.Raiko 0.43",
            "tide.pear.Pear 0.62.1",
            "jekl.mini.BlackPearl .91",
            "DM.mega.Bezier 1.618fprrr",
            "pez.clean.Swiffer 0.2.9",
            "kc.micro.Thorn 1.252",
            "stefw.Tigger 0.0.23",
            "wilson.Chameleon 0.91",
            "ph.mini.Archer 0.6.6",
            "lucasslf.HariSeldon 0.2.1",
            "wiki.mini.BlackDestroyer 0.9.0",
            "wcsv.Engineer.Engineer 0.5.4",
            "lucasslf.Wiggins 0.6",
            "AIR.iRobot 1.0",
            "Krabb.krabby.Krabby 1.18b",
            "bvh.mini.Freya 0.55",
            "jekl.DarkHallow .90.9",
            "pkbots.BoyTDSurfer 1.0",
            "theo.Tungsten 1.0a",
            "trm.Wrekt 1.1.6.f",
            "pez.mako.Mako 1.5",
            "simonton.micro.GFMicro 1.0",
            "rz.Aleph 0.34",
            "bvh.frg.Friga 0.112dev",
            "florent.small.LittleAngel 1.8",
            "jekl.Jekyl .70",
            "ad.Quest 0.10",
            "ahf.r2d2.R2d2 0.86",
            "metal.small.dna2.MCoolDNA 1.5",
            "davidalves.net.DuelistMini 1.1",
            "mnt.AHEB 0.6a",
            "gh.GrubbmGrb 1.2.4",
            "tw.Exterminator 1.0",
            "robar.micro.Kirbyi 1.0",
            "jcs.Decepticon 2.5.3",
            "kawigi.mini.Coriantumr 1.1",
            "arthord.KostyaTszyu Beta2",
            "stelo.Randomness 1.1",
            "pe.mini.SandboxMini 1.2",
            "ags.micro.Carpet 1.1",
            // Ranks 401 to 700. Shield mode loses on most of these (-2.40 over all 91), so only the
            // robots it beats are here.
            "vuen.Fractal 0.55",
            "zen.Lindada 0.2",
            "syl.Centipede 0.5",
            "amk.ChumbaWumba 0.3",
            "spinnercat.CopyKat 1.2.3",
            "nat.nano.Ocnirp 1.73",
            "casey.Flee 1.0",
            "myl.micro.NekoNinja 1.30",
            "tzu.TheArtOfWar 1.2",
            "nat.nano.OcnirpPM 1.0",
            "metal.small.MCool 1.21",
            "suh.nano.RandomPM 1.02",
            "lrem.magic.TormentedAngel Antiquitie",
            "stelo.SteloTestNano 1.0",
            "apv.NanoLauLectrikTheCannibal 1.1",
            "simonton.nano.WeekendObsession_S 1.7",
            "ins.MobyNano 0.8",
            "starpkg.StarViewerZ 1.26",
            "ds.OoV4 0.3b",
            // 3.13, plan-90 step 3 (docs/bench/local/2026-10-12_plan90-pc-read.md): the robots on
            // Nullstride 2.3.3's shield list and not on this one, benched at 8 seeds with 3.13's shield
            // (SHIELD-8 to SHIELD-11 on) in shield-all against 3.12, by the same rule: interval above 0,
            // or open with a mean gain of 9 points or more. Largest gain first.
            "davidalves.Phoenix 1.02",
            "kc.serpent.Hydra 0.21",
            "davidalves.Firebird 0.25",
            "cjm.chalk.Chalk 2.6.Be",
            "wcsv.PowerHouse.PowerHouse 1.7e3",
            "slugzilla.RandomPattern 1.0",
            "wcsv.mega.PowerHouse2 0.2",
            "tcf.Drifter 29",
            "jk.mini.CunobelinDC 1.2",
            "pez.rumble.Ali 0.4.9",
            "apv.MicroAspid 1.8",
            "slugzilla.Basilite 0.13",
            "theo.QuarkSoup 1.5fga",
            "jcs.Megatron 1.2",
            "ary.FourWD 1.3d",
            "cbot.agile.Nibbler 0.2",
            "slugzilla.RandomGF 1.0",
            "oog.mini.AlphaDragon 0.1",
            "synapse.rsim.GeomancyBS 0.11",
            "css.Delitioner 0.11",
            "cx.mini.Nimrod 0.55",
            "KiraNL.Chupacabra 0.5",
            "rz.Apollon 0.23",
            "cjm.Charo 1.1",
            "ouroboros.Dragon 0.0.3",
            "bvh.mini.Fenrir 0.39",
            "nz.jdc.micro.HedgehogGF 1.5",
            "fromHell.C22H30N2O2S 2.2",
            "ry.VirtualGunExperiment 1.2.0",
            "learn.ISmart 2.0s",
            "Polkwane.Intensive 1.0",
            "robar.micro.Gladius 1.15",
            "ak.Fermat 2.0",
            "kawigi.f.FhqwhgadsMicro 1.0",
            "kawigi.sbf.FloodMini 1.4",
            "jbot.Rabbit2 1.1",
            "oog.micro.Claudius 1.11",
            "mld.Moebius 2.9.3",
            "tcf.Repat3 2",
            "de.erdega.robocode.Polyphemos 0.4",
            "exauge.LemonDrop 1.6.130",
            "rtk.Tachikoma 1.0",
            "cjm.Chomsky 1.5",
            "robar.nano.Prestige 1.0",
            "pedersen.Hubris 2.4",
            "kawigi.sbf.FloodSonnet 0.9",
            "rz.GlowBlowAPM 1.0",
            "buba.Archivist 0.1",
            "slugzilla.SquirmyToad 3.9",
            "wiki.mini.Griffon 0.1",
            "asm.Statistas 0.1",
            "spinnercat.Kitten 1.6",
            "WarfaJibril.Jibril_Warfa_Andromeda 1.11",
            "voidious.mini.Komarious 1.88",
            "mnt.SurferBot 0.2.5",
            "pa3k.Quark 1.02",
            "frag.FragBot 1.0",
            "mladjo.Startko 1.0",
            "dummy.micro.Sparrow 2.5",
            "qwaker00.Ahchoo 1.6",
            "EH.kms.LightningStorm 0.11B",
            "rsim.mini.BulletCatcher 0.4",
            "rsk1.RSK1 4.0",
            "chase.pm.Pytko 1.0",
            "dmh.robocode.robot.BlackDeath 9.2",
            "NDH.GuessFactor 1.0",
            "stelo.PianistNano 1.3",
            "darkcanuck.Holden 1.13a",
            "Noran.BitchingElk 0.054",
            "nat.nano.OcnirpSNG 1.0b",
            "dft.Cyprus 3.0",
            "timmit.TimmiT 0.22",
            "stelo.UntouchableNano 1.4",
            "racso.Crono 1.0",
            "jasolo.Sonda 0.55",
            "kinsen.nano.Charp 1.0",
            "gh.micro.Grinnik 1.0",
            "SuperSample.SuperCrazy 1.0",
            "ngf.nano.Sparky 0.1.5",
            "slugzilla.OrbitPattern 1.1",
            "robar.nano.MosquitoPM 1.0",
            "supersample.SuperMercutio 1.0",
            "brainfade.melee.Dusk 0.44",
            "origin.SleepSiphon 1.7b",
            "theo.simple.Bones 1.0",
            "slugzilla.OscillatePattern 1.0",
            "rc.RCBot 2.0",
            "ha2.T3 0.2",
            "simonton.GFNano_D 3.1b",
            "theo.simple.Lucid 1.0",
            "lrem.quickhack.QuickHack 1.0",
            "mz.Adept 2.65",
            "bvh.fnr.Fenrir 0.36l",
            "racso.Frog 0.9",
            "slugzilla.OrbitGF 1.0",
            "slugzilla.OscillateGF 1.0",
            "throxbot.ThroxBot 0.1",
            "pe.minimelee.SandboxMiniMelee 1.1",
            "ejbots.AngryGrandpappy 1.2",
            "slugzilla.OrbitLinear 1.1",
            "suh.nano.AntiGravityL 1.01",
            // Mode table v1 (3.16, PR #244, docs/plan-shield-quality.md): the census robots off this
            // list that shield mode with SHIELD-16 beats normal mode against at +5 points with the
            // interval above 0 on a first pick (Saguaro's shield bots, pc-shield-s1; the rest of the
            // field, the pc-table-v1 screen) and again at +3 on 8 fresh seeds. Census gate with
            // SHIELD-16 on: +0.54 +/- 0.20 APS.
            "KiraNL.Cataris 1.0",
            "PkKillers.PkAssassin 1.0",
            "apv.NanoLauLectrik 1.0",
            "ary.Help 1.0",
            "cuoq.Kakera 1.0",
            "dz.Caedo 1.4",
            "ers.micro.ISuck.ISuckMicro 0.1f",
            "ers.micro.speusippus.Speusippus 0.3",
            "ers.nano.gokdeniz.Gokdeniz 1.5b",
            "ers.nano.iSuck.ISuckNano 1.0a",
            "ers.nano.lig.LigMA 1.9",
            "ers.nano.nekolh.Nekolh 1.4d",
            "exauge.GateKeeper 1.1.121g",
            "florent.test.Toad 0.14t",
            "intruder.PrairieWolf 2.61",
            "jk.micro.Cotillion 0.8",
            "jk.sheldor.nano.Yatagan 1.2.3",
            "jwst.DAD.DarkAndDarker 1.1",
            "kawigi.nano.FunkyChicken 1.1",
            "kc.micro.WaveShark 0.5",
            "kenran.Bakko v1.0.1",
            "kenran.mega.Pantheist 1.1",
            "kinsen.nano.Quarrelet 1.0",
            "kneels.nano.Derp 0.2",
            "mue.Hyperion 0.8",
            "myl.micro.Avipes 1.00",
            "nz.jdc.nano.NeophytePattern 1.1",
            "nz.jdc.nano.PatternAdept 1.0",
            "oog.micro.MagicD3 0.41",
            "oog.micro.SavantMicro 1.1",
            "oog.nano.Fuatisha 1.1",
            "rc.yoda.Yoda 1.0.6c.fix",
            "robar.nano.BlackWidow 1.3",
            "robar.nano.Pugio 1.49",
            "sheldor.nano.Feint 1.2.1",
            "sheldor.nano.FoilistNano 3.2",
            "sheldor.nano.PointInLine 1.0",
            "shinh.Entangled 0.3",
            "slugzilla.ButtHead 2.0",
            "spinnercat.Robovirus 2.718",
            "spinnercat.mega.Tardis 1.2",
            "timmit.micro.TimXJ 0.22",
            "trab.nano.AinippeNano 1.3",
            "whind.Constitution 0.7.1",
            "whind.Strength 0.6.4",
            "wiki.nano.RaikoNano 1.1",
            "CharlieN.Omega.Omega 1.03",
            "SHAM.WOW 1.4",
            "TJ.Exupery 1.39",
            "awl.Locutus 1.5",
            "bayen.nut.Squirrel 1.621",
            "can.Pookie 1.1",
            "gu.MicroScoob 1.3",
            "nz.jdc.micro.HedgehogP 1.2",
            "nz.jdc.nano.PralDeGuerre 1.2",
            "pez.frankie.Frankie 0.9.6.1",
            "rjw.RabidWombat 0.71",
            "robar.nano.Vespa 0.95",
            "sm.Devil 7.3",
            "stelo.Chord 1.0",
            "voidious.micro.Jen 1.11",
            "alpha.BlackIce 1.0",
            "amk.ChumbaMini 0.2",
            "cf.star.Star2 1.23",
            "cw.megas.Blade 0.8",
            "ers.nano.meroka.Meroka 1.8a",
            "kawigi.sbf.FloodHT 0.9.2",
            "satan.White 0.26",
            "stelo.MatchupWS 1.2c",
            "usa.nano.Nemo 2.0",
            "wiki.mako.MakoHT 1.2.2.1",
            // 3.21 (SHIELD-21, pc-shield-still2 PR #515): BeepBoop 2.0's shield robots that the still shot
            // plans lock at a 5-point margin on fresh seeds; they also carry shield-still lines.
            "cx.micro.Spark 0.6",
            "et.Predator 1.8",
            "fnc.bandit2002.Bandit2002 4.0.2",
            "rdt199.Warlord 0.73",
            "stelo.UnfoolableNano 1.0",
            "wompi.Numbat 1.9",
            // pc-rival-confirm (PR #537): held at a 3-point margin on 8 fresh seeds
            "fm.claire 1.7",
            "projectx.TestNano 1.0",
            "rz.GlowBlowMelee 1.4",
            // pc-rival-near (BENCH-163, PR #545): held on PC seeds 6500 and the cloud screen
            "dmp.micro.Aurora 1.41",
            "rz.Artist 0.2",
            "sL300.Mozart life",
            // pc-shield-audit (BENCH-209, PR #697): +7.0 points on 12 fresh seeds with still and exit off; Musashi read -3.0 and stays off
            "cx.Princess 1.0",
            // pc-ala-shield (BENCH-220, PR #733): +7.34 points on 12 fresh seeds with a still line (low end +4.19); list add alone +3.7
            "lechu.Ala 0.0.4",
            // pc-shield-rescreen (BENCH-222, PR #739): with still lines on 12 fresh seeds, Saturn +10.5 (low end +7.2), OperatorZeze +3.5 (low end +0.6)
            "tobe.Saturn lambda",
            "zeze2.OperatorZeze 1.05",
            // pc-still-field (BENCH-223, PR #746): with still lines on 12 fresh seeds, X2 +5.7 (low end +1.1), Che +3.8 (low end +1.4), Aardvark +3.6 (low end +0.9)
            "florent.XSeries.X2 0.17",
            "cjm.Che 1.2",
            "djc.Aardvark 0.3.6",
            // pc-shield-floor (BENCH-235, PR #781): with still and floor lines on 12 fresh seeds, +37.7 (control 60.9); still alone +0.3
            "pez.rumble.CassiusClay 2rho.02no",
            // pc-class-1 (BENCH-241, PR #803): with a still line on 8 fresh PC seeds, +24.3 (low end +19.9); cloud lock held first
            "hadur117.micro.Eveimear 0.5",
            // pc-class-2 (BENCH-242, PR #806): with a still line, +5.9 on 12 fresh PC seeds (+5.2 on pc-class-1's 8)
            "pez.mini.Gouldingi 1.5",
            // pc-r31 (BENCH-244, PR #817): with a still line, +21.0 on 12 fresh PC seeds at the live turn time
            "axeBots.Musashi 2.18",
            // pc-locks (BENCH-253, PR #843): 12 fresh PC seeds at the live turn time; 12-seed cloud lock held first, with still lines
            "rz.GlowBlow 2.31",                    // +18.6
            "com.spp.robocode.MostlyHarmless 010", // +3.7
            "davidalves.net.DuelistMicro 1.22",    // +3.4
            // pc-shards (BENCH-252, PR #840): 12 fresh PC seeds at the live turn time after the 470-robot screen, with still lines
            "cx.mini.BlackSwans 0.60",             // +21.3
            "pa3k.Manta 1.20",                     // +4.2
            "bndl.LostLion 1.2",                   // +3.5
            "nz.jdc.nano.AralR 1.1",               // +3.0
            // pc-locks round 6 (BENCH-253, PR #890): 12 fresh PC seeds at the live turn time; 12-seed cloud lock held first
            "tango.Recrimpo 2.51",           // +5.1
            // pc-locks round 8 (BENCH-253, PR #905): 12 fresh PC seeds at the live turn time; 12-seed cloud lock held first
            "maribo.Omicron 1.0",            // +1.4
            "pfvicm.Sobieski 7.2.3b",        // +2.3
            "rz.SmallDevil 1.502",           // +2.1
            // pc-locks round 9 (BENCH-253, PR #913): 12 fresh PC seeds at the live turn time; 12-seed cloud lock held first
            "hadur117.mini.JayLexi 0.6",     // +15.8
            // pc-locks round 10 (BENCH-253, PR #922): 12 fresh PC seeds at the live turn time; 12-seed cloud lock held first
            "kawigi.nano.ThnikkaBot 0.9",    // +1.7 (with the moving shield)
            // pc-locks round 13 (BENCH-253, PR #951): 12 fresh PC seeds at the live turn time; 24-seed cloud lock held first
            "tkt.RedShift 1.1.CS.0",         // +1.1
            // pc-locks round 35 (BENCH-253, PR #1095): 24 fresh PC seeds at the live turn time; cloud lock held first
            "dmh.robocode.robot.YellowBird 0.12", // +1.5 (with SHIELD-33 tiny-shot waves)
            // pc-locks round 39 (BENCH-253, PR #1116): 48 fresh PC seeds at the live turn time; cloud lock held first
            "nz.jdc.nano.NeophytePRAL 1.4",       // +1.3
            // pc-locks round 41 (BENCH-253, PR #1138): 48 fresh PC seeds at the live turn time; cloud lock held first
            "sheldor.nano.PointInLineRRAL 1.0.0", // +1.6
            // pc-locks round 43 (BENCH-253, PR #1156): 48 fresh PC seeds at the live turn time; cloud lock held first
            "tobe.calypso.Calypso 4.1",           // +5.1 (with its late exit, round bail and shield fire)
            // pc-locks round 55 (BENCH-334, PR #1270): 48 fresh PC seeds at the live turn time; cloud lock held first
            "mcb.Audace 1.3",                     // +3.15 (with the close-range yield)
            "stelo.MatchupMicro 1.2",             // +6.82 (with the crossing shield)
            "ry.LightningBug 1.0",                // +2.78 (with the crossing shield)
            "bvh.mini.Mjolnir 0.3",               // +3.14 (with the crossing shield)
            // pc-locks round 56 (BENCH-336, PR #1271): 48 fresh PC seeds at the live turn time; cloud lock held first
            "aw.Gilgalad 1.99.5c",                // +28.1 (with the crossing shield)
            "stelo.MatchupMini 1.1",              // +16.3 (with the crossing shield)
            "stelo.MatchupAGF 1.1",               // +14.1 (with the crossing shield)
            "tm.Yuugao 1.0",                      // +10.2 (with the crossing shield)
            // pc-locks round 57 (BENCH-342, PR #1285): 48 fresh PC seeds at the live turn time; cloud lock held first
            "stelo.MoojukNano 1.2",               // +5.0 (with the crossing shield)
            "apc.botM 3.0",                       // +3.6 (with the crossing shield)
            // pc-cigaret (PR #1406): 16 paired PC seeds at the live turn time
            "cx.CigaretBH 1.03",                  // +20.7 (with the crossing shield)
            "cx.mini.Cigaret 1.31",               // +6.1 (with the crossing shield)
            // pc-locks round 70 (BENCH-388, PR #1411): 48 fresh PC seeds at the live turn time; cloud lock held first
            "shu.nitro.LENIN .T34",               // +3.2 (with the crossing shield)
            // pc-lines-zt (BENCH-623, PR #3008): 48 PC seeds at the live turn time, with the crossing shield and the shield fire
            "pi.Dark 10",                         // +11.59 (with the crossing shield and the shield fire)
            // pc-new-form-screen (BENCH-626, PR #3026): the new shield form (this shield list, the shield fire of shieldFires(), `shd.cross=1`, the reference pair off, configs()); 24 PC seeds at stage 2 over master and its A/A copy, the 95% low end above zero on both
            "dev.kurtw.KurtBot 0.3",                 // +14.02 (with the new form)
            "demetrix.ForceMajeure 0.75",            // +9.12 (with the new form)
            "hadur117.nano.Sanara 0.2",              // +3.20 (with the new form)
            // pc-new-form (BENCH-625, PR #3052): the new shield form (this shield list, the shield fire of shieldFires(), `shd.cross=1`, the reference pair off, configs()) on four robots; 48 PC seeds at the live turn time over master and its A/A copy, the 95% low end above zero on both.
            "dam.MogBot 2.9",                        // +5.50 (with the new form)
            "KiraNL.SpaceKees 0.1",                  // +3.25 (with the new form)
            "divineomega.PatrollerBot 1.0",          // +1.92 (with the new form)
            "pi.PineappleBot 1.6",                   // +9.88 (with the new form)
            // pc-new-form-screen2 (BENCH-629, PR #3059): the new shield form on two more robots; 24 PC seeds at the live turn time, 95% low end above zero v master and its A/A copy
            "grybgoofy.GoofyBot 0.10",               // +1.93 (with the new form)
            "mld.jdc.nano.LittleBlackBook 1.0",      // +1.24 (with the new form)
            // pc-removal-lines (BENCH-649, PR #3175; results PR #3205): our own shield with `shd.cross=1` (configs()) on FlowerBot over the removal build; 24 PC seeds at the live turn time, +11.13 v master and +9.40 v its A/A copy
            "deo.FlowerBot 1.0",                     // +11.13
        };
    }
}
