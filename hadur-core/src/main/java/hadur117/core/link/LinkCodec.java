package hadur117.core.link;

import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;

/**
 * LINK-1: a {@link Report} as bytes and back. Big-endian, doubles as their raw bits, so a
 * report reads back exactly (CORE-2).
 *
 * <pre>
 * 'H' 'L' version:u8 round:u16 tick:i64
 * x y heading velocity energy:f64
 * sightings:u8 { name tick:i64 x y heading velocity energy:f64 }
 * deaths:u8 { name }
 * shots:u8 { tick:i64 x y heading power:f64 }
 * [version 2 and 3] dodges:u8 { name distance lateral advancing wallAhead gf:f64 }
 * [version 3 only] gunHeading gunHeat:f64
 * [version 4] dodges:u8 { name distance lateral advancing wallAhead gf:f64 experts:u8 { error:f64 } }
 *             aim:u8 (0 or 1) [gunHeading gunHeat:f64 when 1]
 * [version 5] as version 4, then gfShots:u8 { target bearing sign:f64 situation:u8 { value:f64 } }
 *             (TMODE-81; written only when a shot carries the shooter's view, so a team without
 *             the pooled gun sends what it did)
 * crc:i32                      CRC-32 of every byte before it
 * name = length:u8 then that many UTF-16 chars:u16
 * </pre>
 *
 * <p>LINK-2: {@link #decode} refuses a message whose checksum fails, whose version is neither
 * {@link #VERSION}, {@link #VERSION_DODGES}, {@link #VERSION_AIM}, {@link #VERSION_EXPERTS} nor {@link #VERSION_GF}, or that is cut short or runs long, by throwing {@link LinkFormatException};
 * the caller ignores it and counts it. Pure byte work: no I/O (RES-6).</p>
 */
public final class LinkCodec {

    /**
     * The format this build writes for a report with no dodges; one with dodges (MMOVE-10) is
     * written as {@link #VERSION_DODGES}, so a team that learns nothing sends what it always did.
     */
    public static final int VERSION = 1;
    /** The format of a report that carries dodges: {@link #VERSION} with the dodges list after the shots. */
    public static final int VERSION_DODGES = 2;
    /** TMODE-19: {@link #VERSION_DODGES} with the member's gun heading and heat last; written only when it states its aim. */
    public static final int VERSION_AIM = 3;
    /**
     * TMODE-27: dodges that carry their aim experts' errors, the aim flagged after them;
     * written only when a dodge carries them, so a team without the dodge sends what it did.
     */
    public static final int VERSION_EXPERTS = 4;
    /** TMODE-81: {@link #VERSION_EXPERTS} with the shooter's views of its shots last. */
    public static final int VERSION_GF = 5;
    /** The engine's limit on one serialized message. */
    public static final int MAX_BYTES = 32_768;
    /** More than any battle holds, so a list's count fits a byte. */
    static final int MAX_ITEMS = 255;

    private LinkCodec() {}

    /**
     * @param r the report
     * @return its bytes
     * @throws IllegalArgumentException if a list or a name is too long for the format
     */
    public static byte[] encode(Report r) {
        Out o = new Out();
        boolean aim = r.aim() != null;
        boolean dodges = aim || !r.dodges().isEmpty();
        boolean experts = false;
        for (Report.Dodge d : r.dodges()) experts |= d.experts().length > 0;
        boolean gf = !r.gfShots().isEmpty();
        if (gf) {
            experts = true;
            dodges = true;
        }
        int version = gf ? VERSION_GF : experts ? VERSION_EXPERTS : aim ? VERSION_AIM : dodges ? VERSION_DODGES : VERSION;
        o.u8('H').u8('L').u8(version).u16(r.round()).i64(r.tick());
        o.f64(r.x()).f64(r.y()).f64(r.heading()).f64(r.velocity()).f64(r.energy());
        o.count(r.sightings().size());
        for (Report.Sighting s : r.sightings()) {
            o.name(s.name).i64(s.tick).f64(s.x).f64(s.y).f64(s.heading).f64(s.velocity).f64(s.energy);
        }
        o.count(r.deaths().size());
        for (String d : r.deaths()) o.name(d);
        o.count(r.shots().size());
        for (Report.Shot s : r.shots()) o.i64(s.tick).f64(s.x).f64(s.y).f64(s.heading).f64(s.power);
        if (dodges) {
            o.count(r.dodges().size());
            for (Report.Dodge d : r.dodges()) {
                o.name(d.shooter).f64(d.distance).f64(d.lateral).f64(d.advancing).f64(d.wallAhead).f64(d.gf);
                if (experts) {
                    double[] e = d.experts();
                    o.count(e.length);
                    for (double x : e) o.f64(x);
                }
            }
        }
        if (experts) o.u8(aim ? 1 : 0);
        if (aim) o.f64(r.aim().gunHeading).f64(r.aim().gunHeat);
        if (gf) {
            o.count(r.gfShots().size());
            for (Report.GfShot g : r.gfShots()) {
                float[] s = g.situation();
                o.name(g.target).f64(g.bearing).f64(g.sign).count(s.length);
                for (float v : s) o.f64(v);
            }
        }
        byte[] body = o.bytes();
        byte[] all = new byte[body.length + 4];
        System.arraycopy(body, 0, all, 0, body.length);
        int crc = crc(body, body.length);
        for (int i = 0; i < 4; i++) all[body.length + i] = (byte) (crc >>> (24 - 8 * i));
        if (all.length > MAX_BYTES) throw new IllegalArgumentException("report of " + all.length + " bytes");
        return all;
    }

    /**
     * @param bytes a message as it arrived
     * @return the report it holds
     * @throws LinkFormatException if the bytes are not a whole report this build can read
     */
    public static Report decode(byte[] bytes) {
        if (bytes == null || bytes.length < 7) throw new LinkFormatException("short");
        if (bytes[0] != 'H' || bytes[1] != 'L') throw new LinkFormatException("magic");
        int n = bytes.length - 4;
        int stored = ((bytes[n] & 0xff) << 24) | ((bytes[n + 1] & 0xff) << 16)
            | ((bytes[n + 2] & 0xff) << 8) | (bytes[n + 3] & 0xff);
        if (stored != crc(bytes, n)) throw new LinkFormatException("checksum");
        int version = bytes[2] & 0xff;
        if (version != VERSION && version != VERSION_DODGES && version != VERSION_AIM && version != VERSION_EXPERTS && version != VERSION_GF) {
            throw new LinkFormatException("version " + version);
        }
        In in = new In(bytes, 3, n);
        int round = in.u16();
        long tick = in.i64();
        double x = in.f64(), y = in.f64(), heading = in.f64(), velocity = in.f64(), energy = in.f64();
        List<Report.Sighting> sightings = new ArrayList<>();
        for (int i = in.u8(); i > 0; i--) {
            sightings.add(new Report.Sighting(in.name(), in.i64(), in.f64(), in.f64(), in.f64(), in.f64(),
                in.f64()));
        }
        List<String> deaths = new ArrayList<>();
        for (int i = in.u8(); i > 0; i--) deaths.add(in.name());
        List<Report.Shot> shots = new ArrayList<>();
        for (int i = in.u8(); i > 0; i--) shots.add(new Report.Shot(in.i64(), in.f64(), in.f64(), in.f64(), in.f64()));
        List<Report.Dodge> dodges = new ArrayList<>();
        if (version == VERSION_DODGES || version == VERSION_AIM) {
            for (int i = in.u8(); i > 0; i--) {
                dodges.add(new Report.Dodge(in.name(), in.f64(), in.f64(), in.f64(), in.f64(), in.f64()));
            }
        } else if (version == VERSION_EXPERTS || version == VERSION_GF) {
            for (int i = in.u8(); i > 0; i--) {
                String name = in.name();
                double distance = in.f64(), lateral = in.f64(), advancing = in.f64(), wallAhead = in.f64(), gf = in.f64();
                double[] e = new double[in.u8()];
                for (int j = 0; j < e.length; j++) e[j] = in.f64();
                dodges.add(new Report.Dodge(name, distance, lateral, advancing, wallAhead, gf, e));
            }
        }
        boolean hasAim = version == VERSION_AIM;
        if (version == VERSION_EXPERTS || version == VERSION_GF) {
            int flag = in.u8();
            if (flag > 1) throw new LinkFormatException("aim flag " + flag);
            hasAim = flag == 1;
        }
        Report.Aim aim = hasAim ? new Report.Aim(in.f64(), in.f64()) : null;
        List<Report.GfShot> gfs = new ArrayList<>();
        if (version == VERSION_GF) {
            for (int i = in.u8(); i > 0; i--) {
                String t = in.name();
                double b = in.f64(), sg = in.f64();
                float[] s = new float[in.u8()];
                for (int j = 0; j < s.length; j++) s[j] = (float) in.f64();
                gfs.add(new Report.GfShot(t, b, sg, s));
            }
        }
        if (in.pos != n) throw new LinkFormatException("trailing bytes");
        Report rep = new Report(round, tick, x, y, heading, velocity, energy, sightings, deaths, shots, dodges, aim);
        return gfs.isEmpty() ? rep : rep.withGfShots(gfs);
    }

    private static int crc(byte[] b, int length) {
        CRC32 c = new CRC32();
        c.update(b, 0, length);
        return (int) c.getValue();
    }

    /** A growing big-endian buffer. */
    private static final class Out {
        private byte[] buf = new byte[256];
        private int len;

        Out u8(int v) {
            if (len == buf.length) buf = java.util.Arrays.copyOf(buf, buf.length * 2);
            buf[len++] = (byte) v;
            return this;
        }

        Out u16(int v) {
            return u8(v >>> 8).u8(v);
        }

        Out i64(long v) {
            for (int i = 56; i >= 0; i -= 8) u8((int) (v >>> i));
            return this;
        }

        Out f64(double v) {
            return i64(Double.doubleToRawLongBits(v));
        }

        Out count(int n) {
            if (n > MAX_ITEMS) throw new IllegalArgumentException(n + " items");
            return u8(n);
        }

        Out name(String s) {
            count(s.length());
            for (int i = 0; i < s.length(); i++) u16(s.charAt(i));
            return this;
        }

        byte[] bytes() {
            return java.util.Arrays.copyOf(buf, len);
        }
    }

    /** Reads up to {@code end}, refusing to run past it. */
    private static final class In {
        private final byte[] b;
        private final int end;
        int pos;

        In(byte[] b, int pos, int end) {
            this.b = b;
            this.pos = pos;
            this.end = end;
        }

        int u8() {
            if (pos >= end) throw new LinkFormatException("truncated");
            return b[pos++] & 0xff;
        }

        int u16() {
            return (u8() << 8) | u8();
        }

        long i64() {
            long v = 0;
            for (int i = 0; i < 8; i++) v = (v << 8) | u8();
            return v;
        }

        double f64() {
            return Double.longBitsToDouble(i64());
        }

        String name() {
            int n = u8();
            StringBuilder s = new StringBuilder(n);
            for (int i = 0; i < n; i++) s.append((char) u16());
            return s.toString();
        }
    }
}
