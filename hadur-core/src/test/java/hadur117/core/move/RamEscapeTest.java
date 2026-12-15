package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.BotOrders;
import hadur117.core.model.RobotState;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;
import hadur117.core.physics.DiaUtils;
import hadur117.core.physics.MovementPredictor;
import hadur117.core.physics.Rules;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** RAM-2: the escape keeps a charging rammer further away than standing, orbiting or the 3.4 response. */
class RamEscapeTest {

    static final BattleField FIELD = new BattleField(800, 600);
    static final MovementPredictor PREDICTOR = new MovementPredictor(FIELD);

    private static RobotState state(double x, double y, double heading, double velocity, long time) {
        return RobotState.newBuilder().setLocation(new Point2D.Double(x, y))
            .setHeading(heading).setVelocity(velocity).setTime(time).build();
    }

    /**
     * Plays a pure-pursuit rammer at full speed against us driven by {@code escape} for
     * {@code ticks} ticks and returns the closest it came.
     */
    private static double closestApproach(RobotState me, RobotState rammer, int ticks) {
        RamEscape escape = new RamEscape(FIELD, PREDICTOR);
        double min = Double.POSITIVE_INFINITY;
        double ex = rammer.location.x;
        double ey = rammer.location.y;
        double eh = rammer.heading;
        double ev = rammer.velocity;
        for (int t = 0; t < ticks; t++) {
            RobotState enemy = state(ex, ey, eh, ev, me.time);
            BotOrders.Builder orders = BotOrders.builder();
            escape.move(orders, me, enemy);
            BotOrders o = orders.build();
            me = PREDICTOR.predict(me, o.ahead(), o.bodyTurn(), o.maxVelocity(), 1, false);
            double want = Math.atan2(me.location.x - ex, me.location.y - ey);
            double turn = Rules.getTurnRateRadians(ev);
            eh += DiaUtils.limit(-turn, Angles.normalRelativeAngle(want - eh), turn);
            ev = Math.min(8, ev + 1);
            ex = DiaUtils.limit(18, ex + Math.sin(eh) * ev, 782);
            ey = DiaUtils.limit(18, ey + Math.cos(eh) * ev, 582);
            min = Math.min(min, me.location.distance(ex, ey));
        }
        return min;
    }

    @Test
    @Tag("RAM-2")
    @DisplayName("RAM-2: in open field the escape keeps a pursuing rammer beyond 100 px for 60 ticks")
    void openFieldKeepsTheRammerOut() {
        RobotState me = state(400, 300, 0, 0, 0);
        RobotState rammer = state(400, 120, 0, 8, 0);
        double min = closestApproach(me, rammer, 60);
        assertTrue(min > 100, "closest approach " + min + " px; a rammer fires inside 100 px");
    }

    @Test
    @Tag("RAM-2")
    @DisplayName("RAM-2: from a wall the escape still slides away rather than being pinned")
    void fromAWallItSlidesAway() {
        // Backed against the bottom wall with the rammer coming straight down at us.
        RobotState me = state(400, 40, Math.PI / 2, 0, 0);
        RobotState rammer = state(400, 250, Math.PI, 8, 0);
        double min = closestApproach(me, rammer, 40);
        assertTrue(min > 60, "closest approach " + min + " px");
    }

    @Test
    @Tag("RAM-2")
    @DisplayName("RAM-2: the drive is full speed, back-as-front")
    void fullSpeedBackAsFront() {
        RamEscape escape = new RamEscape(FIELD, PREDICTOR);
        BotOrders.Builder orders = BotOrders.builder();
        escape.move(orders, state(400, 300, 0, 0, 0), state(400, 150, 0, 8, 0));
        BotOrders o = orders.build();
        assertEquals(8.0, o.maxVelocity());
        assertTrue(Math.abs(o.bodyTurn()) <= Math.PI / 2 + 1e-9, "never turns more than a quarter: " + o);
    }

    @Test
    @Tag("RAM-2")
    @DisplayName("RAM-2: the same inputs choose the same heading (CORE-2)")
    void deterministic() {
        RobotState me = state(300, 200, 1.0, 5, 10);
        RobotState rammer = state(420, 330, 4.0, 8, 10);
        double a = new RamEscape(FIELD, PREDICTOR).choose(me, rammer);
        double b = new RamEscape(FIELD, PREDICTOR).choose(me, rammer);
        assertEquals(a, b);
    }

    @Test
    @Tag("RAM-2")
    @DisplayName("RAM-2: a rammer charging in reverse is played along its direction of travel")
    void reversingRammerIsPlayedTheWayItTravels() {
        RobotState me = state(400, 300, 0, 0, 0);
        // Heading south, away from us, but driving backward: it travels north, at us.
        RobotState backward = state(400, 150, Math.PI, -8, 0);
        RobotState forward = state(400, 150, 0, 8, 0);
        assertEquals(new RamEscape(FIELD, PREDICTOR).choose(me, forward),
            new RamEscape(FIELD, PREDICTOR).choose(me, backward), 1e-9);
    }

    @Test
    @Tag("RAM-2")
    @DisplayName("RAM-2: the chosen heading points away from the rammer, not toward it")
    void headsAway() {
        RobotState me = state(400, 300, 0, 0, 0);
        RobotState rammer = state(400, 150, 0, 8, 0);
        double h = new RamEscape(FIELD, PREDICTOR).choose(me, rammer);
        double toRammer = DiaUtils.absoluteBearing(me.location, rammer.location);
        assertTrue(Math.abs(Angles.normalRelativeAngle(h - toRammer)) > Math.PI / 2,
            "heading " + h + " vs bearing to the rammer " + toRammer);
    }

    @Test
    @Tag("RAM-5")
    @DisplayName("RAM-5: with the dodge on, the escape leaves the path a linear shot is led at; off, it keeps it")
    void dodgesTheLinearShot() {
        // Driving east-north-east at full speed (the plain escape's own pick here), away from a
        // rammer 100 px west, which fires power 3 led for that line.
        double ene = 5 * Math.PI / 12;
        RobotState me = state(400, 300, ene, 8, 100);
        RobotState rammer = state(300, 300, Math.PI / 2, 8, 100);
        RamEscape off = new RamEscape(FIELD, PREDICTOR);
        RamEscape on = new RamEscape(FIELD, PREDICTOR);
        on.onEnemyShot(99, 300, 300, 3.0, state(400 - 8 * Math.sin(ene), 300 - 8 * Math.cos(ene), ene, 8, 99));
        assertEquals(1, on.shotsInFlight());
        BotOrders.Builder a = BotOrders.builder();
        off.move(a, me, rammer, false);
        BotOrders.Builder b = BotOrders.builder();
        on.move(b, me, rammer, true);
        double plain = off.lastHeading();
        assertEquals(ene, plain, 1e-9);
        double dodged = on.lastHeading();
        // The bullet is led along the plain escape's line, so the dodge turns off it.
        assertTrue(Math.abs(Angles.normalRelativeAngle(dodged - plain)) > 0.2, plain + " vs " + dodged);
        on.initRound();
        assertEquals(0, on.shotsInFlight(), "a new round carries no shot");
    }

    @Test
    @Tag("RAM-35")
    @DisplayName("RAM-35: the learned crossing density moves the escape off a hot guess factor, stays silent until read, and is forgotten")
    void densityPricesTheCrossing() {
        double ene = 5 * Math.PI / 12;
        RobotState me = state(400, 300, ene, 8, 100);
        RobotState rammer = state(300, 300, Math.PI / 2, 8, 100);
        RobotState aimedAt = state(400 - 8 * Math.sin(ene), 300 - 8 * Math.cos(ene), ene, 8, 99);
        RamEscape off = new RamEscape(FIELD, PREDICTOR);
        off.onEnemyShot(99, 300, 300, 3.0, aimedAt);
        off.move(BotOrders.builder(), me, rammer, true);
        double plain = off.lastHeading();
        // Cost on but nothing read: the same pick.
        RamEscape quiet = new RamEscape(FIELD, PREDICTOR);
        quiet.setDensityCost(300, false);
        quiet.onEnemyShot(99, 300, 300, 3.0, aimedAt);
        quiet.move(BotOrders.builder(), me, rammer, true);
        assertEquals(plain, quiet.lastHeading(), 1e-9);
        // A density read hot at some guess factor moves the pick off the plain path at one of them.
        boolean moved = false;
        for (double gf = -1.0; gf <= 1.0 && !moved; gf += 0.25) {
            RamEscape taught = new RamEscape(FIELD, PREDICTOR);
            taught.setDensityCost(300, false);
            for (int k = 0; k < 12; k++) taught.density().observe(gf, 90.0);
            taught.onEnemyShot(99, 300, 300, 3.0, aimedAt);
            taught.move(BotOrders.builder(), me, rammer, true);
            if (Math.abs(Angles.normalRelativeAngle(taught.lastHeading() - plain)) > 1e-6) moved = true;
        }
        assertTrue(moved, "a hot guess factor on the plain path changes the pick");
        RamEscape taught = new RamEscape(FIELD, PREDICTOR);
        taught.setDensityCost(300, false);
        for (int k = 0; k < 12; k++) taught.density().observe(0.0, 90.0);
        assertTrue(taught.density().ready());
        taught.forgetLearned();
        assertTrue(!taught.density().ready(), "a new opponent forgets it");
        taught.setDensityCost(0, false);
        assertEquals(null, taught.density(), "off drops it");
        taught.onEnemyShot(99, 300, 300, 3.0, aimedAt);
        taught.initRound();
        assertEquals(0, taught.shotsInFlight());
    }

    @Test
    @Tag("RAM-11")
    @DisplayName("RAM-11: a named opponent's shot also carries a circular aim, led along our turn; an unnamed one does not")
    void keepsTheCircularAim() {
        RobotState rammer = state(300, 300, Math.PI / 2, 8, 100);
        RamEscape off = new RamEscape(FIELD, PREDICTOR);
        RamEscape on = new RamEscape(FIELD, PREDICTOR);
        on.setCircular(true);
        // Two ticks of a left turn of 0.1 rad a tick at full speed: the turn a circular aim extrapolates.
        for (RamEscape e : new RamEscape[] {off, on}) {
            e.move(BotOrders.builder(), state(500, 300, 1.0, 8, 98), rammer, true);
            e.move(BotOrders.builder(), state(500, 300, 0.9, 8, 99), rammer, true);
            e.onEnemyShot(99, 300, 300, 3.0, state(500, 300, 0.9, 8, 99));
        }
        assertTrue(Double.isNaN(off.lastCircularLead()), "no circular aim without a ram-circ line");
        double lead = on.lastCircularLead();
        assertTrue(!Double.isNaN(lead) && Math.abs(lead) > 0.02, "circular aim leads off the linear one: " + lead);
    }

    @Test
    @Tag("RAM-17")
    @DisplayName("RAM-17: a shot led a few degrees off the escape's line misses it as a line but hits it as a fan")
    void fanDodgesTheNearMiss() {
        // As RAM-5's case, but the shot was led for half our speed, so its linear aim passes a few degrees behind
        // the plain escape's line: the line dodge keeps the line, the fan turns off it.
        double ene = 5 * Math.PI / 12;
        RobotState me = state(400, 300, ene, 8, 100);
        RobotState rammer = state(300, 300, Math.PI / 2, 8, 100);
        RobotState aimedAt = state(400 - 8 * Math.sin(ene), 300 - 8 * Math.cos(ene), ene, 4, 99);
        RamEscape line = new RamEscape(FIELD, PREDICTOR);
        RamEscape fan = new RamEscape(FIELD, PREDICTOR);
        fan.setFan(true);
        line.onEnemyShot(99, 300, 300, 3.0, aimedAt);
        fan.onEnemyShot(99, 300, 300, 3.0, aimedAt);
        line.move(BotOrders.builder(), me, rammer, true);
        fan.move(BotOrders.builder(), me, rammer, true);
        assertEquals(ene, line.lastHeading(), 1e-9);
        assertTrue(Math.abs(Angles.normalRelativeAngle(fan.lastHeading() - ene)) > 0.2, "fan pick " + fan.lastHeading());
    }

    @Test
    @Tag("RAM-18")
    @DisplayName("RAM-18: with the bend on, the escape leaves the line it was travelling when the rammer fired, "
        + "for BEND_TICKS ticks, and only then may take it again")
    void bendLeavesTheLineOfTravel() {
        double ene = 5 * Math.PI / 12;
        RobotState rammer = state(300, 300, Math.PI / 2, 8, 100);
        RamEscape plain = new RamEscape(FIELD, PREDICTOR);
        RamEscape bent = new RamEscape(FIELD, PREDICTOR);
        bent.setBend(true);
        // Fired with no dodge: only the bend can move the escape off its plain pick.
        bent.onEnemyShot(99, 300, 300, 3.0, state(400 - 8 * Math.sin(ene), 300 - 8 * Math.cos(ene), ene, 8, 99));
        RobotState me = state(400, 300, ene, 8, 100);
        plain.move(BotOrders.builder(), me, rammer, false);
        bent.move(BotOrders.builder(), me, rammer, false);
        assertEquals(ene, plain.lastHeading(), 1e-9);
        assertTrue(Math.abs(Angles.normalRelativeAngle(bent.lastHeading() - ene)) >= RamEscape.BEND - 1e-9,
            "bent pick " + bent.lastHeading());
        // Past the bend's ticks the escape chooses as it would without it.
        RobotState later = state(400, 300, ene, 8, 99 + RamEscape.BEND_TICKS + 1);
        RobotState rammerLater = state(300, 300, Math.PI / 2, 8, 99 + RamEscape.BEND_TICKS + 1);
        RamEscape twin = new RamEscape(FIELD, PREDICTOR);
        twin.setBend(true);
        twin.onEnemyShot(99, 300, 300, 3.0, state(400 - 8 * Math.sin(ene), 300 - 8 * Math.cos(ene), ene, 8, 99));
        twin.move(BotOrders.builder(), me, rammer, false);
        twin.setBend(false);
        assertEquals(twin.choose(later, rammerLater), bent.choose(later, rammerLater), 1e-9);
    }

    @Test
    @Tag("RAM-20")
    @DisplayName("RAM-20: with the learned model on and taught, the escape leaves the ray the learned aim sends "
        + "along its line; untaught, or with the switch off, it keeps RAM-5's fixed aims")
    void learnedModelDodgesTheLearnedAim() {
        double ene = 5 * Math.PI / 12;
        RobotState me = state(400, 300, ene, 8, 100);
        RobotState rammer = state(300, 300, Math.PI / 2, 8, 100);
        // The state RAM-5's fixed pair is aimed from lies far off our line, so neither fixed aim touches the escape.
        RobotState elsewhere = state(100, 500, 0, 0, 99);
        // The wave's aims: every candidate points away north-west except circular two ticks back, which is led
        // along the plain escape's own line (where a linear lead from our true state would put it).
        double[] teach = ShotModelTest.aims(1.0, 0.2);
        int fired = 2 * hadur117.core.physics.SimpleAims.TYPES + hadur117.core.physics.SimpleAims.CIRCULAR;
        double[] wave = new double[hadur117.core.physics.SimpleAims.COUNT];
        java.util.Arrays.fill(wave, 7 * Math.PI / 4);
        for (int lag = 0; lag < hadur117.core.physics.SimpleAims.LAGS; lag++) {
            wave[lag * hadur117.core.physics.SimpleAims.TYPES + hadur117.core.physics.SimpleAims.TURN_AFTER] = Double.NaN;
        }
        double[] trueState = {400 - 8 * Math.sin(ene), 300 - 8 * Math.cos(ene), ene, 8, 0, 8, 300, 300, Math.PI / 2};
        wave[fired] = hadur117.core.physics.SimpleAims.angles(new double[][] {trueState}, Rules.getBulletSpeed(3.0),
            800, 600)[hadur117.core.physics.SimpleAims.LINEAR];

        RamEscape off = new RamEscape(FIELD, PREDICTOR);
        RamEscape untaught = new RamEscape(FIELD, PREDICTOR);
        untaught.setLearned(true);
        RamEscape taught = new RamEscape(FIELD, PREDICTOR);
        taught.setLearned(true);
        taught.learned().observe(teach, teach[fired]);
        taught.learned().observe(teach, teach[fired]);
        assertTrue(taught.learned().ready());
        for (RamEscape e : new RamEscape[] {off, untaught, taught}) {
            e.onEnemyShot(99, 300, 300, 3.0, elsewhere, wave);
            e.move(BotOrders.builder(), me, rammer, true);
        }
        assertEquals(ene, off.lastHeading(), 1e-9);
        assertEquals(ene, untaught.lastHeading(), 1e-9);
        assertTrue(Math.abs(Angles.normalRelativeAngle(taught.lastHeading() - ene)) > 0.2,
            "taught pick " + taught.lastHeading());
        // Turning the switch off drops the model; a new opponent starts it afresh.
        taught.forgetLearned();
        assertEquals(0, taught.learned().read());
        taught.setLearned(false);
        assertEquals(null, taught.learned());
    }

    @Test
    @Tag("RAM-20")
    @DisplayName("RAM-20: a learned ray counts against a path only on the stretch it flies that tick, within the box")
    void rayCrossesOnlyItsOwnStretch() {
        // A ray due north from (100, 100): at 50 to 61 px out it passes (100, 155), and (118, 155) inside the box.
        assertTrue(RamEscape.crosses(100, 100, 0, 1, 50, 61, 100, 155));
        assertTrue(RamEscape.crosses(100, 100, 0, 1, 50, 61, 118, 155));
        assertTrue(!RamEscape.crosses(100, 100, 0, 1, 50, 61, 100 + RamEscape.LEARNED_BOX + 1, 155), "beside the box");
        assertTrue(!RamEscape.crosses(100, 100, 0, 1, 50, 61, 100, 155 + 2 * RamEscape.LEARNED_BOX), "not there yet");
        assertTrue(!RamEscape.crosses(100, 100, 0, 1, 150, 161, 100, 100), "long past");
        // A diagonal ray reaches a point off both axes.
        double d = Math.sqrt(0.5);
        assertTrue(RamEscape.crosses(0, 0, d, d, 130, 150, 100, 100));
    }

    /** The open-field chase of {@link #closestApproach}, with the escape set up by {@code setup}. */
    private static double closestWith(java.util.function.Consumer<RamEscape> setup) {
        RamEscape escape = new RamEscape(FIELD, PREDICTOR);
        setup.accept(escape);
        RobotState me = state(400, 300, 0, 0, 0);
        double ex = 400;
        double ey = 120;
        double eh = 0;
        double ev = 8;
        double min = Double.POSITIVE_INFINITY;
        for (int t = 0; t < 60; t++) {
            BotOrders.Builder orders = BotOrders.builder();
            escape.move(orders, me, state(ex, ey, eh, ev, me.time));
            BotOrders o = orders.build();
            me = PREDICTOR.predict(me, o.ahead(), o.bodyTurn(), o.maxVelocity(), 1, false);
            double want = Math.atan2(me.location.x - ex, me.location.y - ey);
            double turn = Rules.getTurnRateRadians(ev);
            eh += DiaUtils.limit(-turn, Angles.normalRelativeAngle(want - eh), turn);
            ev = Math.min(8, ev + 1);
            ex = DiaUtils.limit(18, ex + Math.sin(eh) * ev, 782);
            ey = DiaUtils.limit(18, ey + Math.cos(eh) * ev, 582);
            min = Math.min(min, me.location.distance(ex, ey));
        }
        return min;
    }

    @Test
    @Tag("RAM-22")
    @DisplayName("RAM-22: with arcs (and arcs alone) the escape still keeps a pursuing rammer out")
    void arcsKeepTheRammerOut() {
        assertTrue(closestWith(e -> e.setArc(0.05)) > 80);
        assertTrue(closestWith(e -> {
            e.setArc(0.075);
            e.setArcOnly(true);
        }) > 80);
    }

    @Test
    @Tag("RAM-23")
    @DisplayName("RAM-23: with the wall margin the escape still keeps a pursuing rammer out")
    void wallMarginKeepsTheRammerOut() {
        assertTrue(closestWith(e -> e.setWallPad(100)) > 80);
    }

    @Test
    @Tag("RAM-25")
    @DisplayName("RAM-25: close to the charger the escape never turns us round off our line of travel")
    void noReverseKeepsTheLineOfTravel() {
        RamEscape escape = new RamEscape(FIELD, PREDICTOR);
        escape.setNoReverse(200);
        // Driving north at speed with the rammer 120 px behind; the best closest approach may lie back, but is not taken.
        RobotState me = state(400, 300, 0, 8, 0);
        RobotState rammer = state(400, 180, 0, 8, 0);
        double heading = escape.choose(me, rammer);
        assertTrue(Math.abs(Angles.normalRelativeAngle(heading - me.heading)) <= Math.PI / 2 + 1e-9,
            "heading " + heading + " turns us round");
    }

    @Test
    @Tag("RAM-28")
    @DisplayName("RAM-28: on the pre tick the escape swerves to the other side of the charger's bearing, and holds it")
    void timedSwerveCrossesTheBearingAndHolds() {
        // The charger is 80 px south of us; we run east-north-east, to the east side of its bearing.
        RobotState enemy = state(400, 220, 0, 8, 10);
        RobotState me = state(400, 300, Math.toRadians(60), 8, 10);
        double bearing = DiaUtils.absoluteBearing(enemy.location, me.location);
        RamEscape off = new RamEscape(FIELD, PREDICTOR);
        off.setReady(1);
        off.move(BotOrders.builder(), me, enemy);
        RamEscape timed = new RamEscape(FIELD, PREDICTOR);
        timed.setPre(1, 100);
        timed.setReady(3);
        timed.move(BotOrders.builder(), me, enemy);
        double before = Math.signum(Angles.normalRelativeAngle(timed.lastHeading() - bearing));
        assertEquals(Math.signum(Angles.normalRelativeAngle(off.lastHeading() - bearing)), before, "no swerve before the lead");
        timed.setReady(2);
        timed.move(BotOrders.builder(), state(me.location.x, me.location.y, me.heading, 8, 10 + 1), enemy);
        assertEquals(before, Math.signum(Angles.normalRelativeAngle(timed.lastHeading() - bearing)), "none at two ticks");
        timed.setReady(1);
        timed.move(BotOrders.builder(), state(me.location.x, me.location.y, me.heading, 8, 12), enemy);
        double swerve = Math.signum(Angles.normalRelativeAngle(timed.lastHeading() - bearing));
        assertEquals(1.0, Math.abs(swerve), "a side");
        assertTrue(swerve == -Math.signum(Angles.normalRelativeAngle(me.heading - bearing)), "the mirror side");
        timed.setReady(0);
        timed.move(BotOrders.builder(), state(me.location.x, me.location.y, me.heading, 8, 13), enemy);
        assertEquals(swerve, Math.signum(Angles.normalRelativeAngle(timed.lastHeading() - bearing)), "held");
        assertTrue(swerve != before, "the side changed at the lead");
        timed.setReady(0);
        timed.move(BotOrders.builder(), state(me.location.x, me.location.y, me.heading, 8, 40), enemy);
        timed.setReady(0);
        timed.move(BotOrders.builder(), state(me.location.x, me.location.y, me.heading, 8, 41), enemy);
        assertEquals(1.0, Math.abs(Math.signum(Angles.normalRelativeAngle(timed.lastHeading() - bearing))), "a zero countdown does not trigger again");
    }

    @Test
    @Tag("RAM-29")
    @DisplayName("RAM-29: the rule runs 144 degrees off the bearing and swerves to the mirror line once, a tick before the gun cools")
    void ruleSwervesOncePerShot() {
        RamEscape rule = new RamEscape(FIELD, PREDICTOR);
        rule.setPre(1, 100);
        rule.setRule(1);
        RobotState enemy = state(400, 220, 0, 8, 10);
        RobotState me = state(400, 300, Math.toRadians(60), 8, 10);
        double toEnemy = DiaUtils.absoluteBearing(me.location, enemy.location);
        double[] off = new double[4];
        int[] ready = {3, 2, 1, 0};
        for (int k = 0; k < 4; k++) {
            rule.setReady(ready[k]);
            rule.move(BotOrders.builder(), state(me.location.x, me.location.y, me.heading, 8, 10 + k), enemy);
            off[k] = Angles.normalRelativeAngle(rule.lastHeadingForRule() - toEnemy);
        }
        assertEquals(Math.toRadians(144), Math.abs(off[0]), 1e-6, "144 degrees off the bearing");
        assertEquals(off[0], off[1], 1e-9, "held at two ticks");
        assertEquals(-off[1], off[2], 1e-9, "mirror line at the lead");
        assertEquals(off[2], off[3], 1e-9, "no second swerve at the cool tick");
    }
}
