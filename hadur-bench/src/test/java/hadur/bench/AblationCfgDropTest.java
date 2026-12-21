package hadur.bench;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** BENCH-500: build-ablation's cfglist also drops the robots of $SHIELD_DROP from the shield list, so one jar carries an off-shield line arm. */
class AblationCfgDropTest {

    @Test
    @Tag("BENCH-500")
    @DisplayName("cfglist with SHIELD_DROP drops those robots through the same helper as slistdrop, and fails on a missing file")
    void cfglistHonoursShieldDrop() throws IOException {
        String s = Files.readString(Path.of("build-ablation.sh"));
        assertTrue(s.contains("shield_drop() {"), "one drop helper");
        int slist = s.indexOf("        slistdrop)\n");
        assertTrue(slist > 0 && s.indexOf("shield_drop \"$SHIELD_DROP\"", slist) > slist, "slistdrop uses the helper");
        int cfg = s.indexOf("elif [[ \"$a\" == cfglist ]]");
        int drop = s.indexOf("shield_drop \"$SHIELD_DROP\"", cfg);
        assertTrue(cfg > 0 && drop > cfg && drop - cfg < 600, "cfglist calls the helper when SHIELD_DROP is set");
        assertTrue(s.contains("cfglist: SHIELD_DROP=$SHIELD_DROP is not a file"), "a missing drop file stops the build");
    }
}
