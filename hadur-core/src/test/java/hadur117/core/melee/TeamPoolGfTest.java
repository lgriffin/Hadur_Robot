package hadur117.core.melee;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** TMODE-81: the pooled guess-factor gun on OgiTeam's table entry. */
class TeamPoolGfTest {

    @Test
    @Tag("TMODE-81")
    @DisplayName("TMODE-81: the shipped build carries the pooled gun on OgiTeam's entry and no other")
    void onForOneTeamOnly() {
        assertTrue(TeamModes.POOL_GF_ON);
        for (Map.Entry<String, Set<TeamModes.Mode>> e : TeamModes.TABLE.entrySet()) {
            assertEquals(e.getKey().equals("cz.libors.Ogi"), e.getValue().contains(TeamModes.Mode.POOLGF), e.getKey());
        }
    }
}
