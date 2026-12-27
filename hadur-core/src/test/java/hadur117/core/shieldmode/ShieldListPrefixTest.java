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
            List<String> many = new ArrayList<>();
            for (int i = 0; i < ShieldList.MAX_ENTRIES + 3; i++) many.add(p + " 5 list.R" + i + " 1.0");
            assertNotNull(ShieldList.parse(many));
            List<String> manyBare = new ArrayList<>();
            for (int i = 0; i < ShieldList.MAX_ENTRIES + 3; i++) manyBare.add(p + " list.R" + i + " 1.0");
            assertNotNull(ShieldList.parse(manyBare));
        }
    }
}
