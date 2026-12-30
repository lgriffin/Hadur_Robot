package hadur117.core.shieldmode;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** SHIELD-5: every line prefix of the list tolerates an empty name, a name with an odd value and a list past the entry cap. */
@Tag("SHIELD-5")
class ShieldListPrefixTest {

    private static List<String> prefixes() throws IllegalAccessException {
        List<String> out = new ArrayList<>();
        for (Field f : ShieldList.class.getDeclaredFields()) {
            if (f.getName().endsWith("_PREFIX") && f.getType() == String.class && Modifier.isStatic(f.getModifiers())) {
                f.setAccessible(true);
                out.add((String) f.get(null));
            }
        }
        return out;
    }

    @Test
    @DisplayName("each prefix with no name, with a bare value, with a value and a name, and past the cap, parses without error")
    void everyPrefixIsTolerant() throws IllegalAccessException {
        List<String> ps = prefixes();
        assertNotNull(ps);
        for (String p : ps) {
            assertNotNull(ShieldList.parse(List.of(p)));
            assertNotNull(ShieldList.parse(List.of(p + " ")));
            assertNotNull(ShieldList.parse(List.of(p + " x")));
            assertNotNull(ShieldList.parse(List.of(p + " 5 x.y", p + " abc x.y", p + " 5")));
            for (String v : new String[] {"0", "0.01", "1", "3", "10", "25", "50", "100", "400", "1000", "99999", "-1", "-0.5", "NaN", "Infinity"}) {
                assertNotNull(ShieldList.parse(List.of(p + " " + v + " a.B 1.0", p + " " + v + " a.B 1.0")));
            }
            for (String v : new String[] {"1 2 3 4 5 6 7 8 9 10 11 12", "0 0 0 0 0 0 0 0 0 0 0 0", "0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5",
                    "1 2 x 4 5 6 7 8 9 10 11 12", "Infinity 1 1 1 1 1 1 1 1 1 1 1", "-1 -1 -1 -1 -1 -1 -1 -1 -1 -1 -1 -1"}) {
                assertNotNull(ShieldList.parse(List.of(p + " " + v + " a.B 1.0")));
            }
            List<String> many = new ArrayList<>();
            for (int i = 0; i < ShieldList.MAX_ENTRIES + 3; i++) many.add(p + " 5 list.R" + i + " 1.0");
            assertNotNull(ShieldList.parse(many));
            List<String> manyBare = new ArrayList<>();
            for (int i = 0; i < ShieldList.MAX_ENTRIES + 3; i++) manyBare.add(p + " list.R" + i + " 1.0");
            assertNotNull(ShieldList.parse(manyBare));
        }
    }

    @Test
    @DisplayName("every lookup answers for a listed name, a versioned name, an unlisted name, an empty name and no name")
    void everyLookupAnswers() throws Exception {
        List<String> lines = new ArrayList<>();
        String[] values = {"", "0.5 ", "1 ", "3 ", "25 ", "100 ", "400 ", "1 2 3 4 5 6 7 8 9 10 11 12 ", "0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 0.5 ",
            "1 2 3 4 5 6 7 8 ", "2 ", "7 ", "a=1,b=2 ", "mov.plan-race=1 "};
        for (String p : prefixes()) {
            for (String v : values) lines.add(p + " " + v + "a.B 1.0");
        }
        ShieldList list = ShieldList.parse(lines);
        ShieldList empty = ShieldList.parse(List.of());
        String[] names = {"a.B 1.0", "a.B", "zz.Q 9", "", null};
        int called = 0;
        for (java.lang.reflect.Method m : ShieldList.class.getMethods()) {
            if (java.lang.reflect.Modifier.isStatic(m.getModifiers()) || m.getDeclaringClass() != ShieldList.class) continue;
            Class<?>[] t = m.getParameterTypes();
            if (t.length == 0 || t[0] != String.class || t.length > 2 || (t.length == 2 && t[1] != double.class)) continue;
            for (ShieldList l : new ShieldList[] {list, empty}) {
                for (String n : names) {
                    try {
                        m.invoke(l, t.length == 1 ? new Object[] {n} : new Object[] {n, 1.0});
                        called++;
                    } catch (java.lang.reflect.InvocationTargetException e) {
                        if (n != null) throw e;
                    }
                }
            }
        }
        org.junit.jupiter.api.Assertions.assertTrue(called > 100);
    }
}
