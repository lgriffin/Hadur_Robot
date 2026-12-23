package hadur117.core.teamport;

import hadur117.core.model.RobotState;
import hadur117.core.physics.BattleField;
import hadur117.core.world.EnemyShot;
import org.junit.jupiter.api.Test;

import java.awt.geom.Point2D;

import static org.junit.jupiter.api.Assertions.*;

/** TMODE-74 S0: a team shot becomes a duel wave, learns when it passes, and prices a box on it. */
class TeamSurfPriceTest {

    @Test
    void shotLearnsAndPrices() {
        BattleField field = new BattleField(1000, 1000);
        TeamSurfPrice price = new TeamSurfPrice(field);
        Point2D.Double src = new Point2D.Double(100, 500);
        Point2D.Double me = new Point2D.Double(800, 500);
        int learned = 0;
        for (int i = 0; i < 30; i++) {
            long fire = 100L * i + 10;
            EnemyShot s = new EnemyShot("foe.Bot (1)", src, fire, 2.0);
            RobotState at = RobotState.newBuilder().setLocation(me).setHeading(0).setVelocity(8)
                .setTime(fire).build();
            price.register(s, at);
            assertFalse(Double.isNaN(price.danger(s, Math.PI / 2, 0.03)) && !price.ready(s, 0));
            double speed = s.speed();
            long arrive = fire + (long) Math.ceil(me.distance(src) / speed) + 4;
            for (long t = fire; t <= arrive; t++) price.tick(t, me);
            learned++;
        }
        EnemyShot probe = new EnemyShot("foe.Bot (2)", src, 5000, 2.0);
        price.register(probe, RobotState.newBuilder().setLocation(me).setHeading(0).setVelocity(8).setTime(5000).build());
        assertTrue(price.ready(probe, 20), "class has learned from " + learned + " passed waves");
        double on = price.danger(probe, Math.PI / 2, 0.03);
        double off = price.danger(probe, Math.PI / 2 + 0.5, 0.03);
        assertFalse(Double.isNaN(on));
        assertTrue(on >= 0 && on <= 4);
        assertTrue(on >= off, "danger on the visited bearing (" + on + ") at least that off it (" + off + ")");
    }
}
