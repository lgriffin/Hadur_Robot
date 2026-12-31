package hadur117.core.move;

import hadur117.core.model.RobotState;
import hadur117.core.physics.Angles;
import hadur117.core.physics.BattleField;

import java.awt.geom.Point2D;

/**
 * ORBIT-1 to ORBIT-3: the shape of a drive round the enemy: which way to travel this tick from a state, a
 * side and the enemy's place. It holds no state between calls, so a path simulation may ask it for every
 * tick of every path.
 *
 * <p>The travel heading is the orbit's tangent on the side asked for, turned away from the enemy by a
 * retreat angle that grows as the range closes and is nothing from {@value #FAR} px out; nothing ever pulls
 * the orbit inward. Walls bend it in two steps: an optional long look ahead that swings the heading along a
 * wall the path would run into, and a rule that is always on and works from the turning circle at the
 * present speed, so the body is never asked to hold a heading it could not turn out of before the wall.</p>
 */
public final class OrbitShape {

    /** The range from which the orbit no longer retreats, px. */
    static final double FAR = 650.0;
    /** How far ahead the long look reaches, px. */
    static final double STICK = 150.0;
    /** How near a wall the long look's end may come, px. */
    static final double STICK_ROOM = 25.0;
    /** How near a wall our centre may come: half the body and a little, px. */
    static final double ROOM = 20.0;
    /** The step the long look swings by, rad. */
    private static final double SWING = Math.PI / 60;
    /** The radius of the tightest circle at full speed, px. */
    private static final double FULL_RADIUS = 8.0 / Math.toRadians(4.0);

    private final double width;
    private final double height;

    /**
     * @param field the field
     */
    /** ORBIT-1: the range the retreat starts inside, in px; {@link #FAR} unless set. */
    private double far = FAR;

    /**
     * ORBIT-1: sets the range inside which the orbit leans away.
     *
     * @param px the range, in px; 0 or less restores {@link #FAR}
     */
    public void setFar(double px) {
        far = px > 0 ? px : FAR;
    }

    /** ORBIT-4: whether the wall rule also looks from where the body will be a step on. */
    private boolean early;

    /**
     * ORBIT-4: has the wall rule asked a second time from where the body will be on the next tick. The body
     * follows a bend a tick late, so a rule asked only from where it stands lets it drift outside the circle
     * it can hold, and the check on its real heading then brakes it in mid-run.
     *
     * @param on whether the rule looks a step on; off is the shape as shipped
     */
    public void setEarly(boolean on) {
        early = on;
    }

    public OrbitShape(BattleField field) {
        this.width = field.width;
        this.height = field.height;
    }

    /**
     * The heading to travel on this tick.
     *
     * @param me our state, real or simulated
     * @param direction +1 clockwise round the enemy, -1 counter-clockwise
     * @param enemy where the enemy is on this tick
     * @param lean the scale of the retreat angle: 1, or more to open the range faster
     * @param stick true adds the long look ahead to the wall rule
     * @return the travel heading after the walls, rad, 0 north and clockwise
     */
    public double heading(RobotState me, int direction, Point2D.Double enemy, double lean, boolean stick) {
        return heading(me.location.x, me.location.y, me.heading, me.velocity, direction, enemy, lean, stick);
    }

    /**
     * TIME-23: {@link #heading(RobotState, int, Point2D.Double, double, boolean)} for a robot at ({@code x},
     * {@code y}) facing {@code facing} at {@code velocity}, for a caller that steps without building states.
     */
    double heading(double x, double y, double facing, double velocity, int direction, Point2D.Double enemy,
                   double lean, boolean stick) {
        double away = Math.atan2(x - enemy.x, y - enemy.y);
        double range = Math.hypot(x - enemy.x, y - enemy.y);
        double retreat = Math.min(Math.PI / 2, lean * Math.max(0.0, (far - range) / far));
        double go = away + direction * (Math.PI / 2 - retreat);
        if (stick) go = swing(x, y, go, direction);
        // The heading asked for is cleared on the full-speed circle, so it does not move with our speed.
        go = clear(x, y, go, FULL_RADIUS, direction);
        if (early) {
            double next = facing + turn(facing, velocity, go);
            double step = Math.copySign(Math.min(8.0, Math.abs(velocity) + 1.0), velocity);
            go = clear(x + Math.sin(next) * step, y + Math.cos(next) * step, go, FULL_RADIUS, direction);
        }
        if (velocity == 0.0) return go;
        // The body does not travel on the heading asked for but on the one it can turn to this tick. Where
        // that one runs at a wall it could not turn out of at its speed, it brakes while there is room to
        // stop, and otherwise turns off the wall the short way.
        double body = facing + turn(facing, velocity, go);
        double travel = velocity < 0 ? body + Math.PI : body;
        int wall = blocked(x, y, travel, turnRadius(velocity));
        if (wall >= 0) {
            double now = velocity < 0 ? facing + Math.PI : facing;
            double off = Angles.normalRelativeAngle(now - wall * Math.PI / 2);
            double stop = 0;
            for (double v = Math.abs(velocity) - 2.0; v > 0; v -= 2.0) stop += v;
            if (stop * Math.cos(off) <= room(wall, x, y) + ROOM - 18.0) {
                go = Angles.normalAbsoluteAngle(now + Math.PI);
            } else {
                double side = off > 0 ? 1.0 : off < 0 ? -1.0 : direction;
                go = Angles.normalAbsoluteAngle(now + side * (Math.PI / 2 - 0.01));
            }
        }
        return go;
    }

    /**
     * The body's turn for this tick toward a travel heading, driving backward where that is the shorter turn.
     *
     * @param me our state
     * @param heading the travel heading, rad
     * @return the turn, rad, within the turn limit at our speed
     */
    public double turn(RobotState me, double heading) {
        return turn(me.heading, me.velocity, heading);
    }

    private static double turn(double facing, double velocity, double heading) {
        double turn = Angles.normalRelativeAngle(heading - facing);
        if (Math.abs(turn) > Math.PI / 2) turn = Angles.normalRelativeAngle(turn + Math.PI);
        double limit = turnLimit(velocity);
        return Math.max(-limit, Math.min(limit, turn));
    }

    /**
     * @param me our state
     * @param heading the travel heading, rad
     * @return +1 to drive forward on it, -1 to drive backward
     */
    public int order(RobotState me, double heading) {
        return Math.abs(Angles.normalRelativeAngle(heading - me.heading)) > Math.PI / 2 ? -1 : 1;
    }

    /** The most the body turns in a tick at a speed, rad. */
    static double turnLimit(double velocity) {
        return Math.toRadians(10.0 - 0.75 * Math.abs(velocity));
    }

    /** The radius of the tightest circle the body drives at the speed it will have next tick, px. */
    static double turnRadius(double velocity) {
        double speed = Math.min(8.0, Math.abs(velocity) + 1.0);
        return speed / turnLimit(speed);
    }

    /** ORBIT-2: swings the heading the orbit's way until the point a stick ahead has room from every wall. */
    private double swing(double x, double y, double go, int direction) {
        for (int i = 0; i < 120; i++) {
            double px = x + Math.sin(go) * STICK;
            double py = y + Math.cos(go) * STICK;
            if (px >= STICK_ROOM && py >= STICK_ROOM && px <= width - STICK_ROOM && py <= height - STICK_ROOM) break;
            go += direction * SWING;
        }
        return go;
    }

    /** The angle from a wall's own line that the room to it allows a body on a circle of this radius. */
    private static double allowed(double room, double radius) {
        return room <= 0 ? 0.0 : room >= radius ? Math.PI / 2 : Math.acos(1.0 - room / radius);
    }

    private double room(int wall, double x, double y) {
        return (wall == 0 ? height - y : wall == 1 ? width - x : wall == 2 ? y : x) - ROOM;
    }

    /** @return the wall a heading runs at more steeply than the room allows, 0 north, 1 east, 2 south, 3 west; -1 for none */
    private int blocked(double x, double y, double go, double radius) {
        for (int wall = 0; wall < 4; wall++) {
            double off = Angles.normalRelativeAngle(go - wall * Math.PI / 2);
            if (Math.abs(off) >= Math.PI / 2) continue;
            if (Math.PI / 2 - Math.abs(off) > allowed(room(wall, x, y), radius) + 1e-9) return wall;
        }
        return -1;
    }

    /**
     * ORBIT-3: a heading the body can turn out of. Toward a wall at an angle a from the wall's own line, a
     * body on its tightest circle of radius r comes r (1 - cos a) nearer before it runs along the wall. Where
     * that is more than the room we have, the heading is swung the orbit's way, which is toward the enemy's
     * side of the field, to the angle that uses just the room. Two walls meet in a corner, so the walls are
     * taken in turn, always swinging the same way, until none objects.
     */
    private double clear(double x, double y, double go, double radius, int direction) {
        for (int pass = 0; pass < 8; pass++) {
            int wall = blocked(x, y, go, radius);
            if (wall < 0) break;
            double room = room(wall, x, y);
            // At or past the limit: head a little back in, so a body pushed out comes off the wall.
            double graze = room <= 0 ? -0.05 : allowed(room, radius);
            go = wall * Math.PI / 2 + direction * (Math.PI / 2 - graze);
        }
        return Angles.normalAbsoluteAngle(go);
    }
}
