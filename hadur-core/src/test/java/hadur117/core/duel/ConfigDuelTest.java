package hadur117.core.duel;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.HadurCore;
import hadur117.core.model.BattleFacts;
import hadur117.core.model.BotEvent;
import hadur117.core.model.BotInput;
import hadur117.core.model.BotOrders;
import hadur117.core.policy.PowerPolicy;
import hadur117.core.shieldmode.ShieldList;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** CONF-2: a config line's values reach the duel's power, movement, gun and radar against its opponent only. */
class ConfigDuelTest {

    private static final String ENEMY = "a.B 1.0";
    /** Every knob the duel itself reads, at a value that is not the robot's own. */
    private static final String ALL = "config: pow.cap=0.3,pow.floor=0.25,pow.floor-energy=30,pow.gap=40,mov.dist=450,"
        + "mov.dist-hard=1,mov.head-on=0.4,mov.flee-start=260,mov.flee-rate=1,mov.flee-release=420,mov.drive-through=1,"
        + "mov.flat-at=8,mov.decay=3,mov.wall-stick=130,mov.orbit-lead=8,mov.close-cost=3.5,mov.reverse-share=0.7,mov.flip-bias=1.3,mov.plan=1,mov.plan-margin=0.2,gun.trip=1,gun.free=1,gun.undecayed=1,gun.mix=1,gun.static=40,rad.lock=1.5,pow.far-cap=1.2,pow.far-range=600,pow.full-range=300,pow.our-rate=0.3,pow.their-rate=0.05,pow.close-range=200,pow.close-power=2.5,gun.k=60,gun.k-div=8,gun.data-min=12,pow.finish-at=24,pow.finish-need=55,pow.b0=0.8,pow.b1=0.9,pow.b2=1.1,pow.b3=1.2,mov.dist-min=300,mov.dist-max=500,mov.stop-go=2,gun.open=2,rad.reacquire=3,mov.ghost=1 a.B";

    /** One round's orders, and the duel's state at its end. */
    private record Seen(List<BotOrders> orders, String modes, double[] values) {
        double mostFired() {
            double most = 0;
            for (BotOrders o : orders) if (!Double.isNaN(o.firePower())) most = Math.max(most, o.firePower());
            return most;
        }

        double leastFired() {
            double least = Double.POSITIVE_INFINITY;
            for (BotOrders o : orders) if (o.firePower() > 0) least = Math.min(least, o.firePower());
            return least;
        }
    }

    private static Seen play(List<String> lines, int enemies) {
        return play(lines, enemies, 0);
    }

    private static Seen playShots(List<String> lines, double shotPower) {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
        List<BotOrders> orders = new ArrayList<>();
        core.newRound(0);
        double energy = 100;
        for (long t = 1; t <= 300; t++) {
            if (t == 20 || t == 40 || t == 60) energy -= shotPower; // the enemy's first three shots
            List<BotEvent> events = new ArrayList<>();
            events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, energy, 8, 0));
            orders.add(core.tick(new BotInput(t, 0, 200, 300, 0, 0, 100, t <= 20 ? 1.0 : 0, 0.1, 0, 0, 0, 1, events)));
        }
        return new Seen(orders.subList(100, orders.size()), core.duel().liveModes(), core.duel().configValues());
    }

    private static Seen play(List<String> lines, int enemies, double enemySpeed) {
        BattleFacts facts = new BattleFacts(800, 600, enemies, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
        List<BotOrders> orders = new ArrayList<>();
        core.newRound(0);
        for (long t = 1; t <= 300; t++) {
            List<BotEvent> events = new ArrayList<>();
            events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 8, enemySpeed));
            if (enemies > 1) events.add(new BotEvent.Scan("c.D 1.0", -Math.PI / 2, 300, 100, 0, 0));
            // The gun is hot for the first 20 ticks and cool after, so the round fires; the radar points north.
            orders.add(core.tick(new BotInput(t, 0, 200, 300, 0, 0, 100, t <= 20 ? 1.0 : 0, 0.1, 0, 0, 0, enemies, events)));
        }
        return new Seen(orders, core.duel().liveModes(), core.duel().configValues());
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("each duel knob of a config line sets its value against the opponent the line names")
    void knobsReachTheDuel() {
        Seen s = play(List.of(ALL), 1);
        assertTrue(s.modes().contains("config48"), s.modes());
        assertArrayEquals(new double[] {0.3, 0.25, 30, 40, 450, 1, 1, 260, 1, 420, 1, 1, 1.5, 600, 1.2, 300, 8, 3, 0.3, 0.05, 200, 2.5, 130, 3.5, 0.7, 1.3, 60, 8, 12, 24, 55, 0.8, 0.9, 1.1, 1.2, 300, 500, 2, 3, 2, 1, 0.2, 1}, s.values(), 0.0);
        assertTrue(s.modes().contains("gunmix"), s.modes());
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("the orbit lead turns the orbit by where the enemy will be, not where it was scanned")
    void orbitLeadMovesTheOrbit() {
        Seen plain = play(List.of(), 1, 8);
        Seen led = play(List.of("config: mov.orbit-lead=20 a.B"), 1, 8);
        boolean differs = false;
        for (int i = 0; i < plain.orders().size() && !differs; i++) {
            differs = plain.orders().get(i).bodyTurn() != led.orders().get(i).bodyTurn();
        }
        assertTrue(differs, "the drive differs from the plain orbit");
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("the orbit hold keeps the no-wave orbit on its side: it changes side far less than the plain orbit that picks afresh each tick")
    void orbitHoldKeepsTheSide() {
        int plain = orbitSideChanges("config: mov.plan-trace=1 a.B");
        int held = orbitSideChanges("config: mov.orbit-hold=1.5,mov.plan-trace=1 a.B");
        assertTrue(plain > 20, "the plain orbit chatters on this scatter of positions: " + plain);
        assertTrue(held < plain / 4, "the held orbit changes side rarely: " + held + " v " + plain);
    }

    /** The no-wave orbit's side changes (ORB trace lines) over 300 ticks at scattered positions. */
    private static int orbitSideChanges(String line) {
        List<String> trace = new ArrayList<>();
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, trace::add, null, null, ShieldList.parse(List.of(line)));
        core.newRound(0);
        for (long t = 1; t <= 300; t++) {
            List<BotEvent> events = new ArrayList<>();
            double bearing = (t * 2.399963) % (2 * Math.PI) - Math.PI;
            events.add(new BotEvent.Scan(ENEMY, bearing, 150 + (t * 37) % 400, 100, 8, 0));
            core.tick(new BotInput(t, 0, 40 + (t * 97) % 720, 40 + (t * 53) % 520, (t * 0.7) % 6.28, 0, 100, 1.0, 0.1, 0, 0, 0, 1, events));
        }
        int changes = 0;
        String last = null;
        for (String l : trace) {
            if (!l.startsWith("ORB,")) continue;
            String side = l.substring(l.lastIndexOf(',') + 1);
            if (last != null && !side.equals(last)) changes++;
            last = side;
        }
        return changes;
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("a power cap from a config line holds every shot of the round under it")
    void capHoldsThePower() {
        Seen plain = play(List.of(), 1);
        Seen capped = play(List.of("config: pow.cap=0.3 a.B"), 1);
        assertTrue(plain.mostFired() > 0.3, "the round fires above the cap without the line: " + plain.mostFired());
        assertTrue(capped.mostFired() > 0 && capped.mostFired() <= 0.3, "and never with it: " + capped.mostFired());
    }

    @Test
    @Tag("POW-23")
    @DisplayName("a hard-round cap leaves every shot alone while the round has cost no damage")
    void hardCapWaitsForDamage() {
        Seen plain = play(List.of(), 1);
        Seen capped = play(List.of("config: pow.hard-cap=0.3,pow.hard-at=40 a.B"), 1);
        assertEquals(plain.mostFired(), capped.mostFired(), 1e-9, "no damage taken, so the cap is not yet in force");
    }

    @Test
    @Tag("GUN-34")
    @DisplayName("the peak pick is off unless a config sets it, and the knob keeps its range")
    void peakPickIsOffUnlessSet() {
        Seen plain = play(List.of(), 1);
        Seen same = play(List.of("config: gun.peak-k=3 a.Other"), 1);
        assertEquals(plain.mostFired(), same.mostFired(), 1e-9, "a line for another robot changes nothing");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.peak-k=3"));
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.peak-k=12"), "the top of the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.peak-k=13"), "over the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.peak-k=2.5"), "a whole number only");
    }

    @Test
    @Tag("GUN-43")
    @DisplayName("the pass-rule gun is off unless a config sets it, fires when set, and the knob keeps its range")
    void passGunIsOffUnlessSet() {
        Seen plain = play(List.of(), 1, 8);
        Seen other = play(List.of("config: gun.pass=1 a.Other"), 1, 8);
        assertEquals(plain.orders(), other.orders(), "a line for another robot changes nothing");
        Seen on = play(List.of("config: gun.pass=1 a.B"), 1, 8);
        assertTrue(on.mostFired() > 0, "the duel still fires with the pass rule aiming");
        Seen melee = play(List.of("config: gun.pass=1 a.B"), 2, 8);
        assertTrue(melee.orders().size() == 300, "outside a duel the rule is not fed");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.pass=1"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.pass=2"), "over the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.pass=0.5"), "a whole number only");
    }

    @Test
    @Tag("GUN-44")
    @DisplayName("the bait is off unless a config sets it, fires only the least power when set, and the knob keeps its range")
    void baitIsOffUnlessSet() {
        Seen plain = play(List.of(), 1, 8);
        Seen other = play(List.of("config: gun.bait=1 a.Other"), 1, 8);
        assertEquals(plain.orders(), other.orders(), "a line for another robot changes nothing");
        assertTrue(plain.mostFired() > 0.1, "the duel's own gun fires over the least power");
        Seen on = play(List.of("config: gun.bait=1 a.B"), 1, 8);
        assertEquals(0.1, on.mostFired(), 1e-9, "every bait shot goes at the least power");
        Seen melee = play(List.of("config: gun.bait=1 a.B"), 2, 8);
        assertTrue(melee.mostFired() > 0.1, "outside a duel the bait is off");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.bait=1"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.bait=2"), "over the range");
    }

    @Test
    @Tag("GUN-44")
    @DisplayName("the bait drops for the battle once under a quarter of the last 20 bullets are shot down after the first 400 ticks, and after a round with no shielder")
    void baitDropsWhenNotShotDown() {
        // Shot down while the shield learns, then every bullet missing from tick 420: the bait holds until then and drops after.
        double[] most = baitRun(true);
        assertEquals(0.1, most[0], 1e-9, "the bait fires the least power while its bullets are shot down");
        assertTrue(most[1] > 0.1, "dropped, the duel's own gun fires over the least power: " + most[1]);
        // No bullet ever shot down: the first round plays the bait, the next round has dropped it.
        double[] none = baitRun(false);
        assertEquals(0.1, none[0], 1e-9, "the first round plays the bait");
        assertTrue(none[2] > 0.1, "the round after a round with no shielder plays the duel's own gun: " + none[2]);
    }

    /** Most power fired: [0] round one to tick 400, [1] round one after tick 470, [2] round two. */
    private static double[] baitRun(boolean shotDown) {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, 2);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(List.of("config: gun.bait=1 a.B")));
        double[] most = new double[3];
        for (int round = 0; round < 2; round++) {
            core.newRound(round);
            for (long t = 1; t <= 600; t++) {
                List<BotEvent> events = new ArrayList<>();
                events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 0, 0));
                if (round == 0 && t > 30 && t % 2 == 0) {
                    if (shotDown && t < 420) events.add(new BotEvent.BulletHitBullet(0.1, 400, 300, 0.1));
                    else events.add(new BotEvent.BulletMissed(0.1));
                }
                BotOrders o = core.tick(new BotInput(t, 0, 200, 300, 0, 0, 100, t <= 20 ? 1.0 : 0, 0.1, 0, 0, 0, 1, events));
                if (Double.isNaN(o.firePower())) continue;
                int slot = round == 1 ? 2 : t <= 400 ? 0 : t > 470 ? 1 : -1;
                if (slot >= 0) most[slot] = Math.max(most[slot], o.firePower());
            }
        }
        return most;
    }

    @Test
    @Tag("GUN-45")
    @DisplayName("over its floor the bait shoots at the spend power, at or under it the least power, and the knobs keep their ranges")
    void baitSpendsDownToItsFloor() {
        String line = "config: gun.bait=1,gun.bait-floor=90,gun.bait-spend=1 a.B";
        assertEquals(1.0, baitTrace(line, 100)[0][1], 1e-9, "over the floor every bait shot spends");
        assertEquals(0.1, baitTrace(line, 85)[0][1], 1e-9, "at or under the floor the bait is back at the least power");
        assertEquals(0.1, baitTrace("config: gun.bait=1 a.B", 100)[0][1], 1e-9, "no floor, no spend");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.bait-floor=90,gun.bait-spend=1"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.bait-floor=101"), "over the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.bait-spend=0.05"), "under the range");
    }

    @Test
    @Tag("GUN-46")
    @DisplayName("dumped spend shots wait out the first round's trial; a quiet spell at the floor lays the next shots off the line; the knobs keep their ranges")
    void baitDumpsWideAndPokesAfterAQuietSpell() {
        String spend = "gun.bait=1,gun.bait-floor=90,gun.bait-spend=1";
        double[][] dumped = baitTrace("config: " + spend + ",gun.bait-dump=1 a.B", 100);
        assertEquals(0.1, dumped[0][0], 1e-9, "no spend shot in the first round's trial");
        assertEquals(1.0, dumped[0][1], 1e-9, "spend shots once the trial is over");
        double[][] plain = baitTrace("config: " + spend + " a.B", 85);
        double[][] poked = baitTrace("config: " + spend + ",gun.bait-poke=300 a.B", 85);
        for (int t = 1; t <= 300; t++) {
            assertEquals(plain[1][t], poked[1][t], 1e-12, "no poke before the quiet spell ends, tick " + t);
        }
        boolean moved = false;
        for (int t = 302; t < 600; t++) moved |= Math.abs(plain[1][t] - poked[1][t]) > 1e-6;
        assertTrue(moved, "past the quiet spell the gun is laid off the line");
        assertEquals(0.1, poked[0][1], 1e-9, "pokes go at the least power");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.bait-poke=300,gun.bait-dump=1"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.bait-poke=2001"), "over the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.bait-dump=2"), "over the range");
    }

    /**
     * One first round with the bait's bullets all shot down, at a fixed energy: [0][0] most power fired to tick 40,
     * [0][1] most power fired after tick 60, [1][t] the gun turn ordered at tick t.
     */
    private static double[][] baitTrace(String line, double energy) {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(List.of(line)));
        double[][] out = {new double[2], new double[601]};
        core.newRound(0);
        for (long t = 1; t <= 600; t++) {
            List<BotEvent> events = new ArrayList<>();
            events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 0, 0));
            if (t > 30 && t % 2 == 0) events.add(new BotEvent.BulletHitBullet(0.1, 400, 300, 0.1));
            BotOrders o = core.tick(new BotInput(t, 0, 200, 300, 0, 0, energy, t <= 20 ? 1.0 : 0, 0.1, 0, 0, 0, 1, events));
            out[1][(int) t] = o.gunTurn();
            if (Double.isNaN(o.firePower())) continue;
            if (t <= 40) out[0][0] = Math.max(out[0][0], o.firePower());
            if (t > 60) out[0][1] = Math.max(out[0][1], o.firePower());
        }
        return out;
    }

    @Test
    @Tag("GUN-35")
    @DisplayName("the sampled aim is off unless a config sets it, and the knob keeps its range")
    void sampledAimIsOffUnlessSet() {
        Seen plain = play(List.of(), 1);
        Seen same = play(List.of("config: gun.sample-t=0.2 a.Other"), 1);
        assertEquals(plain.mostFired(), same.mostFired(), 1e-9, "a line for another robot changes nothing");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.sample-t=0.2"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.sample-t=1.5"), "over the range");
    }

    @Test
    @Tag("POW-29")
    @DisplayName("the lead-linked floor is off unless a config sets it, rises with the energy lead, and the knobs keep their ranges")
    void leadFloorIsOffUnlessSet() {
        Seen plain = play(List.of("config: pow.cap=3 a.B"), 1);
        Seen same = play(List.of("config: pow.lead-slope=0.02 a.Other"), 1);
        assertEquals(plain.mostFired(), same.mostFired(), 1e-9, "a line for another robot changes nothing");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("pow.lead-slope=0.02,pow.lead-base=0.3"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("pow.lead-slope=0.5"), "over the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("pow.lead-base=0.05"), "under the range");
        assertEquals(0.3, hadur117.core.policy.PowerPolicy.leadFloor(0.3, 0.02, 50, 60), 1e-9, "no floor rise without a lead");
        assertEquals(0.7, hadur117.core.policy.PowerPolicy.leadFloor(0.3, 0.02, 80, 60), 1e-9, "0.3 plus 0.02 for 20 of lead");
    }

    @Test
    @Tag("POW-29")
    @DisplayName("the lead-linked floor never lowers a shot, a power cap still wins over it, and it is a duel rule")
    void leadFloorNeverLowersTheShotsAndTheCapWins() {
        Seen plain = play(List.of("config: pow.cap=3 a.B"), 1);
        Seen floored = play(List.of("config: pow.lead-slope=0.05,pow.lead-base=1 a.B"), 1);
        assertTrue(floored.leastFired() >= plain.leastFired() - 1e-9, "no shot under the plain one: " + floored.leastFired());
        Seen cappedOnly = play(List.of("config: pow.cap=0.3 a.B"), 1);
        Seen capped = play(List.of("config: pow.cap=0.3,pow.lead-slope=0.05,pow.lead-base=1 a.B"), 1);
        assertTrue(cappedOnly.mostFired() <= 0.3 + 1e-9, "cap alone: " + cappedOnly.mostFired());
        assertTrue(capped.mostFired() > 0 && capped.mostFired() <= 0.3 + 1e-9, "the cap holds over the floor: " + capped.mostFired());
        Seen meleePlain = play(List.of("config: pow.cap=3 a.B"), 2);
        Seen melee = play(List.of("config: pow.lead-slope=0.05,pow.lead-base=1 a.B"), 2);
        assertEquals(meleePlain.mostFired(), melee.mostFired(), 1e-9, "the floor is a duel rule");
    }

    @Test
    @Tag("POW-32")
    @DisplayName("a cap lead lifts the power cap only at that energy lead, and is off unless set")
    void capLeadLiftsTheCapOnlyAtTheLead() {
        Seen capped = play(List.of("config: pow.cap=0.3,pow.lead-slope=0.05,pow.lead-base=1 a.B"), 1);
        assertTrue(capped.mostFired() <= 0.3 + 1e-9, "without the cap lead the cap holds: " + capped.mostFired());
        Seen never = play(List.of("config: pow.cap=0.3,pow.cap-lead=100,pow.lead-slope=0.05,pow.lead-base=1 a.B"), 1);
        assertTrue(never.mostFired() <= 0.3 + 1e-9, "a lead never reached leaves the cap on: " + never.mostFired());
        Seen lifted = play(List.of("config: pow.cap=0.3,pow.cap-lead=0,pow.lead-slope=0.05,pow.lead-base=1 a.B"), 1);
        assertTrue(lifted.mostFired() > 0.3 + 1e-9, "at the lead the cap is lifted: " + lifted.mostFired());
        Seen meleeCapped = play(List.of("config: pow.cap=0.3 a.B"), 2);
        Seen melee = play(List.of("config: pow.cap=0.3,pow.cap-lead=0 a.B"), 2);
        assertEquals(meleeCapped.mostFired(), melee.mostFired(), 1e-9, "the cap lead is a duel rule");
    }

    @Test
    @Tag("POW-33")
    @DisplayName("the light-opener cap holds only in a round whose first three enemy shots average under 0.6, and only until the lead lifts it")
    void lightOpenerCapHoldsOnlyAfterALightOpening() {
        Seen plain = playShots(List.of(), 0.2);
        assertTrue(plain.mostFired() > 0.2 + 1e-9, "without a line the gun fires past 0.2: " + plain.mostFired());
        Seen light = playShots(List.of("config: pow.lo-cap=0.2 a.B"), 0.2);
        assertTrue(light.mostFired() <= 0.2 + 1e-9, "after a light opening the cap holds: " + light.mostFired());
        Seen heavy = playShots(List.of("config: pow.lo-cap=0.2 a.B"), 1.5);
        Seen heavyPlain = playShots(List.of(), 1.5);
        assertEquals(heavyPlain.mostFired(), heavy.mostFired(), 1e-9, "a heavy opening leaves the cap off");
        Seen lifted = playShots(List.of("config: pow.lo-cap=0.2,pow.lo-lead=0 a.B"), 0.2);
        assertEquals(plain.mostFired(), lifted.mostFired(), 1e-9, "at the lead the cap is lifted");
    }

    @Test
    @Tag("POW-34")
    @DisplayName("the rich floor is off unless a config sets it, holds while the enemy has the energy, and a cap or melee play as without it")
    void richFloorHoldsWhileTheEnemyHasEnergy() {
        Seen plain = play(List.of("config: pow.cap=3 a.B"), 1);
        Seen same = play(List.of("config: pow.rich-power=2.5 a.Other"), 1);
        assertEquals(plain.mostFired(), same.mostFired(), 1e-9, "a line for another robot changes nothing");
        Seen rich = play(List.of("config: pow.rich-power=2.5,pow.rich-energy=50 a.B"), 1);
        assertTrue(rich.leastFired() >= 2.4 - 1e-9, "every shot at a rich enemy goes at the floor: " + rich.leastFired());
        Seen poorPlain = playShots(List.of(), 3.0);
        Seen poor = playShots(List.of("config: pow.rich-power=2.5,pow.rich-energy=100 a.B"), 3.0);
        assertEquals(poorPlain.mostFired(), poor.mostFired(), 1e-9, "an enemy under the energy leaves the floor off");
        Seen lo = playShots(List.of("config: pow.lo-cap=0.2,pow.rich-power=2.5 a.B"), 0.2);
        assertTrue(lo.mostFired() <= 0.2 + 1e-9, "the light-opener cap holds over the floor: " + lo.mostFired());
        Seen capped = play(List.of("config: pow.cap=0.3,pow.rich-power=2.5 a.B"), 1);
        assertTrue(capped.mostFired() <= 0.3 + 1e-9, "the cap holds over the floor: " + capped.mostFired());
        Seen melee = play(List.of("config: pow.rich-power=2.5 a.B"), 2);
        Seen meleePlain = play(List.of("config: pow.cap=3 a.B"), 2);
        assertEquals(meleePlain.mostFired(), melee.mostFired(), 1e-9, "a duel rule");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("pow.rich-power=1.9,pow.rich-energy=50"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("pow.rich-power=3.5"), "over the range");
    }

    @Test
    @Tag("GUN-39")
    @DisplayName("the idle line is off unless a config sets it, raises the idle shot to its power, and the knobs keep their ranges")
    void idleLineIsOffUnlessSet() {
        Seen plain = play(List.of("config: pow.cap=3 a.B"), 1);
        Seen same = play(List.of("config: gun.idle-line=30 a.Other"), 1);
        assertEquals(plain.mostFired(), same.mostFired(), 1e-9, "a line for another robot changes nothing");
        Seen idle = play(List.of("config: gun.idle-line=1,gun.idle-power=2.5 a.B"), 1);
        assertTrue(idle.mostFired() >= plain.mostFired() - 1e-9, "no shot under the plain one: " + idle.mostFired());
        assertTrue(idle.leastFired() >= 2.4, "every shot of a silent enemy goes at the idle power: " + idle.leastFired());
        Seen capped = play(List.of("config: pow.cap=0.3,gun.idle-line=1,gun.idle-power=2.5 a.B"), 1);
        assertTrue(capped.mostFired() <= 0.3 + 1e-9, "the cap holds over the idle power: " + capped.mostFired());
        Seen melee = play(List.of("config: gun.idle-line=1,gun.idle-power=2.5 a.B"), 2);
        Seen meleePlain = play(List.of("config: pow.cap=3 a.B"), 2);
        assertEquals(meleePlain.mostFired(), melee.mostFired(), 1e-9, "a duel rule");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.idle-line=30,gun.idle-power=1.5"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.idle-line=500"), "over the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.idle-power=0.05"), "under the range");
    }

    @Test
    @Tag("POW-28")
    @DisplayName("bait and rhythm are off unless a config sets them, and the knobs keep their ranges")
    void baitAndRhythmAreOffUnlessSet() {
        Seen plain = play(List.of(), 1);
        Seen same = play(List.of("config: pow.bait=40 a.Other"), 1);
        assertEquals(plain.mostFired(), same.mostFired(), 1e-9, "a line for another robot changes nothing");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("pow.bait=40,pow.rhythm=2"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("pow.bait=2"), "under the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("pow.rhythm=30"), "over the range");
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("bait holds fire after a normal heavy shot and not otherwise")
    void baitHoldsAfterAHeavyShot() {
        Seen plain = play(List.of(), 1);
        Seen bait = play(List.of("config: pow.bait=400 a.B"), 1);
        int plainShots = 0;
        int baitShots = 0;
        for (BotOrders o : plain.orders()) if (o.firePower() > 0) plainShots++;
        for (BotOrders o : bait.orders()) if (o.firePower() > 0) baitShots++;
        assertTrue(plain.mostFired() >= 1.5, "the plain round fires heavy: " + plain.mostFired());
        assertTrue(baitShots < plainShots, "bait fires less after a heavy shot: " + baitShots + " v " + plainShots);
    }

    @Test
    @Tag("MOVE-110")
    @DisplayName("a view-learn line changes nothing while no bullet has hit us")
    void viewLearnWaitsForHits() {
        Seen plain = play(List.of(), 1);
        Seen learned = play(List.of("config: mov.view-learn=3 a.B"), 1);
        assertEquals(plain.mostFired(), learned.mostFired(), 1e-9, "no hit yet, so every view keeps its own weight");
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("a visit line gives the view its share against the robot it names, and no line leaves it off")
    void visitLineReachesTheSurf() {
        assertEquals(0.0, duelAfter(List.of()).visitShare(), 0.0, "no line: off");
        assertEquals(0, duelAfter(List.of()).visitCount(), "no line: nothing filed");
        DuelController on = duelAfter(List.of("config: mov.visit=0.5 a.B"));
        assertEquals(0.5, on.visitShare(), 0.0);
        assertTrue(on.visitCount() > 0, "the enemy's waves that passed us are filed, bullet or not");
        assertEquals(0.0, duelAfter(List.of("config: mov.visit=0.5 c.D")).visitShare(), 0.0, "another robot's line");
    }

    @Test
    @Tag("VISIT-2")
    @DisplayName("a shots-only visit line files no wave while the enemy has not fired")
    void visitShotsOnlyWaitsForBullets() {
        DuelController shots = duelAfter(List.of("config: mov.visit=0.5,mov.visit-shots=1 a.B"));
        assertEquals(0.5, shots.visitShare(), 0.0);
        assertEquals(0, shots.visitCount(), "the enemy never fired in this round");
    }

    @Test
    @Tag("COUNTER-1")
    @Tag("COUNTER-2")
    @Tag("COUNTER-3")
    @Tag("COUNTER-4")
    @Tag("COUNTER-5")
    @DisplayName("each counter-movement line reaches the surf against the robot it names, and no line leaves all five off")
    void counterMoveLinesReachTheSurf() {
        DuelController plain = duelAfter(List.of());
        assertFalse(plain.goToAlways());
        assertEquals(0.0, plain.nearCost(), 0.0);
        assertEquals(0.0, plain.mix(), 0.0);
        assertEquals(0.0, plain.gear(), 0.0);
        assertEquals(0.0, plain.flutter(), 0.0);
        DuelController on = duelAfter(List.of("config: mov.goto=1,mov.near=0.5,mov.mix=0.3,mov.gear=4,mov.flutter=1 a.B"));
        assertTrue(on.goToAlways());
        assertEquals(0.5, on.nearCost(), 0.0);
        assertEquals(0.3, on.mix(), 0.0);
        assertEquals(4.0, on.gear(), 0.0);
        assertEquals(1.0, on.flutter(), 0.0);
        DuelController other = duelAfter(List.of("config: mov.goto=1,mov.near=0.5,mov.mix=0.3,mov.gear=4 c.D"));
        assertFalse(other.goToAlways(), "another robot's line");
        assertEquals(0.0, other.mix(), 0.0);
        assertEquals(0.0, other.gear(), 0.0);
        assertEquals(-0.5, duelAfter(List.of("config: mov.goto=1,mov.near=-0.5 a.B")).nearCost(), 0.0, "below 0: the farther end");
    }

    @Test
    @Tag("CROWD-1")
    @DisplayName("an engine line turns the danger crowd on against the robot it names, and no line leaves it off")
    void engineLineTurnsTheCrowdOn() {
        assertEquals(-1, duelAfter(List.of()).crowdBullets(), "no line: no crowd");
        assertEquals(0, duelAfter(List.of("config: mov.engine=1 a.B")).crowdBullets(), "on, and no bullet seen in this round");
        assertEquals(-1, duelAfter(List.of("config: mov.engine=1 c.D")).crowdBullets(), "another robot's line");
    }

    /** The orders of a round with our body held at a place, driving east at speed 2 with a cool gun, the enemy standing north of us. */
    private static List<BotOrders> held(String line, double y) {
        return held(y, line);
    }

    private static List<BotOrders> held(double y, String... lines) {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(List.of(lines)));
        List<BotOrders> orders = new ArrayList<>();
        core.newRound(0);
        for (long t = 1; t <= 120; t++) {
            List<BotEvent> events = new ArrayList<>();
            events.add(new BotEvent.Scan(ENEMY, -Math.PI / 2, 400, 100, 0, 0));
            orders.add(core.tick(new BotInput(t, 0, 200, y, Math.PI / 2, 2, 100, t <= 20 ? 1.0 : 0, 0.1, 0, 0, 0, 1, events)));
        }
        return orders;
    }

    private static List<BotOrders> shots(List<BotOrders> orders) {
        return orders.stream().filter(o -> o.firePower() > 0).toList();
    }

    @Test
    @Tag("GLIDE-1")
    @Tag("GLIDE-2")
    @DisplayName("with the glide on a shot leaves only where the body can touch a wall, at power 3 and either side of a standing enemy's middle")
    void glideFiresOnTheWallOnly() {
        String line = "config: mov.engine=2,mov.glide=1 a.B";
        assertTrue(!shots(held("config: mov.engine=2 a.B", 100)).isEmpty(), "without it shots leave in the open");
        assertEquals(0, shots(held(line, 100)).size(), "with it none does");
        assertEquals(0, shots(held(line.replace("glide=1", "glide=0"), 100)).size() - shots(held("config: mov.engine=2 a.B", 100)).size());
        List<BotOrders> wall = shots(held(line, 18.2));
        assertTrue(wall.size() > 10, "on the wall they do: " + wall.size());
        for (BotOrders o : wall) {
            assertEquals(3.0, o.firePower(), 0.0);
            assertEquals(2.02, o.maxVelocity(), 1e-9);
        }
        List<BotOrders> tabled = shots(held(18.2, line, "x5-power: a.B", "fire-gap: 100 a.B"));
        assertEquals(wall.size(), tabled.size(), "a fire gap does not hold a touch shot");
        for (BotOrders o : tabled) assertEquals(3.0, o.firePower(), 0.0, "nor does the x.x5 table lower one");
        double most = wall.stream().mapToDouble(BotOrders::gunTurn).max().orElseThrow();
        double least = wall.stream().mapToDouble(BotOrders::gunTurn).min().orElseThrow();
        assertEquals(2 * Math.atan(9.0 / 400), most - least, 0.003, "the aim goes 9 px to each side");
    }

    @Test
    @Tag("VISIT-1")
    @DisplayName("the visit view keeps its crossings from round to round against the robot its line names")
    void visitViewOutlivesTheRound() {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(List.of("config: mov.visit=0.5 a.B")));
        int before = 0;
        for (int round = 0; round < 3; round++) {
            core.newRound(round);
            for (long t = 1; t <= 200; t++) {
                List<BotEvent> events = new ArrayList<>();
                events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 8, 0));
                core.tick(new BotInput(t, round, 200, 300, 0, 0, 100, t <= 20 ? 1.0 : 0, 0.1, 0, 0, 0, 1, events));
            }
            int now = core.duel().visitCount();
            assertTrue(now > before + 100, "round " + round + ": " + before + " crossings became " + now);
            assertEquals(0.5, core.duel().visitShare(), 0.0);
            before = now;
        }
    }

    /** The duel after one 300-tick round against {@code a.B}, which stands 400 px east and never fires. */
    private static DuelController duelAfter(List<String> lines) {
        BattleFacts facts = new BattleFacts(800, 600, 1, List.of(), "", 100, 0, 1);
        HadurCore core = new HadurCore(facts, r -> { }, null, null, ShieldList.parse(lines));
        core.newRound(0);
        for (long t = 1; t <= 300; t++) {
            List<BotEvent> events = new ArrayList<>();
            events.add(new BotEvent.Scan(ENEMY, Math.PI / 2, 400, 100, 8, 0));
            core.tick(new BotInput(t, 0, 200, 300, 0, 0, 100, t <= 20 ? 1.0 : 0, 0.1, 0, 0, 0, 1, events));
        }
        return core.duel();
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("where a config sets a floor above its cap the cap wins, and no shot leaves above it")
    void capStandsOverTheFloor() {
        Seen s = play(List.of("config: pow.cap=0.3,pow.floor=1.5,pow.floor-energy=0 a.B"), 1);
        assertEquals(0.3, s.values()[1], "the floor is held at the cap");
        assertTrue(s.mostFired() > 0 && s.mostFired() <= 0.3, "no shot above the cap: " + s.mostFired());
        Seen older = play(List.of("power-cap: a.B", "config: pow.floor=1.5 a.B"), 1);
        assertEquals(DuelController.CAP_POWER, older.values()[1], "an older cap line holds a config floor too");
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("a config's floor stands over an older power band that would scale the shot under it")
    void floorStandsOverABand() {
        List<String> band = List.of("power-band: 0.2 0.2 0.2 0.2 a.B");
        Seen banded = play(band, 1);
        assertTrue(banded.leastFired() < 1.0, "the band alone fires light: " + banded.leastFired());
        Seen floored = play(List.of(band.get(0), "config: pow.floor=1.0,pow.floor-energy=0 a.B"), 1);
        assertTrue(floored.leastFired() >= 1.0, "with the floor no shot is under it: " + floored.leastFired());
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("a band knob sets its multiplier over an older band line and leaves the other three alone")
    void bandKnobsMergeOverAnOlderBand() {
        Seen s = play(List.of("power-band: 0.5 0.6 0.7 0.8 a.B", "config: pow.b2=1.5 a.B"), 1);
        assertArrayEquals(new double[] {0.5, 0.6, 1.5, 0.8}, new double[] {s.values()[31], s.values()[32], s.values()[33], s.values()[34]}, 0.0);
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("the radar lock turns by the config's multiple of the angle to the enemy")
    void radarLockTakesItsGain() {
        Seen plain = play(List.of(), 1);
        Seen tuned = play(List.of("config: rad.lock=1.5 a.B"), 1);
        // The enemy is scanned due east of a radar pointing north: a quarter turn away.
        assertEquals(Math.PI, plain.orders().get(0).radarTurn(), 1e-9);
        assertEquals(0.75 * Math.PI, tuned.orders().get(0).radarTurn(), 1e-9);
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("an opponent no config line names is played exactly as with no config lines at all")
    void othersPlayAsBefore() {
        Seen plain = play(List.of(), 1);
        Seen other = play(List.of(ALL.replace(" a.B", " x.Y")), 1);
        assertEquals(plain.orders(), other.orders(), "tick for tick");
        assertFalse(other.modes().contains("config"), other.modes());
        double[] v = other.values();
        assertTrue(Double.isNaN(v[0]) && Double.isNaN(v[1]) && Double.isNaN(v[4]), "no cap, floor or pin");
        assertArrayEquals(new double[] {DuelController.HARD_ENERGY, 0, 0, 0, DuelController.FLEE_START,
            DuelController.FLEE_RATE, DuelController.FLEE_RELEASE, 0, 0, DuelController.RADAR_LOCK,
            PowerPolicy.POW_5_RANGE, PowerPolicy.POW_5_CAP, PowerPolicy.POW_3_RANGE},
            new double[] {v[2], v[3], v[5], v[6], v[7], v[8], v[9], v[10], v[11], v[12], v[13], v[14], v[15]}, 0.0);
        assertEquals(4.5, v[16], "the flattener threshold is master's");
        assertEquals(1.8, v[17], "the decay is master's");
        assertEquals(160, v[22], "the wall stick is master's");
        assertEquals(2.5, v[23], "the close cost is master's");
        assertEquals(0.5, v[24], "the reversal share is master's");
        assertArrayEquals(new double[] {PowerPolicy.OUR_RATE, PowerPolicy.THEIR_RATE, 150.0, 2.95},
            new double[] {v[18], v[19], v[20], v[21]}, 0.0);
        assertEquals(1.0, v[25], "the flip bias is neutral");
        assertArrayEquals(new double[] {100, 10, 9}, new double[] {v[26], v[27], v[28]}, 0.0, "the main gun's k, divisor and warm-up are the gun's own");
        assertArrayEquals(new double[] {16, 40, 1, 1, 1, 1}, new double[] {v[29], v[30], v[31], v[32], v[33], v[34]}, 0.0,
            "the finish thresholds are END-1's own and no band scales the shot");
        assertArrayEquals(new double[] {400, 650, 0, 1, 0}, new double[] {v[35], v[36], v[37], v[38], v[39]}, 0.0,
            "the distance band, stop-and-go, radar re-acquire and opening gun are master's");
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("a config line never acts in melee, even against the opponent it names")
    void notInMelee() {
        Seen melee = play(List.of(ALL), 2);
        Seen plain = play(List.of(), 2);
        assertFalse(melee.modes().contains("config"), melee.modes());
        assertEquals(plain.orders(), melee.orders(), "tick for tick");
    }

    @Test
    @Tag("CONF-2")
    @DisplayName("a flee release under the flee start is raised to it, and a hard pin needs a pinned distance")
    void valuesAreKeptSane() {
        Seen s = play(List.of("config: mov.flee-start=400,mov.flee-release=200,mov.dist-hard=1 a.B"), 1);
        double[] v = s.values();
        assertEquals(400, v[7]);
        assertEquals(400, v[9], "the release never sits inside the start");
        assertEquals(0, v[5], "no distance is pinned, so nothing is hard");
    }

    @Test
    @Tag("GUN-37")
    @DisplayName("covering angles are off unless a config sets them, and the knob keeps its range")
    void coverIsOffUnlessSet() {
        Seen plain = play(List.of(), 1);
        Seen same = play(List.of("config: gun.cover=3 a.Other"), 1);
        assertEquals(plain.mostFired(), same.mostFired(), 1e-9, "a line for another robot changes nothing");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover=3"));
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover=5"), "the top of the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover=6"), "over the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover=1.5"), "a whole number only");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover=3,gun.cover-w=0.5,gun.cover-keep=0.5"));
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover=3,gun.cover-pmax=0.7"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover-pmax=3.5"), "over the range");
        assertNotNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover=3,gun.swap=0.1,gun.swap-min=1,gun.swap-margin=1.2"));
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.swap=1.5"), "over the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover-w=0"), "under the range");
        assertNull(hadur117.core.shieldmode.OpponentConfig.parse("gun.cover-keep=1.5"), "over the range");
    }
}
