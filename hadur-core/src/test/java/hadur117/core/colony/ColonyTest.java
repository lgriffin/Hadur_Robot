package hadur117.core.colony;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** COLONY-1 to COLONY-5 and COLONY-10: the colony's engine, on made-up situations and outcomes. */
class ColonyTest {

    private static final String[] FOUR = {"a", "b", "c", "d"};

    /** A repeatable stream of numbers in [0, 1) for the tests' own situations (not the colony's draws). */
    private static final class Stream {
        private long z;

        Stream(long seed) {
            z = seed;
        }

        double next() {
            z += 0x9E3779B97F4A7C15L;
            long x = z;
            x = (x ^ (x >>> 30)) * 0xBF58476D1CE4E5B9L;
            x = (x ^ (x >>> 27)) * 0x94D049BB133111EBL;
            x ^= x >>> 31;
            return (x >>> 11) * 0x1.0p-53;
        }

        /** A bell-shaped number about 0, sd 1. */
        double bell() {
            return Math.sqrt(-2 * Math.log(1 - next())) * Math.cos(2 * Math.PI * next());
        }

        double[] situation(int dims) {
            double[] x = new double[dims];
            for (int d = 0; d < dims; d++) x[d] = next();
            return x;
        }
    }

    private static Colony.Settings small() {
        Colony.Settings s = new Colony.Settings();
        s.cells = 40;
        s.awake = 40;
        s.memory = 512;
        return s;
    }

    private static double sum(double[] a) {
        double t = 0;
        for (double v : a) t += v;
        return t;
    }

    private static double wealth(Colony c) {
        double t = 0;
        for (Cell cell : c.richest()) t += cell.wealth();
        return t;
    }

    @Test
    @Tag("COLONY-1")
    @DisplayName("a receptor holds a situation inside every bound and no other, and an open one holds all")
    void receptorHoldsWhatLiesInsideItsBounds() {
        Genome g = new Genome(new int[] {0, 2}, new double[] {0.2, 0.5}, new double[] {0.4, 1.0}, 64, 0.08, Genome.BOTH);
        assertTrue(g.holds(new double[] {0.3, 0.9, 0.7, 0.0}));
        assertTrue(g.holds(new double[] {0.2, 0.0, 1.0, 0.0}), "a bound holds its own ends");
        assertFalse(g.holds(new double[] {0.1, 0.9, 0.7, 0.0}));
        assertFalse(g.holds(new double[] {0.3, 0.9, 0.4, 0.0}));
        assertTrue(Genome.open(64, 0.08, Genome.TRUTH).holds(new double[] {0.9, 0.9, 0.9, 0.9}));
        assertEquals(2, g.bounds());
        assertTrue(g.eats(Colony.REHEARSAL) && g.eats(Colony.TRUTH));
        assertFalse(Genome.open(64, 0.08, Genome.TRUTH).eats(Colony.REHEARSAL));
        assertEquals("a[20:40]+c[50:100] h=64 w=80 both", g.describe(FOUR));
    }

    @Test
    @Tag("COLONY-1")
    @DisplayName("the colony starts with open cells and three cells on each input, and its answer is flat until it has learned")
    void startsWithItsFirstCellsAndAFlatAnswer() {
        Colony c = new Colony(FOUR, small());
        // Two diets by default: 3 open cells each, then 3 a third of each input for each diet that fits four fifths.
        assertEquals(6 + 12 + 12, c.cells());
        double[] answer = new double[c.bins()];
        Colony.Ticket t = c.open(new double[] {0.5, 0.5, 0.5, 0.5});
        c.mixture(t, answer);
        // Beliefs are kept to single precision, so the answer is flat to about seven places.
        assertEquals(1.0, sum(answer), 1e-6);
        for (double v : answer) assertEquals(1.0 / c.bins(), v, 1e-7);
        assertEquals(Colony.flat(-0.1, 0.1), Colony.mass(answer, -0.1, 0.1), 1e-6);
    }

    @Test
    @Tag("COLONY-2")
    @DisplayName("cells that hold a situation learn its outcome, and once they have been paid the answer there is where the outcomes were")
    void theAnswerFollowsTheOutcomesOfItsOwnSituations() {
        Colony c = new Colony(FOUR, small());
        double[] low = {0.1, 0.5, 0.5, 0.5};
        double[] high = {0.9, 0.5, 0.5, 0.5};
        double[] answer = new double[c.bins()];
        for (int i = 0; i < 60; i++) {
            c.learn(low, -0.6, Colony.TRUTH);
            c.learn(high, 0.6, Colony.TRUTH);
        }
        // Learned but not yet paid: the two cells on the first input's low third know, the twelve others
        // awake here saw both outcomes, and all count alike, so the answer only leans the right way.
        c.believe(low, answer);
        double leaning = Colony.mass(answer, -0.75, -0.45);
        assertTrue(leaning > 0.5 && leaning < 0.7, "before any pay: " + leaning);
        for (int i = 0; i < 40; i++) {
            Colony.Ticket low1 = c.open(low);
            c.settle(low1, -0.7, -0.5, Colony.TRUTH);
            c.release(low1);
            Colony.Ticket high1 = c.open(high);
            c.settle(high1, 0.5, 0.7, Colony.TRUTH);
            c.release(high1);
        }
        c.believe(low, answer);
        assertTrue(Colony.mass(answer, -0.75, -0.45) > 0.9, "low situations, paid: " + Colony.mass(answer, -0.75, -0.45));
        c.believe(high, answer);
        assertTrue(Colony.mass(answer, 0.45, 0.75) > 0.9, "high situations, paid: " + Colony.mass(answer, 0.45, 0.75));
        assertEquals(1.0, sum(answer), 1e-6);
    }

    @Test
    @Tag("COLONY-2")
    @DisplayName("a short memory forgets: old outcomes fade by the half-life gene, and an endless memory keeps them")
    void theHalfLifeGeneFadesOldOutcomes() {
        Cell quick = new Cell(Genome.open(16, 0.05, Genome.BOTH), 0, 0, 61);
        Cell endless = new Cell(Genome.open(Double.POSITIVE_INFINITY, 0.05, Genome.BOTH), 1, 0, 61);
        for (int i = 0; i < 200; i++) {
            quick.learn(-0.5);
            endless.learn(-0.5);
        }
        for (int i = 0; i < 16; i++) {
            quick.learn(0.5);
            endless.learn(0.5);
        }
        float[] q = new float[61];
        float[] e = new float[61];
        quick.density(q, 0, 0.0);
        endless.density(e, 0, 0.0);
        // After one half-life of new outcomes the old ones weigh as much as the new: about half each.
        assertEquals(0.5, Bins.mass(q, 0, 61, 0.3, 0.7), 0.03);
        assertEquals(16.0 / 216.0, Bins.mass(e, 0, 61, 0.3, 0.7), 0.01);
        assertEquals(216.0, endless.seen(), 1e-6);
    }

    @Test
    @Tag("COLONY-2")
    @DisplayName("a cell taught from the shared memory believes exactly what it would had it been there all along")
    void aCellTaughtFromMemoryMatchesOneThatWasThere() {
        Stream r = new Stream(7);
        Episodes memory = new Episodes(4, 400);
        Genome g = new Genome(new int[] {1}, new double[] {0.25}, new double[] {0.75}, 64, 0.08, Genome.TRUTH);
        Cell there = new Cell(g, 0, 0, 61);
        double[] x = new double[4];
        for (int i = 0; i < 300; i++) {
            for (int d = 0; d < 4; d++) x[d] = (float) r.next();
            double gf = (float) (2 * r.next() - 1);
            int channel = r.next() < 0.3 ? Colony.TRUTH : Colony.REHEARSAL;
            memory.add(x, gf, channel);
            if (g.eats(channel) && g.holds(x)) there.learn(gf);
        }
        Cell taught = new Cell(g, 1, 0, 61);
        memory.teach(taught, 2.0);
        float[] a = new float[61];
        float[] b = new float[61];
        there.density(a, 0, 2.0);
        taught.density(b, 0, 2.0);
        assertTrue(there.seen() > 10, "the receptor held some truth: " + there.seen());
        for (int i = 0; i < 61; i++) assertEquals(a[i], b[i], 1e-6f);
    }

    @Test
    @Tag("COLONY-3")
    @DisplayName("truth shares the awake cells' wealth out again and leaves its total and every sleeping cell alone")
    void truthMovesWealthOnlyAmongTheAwake() {
        Colony c = new Colony(FOUR, small());
        double[] low = {0.1, 0.5, 0.5, 0.5};
        double[] high = {0.9, 0.5, 0.5, 0.5};
        for (int i = 0; i < 40; i++) {
            c.learn(low, -0.6, Colony.TRUTH);
            c.learn(high, 0.6, Colony.TRUTH);
        }
        List<Cell> cells = c.richest();
        double before = wealth(c);
        List<Double> asleep = new ArrayList<>();
        for (Cell cell : cells) asleep.add(cell.genome().holds(low) ? null : cell.wealth());
        Colony.Ticket t = c.open(low);
        double mass = c.settle(t, -0.7, -0.5, Colony.TRUTH);
        assertTrue(mass > Colony.flat(-0.7, -0.5), "the colony had learned where low situations end: " + mass);
        assertEquals(before, wealth(c), 1e-9);
        boolean moved = false;
        for (int i = 0; i < cells.size(); i++) {
            Cell cell = cells.get(i);
            if (asleep.get(i) != null) assertEquals(asleep.get(i), cell.wealth(), 0.0, "a sleeping cell is untouched");
            else if (Math.abs(cell.wealth() - 1.0) > 1e-3) moved = true;
        }
        assertTrue(moved, "the cells on the low third gained on the open cells");
        assertEquals(1, c.truths());
    }

    @Test
    @Tag("COLONY-3")
    @DisplayName("a cell is paid on what it believed when the situation was opened, not on what it learned since")
    void payIsOnTheBeliefCopiedAtOpening() {
        Colony early = new Colony(FOUR, small());
        Colony late = new Colony(FOUR, small());
        double[] low = {0.1, 0.5, 0.5, 0.5};
        double[] high = {0.9, 0.5, 0.5, 0.5};
        Colony.Ticket opened = early.open(low);
        for (Colony c : new Colony[] {early, late}) {
            for (int i = 0; i < 40; i++) {
                c.learn(low, -0.6, Colony.TRUTH);
                c.learn(high, 0.6, Colony.TRUTH);
            }
        }
        // Opened before anything was learned: every copy is flat, so all are paid alike and no wealth moves.
        assertEquals(Colony.flat(-0.7, -0.5), early.settle(opened, -0.7, -0.5, Colony.TRUTH), 1e-6);
        for (Cell cell : early.richest()) assertEquals(1.0, cell.wealth(), 1e-6);
        // Opened after: the cells that know are paid more.
        late.settle(late.open(low), -0.7, -0.5, Colony.TRUTH);
        assertTrue(late.richest().get(0).wealth() > 1.05);
    }

    @Test
    @Tag("COLONY-3")
    @DisplayName("a rehearsal pays no wealth, and the tax keeps a floor under a cell that is always wrong")
    void rehearsalsPayNothingAndTheTaxKeepsAFloor() {
        Colony c = new Colony(FOUR, small());
        double[] low = {0.1, 0.5, 0.5, 0.5};
        double[] high = {0.9, 0.5, 0.5, 0.5};
        for (int i = 0; i < 40; i++) {
            c.learn(low, -0.6, Colony.TRUTH);
            c.learn(high, 0.6, Colony.TRUTH);
        }
        c.settle(c.open(low), -0.7, -0.5, Colony.REHEARSAL);
        for (Cell cell : c.richest()) assertEquals(1.0, cell.wealth(), 0.0);
        assertEquals(0, c.truths());
        for (int i = 0; i < 300; i++) c.settle(c.open(low), -0.7, -0.5, Colony.TRUTH);
        List<Cell> rich = c.richest();
        double poorest = rich.get(rich.size() - 1).wealth();
        assertTrue(poorest > 1e-4, "the tax hands a little back every time: " + poorest);
        assertTrue(rich.get(0).wealth() > 20 * poorest, "and the cells that know still hold most: " + rich.get(0).wealth());
    }

    @Test
    @Tag("COLONY-4")
    @DisplayName("a guided bound finds the input that sharpens the outcomes and cuts it where they change")
    void aGuidedBoundCutsTheInputThatMatters() {
        Stream r = new Stream(11);
        Episodes memory = new Episodes(4, 600);
        for (int i = 0; i < 500; i++) {
            double[] x = r.situation(4);
            memory.add(x, (x[2] > 0.5 ? 0.6 : -0.6) + 0.05 * r.bell(), Colony.TRUTH);
        }
        double[] cut = memory.sharpest(Genome.open(64, 0.08, Genome.BOTH), new double[] {0.5, 0.5, 0.8, 0.5}, 500, 8);
        assertNotNull(cut);
        assertEquals(2, (int) cut[0], "the third input decides the outcome");
        assertEquals(0.5, cut[1], 1e-9, "cut at the half, the side the situation is on");
        assertEquals(1.0, cut[2], 1e-9);
        assertTrue(cut[3] > 0.9, "almost all of the variance goes: " + cut[3]);
        // A genome that already bounds that input above the cut has nothing left to sharpen there.
        double[] again = memory.sharpest(Genome.on(2, 0.5, 1.0, 64, 0.08, Genome.BOTH), new double[] {0.5, 0.5, 0.8, 0.5}, 500, 8);
        assertTrue(again == null || again[3] < 0.1);
    }

    /** One run of a colony on a rule that needs the first and the fourth of sixteen inputs together. */
    private static double[] runTwoInputRule(Colony c, int rounds, long seed) {
        Stream r = new Stream(seed);
        ArrayDeque<Object[]> flying = new ArrayDeque<>();
        double[] lifts = new double[rounds];
        for (int round = 0; round < rounds; round++) {
            c.onRound();
            double lift = 0;
            int n = 0;
            for (int tick = 0; tick < 600; tick++) {
                double[] x = r.situation(16);
                double gf = (((x[0] > 0.5) ^ (x[3] > 0.5)) ? 0.6 : -0.6) + 0.08 * r.bell();
                boolean truth = tick % 12 == 0;
                flying.add(new Object[] {c.open(x), x, gf, truth});
                if (flying.size() <= 40) continue;
                Object[] f = flying.poll();
                Colony.Ticket t = (Colony.Ticket) f[0];
                double g = (Double) f[2];
                int channel = (Boolean) f[3] ? Colony.TRUTH : Colony.REHEARSAL;
                double mass = c.settle(t, g - 0.08, g + 0.08, channel);
                if (channel == Colony.TRUTH) {
                    lift += mass / 0.08;
                    n++;
                }
                c.learn((double[]) f[1], g, channel);
                c.release(t);
            }
            lifts[round] = lift / n;
        }
        return lifts;
    }

    private static String[] sixteen() {
        String[] names = new String[16];
        for (int i = 0; i < 16; i++) names[i] = "x" + i;
        return names;
    }

    @Test
    @Tag("COLONY-4")
    @DisplayName("breeding finds a rule no starting cell can hold: cells that bound both inputs of it take the wealth")
    void breedingFindsARuleNoStartingCellHolds() {
        Colony c = new Colony(sixteen(), new Colony.Settings());
        double[] lifts = runTwoInputRule(c, 20, 12345);
        double first = (lifts[0] + lifts[1] + lifts[2]) / 3;
        double last = (lifts[17] + lifts[18] + lifts[19]) / 3;
        // No one input says anything about this outcome, so the starting cells stay near a two-humped guess.
        assertTrue(last > 1.35 * first, "the colony's mass on truth grew: " + first + " to " + last);
        assertEquals(20 * 32, c.births(), "a round's allowance of births, every round");
        assertTrue(c.cells() <= 128, c.cells() + " cells");
        assertTrue(c.bredShare() > 0.8, "bred cells hold the wealth: " + c.bredShare());
        double both = 0;
        double all = 0;
        for (Cell cell : c.richest()) {
            all += cell.wealth();
            if (cell.genome().bound(0) != null && cell.genome().bound(3) != null) both += cell.wealth();
        }
        assertTrue(both > 0.6 * all, "cells bounding both inputs of the rule hold " + both + " of " + all);
    }

    @Test
    @Tag("COLONY-4")
    @DisplayName("the same outcomes in the same order breed the same cells with the same wealth (RES-6)")
    void theSameStreamBreedsTheSameColony() {
        Colony a = new Colony(sixteen(), new Colony.Settings());
        Colony b = new Colony(sixteen(), new Colony.Settings());
        double[] la = runTwoInputRule(a, 4, 99);
        double[] lb = runTwoInputRule(b, 4, 99);
        for (int i = 0; i < la.length; i++) assertEquals(la[i], lb[i], 0.0);
        List<Cell> ca = a.richest();
        List<Cell> cb = b.richest();
        assertEquals(ca.size(), cb.size());
        for (int i = 0; i < ca.size(); i++) {
            assertEquals(a.describe(ca.get(i)), b.describe(cb.get(i)));
            assertEquals(ca.get(i).wealth(), cb.get(i).wealth(), 0.0);
        }
        assertTrue(a.births() > 0 && a.births() == b.births());
    }

    @Test
    @Tag("COLONY-4")
    @DisplayName("a child still holds the situation it was born in, pays for itself out of its parent's wealth, and the room is never exceeded")
    void aChildHoldsItsBirthSituationAndTheRoomHolds() {
        Colony.Settings s = small();
        s.birthEvery = 2;
        s.grace = 5;
        Colony c = new Colony(FOUR, s);
        int started = c.cells();
        double[] x = {0.2, 0.7, 0.4, 0.9};
        for (int i = 0; i < 400; i++) {
            Colony.Ticket t = c.open(x);
            double gf = i % 2 == 0 ? 0.3 : -0.3;
            c.settle(t, gf - 0.05, gf + 0.05, i % 5 == 0 ? Colony.TRUTH : Colony.REHEARSAL);
            c.learn(x, gf, i % 5 == 0 ? Colony.TRUTH : Colony.REHEARSAL);
            c.release(t);
            assertTrue(c.cells() <= s.cells);
        }
        assertEquals(s.roundBirths, c.births(), "one round's allowance, then no more until the next round starts");
        int bred = 0;
        for (Cell cell : c.richest()) {
            if (cell.id() < started) continue;
            bred++;
            assertTrue(cell.genome().holds(x), c.describe(cell) + " must hold the only situation there ever was");
            assertTrue(cell.genome().bounds() <= s.maxBounds);
        }
        assertTrue(bred > 0);
        assertEquals(c.births() - bred, c.deaths() - (started - (c.cells() - bred)), "every cell is alive or counted dead");
    }

    @Test
    @Tag("COLONY-5")
    @DisplayName("a round's start makes the richest cells elders for three rounds and brings four cells with random receptors")
    void aRoundStartNamesEldersAndBringsArrivals() {
        Colony c = new Colony(sixteen(), new Colony.Settings());
        runTwoInputRule(c, 1, 5);
        assertEquals(0, c.round());
        assertEquals(0, c.arrivals(), "the first round start only marks the start");
        c.onRound();
        assertEquals(1, c.round());
        assertEquals(4, c.arrivals());
        List<Cell> rich = c.richest();
        for (int i = 0; i < 8; i++) {
            assertTrue(rich.get(i).elder(1) && rich.get(i).elder(3), "elder for rounds 1 to 3");
            assertFalse(rich.get(i).elder(4));
        }
        assertFalse(c.stressed());
    }

    @Test
    @Tag("COLONY-5")
    @DisplayName("when the colony's score falls under its own long average the next round is called stress and takes twelve arrivals")
    void aFallInScoreCallsStress() {
        Colony c = new Colony(FOUR, new Colony.Settings());
        double[] x = {0.5, 0.5, 0.5, 0.5};
        c.onRound();
        for (int i = 0; i < 400; i++) c.learn(x, 0.5, Colony.TRUTH);
        // The target sits where the colony expects it for 300 real shots, then moves away for 40.
        for (int i = 0; i < 300; i++) {
            Colony.Ticket t = c.open(x);
            c.settle(t, 0.45, 0.55, Colony.TRUTH);
            c.release(t);
        }
        c.onRound();
        assertFalse(c.stressed());
        int calm = c.arrivals();
        assertEquals(4, calm);
        for (int i = 0; i < 40; i++) {
            Colony.Ticket t = c.open(x);
            c.settle(t, -0.55, -0.45, Colony.TRUTH);
            c.release(t);
        }
        c.onRound();
        assertTrue(c.stressed(), "short score " + c.score());
        assertEquals(12, c.arrivals() - calm);
    }

    /** Feeds a colony bullets fired anywhere at random at a target that stands on one range four times in five. */
    private static double[] flatGunAtAHabit(Colony c, boolean missesTeach) {
        Stream r = new Stream(41);
        double[] x = {0.5, 0.5, 0.5, 0.5};
        for (int i = 0; i < 3000; i++) {
            double line = 2 * r.next() - 1;
            boolean atHabit = r.next() < 0.8;
            double lo = atHabit ? -0.1 : 0.5;
            double hi = atHabit ? 0.1 : 0.7;
            if (line >= lo && line <= hi) c.learn(x, line, Colony.TRUTH);
            else if (missesTeach) c.learnAbsent(x, lo, hi);
        }
        double[] answer = new double[c.bins()];
        c.believe(x, answer);
        return answer;
    }

    @Test
    @Tag("COLONY-10")
    @DisplayName("misses teach: against shots fired at random the belief ends flat, where hits alone would say the gun aims at where we stand")
    void missesKeepBeingHitWhereWeStandFromLookingLikeAim() {
        double[] hitsOnly = flatGunAtAHabit(new Colony(FOUR, small()), false);
        double[] withMisses = flatGunAtAHabit(new Colony(FOUR, small()), true);
        double flat = Colony.flat(-0.1, 0.1);
        assertTrue(Colony.mass(hitsOnly, -0.1, 0.1) > 5 * flat,
            "hits alone pile up where the target stood: " + Colony.mass(hitsOnly, -0.1, 0.1));
        assertEquals(flat, Colony.mass(withMisses, -0.1, 0.1), 0.04, "with the misses, the habit's range holds its fair tenth");
        assertEquals(Colony.flat(0.5, 0.7), Colony.mass(withMisses, 0.5, 0.7), 0.04, "and so does the other range it stood on");
        assertEquals(1.0, sum(withMisses), 1e-6);
    }

    @Test
    @Tag("COLONY-10")
    @DisplayName("a truth ruled out of a range pays the cells that had left the range, keeps the wealth's total, and counts apart from truths seen")
    void anAbsencePaysTheCellsThatHadLeftTheRange() {
        Colony c = new Colony(FOUR, small());
        double[] low = {0.1, 0.5, 0.5, 0.5};
        double[] high = {0.9, 0.5, 0.5, 0.5};
        for (int i = 0; i < 40; i++) {
            c.learn(low, -0.6, Colony.TRUTH);
            c.learn(high, 0.6, Colony.TRUTH);
        }
        double before = wealth(c);
        Colony.Ticket t = c.open(low);
        double mass = c.settleAbsent(t, -0.7, -0.5);
        assertTrue(mass > Colony.flat(-0.7, -0.5), "the answer returned is the mass on the range: " + mass);
        assertEquals(before, wealth(c), 1e-9);
        assertEquals(0, c.truths());
        assertEquals(1, c.absences());
        Cell onLowThird = null;
        Cell open = null;
        for (Cell cell : c.richest()) {
            if (!cell.genome().holds(low)) {
                assertEquals(1.0, cell.wealth(), 0.0, "a sleeping cell is untouched");
            } else if (cell.genome().bounds() == 0 && open == null) {
                open = cell;
            } else if (cell.genome().bound(0) != null && onLowThird == null) {
                onLowThird = cell;
            }
        }
        assertNotNull(open);
        assertNotNull(onLowThird);
        assertTrue(onLowThird.wealth() < open.wealth(),
            "the cell that had everything on the range loses to one that had half elsewhere: " + onLowThird.wealth() + " v " + open.wealth());
    }

    @Test
    @Tag("COLONY-10")
    @DisplayName("a cell taught from the shared memory learns the ruled-out ranges in their place among the outcomes seen")
    void aCellTaughtFromMemoryLearnsTheAbsencesToo() {
        Stream r = new Stream(11);
        Episodes memory = new Episodes(4, 400);
        Genome g = new Genome(new int[] {1}, new double[] {0.25}, new double[] {0.75}, 64, 0.08, Genome.TRUTH);
        Genome mirror = new Genome(new int[] {1}, new double[] {0.25}, new double[] {0.75}, 64, 0.08, Genome.REHEARSAL);
        Cell there = new Cell(g, 0, 0, 61);
        double[] x = new double[4];
        int absences = 0;
        for (int i = 0; i < 300; i++) {
            for (int d = 0; d < 4; d++) x[d] = (float) r.next();
            double gf = (float) (2 * r.next() - 1);
            if (r.next() < 0.5) {
                memory.addAbsent(x, gf, 0.1f);
                if (g.holds(x)) {
                    there.learnAbsent(gf - 0.1f, gf + 0.1f, 2.0);
                    absences++;
                }
            } else {
                memory.add(x, gf, Colony.TRUTH);
                if (g.holds(x)) there.learn(gf);
            }
        }
        Cell taught = new Cell(g, 1, 0, 61);
        memory.teach(taught, 2.0);
        float[] a = new float[61];
        float[] b = new float[61];
        there.density(a, 0, 2.0);
        taught.density(b, 0, 2.0);
        assertTrue(absences > 20, "the receptor held some absences: " + absences);
        for (int i = 0; i < 61; i++) assertEquals(a[i], b[i], 1e-5f);
        Cell untaught = new Cell(mirror, 2, 0, 61);
        memory.teach(untaught, 2.0);
        assertEquals(0.0, untaught.seen(), 0.0, "a cell that learns only from rehearsals takes nothing from truths, seen or ruled out");
        // A guided cut reads outcomes that have a place; a ruled-out range has none and is left out.
        Episodes only = new Episodes(4, 64);
        for (int i = 0; i < 64; i++) only.addAbsent(new double[] {i / 64.0, 0.5, 0.5, 0.5}, i < 32 ? -0.5 : 0.5, 0.1);
        assertEquals(null, only.sharpest(new Genome(new int[0], new double[0], new double[0], 64, 0.08, Genome.TRUTH),
            new double[] {0.2, 0.5, 0.5, 0.5}, 64, 4));
    }

    @Test
    @Tag("COLONY-10")
    @DisplayName("the trust gene tempers a belief: a cell of trust a quarter says a quarter of what it has learned and a flat guess for the rest; only a colony told to breeds it")
    void trustTempersWhatACellSays() {
        Genome whole = Genome.open(Double.POSITIVE_INFINITY, 0.08, Genome.TRUTH);
        Cell full = new Cell(whole, 0, 0, 61);
        Cell quarter = new Cell(whole.withTrust(0.25), 1, 0, 61);
        for (int i = 0; i < 50; i++) {
            full.learn(0.3);
            quarter.learn(0.3);
        }
        float[] a = new float[61];
        float[] b = new float[61];
        full.density(a, 0, 2.0);
        quarter.density(b, 0, 2.0);
        for (int i = 0; i < 61; i++) assertEquals(0.25f * a[i] + 0.75f / 61, b[i], 1e-6f);
        assertEquals(0.25, whole.withTrust(0.25).trust(), 0.0);
        assertTrue(whole.withTrust(0.25).describe(null).endsWith(" t=250"), whole.withTrust(0.25).describe(null));
        assertFalse(whole.describe(null).contains(" t="), "a whole trust is not written");
        assertFalse(whole.equals(whole.withTrust(0.25)));

        Colony.Settings two = small();
        two.diets = new int[] {Genome.REHEARSAL, Genome.TRUTH};
        two.trusts = new double[][] {{0.25, 0.125}, {1.0}};
        int quarters = 0;
        int eighths = 0;
        for (Cell c : new Colony(FOUR, two).richest()) {
            double t = c.genome().trust();
            if (c.genome().diet() == Genome.TRUTH) assertEquals(1.0, t, 0.0, "a first cell carries one of its diet's trusts");
            else if (t == 0.25) quarters++;
            else if (t == 0.125) eighths++;
            else throw new AssertionError("a trust from another list: " + t);
        }
        assertTrue(quarters > 0 && Math.abs(quarters - eighths) <= 1, "the diet's trusts are dealt in turn: " + quarters + " and " + eighths);
        Colony plain = new Colony(sixteen(), new Colony.Settings());
        runTwoInputRule(plain, 4, 5);
        assertTrue(plain.births() > 50, "births: " + plain.births());
        for (Cell c : plain.richest()) assertEquals(1.0, c.genome().trust(), 0.0, "no trust is bred unless the colony is told to");
        Colony.Settings told = new Colony.Settings();
        told.trustOdds = 1.0;
        Colony free = new Colony(sixteen(), told);
        runTwoInputRule(free, 4, 5);
        boolean changed = false;
        for (Cell c : free.richest()) {
            double t = c.genome().trust();
            assertTrue(t >= 1.0 / 16 && t <= 1.0, "trust within its bounds: " + t);
            changed |= t != 1.0;
        }
        assertTrue(changed, "a colony told to breeds cells of other trusts");
    }
}
