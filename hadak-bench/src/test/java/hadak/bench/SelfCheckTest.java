/*
 * Hadak. Copyright (c) 2026 Leigh Griffin. Released under RWPCL 1.1, see LICENSE.
 * Written for this project from its specification and published algorithms; see docs/hadak/PROVENANCE.md.
 */
package hadak.bench;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class SelfCheckTest {
    @Test
    @Tag("PROOF-2")
    void selfCheckRunsOnAPlainJdkAndPasses() {
        assertEquals(0, SelfCheck.run(1L, new PrintStream(new ByteArrayOutputStream())));
    }
}
