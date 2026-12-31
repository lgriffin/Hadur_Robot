package hadur117.core.move;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import hadur117.core.model.Wave;
import hadur117.core.physics.GunCopy;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** CROWD-28: the learned copy of an enemy's gun as a member of the danger crowd. */
class CrowdCopyTest {

    private static final Point2D.Double SOURCE = new Point2D.Double(400, 450);
    private static final Point2D.Double ME = new Point2D.Double(400, 100);
    private static final String GENOME = "hist;bins=61;d_max=750;lag=1;roll=0.3;s_accel=1;s_dist=1;s_lat=1;s_since=1;s_wall=1;smooth=0;ticks=0";

    /** A wave carrying a copy that has watched us drive back and forth. */
    private static Wave copied() {
        GunCopy copy = GunCopy.parse(GENOME, 800, 600);
        double x = 200;
        double v = 8;
        for (int t = 0; t < 400; t++) {
            if (x > 600) v = -8;
            if (x < 200) v = 8;
            x += v;
            copy.tick(t);
            copy.observe(0, x, 100, Math.PI / 2, v, 400, 450, t % 15 == 0 ? 1.95 : 0);
        }
        Wave w = PlanPublishTest.firingWave(SOURCE, ME);
        w.gunCopy = copy;
        w.copyIndex = copy.size() - 1;
        return w;
    }

    @Test
    @Tag("CROWD-28")
    @DisplayName("the member's say sits where the copy aims, and is nothing without an aim")
    void saysTheCopysAim() {
        DangerCrowd crowd = CrowdBank.ours();
        CrowdMember.Copy member = new CrowdMember.Copy(1);
        assertNull(member.say(PlanPublishTest.firingWave(SOURCE, ME), null, crowd), "no copy, no say");
        Wave w = copied();
        double angle = w.patternAngle();
        assertFalse(Double.isNaN(angle), "the copy has an aim");
        double[] say = member.say(w, null, crowd);
        double sum = 0;
        for (double v : say) sum += v;
        assertEquals(1.0, sum, 1e-12);
        assertEquals(1.0, say[crowd.bins().bin(crowd.guessFactor(w, angle))], 1e-12);
    }

    @Test
    @Tag("CROWD-28")
    @DisplayName("bullets where the copy aims raise its weight and the picture there; without the setting nothing is added")
    void weighedByItsRecord() {
        MoveController plain = PlanPublishTest.moveController();
        plain.setCrowd(true, 0, false, 0);
        MoveController with = PlanPublishTest.moveController();
        with.setCrowd(true, 0, false, 4);
        assertEquals(0.0, plain.crowdCopyWeight(), 0.0);
        double before = with.crowdCopyWeight();
        assertTrue(before > 0);

        DangerCrowd bank = CrowdBank.ours();
        DangerCrowd more = CrowdBank.ours().with(new CrowdMember.Copy(4));
        assertEquals(bank.members().size() + 1, more.members().size());
        Wave w = copied();
        double angle = w.patternAngle();
        for (int i = 0; i < 6; i++) {
            bank.onBullet(w, angle);
            more.onBullet(w, angle);
        }
        int last = more.members().size() - 1;
        assertTrue(more.weight(last) > 1.0 / more.members().size(), "a copy that is right gains weight");
        double gf = more.guessFactor(w, angle);
        int bin = more.bins().bin(gf);
        assertTrue(more.distribution(w)[bin] > bank.distribution(w)[bin]);
        for (int i = 0; i < 30; i++) more.onBullet(w, angle + 0.3);
        assertTrue(more.weight(last) < 1.0 / more.members().size(), "a copy that is wrong loses it");
    }
}
