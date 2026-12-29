package shodrone.base.drone.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class DisableDateTest {

    @Test
    void ensureDisableDateIsValid() {
        System.out.println("disable date is valid");
        LocalDate validDate = LocalDate.now();
        DisableDate disableDate = new DisableDate(validDate);

        assertEquals(validDate, disableDate.getDisableDate());
    }

    @Test
    void ensureDisableDateInPastIsValid() {
        System.out.println("disable date in past is valid");
        LocalDate pastDate = LocalDate.now().minusDays(10);
        DisableDate disableDate = new DisableDate(pastDate);

        assertEquals(pastDate, disableDate.getDisableDate());
    }

    @Test
    void ensureDisableDateInFutureIsInvalid() {
        System.out.println("disable date in future is invalid");
        LocalDate futureDate = LocalDate.now().plusDays(1);

        assertThrows(IllegalArgumentException.class, () -> new DisableDate(futureDate));
    }

    @Test
    void ensureDisableDateCannotBeNull() {
        System.out.println("disable date cannot be null");
        assertThrows(IllegalArgumentException.class, () -> new DisableDate(null));
    }
}