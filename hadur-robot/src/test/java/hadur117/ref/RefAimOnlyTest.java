package hadur117.ref;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** REF-4: with the aim alone running, Hadur's own movement keeps the body and the ported aim takes the gun. */
class RefAimOnlyTest {

    @AfterEach
    void reset() {
        RefDrive.setActive(false);
        RefDrive.setAim(false);
        RefDrive.setBody(true);
    }

    @Test
    @Tag("REF-4")
    @DisplayName("body orders from Hadur pass and gun orders from Hadur are held while the aim runs alone")
    void hadurKeepsBody() {
        RefDrive.setActive(true);
        RefDrive.setAim(true);
        RefDrive.setBody(false);
        assertTrue(RefDrive.passBody(), "Hadur's body order must pass");
        assertFalse(RefDrive.passGun(), "Hadur's gun order must be held");
    }

    @Test
    @Tag("REF-4")
    @DisplayName("with the drive owning the body, Hadur's body order is held as before")
    void driveOwnsBody() {
        RefDrive.setActive(true);
        RefDrive.setAim(true);
        RefDrive.setBody(true);
        assertFalse(RefDrive.passBody(), "Hadur's body order must be held");
    }
}
