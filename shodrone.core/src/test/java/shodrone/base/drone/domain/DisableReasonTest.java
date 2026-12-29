package shodrone.base.drone.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DisableReasonTest {

    @Test
    void ensureReasonIsCorrect() {
        System.out.println("disable reason is correct");
        String validReason = "Damaged propellers";
        DisableReason disableReason = new DisableReason(validReason);

        assertEquals(validReason, disableReason.getDisableReason());
    }

    @Test
    void ensureReasonHasMaximumOf100Characters() {
        System.out.println("disable reason is not correct - exceeds max length");
        String invalidReason = "This drone has been disabled due to extensive damage to its internal components and cannot be repaired efficiently within the budget constraints of our department at this current time period and operational capacity.";

        assertThrows(IllegalArgumentException.class, () -> new DisableReason(invalidReason));
    }

    @Test
    void ensureReasonIsNotEmpty() {
        System.out.println("disable reason is empty");
        assertThrows(IllegalArgumentException.class, () -> new DisableReason(""));
        assertThrows(IllegalArgumentException.class, () -> new DisableReason(null));
    }

    @Test
    void ensureReasonHasValidFormat() {
        System.out.println("disable reason has invalid format");
        String invalidReason = "Invalid@Reason!123";

        assertThrows(IllegalArgumentException.class, () -> new DisableReason(invalidReason));
    }
}